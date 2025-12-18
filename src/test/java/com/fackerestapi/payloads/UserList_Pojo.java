package com.fackerestapi.payloads;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserList_Pojo {

	public int id;
    public String userName;
    public String password;
	
}
