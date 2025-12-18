package com.fackerestapi.payloads;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Facker_Books_InputPojo {
	public int id;
	public String title;
	public String description;
	public int pageCount;
	public String excerpt;
	public String publishDate;
}
