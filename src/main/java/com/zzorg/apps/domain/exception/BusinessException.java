package com.zzorg.apps.domain.exception;

public class BusinessException extends RuntimeException{
    public BusinessException(Exception e){
        super(e);
    }

    public BusinessException(String msg){
        super(msg);
    }
}
