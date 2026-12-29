package com.lionel.library_management_v1.exception;

import com.lionel.library_management_v1.enumns.LogTypes;
import com.lionel.library_management_v1.exception.role.RoleNotFoundException;
import com.lionel.library_management_v1.exception.user.UserNotFoundException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import javax.security.sasl.AuthenticationException;
import java.time.Instant;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    // CONVERT SPRING EXCEPTION FORMAT TO CUSTOM FORMAT(ERROR RESPONSE)
    @Override
    protected @Nullable ResponseEntity<Object> handleExceptionInternal(Exception ex,
                                                                       Object body,
                                                                       HttpHeaders headers, HttpStatusCode statusCode,
                                                                       WebRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(statusCode.value(),ex.getMessage(),Instant.now());
        ResponseEntity<ErrorResponse> responseEntity = new ResponseEntity<>(errorResponse,statusCode);

        return ResponseEntity.status(statusCode).headers(headers).body(errorResponse);
    }

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // ### EXCEPTIONS
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> globalException(Exception exception){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal server error", Instant.now());
        log.error("{} unhandled exception, message : {}, error : {}", LogTypes.APP_ERROR,exception.getMessage(),exception);
        return new ResponseEntity<>(errorResponse,HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // HANDLE EXCEPTIONS FROM SPRING DATA JPA WHEN DEFINED VALIDATIONS NOT SATISFIED (AT THE ENTITY LEVEL)
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorValidationResponse> handleValidations(ConstraintViolationException exception) {
        // FORM A LIST OF ERROR AGAINST EACH FIELD (CUSTOM FORMAT)
        Set<ConstraintViolation<?>> errors = exception.getConstraintViolations();
        Map<String, List<String>> errorList = new HashMap<>();

        for (ConstraintViolation error : errors) {
            String field = error.getPropertyPath().toString();
            String errorMsg = error.getMessage();
            if(errorList.containsKey(field)){
                String prevMsg = "";
                ListIterator<String> prevErrors = errorList.get(field).listIterator();
                while (prevErrors.hasNext()){
                    prevMsg = prevMsg.isEmpty()?"":",";
                    prevMsg = prevMsg + prevErrors.next();
                }
                errorList.put(field,List.of(prevMsg,errorMsg));
            }else{
                errorList.put(field,List.of(errorMsg));
            }
        }
        ErrorValidationResponse errorValidationResponse = new ErrorValidationResponse(HttpStatus.BAD_REQUEST.value(),"Validation Failed", Instant.now(),errorList);
        return new ResponseEntity<>(errorValidationResponse,HttpStatus.BAD_REQUEST);
    }

    //  HANDLE EXCEPTION WHEN DataIntegrityViolationException OCCURS
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> dataIntegrityViolationException(DataIntegrityViolationException exception){
        Throwable cause = exception.getCause();
        String dbErrMsg = Objects.isNull(exception.getRootCause())
                                ? "Constraint validation occurs"
                                : exception.getRootCause().getMessage();
        Pattern pattern = Pattern.compile("'{1}([a-zA-Z.]+)'{1}$",Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(dbErrMsg);
        Map<String, List<String>> errorList = new HashMap<>();
        boolean matchFound = matcher.find();
        if(matchFound){
            String constraintName = matcher.group(1);
            String field = constraintName.substring(constraintName.lastIndexOf(".")+1);
            String errorMsgWithoutField = matcher.replaceAll("");
//            dbErrMsg = errorMsgWithoutField.replace("key","")+ field;
            dbErrMsg = errorMsgWithoutField+field;
            errorList.put(field,List.of(dbErrMsg));

        }else{
            log.error("{} unhandled dataIntegrityViolationException exception, message : {},error : {}", LogTypes.APP_ERROR,exception.getMessage(),exception);
        }
        ErrorResponse errorResponse = new ErrorValidationResponse(HttpStatus.CONFLICT.value(), "Constraint Validation Failed",Instant.now(),errorList);
        return new ResponseEntity<>(errorResponse,HttpStatus.CONFLICT);
    }

    // HANDLE USER NOT FOUND EXCEPTION IN USER ENTITY
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFoundException(Exception exception){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.NOT_FOUND.value(), "User Id Not found",Instant.now());
        return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
    }

    // HANDLE ROLE NOT FOUND EXCEPTION IN ROLE ENTITY
    @ExceptionHandler(RoleNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleRoleNotFoundException(Exception exception){
        log.warn("{} role not found id : {}",LogTypes.APP_WARN);
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.NOT_FOUND.value(), "Role Id Not found",Instant.now());
        return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
    }

    // PROCESS WHEN AUTHENTICATED USER LACKS PERMISSION
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleNoResourceFoundException(AccessDeniedException exception){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.FORBIDDEN.value(), "You do not have permission to access this resource",Instant.now());
        return new ResponseEntity<>(errorResponse,HttpStatus.FORBIDDEN);
    }
    // HANDLE WHEN AUTHENTICATION FAILS
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> handleNoResourceFoundException(AuthenticationException exception){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.UNAUTHORIZED.value(), "Authentication is required to access this resource",Instant.now());
        return new ResponseEntity<>(errorResponse,HttpStatus.UNAUTHORIZED);
    }

}
