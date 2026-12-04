package com.sist.client;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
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
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import com.sist.commons.ImageChange;
import com.sist.dao.RecipeDAO;
import com.sist.vo.FoodVO;
import com.sist.vo.RecipeVO;

public class RecipePanel extends JPanel implements ActionListener, MouseListener {


	ControllerPanel cp;
	JPanel pan = new JPanel();
	JButton b1, b2;
	JLabel la = new JLabel("0 page / 0 pages");
	JLabel[] imgs = new JLabel[12];
	RecipeDAO dao = RecipeDAO.getInstance();
	
	int curpage = 1;
	int totalpage = 0;
	
	JTable table;
	DefaultTableModel model;
	TableColumn column;
	JLabel titleLa = new JLabel("인기 맛집 Top10", JLabel.CENTER);
	
	public RecipePanel(ControllerPanel cp) {
		
		this.cp = cp;
		setLayout(null);
		pan.setLayout(new GridLayout(3, 4, 5, 5));
		pan.setBounds(20, 15, 550, 500);
		add(pan);
		b1 = new JButton("이전");
		b2 = new JButton("다음");
		JPanel p = new JPanel();
		p.add(b1); p.add(la); p.add(b2);
		p.setBounds(20, 530, 550, 35);
		add(p);
		
		// 인기 순위
		String[] col = {"", "업체명", "조회수"};
		Object[][] row = new Object[0][3];
		
		model = new DefaultTableModel(row, col) {
			// 익명의 클래스 => 상속없이 오버라이딩 => 일회성으로 사용
			// 편집 방지
			@Override
			public boolean isCellEditable(int row, int column) {
				// TODO Auto-generated method stub
				return false;
			}
			// 테이블안에 이미지 출력
			@Override
			public Class<?> getColumnClass(int columnIndex) {
				// TODO Auto-generated method stub
				return getValueAt(0, columnIndex).getClass();
			}
			// => Class<?> => 와일드 카드 => 어떤 데이터형이 들어와도 상관없다
			// => 데이터형이 뭔지 모르는 경우 => Object
			
		};
		
		table = new JTable(model);
		table.getTableHeader().setReorderingAllowed(false);
		table.getTableHeader().setResizingAllowed(false);
		table.setRowHeight(38);
		JScrollPane js = new JScrollPane(table);
		
		for(int i = 0; i < col.length; i++) {
			
			column = table.getColumnModel().getColumn(i);
			
			if(1 == 0) {
				column.setPreferredWidth(100);
			} else if(i == 1) {
				column.setPreferredWidth(200);
			} else if(i == 2) {
				column.setPreferredWidth(80);
			}
		}
		titleLa.setBounds(580, 15, 230, 45);
		titleLa.setFont(new Font("맑은 고딕", Font.BOLD, 25));
		add(titleLa);
		js.setBounds(580, 70, 230, 450);
		add(js);
		
		b1.addActionListener(this); // 이전
		b2.addActionListener(this); // 다음
		print();
	}
	
	// 이미지 초기화
	public void init() {
		
		for(int i = 0; i < imgs.length; i++) {
			
			imgs[i] =  new JLabel("");
		}
		pan.removeAll(); // 전체 삭제
		pan.validate(); // 재배치
	}
	
	// 이미지 출력  https://www.menupan.com
	public void print() {
		 
		totalpage = dao.RecipeTotalPage();
		// 데이터베이스 읽기
		List<RecipeVO> list = dao.RecipeListData(curpage);
		
		for(int i = 0; i < list.size(); i++) {
			
			RecipeVO vo = list.get(i);
			
			try {
				URI uri = new URI("https://www.menupan.com" + vo.getPoster());
				URL url = uri.toURL();
				
				Image image = 
						ImageChange.getImage(new ImageIcon(url), 130, 180);
				imgs[i] = new JLabel(new ImageIcon(image));
				imgs[i].setToolTipText(vo.getName() + "(" + vo.getNo() + ")");
				pan.add(imgs[i]);
				imgs[i].addMouseListener(this);
			} catch(Exception e) {
				e.printStackTrace();
			}
			la.setText(curpage + " page / " + totalpage + " pages");
		}
		la.setText(curpage + " page / " + totalpage + " pages");
//		topPrint();
	}
//	public void topPrint() {
//		// 테이블
//		for(int i = model.getRowCount() - 1;  i >= 0; i--) {
//					
//			model.removeRow(i);
//		}
//				
//		List<FoodVO> tList = dao.foodTop10();
//		for(FoodVO vo : tList) {
//					
//			try {
//				URI uri = new URI("https://www.menupan.com" + vo.getPoster());
//				URL url = uri.toURL();
//						
//				Image image = 
//						ImageChange.getImage(new ImageIcon(url), 35, 35);
//				Object[] data = {
//						new ImageIcon(image),
//						vo.getName(),
//						vo.getHit()
//				};
//				model.addRow(data);
//			} catch(Exception e) {
//						
//			}
//		}
//	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
//		for(int i = 0; i <imgs.length; i++) {
//			
//			if(e.getSource() == imgs[i]) {
//				
//				if(e.getSource() == imgs[i]) {
//					
//					if(e.getClickCount() == 2) {
//						String no = imgs[i].getToolTipText();
//						no = no.substring(no.lastIndexOf("(")+1, no.lastIndexOf(")"));
//						FoodVO vo = dao.foodDetailData(Integer.parseInt(no));
//						cp.fdp.detailPrint(1, vo);
//						
//						cp.card.show(cp, "FOODDETAIL"); // 상세보기로 이동
//					}
//				}
//			}
//		}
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
		for(int i = 0; i < imgs.length; i++) {
			
			if(e.getSource() == imgs[i]) {
				
				imgs[i].setBorder(new LineBorder(Color.red, 3));
			}
		}
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		for(int i = 0; i < imgs.length; i++) {
			
			if(e.getSource() == imgs[i]) {
				
				imgs[i].setBorder(new LineBorder(null));
			}
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource() == b1) {
			
			if(curpage > 1) {
				
				curpage--;
				init();
				print();
			}
		} else if(e.getSource() == b2) {
			
			if(curpage < totalpage) {
				
				curpage++;
				init();
				print();
			}
		}
	}
	
}
