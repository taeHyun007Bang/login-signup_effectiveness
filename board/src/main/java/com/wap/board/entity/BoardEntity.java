package com.wap.board.entity;


import com.wap.board.dto.BoardDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


//데이터 베이스 에서 테이블을 의미한다
//mysql에서 하지않고 code-first로 하는 이유는 내가 쓰는 언어로 개발할 수 있으며 데이터 베이스에서 수정 사항이 있을때 하나하나 고쳐야 하므로 그때 오류발생이 많아 특히 웹앱개발에선code-frist가 유용하다
@Entity
@Getter
@Setter
@Table(name = "board_table")
public class BoardEntity extends TimeEntity{
  //시간 엔티티를 상속받는중
  //각 DB에서 컬럼을 생성 아이디 작성자 제목 내용 생성시간
  @Id //최소 컬럼
  @GeneratedValue(strategy = GenerationType.IDENTITY)//pk 가 자동으로 증가하게 함
  private Long id;

  @Column(length = 30, nullable = false)//length는 크기 nullable이 꼭 트루여야 한다
  private String BoardWriter; //만약 false가 뜨면 어떻게할지 try 구문으로 묶을 수 있음

  @Column(length = 50)
  private String BoardTitle;

  @Column(length = 800)
  private String BoardContents;

  @Column
  private int BoardHits;

  @Column
  private String BoardCategory;

  //save html에서 작성자가 정보를 작성하면 그 정보를 새로운 매개변수로 받아서 각각 다른 변수에 저장하는 부분 이때 조회수는 디폴트가 0이라서 0으로만 작성
  public static BoardEntity toSaveEntity(BoardDTO boardDTO) { //toSaveEntity는 사용자 함수여서 이름 변경 가능 단 여기서 바꾼 이름이랑 BoardService에서 17행 .toSaveEntity부분을 여기서 바꾼거랑 똑같이 변경해야한다.
    BoardEntity boardEntity = new BoardEntity();

    boardEntity.setBoardWriter(boardDTO.getBoardWriter());
    boardEntity.setBoardTitle(boardDTO.getBoardTitle());
    boardEntity.setBoardContents(boardDTO.getBoardContents());
    boardEntity.setBoardCategory(boardDTO.getBoardCategory());
    boardEntity.setBoardHits(0); //조회수 기본값은 0
    return boardEntity;
  }
}
