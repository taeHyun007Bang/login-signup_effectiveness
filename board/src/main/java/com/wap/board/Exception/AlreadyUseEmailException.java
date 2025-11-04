package com.wap.board.Exception;

public class AlreadyUseEmailException extends RuntimeException{

  public AlreadyUseEmailException(String message){
    super(message);//부모 클래스에 있는 메소드 super 를이용해 getmessage 가 가능함
  }
}
