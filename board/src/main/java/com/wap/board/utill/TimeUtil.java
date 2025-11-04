package com.wap.board.utill;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimeUtil {
  public static String format(LocalDateTime createTime) {
    LocalDateTime now = LocalDateTime.now();

    // 년도가 다를 경우
    if (createTime.getYear() != now.getYear()) {
      return createTime.format(DateTimeFormatter.ofPattern("yy.M.dd"));
    }

    Duration duration = Duration.between(createTime, now);
    long days = duration.toDays();

    // 7일 이상 지났을 경우
    if (days > 7) {
      return createTime.format(DateTimeFormatter.ofPattern("M.dd"));
    }

    // 하루 이상 지났을 경우
    if (days >= 1) {
      return days + "일전";
    }

    // 1시간 이상 지났을 경우
    long hours = duration.toHours();
    if (hours >= 1) {
      return hours + "시간전";
    }

    // 1분 이상 지났을 경우
    long minutes = duration.toMinutes();
    if (minutes >= 1) {
      return minutes + "분전";
    }

    // 1분 미만일 경우
    return "방금 전";
  }
}
