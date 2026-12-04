package com.sist.client;

import java.awt.CardLayout;

import javax.swing.JPanel;

public class ControllerPanel extends JPanel {

	HomePanel hp;
	FoodDetailPanel fdp;
	FoodFindPanel ffp;
	RecipePanel rcp;
	CardLayout card = new CardLayout();
	
	public ControllerPanel() {
		
		setLayout(card);
		hp = new HomePanel(this);
		add("HOME", hp);
		fdp = new FoodDetailPanel(this);
		add("FOODDETAIL", fdp);
		
		ffp = new FoodFindPanel(this);
		add("FOODFIND", ffp);
		
		rcp = new RecipePanel(this);
		add("RECIPE", rcp);
	}
}
