package view;

import java.awt.EventQueue;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.WindowConstants;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;



public class TestForm extends Home{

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
	
	JFrame frame;

	/**
	 * Launch the application.
	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					TestForm window = new TestForm();
//					window.frame.setVisible(true);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
//		});
//	}

	/**
	 * Create the application.
	 */
	public TestForm() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.addWindowListener(new WindowEventHandler());
		
		frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		
		frame.getContentPane().setLayout(null);
		
		JLabel lblWelcome = new JLabel("Benvenuti in King of Forli'!");
		lblWelcome.setBounds(117, 12, 197, 15);
		frame.getContentPane().add(lblWelcome);
		
		JLabel lblPlayer = new JLabel("Seleziona il numero di giocatori: ");
		lblPlayer.setBounds(46, 63, 243, 15);
		frame.getContentPane().add(lblPlayer);
		
		JComboBox comboPlayer = new JComboBox();
		comboPlayer.setBounds(354, 58, 50, 24);
		comboPlayer.addItem("2");
		comboPlayer.addItem("3");
		comboPlayer.addItem("4");
		frame.getContentPane().add(comboPlayer);
		
		JLabel lblPoint = new JLabel("Seleziona il punteggio da raggiungere: ");
		lblPoint.setBounds(46, 99, 290, 15);
		frame.getContentPane().add(lblPoint);
		
		JComboBox comboPoint = new JComboBox();
		comboPoint.setBounds(354, 94, 50, 24);
		comboPoint.addItem("10");
		comboPoint.addItem("15");
		comboPoint.addItem("20");
		comboPoint.addItem("25");
		comboPoint.addItem("30");
		frame.getContentPane().add(comboPoint);
		
		JButton btnAvanti = new JButton("Avanti");
		btnAvanti.setBounds(240, 230, 117, 25);
		frame.getContentPane().add(btnAvanti);
		
		JButton btnIndietro = new JButton("Indietro");
		btnIndietro.setBounds(80, 230, 117, 25);
		frame.getContentPane().add(btnIndietro);
		
		//SpinnerNumberModel model1 = new SpinnerNumberModel(10.0, 0.0, 30.0, 1.0); 
		//SpinnerNumberModel model2 = new SpinnerNumberModel(10.0, 0.0, 30.0, 1.0); 
		
		JLabel lblLife = new JLabel("Seleziona la vita di partenza: ");
		lblLife.setBounds(46, 132, 226, 15);
		frame.getContentPane().add(lblLife);
		
		JLabel lblCash = new JLabel("Seleziona il denaro iniziale:");
		lblCash.setBounds(46, 165, 218, 15);
		frame.getContentPane().add(lblCash);
		
		JComboBox comboCash = new JComboBox();
		comboCash.setBounds(354, 160, 50, 24);
		frame.getContentPane().add(comboCash);
		comboCash.addItem("0");
		comboCash.addItem("1");
		comboCash.addItem("2");
		comboCash.addItem("3");
		comboCash.addItem("4");
		comboCash.addItem("5");
		comboCash.addItem("6");
		comboCash.addItem("7");
		comboCash.addItem("8");
		comboCash.addItem("9");
		comboCash.addItem("10");
		
		JComboBox comboLife = new JComboBox();
		comboLife.setBounds(354, 127, 50, 24);
		frame.getContentPane().add(comboLife);
		comboLife.addItem("10");
		comboLife.addItem("15");
		comboLife.addItem("20");
		
		btnAvanti.addActionListener(e ->{
			EventQueue.invokeLater(new Runnable() {
				public void run() {
					try {
						NameForm window = new NameForm();
						window.frameName.setVisible(true);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			});
			frame.dispose();
		});
		
		btnIndietro.addActionListener(f -> {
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
			frame.dispose();
		});
	}
}

