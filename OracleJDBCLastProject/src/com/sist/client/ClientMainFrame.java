package com.sist.client;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.UIManager;

public class ClientMainFrame extends JFrame implements ActionListener {

	MenuPanel mp = new MenuPanel();
//	LoginPanel login = new LoginPanel();
	ControllerPanel cp = new ControllerPanel(); // 화면 변경 <jsp:include> 
	
	public ClientMainFrame() {
		
		setLayout(null); // 직접 배치
		mp.setBounds(10, 15, 800, 50);
		add(mp);
		cp.setBounds(10, 75, 820, 570);
		add(cp);
		
		setSize(850, 700);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		mp.b1.addActionListener(this);
		mp.b2.addActionListener(this);
		mp.b3.addActionListener(this);
		mp.b4.addActionListener(this);
		
//		login.cancelBtn.addActionListener(this);
//		login.joinBtn.addActionListener(this);
//		login.loginBtn.addActionListener(this);
	}
	
	public static void main(String[] args) {
		try {
			UIManager.setLookAndFeel("com.jtattoo.plaf.mcwin.McWinLookAndFeel");
		} catch(Exception e) {
			e.printStackTrace();
		}
		new ClientMainFrame();
		

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource() == mp.b1) {
			cp.card.show(cp, "HOME");
		} else if(e.getSource() == mp.b2) {
			cp.card.show(cp, "JOIN");
		} else if(e.getSource() == mp.b3) {
			cp.card.show(cp, "FOODFIND");
		} else if(e.getSource() == mp.b4) {
			cp.card.show(cp, "RECIPE");
		} //else if(e.getSource() == login.joinBtn) {
//			login.setVisible(false);
//			setVisible(true);
//			cp.card.show(cp, "JOIN");
//		} else if(e.getSource() == login.cancelBtn) {
//			System.exit(0);
//		}
		
	}

}
