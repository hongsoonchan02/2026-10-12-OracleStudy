package com.sist.temp;

import com.sist.dao.MemberDAO2;

public class MainClass {
	
	public static void main(String[] args) {
		
		MemberDAO2 dao = MemberDAO2.getInstance();
		int count = dao.memberIdCount("hong");
		System.out.println(count);
	}

}
