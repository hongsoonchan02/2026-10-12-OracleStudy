package com.sist.client;
import javax.swing.*;
import java.awt.*;
public class LoginPanel extends JPanel{
	
    Image back;
    JLabel idLa,pwdLa;
    JTextField tf;
    JPasswordField pf;
    JButton loginBtn,joinBtn,cancelBtn;
    ControllerPanel cp;
    
    public LoginPanel(ControllerPanel cp)
    {
    	this.cp = cp;
    	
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
    	
    	// setSize(960, 700);
    	// setVisible(true);
    }

	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		 g.drawImage(back, 0,0,getWidth(),getHeight(),this);
	}
    
    // 스킨 => 이미지 배경 => 
	
    
    
}
