package com.lionel.library_management_v1.exception;

import com.lionel.library_management_v1.exception.role.RoleNotFoundException;
import com.lionel.library_management_v1.exception.user.UserNotFoundException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.BindingResult;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import tools.jackson.core.exc.StreamReadException;
import tools.jackson.databind.exc.InvalidFormatException;
import tools.jackson.databind.exc.MismatchedInputException;

import javax.security.sasl.AuthenticationException;
import java.time.Instant;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandlerbackup {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandlerbackup.class);

    // ### EXCEPTIONS
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> globalException(Exception exception){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal server error", Instant.now());
        log.error(exception.getMessage(),exception);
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
        String dbErrMsg = exception.getRootCause().getMessage();

        Pattern pattern = Pattern.compile("'{1}([a-zA-Z.]+)'{1}$",Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(dbErrMsg);
        Map<String, List<String>> errorList = new HashMap<>();
        boolean matchFound = matcher.find();
        if(matchFound){
            String constraintName = matcher.group(1);
            String field = constraintName.substring(constraintName.lastIndexOf(".")+1);
            String errorMsgWithoutField = matcher.replaceAll("");
            dbErrMsg = errorMsgWithoutField.replace("key","")+ field;
            errorList.put(field,List.of(dbErrMsg));

        }else{
            log.warn(exception.getMessage(),exception);
        }
        ErrorResponse errorResponse = new ErrorValidationResponse(HttpStatus.CONFLICT.value(), "Constraint Validation Failed",Instant.now(),errorList);
        return new ResponseEntity<>(errorResponse,HttpStatus.CONFLICT);
    }

    // HANDLE EXCEPTIONS WHEN DATA CONVERSION IN JACKSON LAYER
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> httpMessageNotReadableException(Exception exception){
        String detail = "Malformed or unreadable JSON request body.";
        Throwable cause = exception.getCause();

        if(cause instanceof InvalidFormatException invalidFormatException){
            String field = extractFieldPath(invalidFormatException);
            detail = String.format("Invalid value '%s' for field '%s'. Expected type : %s.",
                    invalidFormatException.getValue(),field,invalidFormatException.getTargetType().getSimpleName());
        }else if(cause instanceof MismatchedInputException mismatchedInputException){
            String field = extractFieldPath(mismatchedInputException);
            detail = String.format("Type mismatch or missing value for field '%s'. Expected type : %s.",
                    field,mismatchedInputException.getTargetType().getSimpleName());
        }else if (cause instanceof StreamReadException) {
            detail = "Invalid JSON syntax. Check brackets, quotes, and commas.";
        }
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), detail,Instant.now());
        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }

    // HANDLE MethodArgumentNotValidException (FOR DTO LAYERS)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception){
        BindingResult bindingResult = exception.getBindingResult();
        Map<String,List<String>> errors = new HashMap<>();

        bindingResult.getFieldErrors()
                .stream().forEach(err-> errors.put(err.getField(),List.of(err.getDefaultMessage())));

        ErrorResponse errorResponse = new ErrorValidationResponse(HttpStatus.BAD_REQUEST.value(), "Validation Failed",Instant.now(),errors);
        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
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
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.NOT_FOUND.value(), "Role Id Not found",Instant.now());
        return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
    }

    // ### JACKSON ERROR HANDLING
    private String extractFieldPath(MismatchedInputException ex) {
        return ex.getPath().stream()
                .map(ref -> ref.getPropertyName() != null ? ref.getPropertyName() : "[" + ref.getIndex() + "]")
                .collect(Collectors.joining("."));
    }

    // PROCESS WHEN INVALID ENDPOINT IS ACCESSED
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoResourceFoundException(NoResourceFoundException exception){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.NOT_FOUND.value(), exception.getMessage(),Instant.now());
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

    // HANDLE WHEN MethodArgumentTypeMismatchException OCCURS
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException exception){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), "Enter Valid "+exception.getName(),Instant.now());
        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }
    // HANDLE WHEN UNSUPPORTED METHODS IN REQUEST
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleHttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException exception){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), exception.getMessage(),Instant.now());
        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }
    // HANDLE WHEN UNSUPPORTED MEDIA TYPE IN REQUEST
    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleHttpMediaTypeNotSupportedException(HttpMediaTypeNotSupportedException exception){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), exception.getMessage(), Instant.now());
        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }
}
