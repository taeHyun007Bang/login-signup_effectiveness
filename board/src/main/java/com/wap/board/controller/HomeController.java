package com.wap.board.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {
  @GetMapping("/") // ""안에있는 url 주소의 요청이 왔을때를 의미하고 밑줄의 메소드를 호출함
  public String index(){
    return "index";
  } //"index"이니까 인덱스 페이지를 띄워줌 resources의 템플릿에 있는 index로 감
}