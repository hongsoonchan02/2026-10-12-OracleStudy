package com.sist.client;
import java.awt.CardLayout;
import java.awt.Color;

import javax.swing.*;
public class ControllerPanel extends JPanel{
	HomePanel hp;
	FoodDetailPanel fdp;
	FoodFindPanel ffp;
	JoinPanel jp;
	LoginPanel lp;
	BoardList bList;
	BoardInsert bInsert;
	BoardDetail bDetail;
	BoardReply bReply;
	BoardDelete bDelete;
	CardLayout card=new CardLayout();
	ClientMainFrame cmf;
    public ControllerPanel(ClientMainFrame cmf)
    {
    	this.cmf=cmf;
    	setLayout(card);
    	lp=new LoginPanel(this);
    	add("LOGIN",lp);	
    	
    	hp=new HomePanel(this);
    	add("HOME",hp);
    	
    	fdp=new FoodDetailPanel(this);
    	add("FOODDETAIL",fdp);
    	
    	ffp=new FoodFindPanel(this);
    	add("FOODFIND",ffp);
    	
    	jp=new JoinPanel(this);
    	add("JOIN",jp);
    	
    	bList=new BoardList(this);
    	add("LIST",bList);
    	
    	bInsert=new BoardInsert(this);
    	add("INSERT",bInsert);
    	
    	bDetail=new BoardDetail(this);
    	add("DETAIL",bDetail);
    	
    	bReply=new BoardReply(this);
    	add("REPLY",bReply);
    	
    	bDelete=new BoardDelete(this);
    	add("DELETE",bDelete);
    	// this는 인스턴스메소드 / 생성자에서만 사용이 가능 
    }
    public void cardChange(String type)
    {
    	card.show(this, type);
    }
}