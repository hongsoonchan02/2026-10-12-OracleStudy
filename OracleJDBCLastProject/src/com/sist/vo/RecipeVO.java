package com.sist.vo;

import lombok.Data;

@Data
public class RecipeVO {
	
	private int no, hit;
	private String name, type, phone, address, price, score,
		theme, time, reserve, parking, content, poster;

}
