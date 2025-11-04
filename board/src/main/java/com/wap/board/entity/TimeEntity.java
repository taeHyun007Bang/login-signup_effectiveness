package com.wap.board.entity;


import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.cglib.core.Local;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
//시간과 관련된 엔티티를 작성 코드를 분리해서 유지보수가 편리하게 하도록 그리고난후 메인 엔티티가 현재 코드를 상속받으면됨
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter

public class TimeEntity {
  @CreationTimestamp//생성되었을때 시간을 주는 모듈
  @Column(updatable = false) //수정할때는 포함되지 않음
  private LocalDateTime createdTime;
}
