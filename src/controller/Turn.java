package controller;

import java.awt.EventQueue;
import java.util.ArrayList;

import view.Home;
import view.*;
import model.*;
import model.player.*;

public class Turn extends TestForm{
	
	private int nPlayer;
	private static int startLife;
	private int startCash;
	private int reachPoint;
	private static ArrayList<Player> players = new ArrayList<>();
	
	public Turn(Integer n, Integer l, Integer c, Integer p) {
		this.nPlayer = n;
		this.startLife = l;
		this.startCash = c;
		this.reachPoint = p;
	}
	
	
	//creazione di player con le info della view
	
	
	public Integer getNPlayer() {
		return this.nPlayer;
	}
	
	public static void setMaxLife(int maxLife) {
		startLife = maxLife;
	}
	
	public static int getMaxLife() {
		return startLife;
	}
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


	public static void createPlayers(ArrayList<String> names, int life, int cash) {
		names.forEach(n ->players.add(new PlayerImpl(n,life,cash)));		
	}
	
	

}
