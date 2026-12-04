package com.sist.client;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

public class MenuPanel extends JPanel {
	
	JButton b1 = new JButton("홈");
	JButton b2 = new JButton("회원가입");
	JButton b3 = new JButton("맛집 검색");
	JButton b4 = new JButton("레시피");
	JButton b5 = new JButton("빠른 예약");
	JButton b6 = new JButton("커뮤니티");
	JButton b7 = new JButton("실시간 채팅");
	JButton b8 = new JButton("마이페이지");
	JButton b9 = new JButton("관리자페이지");
	
	public MenuPanel() {
		
		b8.setVisible(false);
		b9.setVisible(false);
		b5.setEnabled(false);
		setLayout(new GridLayout(1, 9, 5, 5));
		add(b1);add(b2);add(b3);add(b4);add(b5);
		add(b5);add(b7);add(b8);add(b9);
	}

}
