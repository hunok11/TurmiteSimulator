package logic;

import model.Rule;
import model.TurnType;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

public class RuleManager {
    private Map<String, Rule> rules;

    public RuleManager() {
        this.rules = new HashMap<>();
    }

    public void addRule(Rule rule) {
        rules.put(rule.getKey(), rule);
    }

    public Rule getRule(Color color, int state) {
        String key = color.getRGB() + "_" + state;
        return rules.get(key);
    }
    // Előre definiált szabályok betöltése
    public void loadPreset(String presetName) {
        // TODO: Switch-case alapján előre definiált szabályok betöltése
        rules.clear();
        switch (presetName){
            case "Langton's Ant":
                rules.clear();
                addRule(new Rule(Color.WHITE, 0, Color.BLACK, TurnType.RIGHT, 0));
                addRule(new Rule(Color.BLACK, 0, Color.WHITE, TurnType.LEFT, 0));
                break;
            case "Spiral":
                rules.clear();
                addRule(new Rule(Color.WHITE, 0, Color.BLUE, TurnType.LEFT, 0));
                addRule(new Rule(Color.BLUE, 0, Color.RED, TurnType.LEFT, 0));
                addRule(new Rule(Color.RED, 0, Color.GREEN, TurnType.RIGHT, 0));
                addRule(new Rule(Color.GREEN, 0, Color.WHITE, TurnType.RIGHT, 0));
                break;
            case "ROCKETS":
                rules.clear();
                addRule(new Rule(Color.WHITE, 0, Color.RED, TurnType.RIGHT, 1));
                addRule(new Rule(Color.RED, 0, Color.WHITE, TurnType.LEFT, 1));
                addRule(new Rule(Color.WHITE, 1, Color.RED, TurnType.RIGHT, 1));
                addRule(new Rule(Color.RED, 1, Color.WHITE, TurnType.RIGHT, 0));
                break;
            case "Red cristal":
                rules.clear();
                addRule(new Rule(Color.WHITE, 0, Color.RED, TurnType.RIGHT, 1));
                addRule(new Rule(Color.RED, 0, Color.WHITE, TurnType.RIGHT, 1));
                addRule(new Rule(Color.WHITE, 1, Color.RED, TurnType.RIGHT, 1));
                addRule(new Rule(Color.RED, 1, Color.WHITE, TurnType.LEFT, 0));
                addRule(new Rule(Color.BLACK, 0, Color.WHITE, TurnType.STRAIGHT, 0));
                addRule(new Rule(Color.BLUE, 0, Color.WHITE, TurnType.STRAIGHT, 0));
                addRule(new Rule(Color.GREEN, 0, Color.WHITE, TurnType.STRAIGHT, 0));
                addRule(new Rule(Color.BLACK, 1, Color.WHITE, TurnType.STRAIGHT, 0));
                break;
            case "Saját minta":
                // Itt definiálunk egyéni mintát
                rules.clear();
                break;
        }

    }
    // Visszaadja az összes szabályt
    public Map<String, Rule> getAllRules() {
        return rules;
    }
}
