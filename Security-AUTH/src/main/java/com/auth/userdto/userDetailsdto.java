package com.auth.userdto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class userDetailsdto {
	
	private Long id;
	private String username;
	private String email;
	private String role;

}
