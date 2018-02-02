package view;

import java.awt.EventQueue;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;

import javax.swing.JFrame;
import java.awt.GridBagLayout;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextPane;
import javax.swing.JComboBox;
import javax.swing.ImageIcon;

public class Game {

	JFrame framePlancia;

	/**
	 * Launch the application.
	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					Game window = new Game();
//					window.framePlancia.setVisible(true);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
//		});
//	}

	/**
	 * Create the application.
	 */
	public Game() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		framePlancia = new JFrame();
		GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
		Rectangle r = env.getMaximumWindowBounds();
		framePlancia.setBounds(r);
		framePlancia.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		framePlancia.getContentPane().setLayout(null);
		
		JButton btnNewButton = new JButton("1");
		btnNewButton.setBounds(905, 96, 46, 23);
		framePlancia.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("2");
		btnNewButton_1.setBounds(977, 96, 46, 23);
		framePlancia.getContentPane().add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("3");
		btnNewButton_2.setBounds(1045, 96, 46, 23);
		framePlancia.getContentPane().add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("4");
		btnNewButton_3.setBounds(1116, 96, 46, 23);
		framePlancia.getContentPane().add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("5");
		btnNewButton_4.setBounds(1190, 96, 46, 23);
		framePlancia.getContentPane().add(btnNewButton_4);
		
		JButton btnNewButton_5 = new JButton("6");
		btnNewButton_5.setBounds(1258, 96, 46, 23);
		framePlancia.getContentPane().add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("Lancia");
		btnNewButton_6.setBounds(977, 140, 114, 23);
		framePlancia.getContentPane().add(btnNewButton_6);
		
		JButton btnNewButton_7 = new JButton("Conferma");
		btnNewButton_7.setBounds(1116, 140, 120, 23);
		framePlancia.getContentPane().add(btnNewButton_7);
		
		JLabel lblDadi = new JLabel("Dadi");
		lblDadi.setBounds(1088, 11, 46, 14);
		framePlancia.getContentPane().add(lblDadi);
		
		JTextPane textPane = new JTextPane();
		textPane.setBounds(977, 185, 327, 474);
		framePlancia.getContentPane().add(textPane);
		
		JLabel lblNewLabel_6 = new JLabel("Nome 1");
		lblNewLabel_6.setBounds(32, 37, 46, 14);
		framePlancia.getContentPane().add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Soldi 1 ");
		lblNewLabel_7.setBounds(151, 37, 46, 14);
		framePlancia.getContentPane().add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("Vita 1");
		lblNewLabel_8.setBounds(245, 37, 46, 14);
		framePlancia.getContentPane().add(lblNewLabel_8);
		
		JLabel lblNewLabel_9 = new JLabel("Punti 1");
		lblNewLabel_9.setBounds(32, 78, 46, 14);
		framePlancia.getContentPane().add(lblNewLabel_9);
		
		JLabel lblNome = new JLabel("Nome 2");
		lblNome.setBounds(469, 37, 46, 14);
		framePlancia.getContentPane().add(lblNome);
		
		JLabel lblSoldi = new JLabel("Soldi 2 ");
		lblSoldi.setBounds(586, 37, 46, 14);
		framePlancia.getContentPane().add(lblSoldi);
		
		JLabel lblVita = new JLabel("Vita 2");
		lblVita.setBounds(715, 37, 46, 14);
		framePlancia.getContentPane().add(lblVita);
		
		JLabel lblPunti = new JLabel("Punti 2");
		lblPunti.setBounds(469, 78, 46, 14);
		framePlancia.getContentPane().add(lblPunti);
		
		JLabel lblNome_1 = new JLabel("Nome 3");
		lblNome_1.setBounds(32, 371, 46, 14);
		framePlancia.getContentPane().add(lblNome_1);
		
		JLabel lblSoldi_1 = new JLabel("Soldi 3");
		lblSoldi_1.setBounds(151, 371, 46, 14);
		framePlancia.getContentPane().add(lblSoldi_1);
		
		JLabel lblVita_1 = new JLabel("Vita 3");
		lblVita_1.setBounds(245, 371, 46, 14);
		framePlancia.getContentPane().add(lblVita_1);
		
		JLabel lblPunti_1 = new JLabel("Punti 3");
		lblPunti_1.setBounds(32, 415, 46, 14);
		framePlancia.getContentPane().add(lblPunti_1);
		
		JLabel lblNome_2 = new JLabel("Nome 4");
		lblNome_2.setBounds(469, 371, 46, 14);
		framePlancia.getContentPane().add(lblNome_2);
		
		JLabel lblSoldi_2 = new JLabel("Soldi 4");
		lblSoldi_2.setBounds(586, 371, 46, 14);
		framePlancia.getContentPane().add(lblSoldi_2);
		
		JLabel lblVita_2 = new JLabel("Vita 4");
		lblVita_2.setBounds(715, 371, 46, 14);
		framePlancia.getContentPane().add(lblVita_2);
		
		JLabel lblPunti_2 = new JLabel("Punti 4");
		lblPunti_2.setBounds(469, 415, 46, 14);
		framePlancia.getContentPane().add(lblPunti_2);
		
		JButton btnK = new JButton("K");
		btnK.setIcon(new ImageIcon(Game.class.getResource("/res/corona-png.png")));
		btnK.setBounds(23, 107, 89, 89);
		framePlancia.getContentPane().add(btnK);
		
		JButton btnK_1 = new JButton("");
		btnK_1.setBounds(469, 107, 89, 89);
		framePlancia.getContentPane().add(btnK_1);
		
		JButton btnK_2 = new JButton("");
		btnK_2.setBounds(32, 440, 89, 89);
		framePlancia.getContentPane().add(btnK_2);
		
		JButton btnK_3 = new JButton("");
		btnK_3.setBounds(469, 440, 89, 89);
		framePlancia.getContentPane().add(btnK_3);
		
		JLabel lblMostro = new JLabel("Mostro 3");
		lblMostro.setIcon(new ImageIcon(Game.class.getResource("/res/alieno-png.jpg")));
		lblMostro.setBounds(151, 411, 193, 118);
		framePlancia.getContentPane().add(lblMostro);
		
		JLabel lblMostro_1 = new JLabel("Mostro 4");
		lblMostro_1.setIcon(new ImageIcon(Game.class.getResource("/res/zombie-jpg.jpg")));
		lblMostro_1.setBounds(586, 411, 193, 118);
		framePlancia.getContentPane().add(lblMostro_1);
		
		JLabel lblMostro_2 = new JLabel("Mostro 1");
		lblMostro_2.setIcon(new ImageIcon(Game.class.getResource("/res/gatta-jpg.jpg")));
		lblMostro_2.setBounds(151, 78, 193, 118);
		framePlancia.getContentPane().add(lblMostro_2);
		
		JLabel lblMostro_3 = new JLabel("Mostro 2");
		lblMostro_3.setIcon(new ImageIcon(Game.class.getResource("/res/gigazaur-png.png")));
		lblMostro_3.setBounds(586, 78, 193, 118);
		framePlancia.getContentPane().add(lblMostro_3);
		
		JButton btnCompraCarta = new JButton("Compra Carta");
		btnCompraCarta.setBounds(469, 234, 114, 23);
		framePlancia.getContentPane().add(btnCompraCarta);
		
		JButton btnFineTurno = new JButton("Fine Turno");
		btnFineTurno.setBounds(696, 234, 99, 23);
		framePlancia.getContentPane().add(btnFineTurno);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setToolTipText("Mano");
		comboBox.setBounds(593, 235, 93, 20);
		framePlancia.getContentPane().add(comboBox);
		
		JButton btnCompraCarta_1 = new JButton("Compra Carta");
		btnCompraCarta_1.setBounds(23, 234, 114, 23);
		framePlancia.getContentPane().add(btnCompraCarta_1);
		
		JButton btnNewButton_8 = new JButton("Fine Turno");
		btnNewButton_8.setBounds(245, 234, 99, 23);
		framePlancia.getContentPane().add(btnNewButton_8);
		
		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setToolTipText("Mano");
		comboBox_1.setBounds(151, 235, 84, 20);
		framePlancia.getContentPane().add(comboBox_1);
		
		JButton btnNewButton_9 = new JButton("Compra Carta");
		btnNewButton_9.setBounds(32, 557, 114, 23);
		framePlancia.getContentPane().add(btnNewButton_9);
		
		JButton btnNewButton_10 = new JButton("Fine Turno");
		btnNewButton_10.setBounds(245, 557, 99, 23);
		framePlancia.getContentPane().add(btnNewButton_10);
		
		JButton btnNewButton_11 = new JButton("Compra Carta");
		btnNewButton_11.setBounds(469, 557, 114, 23);
		framePlancia.getContentPane().add(btnNewButton_11);
		
		JButton btnNewButton_12 = new JButton("Fine Turno");
		btnNewButton_12.setBounds(696, 557, 99, 23);
		framePlancia.getContentPane().add(btnNewButton_12);
		
		JComboBox comboBox_2 = new JComboBox();
		comboBox_2.setToolTipText("Mano");
		comboBox_2.setBounds(151, 558, 89, 20);
		framePlancia.getContentPane().add(comboBox_2);
		
		JComboBox comboBox_3 = new JComboBox();
		comboBox_3.setToolTipText("Mano");
		comboBox_3.setBounds(591, 558, 99, 20);
		framePlancia.getContentPane().add(comboBox_3);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(Game.class.getResource("/res/uno-png.png")));
		lblNewLabel.setBounds(905, 45, 46, 40);
		framePlancia.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon(Game.class.getResource("/res/due-png.png")));
		lblNewLabel_2.setBounds(977, 45, 46, 40);
		framePlancia.getContentPane().add(lblNewLabel_2);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon(Game.class.getResource("/res/tre-png.png")));
		lblNewLabel_1.setBounds(1045, 45, 46, 40);
		framePlancia.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon(Game.class.getResource("/res/schiaffo-png.png")));
		lblNewLabel_3.setBounds(1116, 45, 46, 40);
		framePlancia.getContentPane().add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon(Game.class.getResource("/res/vita-png.png")));
		lblNewLabel_4.setBounds(1190, 45, 46, 40);
		framePlancia.getContentPane().add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("");
		lblNewLabel_5.setIcon(new ImageIcon(Game.class.getResource("/res/soldo-png.png")));
		lblNewLabel_5.setBounds(1258, 45, 46, 40);
		framePlancia.getContentPane().add(lblNewLabel_5);
		
		JButton btnNewButton_13 = new JButton("Carta 1");
		btnNewButton_13.setBounds(830, 182, 89, 128);
		framePlancia.getContentPane().add(btnNewButton_13);
		
		JButton btnNewButton_14 = new JButton("Carta 2");
		btnNewButton_14.setBounds(830, 337, 89, 128);
		framePlancia.getContentPane().add(btnNewButton_14);
		
		JButton btnNewButton_15 = new JButton("Carta 3");
		btnNewButton_15.setBounds(830, 493, 89, 128);
		framePlancia.getContentPane().add(btnNewButton_15);
	}
}
