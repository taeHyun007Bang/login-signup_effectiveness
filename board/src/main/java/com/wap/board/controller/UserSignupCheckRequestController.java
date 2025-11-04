package com.wap.board.controller;

import com.wap.board.dto.UserSignupCheckRequestDTO;
import com.wap.board.service.UserService;
import com.wap.board.service.UserSignupCheckRequestService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserSignupCheckRequestController {

  private final UserSignupCheckRequestService userSignupCheckRequestService;
  public UserSignupCheckRequestController(UserSignupCheckRequestService  userSignupCheckRequestService){
    this.userSignupCheckRequestService = userSignupCheckRequestService;
  }



  @PostMapping("/checkLoginId")//회원가입 관련 checkLoginId로 요청이 왔을때 checkUserIdDuplicate 라는 메소드를 불러와서 아이디가 있는지 없는지 아이디,불린 형으로 리턴해준다
  public ResponseEntity<Map<String,Boolean>> checkUserIdDuplicate(@RequestBody UserSignupCheckRequestDTO requestDto){//@RequestBody는 body에 담겨져 오는 JSON 데이터를 DTO 객체로 자동으로 변환해준다.
    boolean isDuplicate = userSignupCheckRequestService.checkUserIdDuplicate(requestDto.getSignupUserId());

    Map<String, Boolean> response = new HashMap<>();
    response.put("isDuplicate", isDuplicate);

    return ResponseEntity.ok(response);//{"isDuplicate", true} {"isDuplicate", false} 이런식으로 반환해줌
  }

  @PostMapping("/checkLoginEmail")//checkSignupEffectiveness.js와 연결되어 이메일이 중복되어있는지 확인
  public ResponseEntity<Map<String,Boolean>> checkUserEmailDuplicate(@RequestBody UserSignupCheckRequestDTO requestDto){
    boolean isDuplicate = userSignupCheckRequestService.checkUserEmailDuplicate(requestDto.getSignupUserEmail());

    Map<String, Boolean> response = new HashMap<>();
    response.put("isDuplicate", isDuplicate);

    return ResponseEntity.ok(response);
  }


  @PostMapping("/checkLoginNickname")//checkSingupEffectiveness.js와 연결되어 이메일이 중복되어있는지 확인
  public ResponseEntity<Map<String,Boolean>> checkUserNicknameDuplicate(@RequestBody UserSignupCheckRequestDTO requestDto){
    boolean isDuplicate = userSignupCheckRequestService.checkUserNicknameDuplicate(requestDto.getSignupUserNickname());

    Map<String, Boolean> response = new HashMap<>();
    response.put("isDuplicate", isDuplicate);

    return ResponseEntity.ok(response);
  }


}
