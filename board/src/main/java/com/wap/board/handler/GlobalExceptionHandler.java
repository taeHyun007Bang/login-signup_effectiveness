package com.wap.board.handler;

import com.wap.board.Exception.AlreadyUseEmailException;
import com.wap.board.Exception.AlreadyUseLoginIdException;
import com.wap.board.Exception.AlreadyUseNicknameException;
import com.wap.board.Exception.ApiException;
import com.wap.board.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice//오류가 발생하면 여기서 감지하고 처리함
public class GlobalExceptionHandler {


  @ExceptionHandler({AlreadyUseLoginIdException.class, AlreadyUseEmailException.class, AlreadyUseNicknameException.class})
  public String handleSignupDuplicateException(Exception ex, Model model){
    model.addAttribute("errorMessage", ex.getMessage());
    return "/signup";//회원가입을 실패 했을때 다시 회원가입 페이지 반환
  }

  @ExceptionHandler(ApiException.class)
  @ResponseBody
  public ResponseEntity<ErrorResponse> handleApiException(ApiException ex) {
    ErrorResponse error = new ErrorResponse(ex.getCode(), ex.getMessage());
    return ResponseEntity
        .status(HttpStatus.CONFLICT)
        .body(error);
  }//실패시 상태코드와 에러 메시지를 담아서 리턴해준다.
}
