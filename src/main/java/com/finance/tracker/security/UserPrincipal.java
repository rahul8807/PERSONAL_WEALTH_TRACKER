package com.finance.tracker.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.security.Principal;
import java.util.Collection;
import java.util.Collections;

public class UserPrincipal implements UserDetails, Principal {

  private final Long id;
  private final String email;
  private final String roles;
  private final Collection<? extends GrantedAuthority> authorities;

  public UserPrincipal(Long id, String email, String roles) {
    this.id = id;
    this.email = email;
    this.roles = roles;
    this.authorities = Collections.singleton(new SimpleGrantedAuthority(roles));
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return authorities;
  }

  @Override
  public String getPassword() {
    return null; // Not required for authentication principal
  }

  @Override
  public String getUsername() {
    return email;
  }

  @Override
  public boolean isAccountNonExpired() {
    return true;
  }

  @Override
  public boolean isAccountNonLocked() {
    return true;
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return true;
  }

  @Override
  public boolean isEnabled() {
    return true;
  }

  @Override
  public String getName() {
    return email;
  }

  public Long getId() {
    return id;
  }

  public String getEmail() {
    return email;
  }

  public String getRoles() {
    return roles;
  }
}
