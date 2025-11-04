package com.wap.board.dto;
import com.wap.board.utill.TimeUtil;
import com.wap.board.entity.BoardEntity;
import lombok.*;

//import java.time.LocalDateTime;
//private LocalDateTime boardCreateTime; //글이 생성된 시간
//boardDTO.setBoardCreateTime(boardEntity.getCreatedTime());
@Getter
@Setter
@ToString
@NoArgsConstructor // 기본생성자 자바에서 클래스 밑에 생성자를 아무것도 쓰지 않았을때 생기는것
@AllArgsConstructor // 어떠한 필드든지 매겨변수로 하는 생성자
public class BoardDTO {
  private Long id;
  private String boardWriter; //게시글 작성자 추후에 로그인시 입력한 작성자 받아오기
  private String boardTitle; //게시글 제목
  private String boardContents; //게시글 메인 내용
  private String timeAgo; // 생성시간
  private int boardHits; //조회수
  private String boardCategory; // 카테고리

  public static BoardDTO toBoardDTO(BoardEntity boardEntity){
    BoardDTO boardDTO = new BoardDTO();
    boardDTO.setId(boardEntity.getId());
    boardDTO.setBoardTitle(boardEntity.getBoardTitle());
    boardDTO.setBoardContents(boardEntity.getBoardContents());
    boardDTO.setBoardCategory(boardEntity.getBoardCategory());
    boardDTO.setBoardHits(boardEntity.getBoardHits());
    boardDTO.setTimeAgo(TimeUtil.format(boardEntity.getCreatedTime()));
    boardDTO.setBoardWriter(boardEntity.getBoardWriter()); //아이디 제목 내용 카테고리 조회수 생성시간 작성자 를 DTO에 담아두는 과정
    return boardDTO;

  }
}