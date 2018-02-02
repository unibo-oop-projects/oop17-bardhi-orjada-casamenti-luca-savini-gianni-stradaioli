package view;

import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Home extends JPanel{

	public JFrame frameHome;
	public final JButton btnStart = new JButton("Start");
	public boolean avviato = false;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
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
	}
	
	public Home() {
		initialize();
	}
	
	private void initialize() {
		frameHome = new JFrame();
		
		GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
		Rectangle r = env.getMaximumWindowBounds();
		frameHome.setBounds(0,0,720,720);
		frameHome.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frameHome.getContentPane().setLayout(null);
		
		
		btnStart.setBounds(280, 320, 111, 23);
		frameHome.getContentPane().add(btnStart);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(0, 0, 720, 720);
		lblNewLabel.setIcon(new ImageIcon(Home.class.getResource("/res/start-jpg-iloveimg-resized.jpg")));
		frameHome.getContentPane().add(lblNewLabel);
		
		btnStart.addActionListener(e ->{
			if(avviato == false) {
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
			frameHome.dispose();
			avviato = true;
			}
		});
		
	}
	
	
	
}
