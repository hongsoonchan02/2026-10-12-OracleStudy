package com.sist.client;
import javax.swing.*;

import com.sist.dao.MemberDAO;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.StringTokenizer;
public class LoginPanel extends JPanel
implements ActionListener
{
    Image back;
    JLabel idLa,pwdLa;
    JTextField tf;
    JPasswordField pf;
    JButton loginBtn,cancelBtn;
    ControllerPanel cp;
    public LoginPanel(ControllerPanel cp)
    {
        this.cp=cp; 
    	
    	back=Toolkit.getDefaultToolkit().getImage("c:\\java_data\\b.jpg");
        
//    	setContentPane(new JPanel() {
//
//			@Override
//			protected void paintComponent(Graphics g) {
//				// TODO Auto-generated method stub
//				//super.paintComponent(g);
//				g.drawImage(back, 0,0,getWidth(),getHeight(),this);
//				
//			}
//    		
//    	});
    	
    	idLa=new JLabel("아이디",JLabel.RIGHT);
    	pwdLa=new JLabel("비밀번호",JLabel.RIGHT);
    	
    	tf=new JTextField();
    	pf=new JPasswordField();
    	
    	loginBtn=new JButton("로그인");
    	cancelBtn=new JButton("종료");
    	
    	// 배치 
    	setLayout(null); // 사용자 정의 
    	idLa.setBounds(10, 15, 80, 30);
    	tf.setBounds(95, 15, 180, 30);
    	add(idLa);add(tf);
    	
    	pwdLa.setBounds(10, 55, 80, 30);
    	pf.setBounds(95, 55, 180, 30);
    	add(pwdLa);add(pf);
    	
    	JPanel p=new JPanel();
    	p.add(loginBtn);
    	p.add(cancelBtn);
    	p.setOpaque(false);
    	p.setBounds(10, 95, 265, 35);
    	add(p);
    	
    	//setSize(960, 700);
    	//setVisible(true);
    	loginBtn.addActionListener(this);
    	cancelBtn.addActionListener(this);
    }

	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		g.drawImage(back, 0,0,getWidth(),getHeight(),this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==cancelBtn)
		{
			System.exit(0);
		}
		else if(e.getSource()==loginBtn)
		{
			String id=tf.getText();
			if(id.trim().length()<1)
			{
				tf.requestFocus();
				return;
			}
			String pwd=String.valueOf(pf.getPassword());
			if(pwd.trim().length()<1)
			{
				pf.requestFocus();
				return;
			}
			
			MemberDAO dao=MemberDAO.getInstance();
			String res=dao.isLogin(id, pwd);
			if(res.equals("NOID"))
			{
				JOptionPane.showMessageDialog(this, 
						"아이디 존재하지 않습니다");
				tf.setText("");
				pf.setText("");
				tf.requestFocus();
			}
			else if(res.equals("NOPWD"))
			{
				JOptionPane.showMessageDialog(this, 
						"비밀번호가 틀립니다");
				pf.setText("");
				pf.requestFocus();
			}
			else
			{
				StringTokenizer st=new StringTokenizer(res,"|");
				String s=st.nextToken(); // OK
				String name=st.nextToken();
				String admin=st.nextToken();
				if(admin.equals("y"))
				{
					cp.cmf.mp.b8.setText("관리자페이지");
					cp.cmf.mp.b8.setVisible(true);
					cp.cmf.mp.b2.setText("회원수정");
				}
				else
				{
					cp.cmf.mp.b8.setText("마이페이지");
					cp.cmf.mp.b8.setVisible(true);
					cp.cmf.mp.b2.setText("회원수정");
				}
				cp.cmf.setTitle(name);
				cp.cmf.mp.setVisible(true);
				cp.cardChange("HOME");
			}
		}
	}
    
    // 스킨 => 이미지 배경 => 
	
    
    
}