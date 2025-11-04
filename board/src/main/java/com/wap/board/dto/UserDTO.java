package com.wap.board.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserDTO {
  private Long userid; //회원가입시 회원마다 생성되는 고유 아이디 로그인시 사용되는 id와는 절대 다름
  private String userLoginId; //말 그대로 로그인할때 사용자가 사용할 아이디
  private String userLoginPassword; //로그인할때 사용자가 사용할 비밀번호
  private String userEmail; //사용자 DB에 저장될 사용자 이메일
  private String userNickname; //사용자가 웹사이트를 이용하는간 표시할 닉네임
  private String role;//사용자가 가진 권한을 저장할 부분
}