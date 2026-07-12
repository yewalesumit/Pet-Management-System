package com.rushikesh.petproject.security;

import com.rushikesh.petproject.entity.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.stream.Collectors;

@SuppressWarnings("serial")
public class CustomUserDetails implements UserDetails {

	@Autowired
    private User user;

    @Override
    public Collection<? extends SimpleGrantedAuthority> getAuthorities() {
        return user.getRoles()
                .stream()
                .map(role -> new SimpleGrantedAuthority(role.name()))
                .collect(Collectors.toList());
    }

    @Override
    public String getPassword() { 
    	return user.getPassword(); 
    }

    @Override
    public String getUsername() { 
    	return user.getEmail(); 
    }

    @Override public boolean isAccountNonExpired() { 
    	return true; 
    }
    @Override public boolean isAccountNonLocked() { 
		return true; 
	}
    @Override public boolean isCredentialsNonExpired() { 
		return true; 
	}
    @Override public boolean isEnabled() { 
		return true; 
	}
}
