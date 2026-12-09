package com.sist.client;

import java.awt.CardLayout;

import javax.swing.JPanel;

public class ControllerPanel extends JPanel {

	HomePanel hp;
	FoodDetailPanel fdp;
	FoodFindPanel ffp;
	JoinPanel jp;
	LoginPanel lp;
	RecipePanel rcp;
	CardLayout card = new CardLayout();
	
	public ControllerPanel() {
		
		setLayout(card);
		lp = new LoginPanel(this);
		add("LOGIN", lp);
		
		hp = new HomePanel(this);
		add("HOME", hp);
		fdp = new FoodDetailPanel(this);
		add("FOODDETAIL", fdp);
		
		ffp = new FoodFindPanel(this);
		add("FOODFIND", ffp);
		
		jp = new JoinPanel(this);
		add("JOIN", jp);
		
		rcp = new RecipePanel(this);
		add("RECIPE", rcp);
	}
}
