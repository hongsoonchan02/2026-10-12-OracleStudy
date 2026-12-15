package com.sist.client;
import java.awt.Font;

import javax.swing.*;

import com.sist.dao.QnABoardDAO;
import com.sist.vo.QnABoardVO;

import java.awt.event.*;
public class BoardReply extends JPanel implements ActionListener{
    JLabel titleLa,nameLa,subLa,contLa,pwdLa;
    JTextField nameTf,subTf;
    JPasswordField pwdPf;
    JTextArea ta;
    JButton b1,b2;
    ControllerPanel cp;
     public BoardReply(ControllerPanel cp)
    {
    	this.cp=cp;
        titleLa=new JLabel("답변하기",JLabel.CENTER);// <table>
    	titleLa.setFont(new Font("맑은 고딕",Font.BOLD,30)); //<h3></h3>
    	setLayout(null);
    	titleLa.setBounds(10, 15, 830, 50);
    	add(titleLa);
    	
    	nameLa=new JLabel("이름",JLabel.CENTER);
    	nameTf=new JTextField();
    	nameLa.setBounds(100, 70, 80, 30);
    	nameTf.setBounds(185, 70, 150, 30);
    	add(nameLa);add(nameTf);
    	
    	subLa=new JLabel("제목",JLabel.CENTER);
    	subTf=new JTextField();
    	subLa.setBounds(100, 105, 80, 30);
    	subTf.setBounds(185, 105, 450, 30);
    	add(subLa);add(subTf);
    	
    	
    	contLa=new JLabel("내용",JLabel.CENTER);
    	ta=new JTextArea();
    	JScrollPane js=new JScrollPane(ta);
    	contLa.setBounds(100, 140, 80, 30);
    	js.setBounds(185, 140, 450, 250);
    	add(contLa);add(js);
 
    	pwdLa=new JLabel("비밀번호",JLabel.CENTER);
    	pwdPf=new JPasswordField();
    	pwdLa.setBounds(100, 395, 80, 30);
    	pwdPf.setBounds(185, 395, 150, 30);
    	add(pwdLa);add(pwdPf);
    	
    	b1=new JButton("답변");
    	b2=new JButton("취소");
    	
    	JPanel p=new JPanel();
    	p.add(b1);p.add(b2);
    	p.setBounds(100, 435, 535, 35);
    	add(p);
    	
    	b1.addActionListener(this);
    	b2.addActionListener(this);
    }
	 @Override
	 public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==b1)
		{
			String name=nameTf.getText();
			if(name.trim().length()<1)
			{
				nameTf.requestFocus();
				return;
			}
			
			String subject=subTf.getText();
			if(subject.trim().length()<1)
			{
				subTf.requestFocus();
				return;
			}
			
			String content=ta.getText();
			if(content.trim().length()<1)
			{
				ta.requestFocus();
				return;
			}
			
			String pwd=new String(pwdPf.getPassword());
			if(pwd.trim().length()<1)
			{
				pwdPf.requestFocus();
				return;
			}
			
			QnABoardVO vo=new QnABoardVO();
			vo.setName(name);
			vo.setSubject(subject);
			vo.setContent(content);
			vo.setPwd(pwd);
			
			QnABoardDAO dao=QnABoardDAO.getInstance();
			String pno=cp.bDetail.no.getText();
			dao.qnaReplyInsert(Integer.parseInt(pno), vo);
			
			cp.bList.boardList();
			cp.cardChange("LIST");
		}
		else if(e.getSource()==b2)
		{
			cp.cardChange("LIST");
		}
	 }
}