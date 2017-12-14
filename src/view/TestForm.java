package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

public class TestForm {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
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
	}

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
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblWelcome = new JLabel("Benvenuti in King of Forlì!");
		lblWelcome.setBounds(123, 12, 181, 15);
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
		btnAvanti.setBounds(172, 230, 117, 25);
		frame.getContentPane().add(btnAvanti);
		
		//SpinnerNumberModel model1 = new SpinnerNumberModel(10.0, 0.0, 30.0, 1.0); 
		//SpinnerNumberModel model2 = new SpinnerNumberModel(10.0, 0.0, 30.0, 1.0); 
		
		JSpinner spinnerLife = new JSpinner();
		spinnerLife.setBounds(354, 130, 50, 20);
		frame.getContentPane().add(spinnerLife);
		
		JLabel lblLife = new JLabel("Seleziona la vita di partenza: ");
		lblLife.setBounds(46, 132, 226, 15);
		frame.getContentPane().add(lblLife);
		
		JSpinner spinnerCash = new JSpinner();
		spinnerCash.setBounds(354, 163, 50, 20);
		frame.getContentPane().add(spinnerCash);
		
		JLabel lblCash = new JLabel("Seleziona il denaro iniziale:");
		lblCash.setBounds(46, 165, 218, 15);
		frame.getContentPane().add(lblCash);;
	}
}
