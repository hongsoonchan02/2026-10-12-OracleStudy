package com.sist.client;
//Image , Layout
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.net.URI;
import java.net.URL;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import com.sist.commons.ImageChange;
import com.sist.dao.FoodDAO;
import com.sist.vo.FoodVO;
// => 서버 연동 (X) 
public class FoodFindPanel extends JPanel
implements ActionListener,MouseListener
{
     ControllerPanel cp; // 상세보기 
     JTable table; // 모양관리 
     DefaultTableModel model; // 데이터 관리
     // MVC구조 
     JTextField tf; 
     JButton b;// 검색 
     TableColumn column;
     FoodDAO dao=FoodDAO.getInstance();
     JComboBox<String> box = new JComboBox<String>();
     
     JButton prev, next;
     JLabel la = new JLabel("0 page / 0 pages");
     
     int curpage = 1;
     int totalpage = 0;
     String[] category = {"name", "type", "address"};
     
     String cate = "", fd = "";
     public FoodFindPanel(ControllerPanel cp)
     {
    	 this.cp=cp;
    	 String[] col={
    		"번호","","업체명","주소","음식종류","평점"
    	 };
    	 Object[][] row=new Object[0][6];
    	 model=new DefaultTableModel(row,col)
    	 {
           
			@Override
			public boolean isCellEditable(int row, int column) {
				// TODO Auto-generated method stub
				return false;
			}
            			@Override
			public Class<?> getColumnClass(int columnIndex) {
				// TODO Auto-generated method stub
				return getValueAt(0, columnIndex).getClass();
			}
    		    	 };
    	 table=new JTable(model);
    	 table.setRowHeight(40);
    	 table.getTableHeader().setReorderingAllowed(false);
    	 table.getTableHeader().setResizingAllowed(false);
    	 JScrollPane js1=new JScrollPane(table);
    	 
    	 for(int i=0;i<col.length;i++)
     	 {
     		column=table.getColumnModel().getColumn(i);
     		if(i==0)
     			column.setPreferredWidth(80);
     		else if(i==1)
     			column.setPreferredWidth(80);
     		else if(i==2)
     			column.setPreferredWidth(180);
     		else if(i==3)
     			column.setPreferredWidth(350);
     		else if(i==4)
     			column.setPreferredWidth(160);
     		else if(i==5)
     			column.setPreferredWidth(80);
     	 }
    	 
    	 b=new JButton("검색");
    	 tf=new JTextField();
    	 box.addItem("업체명");
    	 box.addItem("음식종류");
    	 box.addItem("주소");
    	 
    	 setLayout(null);
    	 box.setBounds(20, 20, 150, 30);
    	 tf.setBounds(175, 20, 200, 30);
    	 b.setBounds(380, 20, 80, 30);
    	 
    	 js1.setBounds(20, 60, 800, 450);
    	 
    	 add(tf); add(b); add(box);
    	 add(js1);
    	 
    	 prev = new JButton("이전");
    	 next = new JButton("다음");
    	 JPanel p = new JPanel();
    	 p.add(prev); p.add(la); p.add(next);
    	 
    	 p.setBounds(20, 520, 800, 35);
    	 add(p);
    	 
    	 b.addActionListener(this);
    	 tf.addActionListener(this);
    	 table.addMouseListener(this);
    	 
    	 prev.addActionListener(this);
    	 next.addActionListener(this);
    	 
     }
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource() == b || e.getSource() == tf) {
			
			fd = tf.getText();
			
			if(fd.trim().length() < 1) {
				
				tf.requestFocus();
				return;
			}
			
			int index = box.getSelectedIndex();
			cate = category[index];
			curpage = 1;
			print(cate, fd);
			
		} else if(e.getSource() == prev) {
			
			if(curpage > 1) {
				curpage--;
				print(cate, fd);
			}
		} else if(e.getSource() == next) {
			
			if(curpage < totalpage) {
				
				curpage ++;
				print(cate, fd);
			}
		}
	}
	public void print(String cate, String fd) {
		
		List<FoodVO> list = dao.foodFindData(curpage, cate, fd);
		for(int i = model.getRowCount() - 1; i >= 0; i--) {
			
			model.removeRow(i);
		}
		
		// 데이터 출력
		for(FoodVO vo : list) {
			
			try {
				URI uri = new URI("http://www.menupan.com" + vo.getPoster());
				URL url = uri.toURL();
				
				Image img = ImageChange.getImage(
						new ImageIcon(url), 35, 35);
				Object[] obj = {
					
					vo.getNo(),
					new ImageIcon(img),
					vo.getName(),
					vo.getAddress(),
					vo.getType(),
					vo.getScore()
				};
				
				model.addRow(obj);
			} catch(Exception e) {
				
			}
		}
		totalpage = dao.foodFindTotalPage(cate, fd);
		la.setText(curpage + " page / " + totalpage + " pages");
	}
	public void mouseClicked(MouseEvent e) {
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