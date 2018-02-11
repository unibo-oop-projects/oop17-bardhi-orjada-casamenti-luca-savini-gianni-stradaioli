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
	private static List<JLabel> dices = new ArrayList<>(); //label dei dadi
	private static List<Dice> realDices = new ArrayList<>(); //dadi reali
	private static List<JButton> btnDices = new ArrayList<>(); //bottoni dei dadi
	//contatore numero lanci dai dadi
	private static int lanci = 0;
	private static boolean endDice = false;
	//possibilità di finire il turno
	private static boolean canEndTurn = false;
	/*vettore con le label dei soldi*/
	private static List<JLabel> money = new ArrayList<>();
	/*vettore con le label della vita*/
	private static List<JLabel> playersLife = new ArrayList<>();
	/*vettore con le label dei punti*/
	private static List<JLabel> points = new ArrayList<>();
	private static int index;
	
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
	
	//carico la lista di label punti
	public static void setPoints(JLabel p1,JLabel p2,JLabel p3,JLabel p4) {
		points.add(p1);
		points.add(p2);
		points.add(p3);
		points.add(p4);
	}
	public static void setMoneyLbl(JLabel p1,JLabel p2,JLabel p3,JLabel p4) {
		money.add(p1);
		money.add(p2);
		money.add(p3);
		money.add(p4);
	}
	public static void setLifeLbl(JLabel p1,JLabel p2,JLabel p3,JLabel p4) {
		playersLife.add(p1);
		playersLife.add(p2);
		playersLife.add(p3);
		playersLife.add(p4);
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
		if(lanci<=2 && endDice==false) {
			lanci++;
			// realDices.forEach(d->d.rollDice());
			for (int i = 0; i < 6; i++) {
				if (dices.get(i).isEnabled()) {
					realDices.get(i).rollDice();
					dices.get(i).setIcon(new ImageIcon(Game.class.getResource("/res/" + realDices.get(i).getNumber() + ".png")));
				}
				// dices.get(i).setIcon(new
				// ImageIcon(Game.class.getResource("/res/"+realDices.get(i).getNumber()+".png")));
				// Game.logger("Dado " + (i+1) +" - "+ realDices.get(i).getNumber());
			}

			if (lanci == 3) {
				solveDice();
				endDice = true;
			}
		}
	}
	
	public static void solveDice() {
		if(endDice==false) {
			int vita = 0;
			int soldi = 0;
			int schiaffi = 0;
			int cont1 = 0;
			int cont2 = 0;
			int cont3 = 0;
			int punti1 = 0;
			int punti2 = 0;
			int punti3 = 0;
			for (int i = 0; i < 6; i++) {
				if(realDices.get(i).getNumber() == 1) {
					cont1++;
				}
				if(realDices.get(i).getNumber() == 2) {
					cont2++;
				}
				if(realDices.get(i).getNumber() == 3) {
					cont3++;
				}
				if (realDices.get(i).getNumber() == 4) {
					schiaffi++;
				}
				if (realDices.get(i).getNumber() == 5) {
					vita++;
				}
				if (realDices.get(i).getNumber() == 6) {
					soldi++;
				}
			}
			
			/*controllo livelli*/
			switch(cont1) {
			case 3:
				currentPlayer.increasePoints(1);
				points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 1 punto");
				break;
			case 4:
				currentPlayer.increasePoints(2);
				points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 2 punti");
				break;
			case 5:
				currentPlayer.increasePoints(3);
				points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 3 punti");
				break;
			case 6:
				currentPlayer.increasePoints(4);
				points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 4 punti");
				break;
			default:
				currentPlayer.increasePoints(0);
				break;
			}
			
			switch(cont2) {
			case 3:
				currentPlayer.increasePoints(2);
				points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 2 punti");
				break;
			case 4:
				currentPlayer.increasePoints(3);
				points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 3 punti");
				break;
			case 5:
				currentPlayer.increasePoints(4);
				points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 4 punti");
				break;
			case 6:
				currentPlayer.increasePoints(5);
				points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 5 punti");
				break;
			default:
				currentPlayer.increasePoints(0);
				break;
			}
			
			switch(cont3) {
			case 3:
				currentPlayer.increasePoints(3);
				points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 3 punti");
				break;
			case 4:
				currentPlayer.increasePoints(4);
				points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 4 punti");
				break;
			case 5:
				currentPlayer.increasePoints(5);
				points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 5 punti");
				break;
			case 6:
				currentPlayer.increasePoints(6);
				points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 6 punti");
				break;
			default:
				currentPlayer.increasePoints(0);
				break;
			}
			/*controllo livelli*/
			
			if (currentPlayer.isKing()) {
				int temp = schiaffi;
				otherPlayer.forEach(p -> p.takeDamages(temp));
				for (int i = 0; i < players.size(); i++) {
					System.out.println("kdbvilu");
					if(!players.get(i).isKing()) {
						System.out.println("kdbvilu");
						playersLife.get(i).setText(String.valueOf(players.get(i).getLife()));
					}
				}
				Game.logger(currentPlayer.getName() + " da " + schiaffi + " schiaffi agli altri giocatori");
			} else {
				for (int i = 0; i < nPlayer; i++) {
					if (otherPlayer.get(i).isKing()) {
						otherPlayer.get(i).takeDamages(schiaffi);
						playersLife.get(i).setText(String.valueOf(otherPlayer.get(i).getLife()));
						Game.logger(otherPlayer.get(i).getName() + " prende " + schiaffi + " schiaffi da "
								+ currentPlayer.getName());
					}
				}
			}
			
			currentPlayer.earnMoney(soldi);
			money.get(index).setText(String.valueOf(currentPlayer.getMoney()));
			Game.logger(currentPlayer.getName() + " ha guadagnato " + soldi + " soldi");
			
			if (currentPlayer.isKing()) {
				currentPlayer.rechargeLife(0);
				playersLife.get(index).setText(String.valueOf(currentPlayer.getLife()));
			} else {
				currentPlayer.rechargeLife(vita);
				Game.logger(currentPlayer.getName() + " ha guadagnato " + vita + " di vita");
				playersLife.get(index).setText(String.valueOf(currentPlayer.getLife()));
			}
			
			endDice = true;
			canEndTurn = true;
		}
	}

	public static void fineTurno() {
		if(canEndTurn == false) {
			Game.logger("CONFERMARE LANCIO DADI");
		} else {
			dices.forEach(d->d.setEnabled(true));
			Game.logger(currentPlayer.getName()+" FINISCE IL TURNO");
		}
	}
	/*fine turno*/
	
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
		index = k;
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
