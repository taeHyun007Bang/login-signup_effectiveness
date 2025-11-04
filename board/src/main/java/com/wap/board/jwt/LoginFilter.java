package com.wap.board.jwt;


import com.wap.board.dto.UserDTO;
import com.wap.board.dto.UserSignupCheckRequestDTO;
import com.wap.board.dto.UserinfoDetail;
import jakarta.servlet.FilterChain;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Slf4j
public class LoginFilter extends UsernamePasswordAuthenticationFilter {

  private final AuthenticationManager authenticationManager;
  private final JwtUtil jwtUtil;
  public  LoginFilter(AuthenticationManager authenticationManager, JwtUtil jwtUtil){
    this.authenticationManager = authenticationManager;
    this.jwtUtil = jwtUtil;
    super.setFilterProcessesUrl("/board/login_process");
    super.setUsernameParameter("user_id");//로그인html화면의 아이디
    super.setPasswordParameter("user_pw");//로그인html화면의 비밀번호
  }

  @Override
  public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException{

    String username = obtainUsername(request); // 필터체인의 과정중 유저 이름과 비밀번호를 가져옴
    String password = obtainPassword(request);

    if (username.trim() == null || username == null || password == null || password.trim() == null){
      throw new BadCredentialsException("아이디 혹은 비밀번호가 잘못되어 있습니다");
    }

    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, password, null);//사용자 인증을 하기 위한 UsernamePasswordAuthenticationToken의 객체 authToken 생성

    return authenticationManager.authenticate(authToken);// authenticationManager에게 반환하여 인증을 요청한다
  }

  @Override //로그인 성공시 실행되는부분
  protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain, Authentication authentication) throws IOException {
    System.out.print("로그인성공");

    UserinfoDetail userinfoDetail = (UserinfoDetail) authentication.getPrincipal();
    String username = userinfoDetail.getUsername();
    Collection<? extends GrantedAuthority>authorities = authentication.getAuthorities();
    Iterator<? extends GrantedAuthority> iterator = authorities.iterator();
    GrantedAuthority auth = iterator.next();
    String role = auth.getAuthority();


    String token = jwtUtil.createJwt(username, role, 60*60*10L);
    response.addHeader("Authorization", "Bearer " + token);
    response.sendRedirect("/");//로그인 성공하고나서 띄워줄 화면
  }

  @Override//로그인 실패시 실행되는부분
  protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response, AuthenticationException failed) throws IOException {
    System.out.print("로그인실패");
    HttpSession session = request.getSession();
    session.setAttribute("loginErrorMessage", "아이디 또는 비밀번호를 다시 확인해주세요");
    response.sendRedirect("/board/login");//로그인 실패하고나서 띄워줄 화면
  }

}
