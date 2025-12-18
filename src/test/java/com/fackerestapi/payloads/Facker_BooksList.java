package com.fackerestapi.payloads;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Facker_BooksList {
	public int id;
	public String title;
	public String description;
	public int pageCount;
	public String excerpt;
	public Date publishDate;
}
