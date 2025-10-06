package com.zzorg.apps.infrastructure.exception;


import java.io.Serial;

public class DatabaseException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 1L;

    public DatabaseException(String msg){
        super(msg);
    }

    public DatabaseException(Exception e){
        super(e);
    }
}
