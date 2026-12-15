package com.sist.client;
import java.awt.*;// List
import javax.swing.*;
import javax.swing.table.*;

import com.sist.dao.QnABoardDAO;
import com.sist.vo.QnABoardVO;

import java.awt.event.*;
import java.util.List;
public class BoardList extends JPanel implements ActionListener,MouseListener{
    JButton inBtn,prevBtn,nextBtn;
    JLabel pageLa,titleLa;
    JTable table;
    DefaultTableModel model;
    TableColumn column;
    ControllerPanel cp;
    int curpage=1;
    int totalpage=0;
    QnABoardDAO dao=QnABoardDAO.getInstance();
    public BoardList(ControllerPanel cp)
    {
    	this.cp=cp;
    	inBtn=new JButton("새글");    	
        prevBtn=new JButton("이전");
    	nextBtn=new JButton("다음");
    	pageLa=new JLabel("0 page / 0 pages"); 
    	titleLa=new JLabel("게시판",JLabel.CENTER);// <table>
    	titleLa.setFont(new Font("맑은 고딕",Font.BOLD,30)); 
    	
    	String[] col={"번호","제목","이름","작성일","조회수"};
    	String[][] row=new String[0][5];
    
    	model=new DefaultTableModel(row,col) // 데이터 관리
    	{

			@Override
			public boolean isCellEditable(int row, int column) {
				// TODO Auto-generated method stub
				return false;
			}	 
    	};
    	table=new JTable(model);  
    	JScrollPane js=new JScrollPane(table);
    	for(int i=0;i<col.length;i++)
    	{
    		column=table.getColumnModel().getColumn(i);
    		if(i==0)
    		{
    			column.setPreferredWidth(50);
    		}
    		
    		else if(i==1)
    		{
    			column.setPreferredWidth(350);
    		}
    		else if(i==2)
    		{
    			column.setPreferredWidth(100);
    		}
    		else if(i==3)
    		{
    			column.setPreferredWidth(150);
    		}
    		else if(i==4)
    		{
    			column.setPreferredWidth(50);
    		}
    	}
    	
		/*
		 * table.getColumnModel().removeColumn( table.getColumnModel().getColumn(1));
		 */
    	
    	table.getTableHeader().setReorderingAllowed(false);
    	table.setShowVerticalLines(false);
    	table.setRowHeight(30);
    	table.getTableHeader().setBackground(Color.pink);
    	
    	// 배치 
    	setLayout(null);
    	titleLa.setBounds(10, 15, 830, 50);
    	add(titleLa);
    	inBtn.setBounds(100, 70, 100, 30);
    	add(inBtn);
    	js.setBounds(100, 110,600, 330);
    	add(js);
    	
    	JPanel p=new JPanel();
    	p.add(prevBtn);
    	p.add(pageLa);
    	p.add(nextBtn);
    	
    	
    	p.setBounds(100, 450, 600, 35);
    	add(p);
    	
    	boardList();
    	inBtn.addActionListener(this);
    	table.addMouseListener(this);
   }
    public void boardList()
    {
    	for(int i=model.getRowCount()-1;i>=0;i--)
    	{
    		model.removeRow(i);
    	}
    	
    	List<QnABoardVO> list=dao.qnaListData(curpage);
    	totalpage=dao.qnaTotalPage();
    	
    	for(QnABoardVO vo:list)
    	{
    		String s="";
    		if(vo.getGroup_tab()!=0)
    		{
    			for(int i=0;i<vo.getGroup_tab();i++)
    			{
    				s+="  ";
    			}
    			s+="☞ "+vo.getSubject();
    		}
    		else
    		{
    			s=vo.getSubject();
    		}
    		String[] data= {
    			String.valueOf(vo.getNo()),
    			s,
    			vo.getName(),
    			vo.getRegdate().toString(),
    			String.valueOf(vo.getHit())
    		};
    		model.addRow(data);
    	}
    	pageLa.setText(curpage +" page / "+totalpage+" pages");
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==inBtn)
		{
			cp.cardChange("INSERT");
		}
	}
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==table)
		{
			if(e.getClickCount()==2)
			{
				int row=table.getSelectedRow();
				String no=model.getValueAt(row, 0).toString();
				cp.bDetail.detailPrint(Integer.parseInt(no));
				cp.cardChange("DETAIL");
			}
		}
	}
	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}