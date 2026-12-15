package com.sist.client;
import java.util.*;
import javax.swing.*;

import com.sist.dao.MemberDAO;
import com.sist.vo.MemberVO;

import java.awt.*;
import java.awt.event.*;
public class JoinPanel extends JPanel
implements ActionListener
{
    JLabel tLa,iLa,pLa1,nLa,sLa,bLa,pLa,aLa1,aLa2,telLa,cLa,eLa;
    JTextField idtf,nametf,birthtf,posttf,addrtf1,addrtf2,teltf,emailtf;
    JTextArea cta;
    JButton b1,b2,b3,b4;
    JRadioButton rb1,rb2;
    JComboBox box;
    JPasswordField pf;
    ControllerPanel cp;
    IdCheckForm icf;
    PostFindForm pff;
    public JoinPanel(ControllerPanel cp)
    {
    	icf=new IdCheckForm(this);
    	pff=new PostFindForm(this);
    	this.cp=cp;
    	setLayout(null);
    	tLa=new JLabel("회원 가입",JLabel.CENTER);
    	tLa.setFont(new Font("맑은 고딕",Font.BOLD,35));
    	tLa.setBounds(10, 15, 930, 40);
    	add(tLa);
    	
    	iLa=new JLabel("<html><font color=red>※</font>아이디</html>",JLabel.RIGHT);
    	iLa.setBounds(150, 80, 90, 30);
    	add(iLa);
    	
    	idtf=new JTextField();
    	idtf.setBounds(265, 80, 200, 30);
    	add(idtf);
    	idtf.setEnabled(false);
    	
    	b1=new JButton("아이디 중복체크");
    	b1.setBounds(470, 80, 150, 30);
    	add(b1);
    	/////////////////////////////////////////////////////////////// id
    	pLa1=new JLabel("<html><font color=red>※</font>비밀번호</html>",JLabel.RIGHT);
    	pLa1.setBounds(150, 115, 90, 30);
    	add(pLa1);
    	
    	pf=new JPasswordField();
    	pf.setBounds(265, 115, 200, 30);
    	add(pf);
    	///////////////////////////////////////////////////////////////
    	nLa=new JLabel("<html><font color=red>※</font>이름</html>",JLabel.RIGHT);
    	nLa.setBounds(150, 150, 90, 30);
    	add(nLa);
    	
    	nametf=new JTextField();
    	nametf.setBounds(265, 150, 200, 30);
    	add(nametf);
    	////////////////////////////////////////////////////////////////
    	sLa=new JLabel("성별",JLabel.RIGHT);
    	sLa.setBounds(150, 185, 90, 30);
    	add(sLa);
    	
    	rb1=new JRadioButton("남자");
    	rb1.setBounds(265, 185, 70, 30);
    	add(rb1);
    	
    	rb2=new JRadioButton("여자");
    	rb2.setBounds(340, 185, 70, 30);
    	add(rb2);
    	
    	ButtonGroup bg=new ButtonGroup();
    	bg.add(rb1); bg.add(rb2);
    	
    	rb1.setSelected(true);
    	/////////////////////////////////////////////////////////////
    	bLa=new JLabel("<html><font color=red>※</font>생년월일</html>",JLabel.RIGHT);
    	bLa.setBounds(150, 220, 90, 30);
    	add(bLa);
    	
    	birthtf=new JTextField();
    	birthtf.setBounds(265, 220, 200, 30);
    	add(birthtf);
    	////////////////////////////////////////////////////////////
    	eLa=new JLabel("이메일",JLabel.RIGHT);
    	eLa.setBounds(150, 255, 90, 30);
    	add(eLa);
    	
    	emailtf=new JTextField();
    	emailtf.setBounds(265, 255, 450, 30);
    	add(emailtf);
    	////////////////////////////////////////////////////////////
    	pLa=new JLabel("<html><font color=red>※</font>우편번호</html>",JLabel.RIGHT);
    	pLa.setBounds(150, 290, 90, 30);
    	add(pLa);
    	
    	posttf=new JTextField();
    	posttf.setBounds(265, 290, 200, 30);
    	add(posttf);
    	
    	posttf.setEnabled(false);
    	posttf.setHorizontalAlignment(JLabel.CENTER);
    	
    	b2=new JButton("우편번호 검색");
    	b2.setBounds(470, 290, 150, 30);
    	add(b2);
    	////////////////////////////////////////////////////////////
    	aLa1=new JLabel("<html><font color=red>※</font>주소</html>",JLabel.RIGHT);
    	aLa1.setBounds(150, 325, 90, 30);
    	add(aLa1);
    	
    	addrtf1=new JTextField();
    	addrtf1.setBounds(265, 325, 450, 30);
    	addrtf1.setEnabled(false);
    	add(addrtf1);
    	
    	aLa2=new JLabel("상세주소",JLabel.RIGHT);
    	aLa2.setBounds(150, 360, 90, 30);
    	add(aLa2);
    	
    	addrtf2=new JTextField();
    	addrtf2.setBounds(265, 360, 450, 30);
    	add(addrtf2);
    	///////////////////////////////////////////////////////////
    	telLa=new JLabel("전화",JLabel.RIGHT);
    	telLa.setBounds(150, 395, 90, 30);
    	add(telLa);
    	
    	box=new JComboBox();
    	box.addItem("010");
    	box.setBounds(265, 395, 90, 30);
    	add(box);
    	
    	teltf=new JTextField();
    	teltf.setBounds(370, 395, 200, 30);
    	add(teltf);
    	///////////////////////////////////////////////////////////
    	cLa=new JLabel("소개",JLabel.RIGHT);
    	cLa.setBounds(150, 430, 90, 30);
    	add(cLa);
    	
    	cta=new JTextArea();
    	JScrollPane js=new JScrollPane(cta);
    	js.setBounds(265, 430, 450,100);
    	add(js);
    	
    	b3=new JButton("회원가입");
    	b4=new JButton("취소");
    	
    	JPanel p=new JPanel();
    	p.add(b3);p.add(b4);
    	
    	p.setBounds(150, 540, 565, 35);
    	add(p);
    	
    	//setSize(960, 700);
    	b1.addActionListener(this);
    	b2.addActionListener(this);
    	b3.addActionListener(this);
    	b4.addActionListener(this);
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
	    if(e.getSource()==b4)
	    {
	    	cp.cardChange("HOME");
	    }
	    else if(e.getSource()==b1)
	    {
	    	icf.tf.setText("");
	        icf.setVisible(true);	
	    }
	    else if(e.getSource()==b2)
	    {
	    	pff.tf.setText("");
	    	pff.setVisible(true);
	    }
	    else if(e.getSource()==b3)
	    {
	    	// id , pwd , name , sex , email , post , addr1, addr2 
	    	// phone , content 
	    	String id=idtf.getText();
	    	if(id.trim().length()<1)
	    	{
	    		JOptionPane.showMessageDialog(this, "아이디중복체크를 하세요");
	    		return;
	    	}
	    	String pwd=String.valueOf(pf.getPassword());
	    	if(pwd.trim().length()<1)
	    	{
	    		pf.requestFocus();
	    		return;
	    	}
	    	String name=nametf.getText();
	    	if(name.trim().length()<1)
	    	{
	    		nametf.requestFocus();
	    		return;
	    	}
	    	String sex="";
	    	if(rb1.isSelected())
	    	{
	    		sex="남자";
	    	}
	    	else
	    	{
	    		sex="여자";
	    	}
	    	String birthday=birthtf.getText();
	    	if(birthday.trim().length()<1)
	    	{
	    		// 2000-01-20
	    		birthtf.requestFocus();
	    		return;
	    	}
	    	String email=emailtf.getText();
	    	String post=posttf.getText();
	    	if(post.trim().length()<1)
	    	{
	    		JOptionPane.showMessageDialog(this, "우편번호를 검색하세요");
	    		return;
	    	}
	    	String addr1=addrtf1.getText();
	    	String addr2=addrtf2.getText();
	    	
	    	String phone=teltf.getText();
	    	
	    	String content=cta.getText();
	    	
	    	MemberVO vo=new MemberVO();
	    	vo.setId(id);
	    	vo.setName(name);
	    	vo.setPwd(pwd);
	    	vo.setSex(sex);
	    	vo.setEmail(email);
	    	vo.setPost(post);
	    	vo.setBirthday(birthday);
	    	vo.setAddr1(addr1);
	    	vo.setAddr2(addr2);
	    	vo.setPhone(phone);
	    	vo.setContent(content);
	    	
	    	MemberDAO dao=MemberDAO.getInstance();
	    	int res=dao.memberInsert(vo);
	    	if(res==0)
	    	{
	    		JOptionPane.showMessageDialog(this, "회원가입에 실패하셨습니다");
	    	}
	    	else
	    	{
	    		JOptionPane.showMessageDialog(this, "회원가입에 성공하셨습니다");
	    		cp.cardChange("LOGIN");
	    	}
	    	
	    }
	}
}