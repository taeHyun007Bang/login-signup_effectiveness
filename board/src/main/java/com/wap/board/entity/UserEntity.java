package com.wap.board.entity;

import com.wap.board.dto.UserDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@Table(name = "User_table")
public class UserEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)//pk 가 자동으로 증가하게 함
  private Long userid;

  @Column(name = "userLoginId" , nullable = false, unique = true)
  private String userLoginId;

  @Column(name = "userLoginPassword" , nullable = false)
  private String userLoginPassword;

  @Column(name = "userEmail" , nullable = false, unique = true)
  private String userEmail;

  @Column(name = "userNickname" , nullable = false, unique = true)
  private String userNickname;

  @Column(name = "role", nullable = false)
  private String role;//사용자의 권한에 관한부분

  @CreationTimestamp
  @Column(updatable = false) //수정할때는 포함되지 않음
  private LocalDateTime signuptime;

  @PrePersist//insert 하기 직전 호출되어 검사를 하게함
  public void prePersist() {
    if(this.role == null) this.role = "User";
  }

  public void setRoleAdmin(){//나중에 관리자 계정을 만들때 권한을 Admin으로 주기 위해서 만듬
    this.role = "Admin";
  }

  public static UserEntity toUserEntity(UserDTO userDTO){
    UserEntity userEntity = new UserEntity();

    userEntity.setUserLoginId(userDTO.getUserLoginId());
    userEntity.setUserLoginPassword(userDTO.getUserLoginPassword());
    userEntity.setUserNickname(userDTO.getUserNickname());
    userEntity.setUserEmail(userDTO.getUserEmail());
//    userEntity.setRole(userDTO.getRole()); 사용자는 role을 설정할 수 없고 기본값으로 User가 저장
    return userEntity;
  }

}
