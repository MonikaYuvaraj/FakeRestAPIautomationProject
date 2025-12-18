package com.fackerestapi.payloads;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Facker_CoverPhotoList_Pojo {
	public int id;
	public int idBook;
	public String url;
}
