package controller;

import java.awt.EventQueue;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

import view.*;
import model.*;
import model.dice.Dice;
import model.player.*;

public class Turn extends TestForm{
	
	private static int nPlayer;
	private static int startLife;
	private int startCash;
	private int reachPoint;
	private static ArrayList<Player> players = new ArrayList<>();
	//il king
	//il giocatore di turno
	private static Player currentPlayer;
	//lista di giocatori che invece non sono di turno
	private static List<Player> otherPlayer;
	//lista con il risultato dei dadi
	private static List<JLabel> dices = new ArrayList<>();
	private static List<Dice> realDices = new ArrayList<>();
	private static List<JButton> btnDices = new ArrayList<>();
	//contatore numero lanci dai dadi
	private static int lanci = 0;
	
	public Turn(Integer n, Integer l, Integer c, Integer p) {
		this.nPlayer = n;
		this.startLife = l;
		this.startCash = c;
		this.reachPoint = p;
	}
	
	//carico la lista dei dadi
	public static void setDices(JLabel d1,JLabel d2,JLabel d3,JLabel d4,JLabel d5,JLabel d6) {
		dices.add(d1);
		dices.add(d2);
		dices.add(d3);
		dices.add(d4);
		dices.add(d5);
		dices.add(d6);
		for (int i = 0; i < 6; i++) {
			realDices.add(new Dice());
		}
		Game.logger("Dadi caricati");
	}
	
	public static void setBtnDice(JButton d1,JButton d2,JButton d3,JButton d4,JButton d5,JButton d6) {
		btnDices.add(d1);
		btnDices.add(d2);
		btnDices.add(d3);
		btnDices.add(d4);
		btnDices.add(d5);
		btnDices.add(d6);
		
		for (int i = 0; i < 6; i++) {
			int h=i;
			btnDices.get(i).addActionListener(e->{
				if(dices.get(h).isEnabled()) {
					dices.get(h).setEnabled(false);
				} else {
					dices.get(h).setEnabled(true);
				}
			});
		}
	}
	
	//lancio dei dadi
	public static void rollDice() {
		
			lanci++;
			//realDices.forEach(d->d.rollDice());
			for (int i = 0; i < 6; i++) {
				if(dices.get(i).isEnabled()) {
					realDices.get(i).rollDice();
					dices.get(i).setIcon(new ImageIcon(Game.class.getResource("/res/"+realDices.get(i).getNumber()+".png")));
				}
				//dices.get(i).setIcon(new ImageIcon(Game.class.getResource("/res/"+realDices.get(i).getNumber()+".png")));
				//Game.logger("Dado " + (i+1) +" - "+ realDices.get(i).getNumber());
			}
			
		if(lanci == 3) {
			solveDice();
		}
	}
	
	public static void solveDice() {
		int vita = 0;
		int soldi = 0;
		int schiaffi = 0;
		for (int i = 0; i < 6; i++) {
			if(realDices.get(i).getNumber() == 4) {
				schiaffi++;
			}
			if(realDices.get(i).getNumber() == 5) {
				vita++;
			}
			if(realDices.get(i).getNumber() == 6) {
				soldi++;
			}
		}
		if(currentPlayer.isKing()) {
			int temp = schiaffi;
			otherPlayer.forEach(p -> p.takeDamages(temp));
			Game.logger(currentPlayer.getName() + " da " + schiaffi + " schiaffi agli altri giocatori");
		} else {
			for (int i = 0; i < nPlayer; i++) {
				if(otherPlayer.get(i).isKing()) {
					otherPlayer.get(i).takeDamages(schiaffi);
					Game.logger(otherPlayer.get(i).getName() + " prende " + schiaffi + " schiaffi da " + currentPlayer.getName());
				}
			}
		}
		currentPlayer.earnMoney(soldi);
		if(currentPlayer.isKing()) {
			currentPlayer.rechargeLife(0);
		} else {
			currentPlayer.rechargeLife(vita);
			Game.logger(currentPlayer.getName() + " ha guadagnato " + vita + " di vita");
		}
		Game.logger(currentPlayer.getName() + " ha guadagnato " + soldi + " soldi");
	}

	//creazione di player con le info della view
	public static void createPlayers(ArrayList<String> names, int life, int cash) {
		names.forEach(n ->players.add(new PlayerImpl(n,life,cash)));		
	}
	
	public Integer getNPlayer() {
		return this.nPlayer;
	}
	
	public static void setMaxLife(int maxLife) {
		startLife = maxLife;
	}
	
	//settaggio del king
	public static void setKing(int k) {
		players.get(k).changeRule();
		currentPlayer = players.get(k);
		otherPlayer = players.stream().filter(p->!p.isKing()).collect(Collectors.toList());
		Game.logger(players.get(k).getName() + " è il King di Forlì!");
		Game.logger(players.get(k).getName() + " INIZIO TURNO");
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


	
	
	

}
