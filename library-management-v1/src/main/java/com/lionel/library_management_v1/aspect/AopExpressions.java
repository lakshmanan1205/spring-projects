package com.lionel.library_management_v1.aspect;

import org.aspectj.lang.annotation.Pointcut;

public class AopExpressions {
    @Pointcut("execution(* com.lionel.library_management_v1.dao.UsersRepository.save(*))")
    public void forAddingUpdatedAndCreatedByInUserPayload(){

    };

}
