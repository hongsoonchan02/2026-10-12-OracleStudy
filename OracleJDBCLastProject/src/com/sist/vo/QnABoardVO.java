package com.sist.vo;

import java.util.Date;

import lombok.Data;

/*
 * NO         NOT NULL NUMBER         
NAME       NOT NULL VARCHAR2(51)   
SUBJECT    NOT NULL VARCHAR2(4000) 
CONTENT    NOT NULL CLOB           
PWD        NOT NULL VARCHAR2(10)   
REGDATE             DATE           
HIT                 NUMBER         
GROUP_ID            NUMBER         
GROUP_STEP          NUMBER         
GROUP_TAB           NUMBER         
ROOT                NUMBER         
DEPTH               NUMBER  
 */

@Data
public class QnABoardVO {
	
	private int no, hit, group_id, group_tab, root, depth;
	private String name, subject, content, pwd;
	private Date regdate;

}
