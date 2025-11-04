package com.wap.board.dto;

public class ErrorResponse {
  public int code;
  public String message;

  public ErrorResponse(int code, String message){
    this.code = code;
    this.message = message;
  }
  public int getCode(){
    return code;
  }
  public String getMessage(){
    return message;
  }
}
