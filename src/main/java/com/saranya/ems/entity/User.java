package com.saranya.ems.entity;

import jakarta.annotation.Generated;
import jakarta.persistence.*;


@Entity
@Table(name = "users")
public class User {

	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_seq_gen")
    @SequenceGenerator(name = "user_seq_gen", sequenceName = "users_sequence", allocationSize = 1)
    private Long id;
    private String username;
    private String password;
    
    @ManyToOne
    @JoinColumn(name = "role") // column in users table
    private Role role;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public void setRole(Role role) {
		// TODO Auto-generated method stub
		this.role = role;
		
	}
	public Role getRole() {
		return role;
	}


    // getters & setters
}
