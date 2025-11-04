package com.wap.board.Exception;

public class AlreadyUseLoginIdException extends RuntimeException {//UserService에서의 예외처리 메소드

  public AlreadyUseLoginIdException(String message){
    super(message);//부모 클래스에 있는 메소드 super 를이용해 getmessage 가 가능함
  }

}
