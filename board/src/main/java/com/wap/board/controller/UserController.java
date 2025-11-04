package com.wap.board.controller;

import com.wap.board.dto.UserDTO;
import com.wap.board.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/board")

public class UserController {
  private final UserService userService;

  @GetMapping("/login")
  public String loginForm(HttpServletRequest request, Model model) {
    HttpSession session = request.getSession(false);
    if (session != null){//세션안에 뭔가 값이 있을때 실행 이때 값은 에러 문자, 코드 이다
      String errorMsg = (String) session.getAttribute("loginErrorMessage");
      if (errorMsg != null){
        model.addAttribute("loginErrorMessage", errorMsg);
        session.removeAttribute("loginErrorMessage");
      }
    }
	return "login";
  }

  //로그인 필터가 가로채서 처리하기 때문에 주석처리
//  @PostMapping("/login_process")
//  public String login(@ModelAttribute UserDTO userDTO){
//    return "login";
//  }

  @GetMapping("/signup")
  public String signupForm() {
	return "signup";
  }

  @PostMapping("/signup")
  public String save(@ModelAttribute UserDTO userDTO) {
    userService.signup(userDTO);
	return "login";
  }


}
