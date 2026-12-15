package com.sist.client;
import java.io.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class ClientMainFrame extends JFrame
implements ActionListener
{
    MenuPanel mp=new MenuPanel();
    ControllerPanel cp;
    public ClientMainFrame()
    {
    	cp=new ControllerPanel(this);
    	setLayout(null);// 직접 배치 
    	mp.setBounds(10, 15 , 800, 50);
    	add(mp);
    	cp.setBounds(10, 75 , 820, 570);
    	add(cp);
    	
    	setSize(850, 700);
    	setVisible(true);
    	setDefaultCloseOperation(EXIT_ON_CLOSE);
    	mp.b1.addActionListener(this);
    	mp.b2.addActionListener(this);
    	mp.b3.addActionListener(this);
    	mp.b7.addActionListener(this);
    	mp.setVisible(false);
    	
//    	login.cancelBtn.addActionListener(this);
//    	login.joinBtn.addActionListener(this);
//    	login.loginBtn.addActionListener(this);
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			UIManager.setLookAndFeel("com.jtattoo.plaf.mcwin.McWinLookAndFeel");
		}catch(Exception ex) {}
        new ClientMainFrame();
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==mp.b1)
		{
			cp.cardChange("HOME");
		}
		else if(e.getSource()==mp.b2)
		{
			cp.jp.idtf.setText("");
			cp.jp.pf.setText("");
			cp.jp.nametf.setText("");
			cp.jp.emailtf.setText("");
			cp.jp.posttf.setText("");
			cp.jp.addrtf1.setText("");
			cp.jp.addrtf2.setText("");
			cp.jp.teltf.setText("");
			cp.jp.cta.setText("");
			cp.jp.birthtf.setText("");
			cp.jp.rb1.setSelected(true);
			cp.cardChange("JOIN");
		}
		else if(e.getSource()==mp.b3)
		{
			cp.cardChange("FOODFIND");
		}
		else if(e.getSource()==mp.b7)
		{
			cp.cardChange("LIST");
		}
        
	}

}