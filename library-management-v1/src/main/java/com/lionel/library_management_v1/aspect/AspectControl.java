package com.lionel.library_management_v1.aspect;

import com.lionel.library_management_v1.service.CurrentUserService;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AspectControl {
    private final CurrentUserService currentUserService;

    public AspectControl(CurrentUserService currentUserService) {
        this.currentUserService = currentUserService;
    }
//    @Around("com.lionel.library_management_v1.aspect.AopExpressions.forAddingUpdatedAndCreatedByInUserPayload()")
//    public Object addingAuditFieldsForCreation(ProceedingJoinPoint proceedingJoinPoint)throws Throwable{
//
//        Object result = null;
//        try{
//            result = proceedingJoinPoint.proceed();
//
//        } catch (Throwable e) {
//            throw  e;
//        }
//        return result;
//    }

//    @Before("com.lionel.library_management_v1.aspect.AopExpressions.forAddingUpdatedAndCreatedByInUserPayload()")
//    public void addAditFieldBeforeSaveEntity(JoinPoint joinPoint){
//        // SETTING CREATED_BY AND CREATED_AT
//        User authorizedUser = currentUserService.getAuthorizedUser();
//        Instant currentTime = Instant.now();
//
//        Object[] args = joinPoint.getArgs();
//        for(Object arg : args){
//            if(arg instanceof User){
//                User user = (User) arg;
//                // FIND IS UPDATE OR SAVE METHOD
//                boolean isSave = user.getId()==null;
//                if(isSave){
//                    user.setCreatedAt(currentTime);
//                    user.setCreatedBy(authorizedUser);
//                    user.setUpdatedAt(currentTime);
//                    user.setUpdatedBy(authorizedUser);
//                }else{
//                    user.setUpdatedAt(currentTime);
//                    user.setUpdatedBy(authorizedUser);
//                }
//
//            }
//
//        }
//    }
//    @Before("execution(* com.lionel.library_management_v1.dao.RolesRepository.*(..))")
//    public void verifyAspectInRolesRepo(JoinPoint joinPoint){
//    }

}
