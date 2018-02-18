package controller;

import java.awt.EventQueue;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import view.*;
import model.*;
import model.deck.Card;
import model.deck.Deck;
import model.deck.DeckImpl;
import model.dice.Dice;
import model.player.*;

public class Turn extends TestForm{
	
	private static int nPlayer;
	private static boolean dmgKingX = false;
	private static int nTurni = 0;
	private static int startLife;
	private int startCash;
	private static int reachPoint;
	private static ArrayList<Player> players = new ArrayList<>();
	private static ArrayList<Player> tmpPlayers = new ArrayList<>();
	private static boolean roll = false; //controllo se un giocatore ha lanciato almeno una volta i dadi
	//il king
	//il giocatore di turno
	private static Player currentPlayer;
	//lista di giocatori che invece non sono di turno
	private static List<Player> otherPlayer = new ArrayList<>();
	//lista con il risultato dei dadi
	private static List<JLabel> dices = new ArrayList<>(); //label dei dadi
	private static List<Dice> realDices = new ArrayList<>(); //dadi reali
	private static List<JButton> btnDices = new ArrayList<>(); //bottoni dei dadi
	private static List<JButton> btnCrown = new ArrayList<>(); //bottoni per le corone del king
	private static List<JButton> btnCard = new ArrayList<>(); //bottoni delle carte
	private static List<JComboBox<String>> comboEquip= new ArrayList<>();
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
	/*variabile per il mazzo*/
	private static Deck mazzo = new DeckImpl(25);
	private static int indiceCarte;
	private static List<Card> carteInCampo = new ArrayList<>();
	
	public Turn(Integer n, Integer l, Integer c, Integer p) {
		nPlayer = n.intValue();
		startLife = l;
		this.startCash = c;
		reachPoint = p;
	}
	
	public static void setReachPoint(int p) {
		reachPoint = p;
	}
	
	public static void setnPlayer(int np) {
		nPlayer = players.size();
	}
	
	public static boolean getRoll() {
		return roll;
	}
	
	public static int getCurrentInt() {
		return tmpPlayers.indexOf(currentPlayer);
	}
	
	public static void setComboEquip(JComboBox<String> c1,JComboBox<String> c2,JComboBox<String> c3,JComboBox<String> c4){
		comboEquip.add(c1);
		comboEquip.add(c2);
		comboEquip.add(c3);
		comboEquip.add(c4);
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
	public static void setCrown(JButton p1,JButton p2,JButton p3,JButton p4) {
			btnCrown.add(p1);
			btnCrown.add(p2);
			if(p3 != null) {
				btnCrown.add(p3);
			}
			if(p4 != null) {
				btnCrown.add(p4);
			}
	}
	
	public static void setPoints(JLabel p1,JLabel p2,JLabel p3,JLabel p4) {
		points.add(p1);
		points.add(p2);
		if(p3 != null) {
			points.add(p3);
		}
		if(p3 != null) {
			points.add(p4);
		}			
	}
	public static void setMoneyLbl(JLabel p1,JLabel p2,JLabel p3,JLabel p4) {
		money.add(p1);
		money.add(p2);
		if(p3 != null) {
			money.add(p3);
		}
		if(p4 != null) {
			money.add(p4);
		}
	}
	public static void setLifeLbl(JLabel p1,JLabel p2,JLabel p3,JLabel p4) {
		playersLife.add(p1);
		playersLife.add(p2);
		if(p3 != null) {
			playersLife.add(p3);
		}
		if(p4 != null) {
			playersLife.add(p4);
		}	
	}
	
	public static void setFieldCards(JButton c1,JButton c2,JButton c3) {
		btnCard.add(c1);
		btnCard.add(c2);
		btnCard.add(c3);
		mazzo.createDeck();
		mazzo.showFieldCards().forEach(e-> {
			Game.logger("Inserita carta "+e.getName()+" al prezzo di "+e.getPrice());
		});
		for (int i = 0; i < 3; i++) {
			btnCard.get(i).setToolTipText(mazzo.showFieldCards().get(i).getName() + " - "+ mazzo.showFieldCards().get(i).getPrice() +" - " + mazzo.showFieldCards().get(i).getDescription());
		}
		for (int i = 0; i < 3; i++) {
			System.out.println("p -"+mazzo.showFieldCards().get(i).getPrice());
		}
		actionBtn();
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
			roll = true;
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
			int indice = 0;
			int vita = 0;
			int soldi = 0;
			int schiaffi = 0;
			int cont1 = 0;
			int cont2 = 0;
			int cont3 = 0;
			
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
				//points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 1 punto");
				break;
			case 4:
				currentPlayer.increasePoints(2);
				//points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 2 punti");
				break;
			case 5:
				currentPlayer.increasePoints(3);
				//points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 3 punti");
				break;
			case 6:
				currentPlayer.increasePoints(4);
				//points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 4 punti");
				break;
			default:
				currentPlayer.increasePoints(0);
				break;
			}
			
			switch(cont2) {
			case 3:
				currentPlayer.increasePoints(2);
				//points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 2 punti");
				break;
			case 4:
				currentPlayer.increasePoints(3);
				//points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 3 punti");
				break;
			case 5:
				currentPlayer.increasePoints(4);
				//points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 4 punti");
				break;
			case 6:
				currentPlayer.increasePoints(5);
				//points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 5 punti");
				break;
			default:
				currentPlayer.increasePoints(0);
				break;
			}
			
			switch(cont3) {
			case 3:
				currentPlayer.increasePoints(3);
				//points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 3 punti");
				break;
			case 4:
				currentPlayer.increasePoints(4);
				//points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 4 punti");
				break;
			case 5:
				currentPlayer.increasePoints(5);
				//points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 5 punti");
				break;
			case 6:
				currentPlayer.increasePoints(6);
				//points.get(index).setText(String.valueOf(currentPlayer.getPoints()));
				Game.logger(currentPlayer.getName() + " guadagna 6 punti");
				break;
			default:
				currentPlayer.increasePoints(0);
				break;
			}
			/*controllo livelli*/
			
			if (currentPlayer.isKing()) {
				int temp = schiaffi;
				otherPlayer.forEach(p -> {
					p.takeDamages(temp);
				});
//				for (Player ciao  : players) {
//					System.out.println(ciao.getLife());
//				}
				Game.logger(currentPlayer.getName() + " da " + schiaffi + " schiaffi agli altri giocatori");
			} else {
				for (int i = 0; i < otherPlayer.size(); i++) {
					if (otherPlayer.get(i).isKing()) {
						indice = i;
						otherPlayer.get(i).takeDamages(schiaffi);
						Game.logger(otherPlayer.get(i).getName() + " prende " + schiaffi + " schiaffi da "
								+ currentPlayer.getName());
					}
				}
			}
			
			if(!currentPlayer.isKing() && schiaffi>0) {
				dmgKingX = true;
			}
			
			if(soldi != 0) {
				currentPlayer.earnMoney(soldi);
			}
			//money.get(index).setText(String.valueOf(currentPlayer.getMoney()));
			Game.logger(currentPlayer.getName() + " ha guadagnato " + soldi + " soldi");
			
			if (currentPlayer.isKing()) {
				currentPlayer.rechargeLife(0);
				//playersLife.get(index).setText(String.valueOf(currentPlayer.getLife()));
			} else {
				currentPlayer.rechargeLife(vita);
				Game.logger(currentPlayer.getName() + " ha guadagnato " + vita + " di vita");
				//playersLife.get(index).setText(String.valueOf(currentPlayer.getLife()));
			}
			
			for (int i = 0; i < players.size(); i++) {
				playersLife.get(i).setText(String.valueOf(players.get(i).getLife()));
				money.get(i).setText(String.valueOf(players.get(i).getMoney()));
				points.get(i).setText(String.valueOf(players.get(i).getPoints()));
			}
			
			Player k = players.stream().filter(p->p.isKing()).findAny().get();
			if(dmgKingX == true && k.getLife() > 0) {
				System.out.println("KL - "+k.getLife());
				dmgKing();
			}
			
			for (int i = 0; i < players.size(); i++) {
				playersLife.get(i).setText(String.valueOf(players.get(i).getLife()));
				if(players.get(i).getLife() <= 0) {
					morte(i);
				}
				money.get(i).setText(String.valueOf(players.get(i).getMoney()));
				points.get(i).setText(String.valueOf(players.get(i).getPoints()));
			}
			
			endDice = true;
			canEndTurn = true;
			dmgKingX = false;
		}
	}

	public static void fineTurno() {
		if(canEndTurn == false) {
			Game.logger("CONFERMARE LANCIO DADI");
		} else {
			roll = false;
			System.out.println(index);
			Game.logger(currentPlayer.getName()+" FINISCE IL TURNO");
			dices.forEach(d->d.setEnabled(true));
			index++;
			if(index>=players.size()) {
				index = 0;
			}
			System.out.println(index);
			currentPlayer = players.get(index);
			if(currentPlayer.isKing()) {
				currentPlayer.increasePoints(2);
				points.get(index).setText(String.valueOf(players.get(index).getPoints()));
			}
			System.out.println(currentPlayer.getName()+" - "+currentPlayer.getLife()+ " - "+currentPlayer.getMoney()+ " - "+currentPlayer.getPoints());
			otherPlayer.clear();
			for (int i = 0; i < players.size(); i++) {
				if (players.get(i) != currentPlayer) {
					System.out.println(i);
					otherPlayer.add(players.get(i));
				}
			}
			//otherPlayer = players.stream().filter(p->!p.equals(currentPlayer)).collect(Collectors.toList());
			Game.clearLog();
			Game.logger(currentPlayer.getName() + " INIZIO TURNO");
			endDice = false;
			canEndTurn = false;
			lanci = 0;
			btnCard.forEach(c -> c.setEnabled(false));
			players.forEach(p->{
				if(p.getPoints()>=reachPoint || players.size() == 1) {
					vittoria(currentPlayer);
				}
			});
		}
	}
	
	/*Pannello per la vittoria di un giocatore*/
	private static void vittoria(Player vincitore) {
		Object[] options = { "OK" };
		  int choice = JOptionPane.showOptionDialog(Game.getFrame(), 
		      "Il giocatore "+ vincitore.getName() + " è il vero King di Forlì!", 
		      "Complimenti", 
		      JOptionPane.YES_NO_OPTION, 
		      JOptionPane.QUESTION_MESSAGE, 
		      null, 
		      options, 
		      options[0]);

		  // interpret the user's choice
		  if (choice == JOptionPane.YES_OPTION)
		  {
			  System.exit(0);
		  }
	}



	/*fine turno*/
	
	//creazione di player con le info della view
	public static void createPlayers(ArrayList<String> names, int life, int cash) {
		names.forEach(n ->players.add(new PlayerImpl(n,life,cash)));
		tmpPlayers.addAll(players);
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
		players.get(k).increasePoints(1);
		currentPlayer = players.get(k);
		//otherPlayer = players.stream().filter(p->!p.isKing()).collect(Collectors.toList());
		for (int i = 0; i < players.size(); i++) {
			if (players.get(i).isKing() == false) {
				System.out.println(i);
				otherPlayer.add(players.get(i));
			}
		}
		for (int i = 0; i < players.size(); i++) {
			playersLife.get(i).setText(String.valueOf(players.get(i).getLife()));
			money.get(i).setText(String.valueOf(players.get(i).getMoney()));
			points.get(i).setText(String.valueOf(players.get(i).getPoints()));
		}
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

	public static void dmgKing() throws IllegalStateException
	{
	  // display the showOptionDialog
	  Object[] options = { "Si", "No" };
	  int choice = JOptionPane.showOptionDialog(Game.getFrame(), 
	      "Vuoi uscire da Forlì?", 
	      "?", 
	      JOptionPane.YES_NO_OPTION, 
	      JOptionPane.QUESTION_MESSAGE, 
	      null, 
	      options, 
	      options[0]);

	  // interpret the user's choice
	  if (choice == JOptionPane.YES_OPTION)
	  {
		  players.forEach(p->{
			  if(p.isKing()) {
				  p.changeRule();
			  }
		  });
		  currentPlayer.changeRule();
		  currentPlayer.increasePoints(1);
		  btnCrown.forEach(b->b.setIcon(null));
		  System.out.println(String.valueOf(players.indexOf(currentPlayer)));
		  btnCrown.get(players.indexOf(currentPlayer)).setIcon(new ImageIcon(Game.class.getResource("/res/corona-png.png")));
		  for (int i = 0; i < players.size(); i++) {
				playersLife.get(i).setText(String.valueOf(players.get(i).getLife()));
				money.get(i).setText(String.valueOf(players.get(i).getMoney()));
				points.get(i).setText(String.valueOf(players.get(i).getPoints()));
		  }
	  }
	}



	public static void canBuyCard() {
		indiceCarte = 0;
		mazzo.showFieldCards().forEach(c->{
			System.out.println("p "+currentPlayer.getMoney()+" - c " + c.getPrice());
			if(currentPlayer.getMoneyAndDiscount() >= c.getPrice()) {
				System.out.println("p "+currentPlayer.getMoney()+" - c " + c.getPrice());
				btnCard.get(indiceCarte).setEnabled(true);
			}
			indiceCarte++;
		});
		indiceCarte = 0;
	}
	
	public static void actionBtn() {
		btnCard.forEach(c -> {
			c.addActionListener(e-> {
				if (mazzo.showFieldCards().get(btnCard.indexOf(c)).isSingleUse()) {
					mazzo.showFieldCards().get(btnCard.indexOf(c)).activeCard(currentPlayer, otherPlayer);
					Game.logger(currentPlayer.getName() + " usa "+ mazzo.showFieldCards().get(btnCard.indexOf(c)).getName());
					Game.logger(mazzo.showFieldCards().get(btnCard.indexOf(c)).getDescription());
					currentPlayer.loseMoney(mazzo.showFieldCards().get(btnCard.indexOf(c)).getPrice());
					System.out.println("attivata carta " + btnCard.indexOf(c) + " da " + currentPlayer.getName());
					mazzo.showFieldCards().remove(btnCard.indexOf(c));
					mazzo.addCard(btnCard.indexOf(c));
					Game.logger("Aggiunta al campo carta " + mazzo.showFieldCards().get(btnCard.indexOf(c)).getName()
							+ " - costo " + mazzo.showFieldCards().get(btnCard.indexOf(c)).getPrice());
					c.setToolTipText(mazzo.showFieldCards().get(btnCard.indexOf(c)).getName() + " - "
							+ mazzo.showFieldCards().get(btnCard.indexOf(c)).getPrice() + " - "
							+ mazzo.showFieldCards().get(btnCard.indexOf(c)).getDescription());
					btnCard.forEach(b -> {
						if (mazzo.showFieldCards().get(btnCard.indexOf(b)).getPrice() > currentPlayer.getMoney()) {
							b.setEnabled(false);
						}
					});
					Random icon = new Random();
					int nomeIcona = icon.nextInt(18) + 31;
					c.setIcon(new ImageIcon(Game.class.getResource("/res/" + String.valueOf(nomeIcona) + ".png")));
					for (int i = 0; i < players.size(); i++) {
						playersLife.get(i).setText(String.valueOf(players.get(i).getLife()));
						if (players.get(i).getLife() <= 0) {
							morte(i);
						}
						money.get(i).setText(String.valueOf(players.get(i).getMoney()));
						points.get(i).setText(String.valueOf(players.get(i).getPoints()));
					}
				}else {
					currentPlayer.pickCard(mazzo.showFieldCards().get(btnCard.indexOf(c)), otherPlayer);
					Game.logger(currentPlayer.getName() + " usa "+ mazzo.showFieldCards().get(btnCard.indexOf(c)).getName());
					comboEquip.get(players.indexOf(currentPlayer)).addItem(mazzo.showFieldCards().get(btnCard.indexOf(c)).getName());
					mazzo.showFieldCards().remove(btnCard.indexOf(c));
					mazzo.addCard(btnCard.indexOf(c));
					Game.logger("Aggiunta al campo carta " + mazzo.showFieldCards().get(btnCard.indexOf(c)).getName()
							+ " - costo " + mazzo.showFieldCards().get(btnCard.indexOf(c)).getPrice());
					c.setToolTipText(mazzo.showFieldCards().get(btnCard.indexOf(c)).getName() + " - "
							+ mazzo.showFieldCards().get(btnCard.indexOf(c)).getPrice() + " - "
							+ mazzo.showFieldCards().get(btnCard.indexOf(c)).getDescription());
					btnCard.forEach(b -> {
						if (mazzo.showFieldCards().get(btnCard.indexOf(b)).getPrice() > currentPlayer.getMoney()) {
							b.setEnabled(false);
						}
					});
					Random icon = new Random();
					int nomeIcona = icon.nextInt(18) + 31;
					c.setIcon(new ImageIcon(Game.class.getResource("/res/" + String.valueOf(nomeIcona) + ".png")));
					for (int i = 0; i < players.size(); i++) {
						playersLife.get(i).setText(String.valueOf(players.get(i).getLife()));
						money.get(i).setText(String.valueOf(players.get(i).getMoney()));
						points.get(i).setText(String.valueOf(players.get(i).getPoints()));
				  }
				}
			});
		});
		mazzo.showFieldCards().forEach(b -> System.out.println(b.getPrice() +"  " + b.getName()));
	}

	private static void morte(int i) {
		if(i <= index) {
			index--;
		}
		Game.logger(players.get(i).getName() + " è morto!");
		int dead = tmpPlayers.indexOf(players.get(i));
		players.remove(i);
		btnCrown.remove(i);
		money.remove(i);
		playersLife.remove(i);
		points.remove(i);	
		currentPlayer.changeRule();
		btnCrown.get(players.indexOf(currentPlayer)).setIcon(new ImageIcon(Game.class.getResource("/res/corona-png.png")));
		Game.logger("dead "+ dead);
		Game.dead(dead);
	}
	
	

}
