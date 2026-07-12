package com.rushikesh.petproject.dto;

import java.util.Set;

import com.rushikesh.petproject.entity.Role;

public class RegisterRequest {
    public String username;
    public String email;
    public String password;
    private Set<Role> roles;
    
	public RegisterRequest() {
		super();
	}

	public RegisterRequest(String username, String email, String password) {
		super();
		this.username = username;
		this.email = email;
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	public Set<Role> getRoles() { 
		return roles; 
	}
    public void setRoles(Set<Role> roles) { 
    	this.roles = roles; 
    }

	@Override
	public String toString() {
		return "RegisterRequest [username=" + username + ", email=" + email + "]";
	} 
    
}