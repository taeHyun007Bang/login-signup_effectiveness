package com.wap.board.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.ui.Model;
import com.wap.board.dto.BoardDTO;
import com.wap.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
@RequiredArgsConstructor
@RequestMapping("/board") // board를 아래코드에서 계속쓰기 때문에 묶어서 사용 유지보수도 탁월함
public class BoardController {
    private final BoardService boardService;

    @GetMapping ("/save")
    public String saveForm(){
      return "save"; // templates패키지의 save.html을 호출한다는 뜻
    }
    //위 겟멤핑이랑 아래 포스트 멤핑은 둘다 괄호안에 해당 주소로써 요청이 올때 행하는건데 (겟멤핑은 보통 사이트를 열어줄때 사용) 겟으로 왔을때는 위에껄 포스트로 왔을때는 아랫걸 실행
    @PostMapping("/save") //method가 post로된걸로 보내져온요청
    public String save(@ModelAttribute BoardDTO boardDTO){ //save함수를 요청하면 BoardService에 있는 save 함수를 호출한다.
      boardService.save(boardDTO);
      return "index"; //다시 메인화면으로
    }
    @GetMapping("/publiclist") //index.html 전체글 보기와 연결 (/뒤에부분은 던지기 한 글들이 모여있는내 맘대로 정하면됨) 데이터 베이서에서 작성된 게시글에 관한 정보들을 불러와 내가 지정한 html return부분에 띄워주는것이다
    public String findAll(Model model){
        List<BoardDTO> boardDTOList = boardService.findAll(); //게시글 전체니깐 list로 받고
        model.addAttribute( "boardList", boardDTOList);
        return "publiclist";
    }

    @GetMapping("/{id}")//게시글목록에서 게시글상세페이지를 들어가기 위한 부분
    public String findById(@PathVariable Long id, Model model, HttpSession session){
      Set<Long> alreadyView = (Set<Long>)session.getAttribute("alreadyView");

      if(alreadyView == null){//읽은 글을 모아둘 Set형 변수가 존재하지 않으면 생성
        alreadyView = new HashSet<>();
        session.setAttribute("alreadyView",alreadyView); //alreadyView 라는 이름으로 생성
      }

      if(!alreadyView.contains(id)){//읽은글을 모아둔 변수에서 어떤 글을 읽었을때 그 글의 아이디가 존재하지 않으면 즉 처음 읽은 글이면 아래 함수를 실행
        boardService.increaseHits(id);//조회수를 하나 올려주기 위해 boardService의 updateHits 함수를 호출해서 조회수를 올려주는걸 처리
        alreadyView.add(id);
      }

      BoardDTO boardDTO = boardService.findById(id);//클릭한 상세 페이지를 객체에 저장 BoardService의 findById 함수 호출
      model.addAttribute("board",boardDTO);//board 라는 이름으로 boardDTO를 전달
      return "detailpage";
    }
}


