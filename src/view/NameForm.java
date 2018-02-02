package view;

import java.awt.EventQueue;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

import view.TestForm.WindowEventHandler;

import javax.swing.JButton;

public class NameForm extends Home{
	
	class WindowEventHandler extends WindowAdapter {
		  public void windowClosing(WindowEvent evt) {
			  EventQueue.invokeLater(new Runnable() {
					public void run() {
						try {
							Home window = new Home();
							window.frameHome.setVisible(true);
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				});
	      	  System.out.println(btnStart.getText());
		  }
	}

	JFrame frameName;
	private JTextField textName1;
	private JTextField textName2;
	private JTextField textName3;
	private JTextField textName4;

	/**
	 * Launch the application.
	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					NameForm window = new NameForm();
//					window.frameName.setVisible(true);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
//		});
//	}

	/**
	 * Create the application.
	 */
	public NameForm() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frameName = new JFrame();
		frameName.setBounds(100, 100, 450, 300);
		frameName.addWindowListener(new WindowEventHandler());
		frameName.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		frameName.getContentPane().setLayout(null);
		
		JLabel lblInserisciINomi = new JLabel("Inserisci i nomi dei giocatori");
		lblInserisciINomi.setBounds(12, 12, 207, 15);
		frameName.getContentPane().add(lblInserisciINomi);
		
		textName1 = new JTextField();
		textName1.setBounds(126, 61, 304, 19);
		frameName.getContentPane().add(textName1);
		textName1.setColumns(10);
		
		textName2 = new JTextField();
		textName2.setBounds(126, 92, 304, 19);
		frameName.getContentPane().add(textName2);
		textName2.setColumns(10);
		
		textName3 = new JTextField();
		textName3.setBounds(126, 123, 304, 19);
		frameName.getContentPane().add(textName3);
		textName3.setColumns(10);
		
		textName4 = new JTextField();
		textName4.setBounds(126, 154, 304, 19);
		frameName.getContentPane().add(textName4);
		textName4.setColumns(10);
		
		JLabel lblName1 = new JLabel("Giocatore 1:");
		lblName1.setBounds(12, 63, 96, 15);
		frameName.getContentPane().add(lblName1);
		
		JLabel lblName2 = new JLabel("Giocatore 2:");
		lblName2.setBounds(12, 94, 96, 15);
		frameName.getContentPane().add(lblName2);
		
		JLabel lblName3 = new JLabel("Giocatore 3:");
		lblName3.setBounds(12, 125, 96, 15);
		frameName.getContentPane().add(lblName3);
		
		JLabel lblName4 = new JLabel("Giocatore 4:");
		lblName4.setBounds(12, 156, 96, 15);
		frameName.getContentPane().add(lblName4);
		
		JButton btnStart = new JButton("Avvia");
		btnStart.setBounds(255, 206, 117, 25);
		frameName.getContentPane().add(btnStart);
		
		JButton btnIndietro = new JButton("Indietro");
		btnIndietro.setBounds(85,206,117,25);
		frameName.getContentPane().add(btnIndietro);
		
		btnStart.addActionListener(e ->{
			EventQueue.invokeLater(new Runnable() {
				public void run() {
					try {
						Game window = new Game();
						window.framePlancia.setVisible(true);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			});
		});
		
		btnIndietro.addActionListener( f-> {
			EventQueue.invokeLater(new Runnable() {
				public void run() {
					try {
						TestForm window = new TestForm();
						window.frame.setVisible(true);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			});
			frameName.dispose();
		});
	}
}
