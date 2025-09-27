package com.minigfg.auth.auth_service.model;

import java.util.Set;

import jakarta.persistence.*;

@Entity
@Table(name="users")
public class User {
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique=true, nullable=false)
	private String email;
	
	@Column(nullable=false)
	private String password_hash;
	
	@ElementCollection(fetch=FetchType.EAGER)
	private Set<String> roles;

}
