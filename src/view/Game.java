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
		
		JButton btnDado1 = new JButton("1");
		btnDado1.setBounds(905, 96, 46, 23);
		framePlancia.getContentPane().add(btnDado1);
		
		JButton btnDado2 = new JButton("2");
		btnDado2.setBounds(977, 96, 46, 23);
		framePlancia.getContentPane().add(btnDado2);
		
		JButton btnDado3 = new JButton("3");
		btnDado3.setBounds(1045, 96, 46, 23);
		framePlancia.getContentPane().add(btnDado3);
		
		JButton btnDado4 = new JButton("4");
		btnDado4.setBounds(1116, 96, 46, 23);
		framePlancia.getContentPane().add(btnDado4);
		
		JButton btnDado5 = new JButton("5");
		btnDado5.setBounds(1190, 96, 46, 23);
		framePlancia.getContentPane().add(btnDado5);
		
		JButton btnDado6 = new JButton("6");
		btnDado6.setBounds(1258, 96, 46, 23);
		framePlancia.getContentPane().add(btnDado6);
		
		JButton btnLanciaDadi = new JButton("Lancia");
		btnLanciaDadi.setBounds(977, 140, 114, 23);
		framePlancia.getContentPane().add(btnLanciaDadi);
		
		JButton btnConfermaLancio = new JButton("Conferma");
		btnConfermaLancio.setBounds(1116, 140, 120, 23);
		framePlancia.getContentPane().add(btnConfermaLancio);
		
		JLabel lblDadi = new JLabel("Dadi");
		lblDadi.setBounds(1088, 11, 46, 14);
		framePlancia.getContentPane().add(lblDadi);
		
		JTextPane textLog = new JTextPane();
		textLog.setBounds(977, 185, 327, 474);
		framePlancia.getContentPane().add(textLog);
		
		JLabel lblNome1 = new JLabel("Nome 1");
		lblNome1.setBounds(32, 37, 46, 14);
		framePlancia.getContentPane().add(lblNome1);
		
		JLabel lblSoldi1 = new JLabel("Soldi 1 ");
		lblSoldi1.setBounds(151, 37, 46, 14);
		framePlancia.getContentPane().add(lblSoldi1);
		
		JLabel lblVita1 = new JLabel("Vita 1");
		lblVita1.setBounds(245, 37, 46, 14);
		framePlancia.getContentPane().add(lblVita1);
		
		JLabel lblPunti1 = new JLabel("Punti 1");
		lblPunti1.setBounds(32, 78, 46, 14);
		framePlancia.getContentPane().add(lblPunti1);
		
		JLabel lblNome2 = new JLabel("Nome 2");
		lblNome2.setBounds(469, 37, 46, 14);
		framePlancia.getContentPane().add(lblNome2);
		
		JLabel lblSoldi2 = new JLabel("Soldi 2 ");
		lblSoldi2.setBounds(586, 37, 46, 14);
		framePlancia.getContentPane().add(lblSoldi2);
		
		JLabel lblVita2 = new JLabel("Vita 2");
		lblVita2.setBounds(715, 37, 46, 14);
		framePlancia.getContentPane().add(lblVita2);
		
		JLabel lblPunti2 = new JLabel("Punti 2");
		lblPunti2.setBounds(469, 78, 46, 14);
		framePlancia.getContentPane().add(lblPunti2);
		
		JLabel lblNome3 = new JLabel("Nome 3");
		lblNome3.setBounds(32, 371, 46, 14);
		framePlancia.getContentPane().add(lblNome3);
		
		JLabel lblSoldi3 = new JLabel("Soldi 3");
		lblSoldi3.setBounds(151, 371, 46, 14);
		framePlancia.getContentPane().add(lblSoldi3);
		
		JLabel lblVita3 = new JLabel("Vita 3");
		lblVita3.setBounds(245, 371, 46, 14);
		framePlancia.getContentPane().add(lblVita3);
		
		JLabel lblPunti3 = new JLabel("Punti 3");
		lblPunti3.setBounds(32, 415, 46, 14);
		framePlancia.getContentPane().add(lblPunti3);
		
		JLabel lblNome4 = new JLabel("Nome 4");
		lblNome4.setBounds(469, 371, 46, 14);
		framePlancia.getContentPane().add(lblNome4);
		
		JLabel lblSoldi4 = new JLabel("Soldi 4");
		lblSoldi4.setBounds(586, 371, 46, 14);
		framePlancia.getContentPane().add(lblSoldi4);
		
		JLabel lblVita4 = new JLabel("Vita 4");
		lblVita4.setBounds(715, 371, 46, 14);
		framePlancia.getContentPane().add(lblVita4);
		
		JLabel lblPunti4 = new JLabel("Punti 4");
		lblPunti4.setBounds(469, 415, 46, 14);
		framePlancia.getContentPane().add(lblPunti4);
		
		JButton btnK1 = new JButton("K");
		btnK1.setIcon(new ImageIcon(Game.class.getResource("/res/corona-png.png")));
		btnK1.setBounds(23, 107, 89, 89);
		framePlancia.getContentPane().add(btnK1);
		
		JButton btnK2 = new JButton("");
		btnK2.setBounds(469, 107, 89, 89);
		framePlancia.getContentPane().add(btnK2);
		
		JButton btnK3 = new JButton("");
		btnK3.setBounds(32, 440, 89, 89);
		framePlancia.getContentPane().add(btnK3);
		
		JButton btnK4 = new JButton("");
		btnK4.setBounds(469, 440, 89, 89);
		framePlancia.getContentPane().add(btnK4);
		
		JLabel lblMostro3 = new JLabel("Mostro 3");
		lblMostro3.setIcon(new ImageIcon(Game.class.getResource("/res/alieno-png.jpg")));
		lblMostro3.setBounds(151, 411, 193, 118);
		framePlancia.getContentPane().add(lblMostro3);
		
		JLabel lblMostro4 = new JLabel("Mostro 4");
		lblMostro4.setIcon(new ImageIcon(Game.class.getResource("/res/zombie-jpg.jpg")));
		lblMostro4.setBounds(586, 411, 193, 118);
		framePlancia.getContentPane().add(lblMostro4);
		
		JLabel lblMostro1 = new JLabel("Mostro 1");
		lblMostro1.setIcon(new ImageIcon(Game.class.getResource("/res/gatta-jpg.jpg")));
		lblMostro1.setBounds(151, 78, 193, 118);
		framePlancia.getContentPane().add(lblMostro1);
		
		JLabel lblMostro2 = new JLabel("Mostro 2");
		lblMostro2.setIcon(new ImageIcon(Game.class.getResource("/res/gigazaur-png.png")));
		lblMostro2.setBounds(586, 78, 193, 118);
		framePlancia.getContentPane().add(lblMostro2);
		
		JButton btnCompraCarta1 = new JButton("Compra Carta");
		btnCompraCarta1.setBounds(469, 234, 157, 23);
		framePlancia.getContentPane().add(btnCompraCarta1);
		
		JButton btnFineTurno1 = new JButton("Fine Turno");
		btnFineTurno1.setBounds(636, 234, 159, 23);
		framePlancia.getContentPane().add(btnFineTurno1);
		
		JComboBox comboMano1 = new JComboBox();
		comboMano1.setToolTipText("Mano");
		comboMano1.setBounds(636, 268, 159, 20);
		framePlancia.getContentPane().add(comboMano1);
		
		JButton btnCompraCarta2 = new JButton("Compra Carta");
		btnCompraCarta2.setBounds(23, 234, 157, 23);
		framePlancia.getContentPane().add(btnCompraCarta2);
		
		JButton btnFineTurno2 = new JButton("Fine Turno");
		btnFineTurno2.setBounds(190, 234, 154, 23);
		framePlancia.getContentPane().add(btnFineTurno2);
		
		JComboBox comboMano2 = new JComboBox();
		comboMano2.setToolTipText("Mano");
		comboMano2.setBounds(190, 268, 154, 20);
		framePlancia.getContentPane().add(comboMano2);
		
		JButton btnCompraCarta3 = new JButton("Compra Carta");
		btnCompraCarta3.setBounds(32, 557, 148, 23);
		framePlancia.getContentPane().add(btnCompraCarta3);
		
		JButton btnFineTurno3 = new JButton("Fine Turno");
		btnFineTurno3.setBounds(190, 557, 154, 23);
		framePlancia.getContentPane().add(btnFineTurno3);
		
		JButton btnCompraCarta4 = new JButton("Compra Carta");
		btnCompraCarta4.setBounds(469, 557, 157, 23);
		framePlancia.getContentPane().add(btnCompraCarta4);
		
		JButton btnFineTurno4 = new JButton("Fine Turno");
		btnFineTurno4.setBounds(636, 557, 159, 23);
		framePlancia.getContentPane().add(btnFineTurno4);
		
		JComboBox comboMano3 = new JComboBox();
		comboMano3.setToolTipText("Mano");
		comboMano3.setBounds(190, 591, 154, 20);
		framePlancia.getContentPane().add(comboMano3);
		
		JComboBox comboMano4 = new JComboBox();
		comboMano4.setToolTipText("Mano");
		comboMano4.setBounds(636, 591, 159, 20);
		framePlancia.getContentPane().add(comboMano4);
		
		JLabel lblDado1 = new JLabel("");
		lblDado1.setIcon(new ImageIcon(Game.class.getResource("/res/uno-png.png")));
		lblDado1.setBounds(905, 45, 46, 40);
		framePlancia.getContentPane().add(lblDado1);
		
		JLabel lblDado2 = new JLabel("");
		lblDado2.setIcon(new ImageIcon(Game.class.getResource("/res/due-png.png")));
		lblDado2.setBounds(977, 45, 46, 40);
		framePlancia.getContentPane().add(lblDado2);
		
		JLabel lblDado3 = new JLabel("");
		lblDado3.setIcon(new ImageIcon(Game.class.getResource("/res/tre-png.png")));
		lblDado3.setBounds(1045, 45, 46, 40);
		framePlancia.getContentPane().add(lblDado3);
		
		JLabel lblDado4 = new JLabel("");
		lblDado4.setIcon(new ImageIcon(Game.class.getResource("/res/schiaffo-png.png")));
		lblDado4.setBounds(1116, 45, 46, 40);
		framePlancia.getContentPane().add(lblDado4);
		
		JLabel lblDado5 = new JLabel("");
		lblDado5.setIcon(new ImageIcon(Game.class.getResource("/res/vita-png.png")));
		lblDado5.setBounds(1190, 45, 46, 40);
		framePlancia.getContentPane().add(lblDado5);
		
		JLabel lblDado6 = new JLabel("");
		lblDado6.setIcon(new ImageIcon(Game.class.getResource("/res/soldo-png.png")));
		lblDado6.setBounds(1258, 45, 46, 40);
		framePlancia.getContentPane().add(lblDado6);
		
		JButton btnCarta1 = new JButton("Carta 1");
		btnCarta1.setBounds(830, 182, 89, 128);
		framePlancia.getContentPane().add(btnCarta1);
		
		JButton btnCarta2 = new JButton("Carta 2");
		btnCarta2.setBounds(830, 337, 89, 128);
		framePlancia.getContentPane().add(btnCarta2);
		
		JButton btnCarta3 = new JButton("Carta 3");
		btnCarta3.setBounds(830, 493, 89, 128);
		framePlancia.getContentPane().add(btnCarta3);
		
		JButton btnUsaCarta1 = new JButton("Usa Carta");
		btnUsaCarta1.setBounds(23, 268, 157, 23);
		framePlancia.getContentPane().add(btnUsaCarta1);
		
		JButton btnUsaCarta2 = new JButton("Usa Carta");
		btnUsaCarta2.setBounds(469, 268, 157, 23);
		framePlancia.getContentPane().add(btnUsaCarta2);
		
		JButton btnUsaCarta3 = new JButton("Usa Carta");
		btnUsaCarta3.setBounds(32, 591, 148, 23);
		framePlancia.getContentPane().add(btnUsaCarta3);
		
		JButton btnUsaCarta4 = new JButton("Usa Carta");
		btnUsaCarta4.setBounds(469, 591, 157, 23);
		framePlancia.getContentPane().add(btnUsaCarta4);
	}
}
