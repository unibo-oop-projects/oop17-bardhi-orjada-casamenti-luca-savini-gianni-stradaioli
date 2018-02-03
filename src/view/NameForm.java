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
import javax.swing.JComboBox;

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
	private JComboBox<String> comboMostro1;
	private JComboBox<String> comboMostro2;
	private JComboBox<String> comboMostro3;
	private JComboBox<String> comboMostro4;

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
		
		JLabel lblInserisciINomi = new JLabel("Inserisci i nomi dei giocatori e seleziona il personaggio");
		lblInserisciINomi.setBounds(20, 20, 387, 15);
		frameName.getContentPane().add(lblInserisciINomi);
		
		textName1 = new JTextField();
		textName1.setBounds(126, 61, 204, 19);
		frameName.getContentPane().add(textName1);
		textName1.setColumns(10);
		comboMostro1 = new JComboBox<>();
		comboMostro1.setBounds(330, 61, 100, 19);
		frameName.getContentPane().add(comboMostro1);
		
		
		textName2 = new JTextField();
		textName2.setBounds(126, 92, 204, 19);
		frameName.getContentPane().add(textName2);
		textName2.setColumns(10);
		comboMostro2 = new JComboBox<>();
		comboMostro2.setBounds(330, 92, 100, 19);
		frameName.getContentPane().add(comboMostro2);
		
		textName3 = new JTextField();
		textName3.setBounds(126, 123, 204, 19);
		frameName.getContentPane().add(textName3);
		textName3.setColumns(10);
		comboMostro3 = new JComboBox<>();
		comboMostro3.setBounds(330, 123, 100, 19);
		frameName.getContentPane().add(comboMostro3);
		
		textName4 = new JTextField();
		textName4.setBounds(126, 154, 204, 19);
		frameName.getContentPane().add(textName4);
		textName4.setColumns(10);
		comboMostro4 = new JComboBox<>();
		comboMostro4.setBounds(330, 154, 100, 19);
		frameName.getContentPane().add(comboMostro4);
		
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
