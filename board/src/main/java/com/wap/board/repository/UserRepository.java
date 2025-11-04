package com.wap.board.repository;

import com.wap.board.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
  boolean existsByUserLoginId(String userLoginId);//UserService와 연결되어있으며 매개변수가 존재하는지를 boolean형으로 반환해준다.
  boolean existsByUserNickname(String userNickname);//UserService와 연결되어있으며 매개변수가 존재하는지를 boolean형으로 반환해준다.
  boolean existsByUserEmail(String userEmail);

  UserEntity findByUserLoginId(String userLoginId);//UserinfoDetailService와 연결되어있으며 매개변수를 찾아준다
}
