package com.dailyCodeBuffer.OrderService.exception;


import lombok.Data;

@Data
public class customException extends RuntimeException{

    private String errorCode;
    private int status;

    public customException(String message, String errorCode, int status){
        super(message);
        this.errorCode=errorCode;
        this.status=status;
    }
}
