
package com.example.Discount.Campaign.Automation.System.DTO;


import org.springframework.http.HttpStatus;

public class ResponseDTO {
    private String message;
    private HttpStatus httpStatus;
    private Object body;

    public Object getBody() {
        return body;
    }

    public void setBody(Object body) {
        this.body = body;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }
}
