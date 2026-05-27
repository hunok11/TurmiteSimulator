import logic.RuleManager;
import logic.SimulationEngine;
import model.*;
import org.junit.jupiter.api.Test;
import java.awt.Color;

import static org.junit.jupiter.api.Assertions.*;

public class Tests {


    //1. TESZT: A Turmite mozgásának és fordulásának ellenőrzése.
    //Ellenőrizzük, hogy ha Észak felé néz és Jobbra fordul, akkor Kelet lesz-e,és hogy a koordináták megfelelően változnak-e.
    @Test
    void testTurmiteMovement() {
        Turmite t = new Turmite(10, 10);

        t.setDir(Direction.NORTH);

        t.setDir(t.getDir().turn(TurnType.RIGHT));
        assertEquals(Direction.EAST, t.getDir(), "A hangyának Keletre kéne néznie fordulás után.");

        t.moveForward();

        assertEquals(11, t.getX(), "X koordinátának nőnie kellett volna.");
        assertEquals(10, t.getY(), "Y koordinátának változatlanul kellett maradnia.");
    }


    //2. TESZT: A Szabálykezelő (RuleManager) működése.
    //Ellenőrizzük, hogy ha hozzáadunk egy szabályt, azt vissza tudjuk-e kérni a szín és állapot alapján.
    @Test
    void testRuleManager() {
        RuleManager rm = new RuleManager();

        Rule rule = new Rule(Color.WHITE, 0, Color.RED, TurnType.RIGHT, 1);
        rm.addRule(rule);

        Rule retrievedRule = rm.getRule(Color.WHITE, 0);

        assertNotNull(retrievedRule, "A szabálynak léteznie kellene.");
        assertEquals(Color.RED, retrievedRule.getNewColor(), "A kimeneti színnek Pirosnak kell lennie.");
        assertEquals(1, retrievedRule.getNextState(), "A következő állapotnak 1-nek kell lennie.");
    }


    //3. TESZT: Teljes szimulációs lépés (Engine teszt).
    //Ez egy integrációs teszt: megnézzük, hogy a Grid, a Turmite és a RuleManager együttműködése helyes-e egy lépés során.
    @Test
    void testSimulationStep() {
        Grid grid = new Grid(20, 20);
        Turmite turmite = new Turmite(10, 10);

        RuleManager rm = new RuleManager();
        grid.setColor(10, 10, Color.WHITE);
        turmite.setDir(Direction.NORTH);

        rm.addRule(new Rule(Color.WHITE, 0, Color.BLACK, TurnType.RIGHT, 0));

        SimulationEngine engine = new SimulationEngine(grid, turmite, rm);

        engine.step();

        assertEquals(Color.BLACK, grid.getColor(10, 10), "A cellát át kellett volna festeni Feketére.");

        assertEquals(Direction.EAST, turmite.getDir(), "A hangyának el kellett volna fordulnia Keletre.");

        assertEquals(11, turmite.getX(), "X koordináta hibás.");
        assertEquals(10, turmite.getY(), "Y koordináta hibás.");
    }
    // --- 1. RÖVID TESZT: Grid határok ellenőrzése ---
    // Ellenőrizzük, hogy a rács helyesen kezeli-e a hat
    @Test
    void testGridBoundaries() {
        Grid grid = new Grid(10, 10);

        assertTrue(grid.isValidPosition(0, 0), "A (0,0) koordinátának érvényesnek kell lennie.");
        assertTrue(grid.isValidPosition(9, 9), "A (9,9) koordinátának érvényesnek kell lennie.");

        assertFalse(grid.isValidPosition(-1, 0), "A negatív X koordináta nem lehet érvényes.");
        assertFalse(grid.isValidPosition(0, -1), "A negatív Y koordináta nem lehet érvényes.");
        assertFalse(grid.isValidPosition(10, 10), "A mérettel megegyező koordináta már érvénytelen (0-tól indexelünk).");
    }

    // --- 2. RÖVID TESZT: Grid színezés ---
    // Megnézzük, hogy amit befestünk, azt helyesen olvassuk-e vissza.
    @Test
    void testGridColoring() {
        Grid grid = new Grid(5, 5);
        grid.setColor(2, 2, Color.BLUE);

        assertEquals(Color.BLUE, grid.getColor(2, 2), "A beállított színnek Kéknek kell lennie.");
    }

    // --- 3. RÖVID TESZT: Irányok - Balra fordulás ---
    // Ellenőrizzük a Direction enum logikáját (Észak -> Nyugat).
    @Test
    void testTurnLeft() {
        Direction startDir = Direction.NORTH;
        Direction newDir = startDir.turn(TurnType.LEFT);

        assertEquals(Direction.WEST, newDir, "Északból balra fordulva Nyugatnak kell lennie.");
    }

    // --- 4. RÖVID TESZT: - Megfordulás (U-Turn) ---
    // Ellenőrizzük, hogy a 180 fokos fordulat működik-e.
    @Test
    void testUTurn() {
        Direction startDir = Direction.EAST;
        Direction newDir = startDir.turn(TurnType.U_TURN);

        assertEquals(Direction.WEST, newDir, "Keletből megfordulva Nyugatnak kell lennie.");
    }

    // --- 5. RÖVID TESZT: RuleManager törlése ---
    // Fontos a "Reset" gombhoz: ellenőrizzük, hogy a clear() tényleg töröl.
    @Test
    void testRuleManagerClear() {
        RuleManager rm = new RuleManager();
        rm.addRule(new Rule(Color.WHITE, 0, Color.RED, TurnType.RIGHT, 0));

        assertFalse(rm.getAllRules().isEmpty(), "Hozzáadás után nem lehet üres.");

        rm.getAllRules().clear();

        assertTrue(rm.getAllRules().isEmpty(), "Clear után üresnek kell lennie.");
    }

    // --- 6. RÖVID TESZT: Turmite állapotváltás ---
    // Ellenőrizzük, hogy a hangya állapota (state) manuálisan állítható-e.
    @Test
    void testTurmiteStateChange() {
        Turmite t = new Turmite(0, 0);
        assertEquals(0, t.getState(), "Kezdetben 0-nak kell lennie.");

        t.setState(5);
        assertEquals(5, t.getState(), "Az állapotnak 5-re kellett változnia.");
    }

    // --- 7. RÖVID TESZT: Turmite teleportálás (Setterek) ---
    // Ellenőrizzük, hogy a setX és setY működik-e (pl. resetelésnél kell).
    @Test
    void testTurmiteTeleport() {
        Turmite t = new Turmite(0, 0);
        t.setX(50);
        t.setY(100);

        assertEquals(50, t.getX());
        assertEquals(100, t.getY());
    }
}