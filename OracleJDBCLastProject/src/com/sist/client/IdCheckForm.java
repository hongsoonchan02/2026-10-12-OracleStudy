package com.sist.client;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import com.sist.dao.MemberDAO;
public class IdCheckForm extends JFrame
implements ActionListener
{
    JTextField tf;
    JButton b1,b2;
    JLabel la;
    JoinPanel jp;
    public IdCheckForm(JoinPanel jp)
    {
    	this.jp=jp;
    	tf=new JTextField();
    	b1=new JButton("중복체크");
    	b2=new JButton("취소");
    	la=new JLabel("아이디");
    	
    	setLayout(null);
    	la.setBounds(10, 15, 80, 30);
    	tf.setBounds(95, 15, 150, 30);
    	b1.setBounds(250, 15, 100, 30);
    	b2.setBounds(355, 15, 100, 30);
    	
    	add(la);add(tf);add(b1);add(b2);
    	
    	//setVisible(true);
    	setSize(480, 110);
    	
    	b1.addActionListener(this);
    	b2.addActionListener(this);
    	
    }
//    public static void main(String[] args) {
//		new IdCheckForm();
//	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==b2)
		{
			setVisible(false);
		}
		else if(e.getSource()==b1)
		{
			String id=tf.getText();
			if(id.trim().length()<1)
			{
				tf.requestFocus();
				return;
			}
			
			MemberDAO dao=MemberDAO.getInstance();
			int count=dao.idCheck(id);
			if(count==0)
			{
				jp.idtf.setText(id);
				setVisible(false);
			}
			else
			{
				JOptionPane.showMessageDialog(this, 
						"이미 아이디가 사용중입니다\n다시 입력하세요");
				tf.setText("");
				tf.requestFocus();
			}
		}
	}
}