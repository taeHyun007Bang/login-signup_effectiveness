package com.wap.board.repository;

import com.wap.board.entity.BoardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BoardRepository  extends JpaRepository<BoardEntity,Long> {
  @Modifying
  @Query(value = "update BoardEntity b set b.BoardHits = b.BoardHits+1 where b.id=:id")//sql 문법 update, boardentity를 b로사용(약어)
  void increaseHits(@Param("id")Long id);//Param괄호 안 아이디는 위에 b.id와 매칭되야함
}
