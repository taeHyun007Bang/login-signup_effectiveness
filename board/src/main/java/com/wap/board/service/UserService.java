package com.wap.board.service;

import com.wap.board.Exception.AlreadyUseEmailException;
import com.wap.board.Exception.AlreadyUseLoginIdException;
import com.wap.board.Exception.AlreadyUseNicknameException;
import com.wap.board.dto.UserDTO;
import com.wap.board.entity.UserEntity;
import com.wap.board.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
//@RequiredArgsConstructor
public class UserService {

  private final UserRepository userRepository;
  private final BCryptPasswordEncoder bCryptPasswordEncoder;

  public UserService(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder){ //생성자로 userRepository ,bCryptPasswordEncoder 변수 초기화
    this.userRepository = userRepository;
    this.bCryptPasswordEncoder =bCryptPasswordEncoder;
  }

  public void signup(UserDTO userDTO) {

      String userLoginId = userDTO.getUserLoginId();
      String userNickname = userDTO.getUserNickname();
      String userEmail = userDTO.getUserEmail();

      boolean loginIdExist = userRepository.existsByUserLoginId(userLoginId);//UserRepository 에서 생성해줘야함
      boolean nickNameExist = userRepository.existsByUserNickname(userNickname);//UserRepository 에서 생성해줘야함
      boolean emailExist = userRepository.existsByUserEmail(userEmail);

      if(loginIdExist){
        throw new AlreadyUseLoginIdException("cant_use_id"); //아이디가 이미 있을때 예외처리 Exception메소드로 넘어가고 예외를 컨트롤러가 감지해서 Http 상태를 클라이언트에게 반환하는 흐름
      }
      if(nickNameExist){
        throw new AlreadyUseNicknameException("cant_use_nickname");//사용자에게 직접적이게 나오는 메시지 부분 이걸 활용해서 프론트엔드에서 보여줄 수 있음
      }
      if(emailExist){
        throw new AlreadyUseEmailException("cant_use_email");
      }

      UserEntity userEntity = new UserEntity();

      userEntity.setUserid(userDTO.getUserid());
      userEntity.setUserLoginId(userDTO.getUserLoginId());
      userEntity.setUserLoginPassword(bCryptPasswordEncoder.encode(userDTO.getUserLoginPassword()));
      userEntity.setUserEmail(userDTO.getUserEmail());
      userEntity.setUserNickname(userDTO.getUserNickname());
      userEntity.setRole(userDTO.getRole());
      userEntity.setSignuptime(LocalDateTime.now());

      userRepository.save(userEntity);

  }


}
