package com.fackerestapi.payloads;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Facker_User_Input {
	
	public int id;
    public String userName;
    public String password;
    
    
}
