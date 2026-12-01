package com.sist.dao;
import java.util.*;

import lombok.Data;
// 게시물 한개에 대한 정보 
/*
 *   오라클 데이터형 
 *   CHAR / VARCHAR2 / CLOB => String
 *   NUMBER  => int/double
 *   DATE => java.util.Date
 *   
 *   DESC table명 
 */
@Data
public class BoardVO {
  private int no,hit;
  private String name,subject,content,pwd;
  private Date regdate;
}