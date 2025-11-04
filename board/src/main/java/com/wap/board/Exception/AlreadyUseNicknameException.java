package com.wap.board.Exception;

public class AlreadyUseNicknameException extends RuntimeException{
  public AlreadyUseNicknameException(String message){
    super(message);//부모 클래스에 있는 메소드 super 를이용해 getmessage 가 가능함
  }
}
