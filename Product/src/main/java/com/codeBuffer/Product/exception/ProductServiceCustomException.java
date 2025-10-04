package com.codeBuffer.Product.exception;

import com.codeBuffer.Product.model.ErrorResponse;
import lombok.Data;
import org.springframework.http.ResponseEntity;

@Data
public class ProductServiceCustomException extends RuntimeException{

    private String errorCode;

    public ProductServiceCustomException(String message,String errorCode){

        super(message);
        this.errorCode=errorCode;
    }
}
