package model.tests;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.List;

import model.player.Bonus;
import model.player.BonusImpl;

public class TestBonus {
    
    @org.junit.Test
    public void testBasic() {
        Bonus b1 = new BonusImpl();
        Bonus b2 = new BonusImpl();
        Bonus b3 = new BonusImpl();
        
        List<Bonus> bonus = Arrays.asList(b1, b2, b3);
        
        bonus.forEach(b ->assertEquals(b.getBonusLife(), 0));
        bonus.forEach(b ->assertEquals(b.getArmor(), 0));
        bonus.forEach(b ->assertEquals(b.getBonusCash(), 0));
        bonus.forEach(b ->assertEquals(b.getBonusPoints(), 0));
        bonus.forEach(b ->assertEquals(b.getCashSale(), 0));
        bonus.forEach(b ->assertEquals(b.getBonusDamages(), 0));
    }
    
    @org.junit.Test
    public void testSetting() {
        Bonus b1 = new BonusImpl();
        Bonus b2 = new BonusImpl();
        Bonus b3 = new BonusImpl();
        
        b1.setBonusLife(1);
        b2.setArmor(2);
        b3.setBonusCash(1);
        b1.setBonusPoints(1);
        b2.setCashSale(1);
        b3.setBonusDamages(3);
        
        
        assertEquals(b1.getBonusLife(), 1);
        assertEquals(b2.getArmor(), 2);
        assertEquals(b3.getBonusCash(), 1);
        assertEquals(b1.getBonusPoints(), 1);
        assertEquals(b2.getCashSale(), 1);
        assertEquals(b3.getBonusDamages(), 3);   
    }
}
