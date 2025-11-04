package com.wap.board.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSignupCheckRequestDTO {
  private String SignupUserId;
  private String SignupUserEmail;
  private String SignupUserNickname;
}
