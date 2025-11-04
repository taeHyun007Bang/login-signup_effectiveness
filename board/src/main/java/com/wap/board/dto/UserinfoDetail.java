package com.wap.board.dto;

import com.wap.board.entity.UserEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;

public class UserinfoDetail implements UserDetails {

  private final UserEntity userEntity;
  public UserinfoDetail(UserEntity userEntity){
    this.userEntity = userEntity;
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {

    Collection<GrantedAuthority> collection = new ArrayList<>();
    collection.add(new GrantedAuthority() {

      @Override
      public String getAuthority() {
        return userEntity.getRole();
      }
    });

    return collection;
  }

  @Override
  public String getUsername() {
    return userEntity.getUserLoginId();
  }

  @Override
  public String getPassword() {
    return userEntity.getUserLoginPassword();
  }



  @Override
  public boolean isAccountNonExpired() {
    return true; //UserDetails.super.isAccountNonExpired();
  }

  @Override
  public boolean isAccountNonLocked() {
    return true; //UserDetails.super.isAccountNonLocked();
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return true; // UserDetails.super.isCredentialsNonExpired();
  }

  @Override
  public boolean isEnabled() {
    return true; //UserDetails.super.isEnabled();
  }
}
