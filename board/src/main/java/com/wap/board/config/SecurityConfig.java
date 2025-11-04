package com.wap.board.config;

import com.wap.board.jwt.JwtUtil;
import com.wap.board.jwt.LoginFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  private final AuthenticationConfiguration authenticationConfiguration;
  private final JwtUtil jwtUtil;
  public SecurityConfig(AuthenticationConfiguration authenticationConfiguration, JwtUtil jwtUtil) {
    this.authenticationConfiguration = authenticationConfiguration;
    this.jwtUtil = jwtUtil;
  }

  @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
    return configuration.getAuthenticationManager();
  }


  @Bean
  public BCryptPasswordEncoder bCryptPasswordEncoder() { //비밀번호를 암호화 하는코드

    return new BCryptPasswordEncoder(); //비밀번호가 DB에 1234 이렇게 그대로 저장되면 큰 보안 문제이기 때문에 해쉬처럼 암호화 하는것
  }

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{


    http
        .csrf((auth) -> auth.disable());// 이미 자체적으로 방어해서 비활성화해도 괜찮다

    http
        .formLogin((auth) -> auth.disable()); //로그인 화면을 직접 만들기애 비활성화

    // http basic 인증 방식 disable
    http
        .httpBasic((auth) -> auth.disable());

    http
        .authorizeHttpRequests((auth) -> auth
            .requestMatchers("/","/index","/board/login","/board/singup", "/board/index", "/board/publiclist","/board/signup/**","/api/checkLoginId","/api/checkLoginEmail","/api/checkLoginNickname","/board/{id}").permitAll() //여기에 쓰여진 요청은 모두에게 접근이 가능한 부분
            .requestMatchers("/admin").hasRole("ADMIN") //admin에는 ADMIN권한을 가진 사람만이 접근 가능 내가 작성한 글에대해선 나만 접근가능
            .requestMatchers("/board/save").authenticated()//로그인을 한 사람만 글 작성 페이지에 접속 가능
            .requestMatchers("/js/**").permitAll()
            .anyRequest().authenticated() //이외의 모든 요청은 인가된 사용자만 접근 가능
        );

    http
        .sessionManagement((session) -> session //코드 간결화를 위해서 람다식으로 왼쪽 세션: 람다 입력후  오른쪽 세션: 그 입력값을 객체 사용
            .sessionCreationPolicy(SessionCreationPolicy.STATELESS) //ALWAYS, IFREQUIRED, NEVER등이 있는데 STATELESS는 매번 로그인때마다 확인한다는 의미 즉 서버가 로그인 정보를 저장하지 않는다
        );

    http
        .addFilterAt(new LoginFilter(authenticationManager(authenticationConfiguration),jwtUtil), UsernamePasswordAuthenticationFilter.class);//26~28 라인에서 등록한 메소드를 호출한다.

    return http.build();
  }
}
