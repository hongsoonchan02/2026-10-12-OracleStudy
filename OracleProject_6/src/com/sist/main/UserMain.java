package com.sist.main;

import java.util.List;
import java.util.Scanner;

import com.sist.dao.RecipeDAO;
import com.sist.vo.RecipeVO;

public class UserMain {
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.print("검색 카테고리 선택(1.제목, 2.음식종류): ");
		int cate = scan.nextInt();
		System.out.print("검색어");
		String fd = scan.next();
		// 페이지 나누기
		RecipeDAO dao = new RecipeDAO();
		List<RecipeVO> list = dao.recipeFindData(cate == 1 ? "title" : "chef", fd);
		
		for(RecipeVO vo : list) {
			
			System.out.println(vo.getNo() + " " + vo.getTitle() + " "
					+ vo.getChef());
		}
	}
}
