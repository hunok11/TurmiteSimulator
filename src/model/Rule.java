package model;

import java.awt.Color;
import java.io.Serializable;

// Serializable a könnyebb mentés érdekében (opcionális, ha JSON-t használsz)
public class Rule implements Serializable {
    private Color oldColor;
    private int currentState;

    private Color newColor;
    private TurnType turn;
    private int nextState;

    public Rule(Color oldColor, int currentState, Color newColor, TurnType turn, int nextState) {
        this.oldColor = oldColor;
        this.currentState = currentState;
        this.newColor = newColor;
        this.turn = turn;
        this.nextState = nextState;
    }
    // Visszaad egy szép szöveget, pl: "Fehér/0 -> Piros/JOBBRA/1"
    public String toString() {
        return String.format("Szín: %s, Áll: %d  --->  ÚjSzín: %s, Fordul: %s, ÚjÁll: %d",
                colorToString(oldColor), currentState,
                colorToString(newColor), turn, nextState);
    }

    // Segédmetódus a szín nevének kiírásához (mert a Java csak számokat írna)
    private String colorToString(Color c) {
        if (c.equals(Color.WHITE)) return "Fehér";
        if (c.equals(Color.BLACK)) return "Fekete";
        if (c.equals(Color.RED)) return "Piros";
        if (c.equals(Color.BLUE)) return "Kék";
        if (c.equals(Color.GREEN)) return "Zöld";
        return "Egyéb";
    }

    // Getters and Setters...

    public Color getOldColor() {
        return oldColor;
    }

    public int getCurrentState() {
        return currentState;
    }

    public Color getNewColor() {
        return newColor;
    }

    public void setNextState(int nextState) {
        this.nextState = nextState;
    }

    public void setTurn(TurnType turn) {
        this.turn = turn;
    }

    public void setNewColor(Color newColor) {
        this.newColor = newColor;
    }

    public void setCurrentState(int currentState) {
        this.currentState = currentState;
    }

    public void setOldColor(Color oldColor) {
        this.oldColor = oldColor;
    }

    public TurnType getTurn() {
        return turn;
    }

    public int getNextState() {
        return nextState;
    }

    // Egyedi azonosító generálása a kereséshez (HashMap kulcsnak)
    public String getKey() {
        return oldColor.getRGB() + "_" + currentState;
    }
}
