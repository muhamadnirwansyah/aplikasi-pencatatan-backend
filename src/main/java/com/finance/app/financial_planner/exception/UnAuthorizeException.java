package com.finance.app.financial_planner.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class UnAuthorizeException extends RuntimeException{

    private String uuid;
    private Integer status;

    public UnAuthorizeException(String uuid, String message, Integer status){
        super(message);
        this.uuid = uuid;
        this.status = status;
    }
}
