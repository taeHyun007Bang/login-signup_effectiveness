package com.wap.board.service;
import com.wap.board.dto.UserinfoDetail;
import com.wap.board.entity.UserEntity;
import com.wap.board.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserinfoDetailService implements UserDetailsService {

  //데이터 베이스에 접근할 수 있도록 변수를 만들고 생성자로 초기화 해서 userRepository 가 DB에 접근가능하게 하는부분
  private final UserRepository userRepository;
  public UserinfoDetailService(UserRepository userRepository){
    this.userRepository = userRepository;
  }


  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

    UserEntity userEntity = userRepository.findByUserLoginId(username);//UserRepository와 연결되어 해당 아이디가 있다면 true로 반환 즉 로그인시 아이디가 있다면 로그인이 가능하게 함
    if (userEntity != null){
      return new UserinfoDetail(userEntity);
    }

    throw new UsernameNotFoundException("User not found");
  }
}
