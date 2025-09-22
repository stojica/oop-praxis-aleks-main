package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import vorlage.Einheit;
import vorlage.Goblin;
import vorlage.Kampf;
import vorlage.Mensch;
import vorlage.Ork;
import vorlage.Schaf;
import vorlage.Zwerg;

class KampfTest {

	@Test
	@DisplayName("""
			Testet, ob nach der Erzeugung eines Kampf-Objektes die
			Einheiten absteigend nach der Initiative sortiert sind
			""")
	void test_sortierung() {
		Kampf k = new Kampf(20);
		Einheit[] result = k.getEinheiten();
		for(int i = 1;i < result.length;i++) {
			assertTrue(result[i-1].getInitiative() >= result[i].getInitiative());
		}
	}
	
	@Test
	@DisplayName("""
			Testet, ob die Logik der Kampsimulation korrekt
			implementiert wurde
			""")
	void test_kampfsimulation() {
		Einheit[] einheiten = new Einheit[10];
		einheiten[0] = new Zwerg();
		einheiten[1] = new Goblin();
		einheiten[2] = new Goblin();
		einheiten[3] = new Zwerg();
		einheiten[4] = new Mensch();
		einheiten[5] = new Zwerg();
		einheiten[6] = new Schaf();
		einheiten[7] = new Ork();
		einheiten[8] = new Mensch();
		einheiten[9] = new Ork();
		
		Kampf kampf = new Kampf(einheiten);
		kampf.kaempfen();
		Einheit[] result = kampf.getEinheiten();
		for(int i = 0; i< result.length;i++) {
			switch(i) {
			case 0 -> {
				assertTrue(result[i].lebtNoch());
				assertEquals(12, result[i].getLebenspunkte());
			}
			case 5 -> {
				assertTrue(result[i].lebtNoch());
				assertEquals(8, result[i].getLebenspunkte());
			}
			case 8 -> {
				assertTrue(result[i].lebtNoch());
				assertEquals(13, result[i].getLebenspunkte());
			}
			default -> {
				assertFalse(result[i].lebtNoch());
			}
			}
		}
	}

}
