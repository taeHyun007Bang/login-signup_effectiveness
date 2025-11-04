package com.wap.board.service;

import com.wap.board.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserSignupCheckRequestService {

  private final UserRepository userRepository;
  public UserSignupCheckRequestService(UserRepository userRepository){
    this.userRepository = userRepository;
  }
  
  public boolean checkUserIdDuplicate(String SignupUserId){//UserSignupCheckRequestController와 연결됨 실직적으로 존재하는지 확인해서 리턴해줌
    return userRepository.existsByUserLoginId(SignupUserId); // existsByUserLoginId 여기서 UserLoginId 얘는 엔티티에 적힌 변수명이랑 같은 안헷갈리게 주의 ||| SignupUserId 얘는 RequestController에서 넘겨준 인자를 SignupUserId 라는 이름의변수로 쓰겠다 라는 의미 변수명 바꿔도됨useId 이렇게
  }

  public boolean checkUserEmailDuplicate(String SignupUserEmail){
    return userRepository.existsByUserEmail(SignupUserEmail);
  }

  public boolean checkUserNicknameDuplicate(String SignupUserNickname){
    return userRepository.existsByUserNickname(SignupUserNickname);
  }

}
