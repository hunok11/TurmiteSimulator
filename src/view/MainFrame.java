package view;

import logic.RuleManager;
import logic.SimulationEngine;
import model.Grid;
import model.Turmite;
import model.Direction;
import persistence.FileManager;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;

public class MainFrame extends JFrame {

    // --- ADATTAGOK ---
    private SimulationPanel simPanel;
    private SimulationEngine engine;
    private RuleManager ruleManager;
    private Timer timer;
    private FileManager fileManager;

    private Grid grid;
    private Turmite turmite;

    private JComboBox<String> patternBox;

    // --- KONSTRUKTOR ---
    public MainFrame() {
        setTitle("Turmite Simulator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());
        // 1. Adatok és logika betöltése
        initData();
        // 2. Grafikus felület felépítése
        initGUI();
        // 3. Menü felépítése
        initMenu();
        // 4. Megjelenítés
        setVisible(true);
    }

    // --- INICIALIZÁLÁS (Privát segédmetódusok) ---

    // Adatok és logika inicializálása
    private void initData() {
        grid = new Grid(80, 50);
        turmite = new Turmite(40, 25);

        fileManager = new FileManager();
        ruleManager = new RuleManager();
        ruleManager.loadPreset("Langton's Ant");

        engine = new SimulationEngine(grid, turmite, ruleManager);

        timer = new Timer(1, e -> {
            engine.step();
            simPanel.refresh();
        });
    }
    // Grafikus felület összeállítása
    private void initGUI() {
        simPanel = new SimulationPanel(grid, turmite);
        add(simPanel, BorderLayout.CENTER);

        JPanel controlPanel = createControlPanel();
        add(controlPanel, BorderLayout.NORTH);
    }
    // Vezérlő panel létrehozása
    private JPanel createControlPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.LIGHT_GRAY);

        JButton startBtn = new JButton("Start");
        JButton stopBtn = new JButton("Stop");
        JButton stepBtn = new JButton("Lépés");
        JButton addRuleBtn = new JButton("Szabály hozzáadása");

        String[] patterns = {"Langton's Ant", "Spiral", "ROCKETS","Red cristal","Saját minta"};
        patternBox = new JComboBox<>(patterns);

        panel.add(new JLabel("Minta:"));
        panel.add(patternBox);
        panel.add(addRuleBtn);
        panel.add(startBtn);
        panel.add(stopBtn);
        panel.add(stepBtn);

        addRuleBtn.addActionListener(e -> showAddRuleDialog());
        startBtn.addActionListener(e -> startSimulation());
        stopBtn.addActionListener(e -> stopSimulation());
        stepBtn.addActionListener(e -> stepSimulation());

        patternBox.addActionListener(e -> loadSelectedPattern());

        return panel;
    }
    // Menü inicializálása
    private void initMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("Fájl");
        JMenuItem newItem = new JMenuItem("Új szimuláció");
        JMenuItem openItem = new JMenuItem("Megnyitás");
        JMenuItem saveItem = new JMenuItem("Mentés");
        JMenuItem exitItem = new JMenuItem("Kilépés");

        newItem.addActionListener(e -> resetSimulation());
        saveItem.addActionListener(e -> handleSave());
        openItem.addActionListener(e -> handleLoad());
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(newItem);
        fileMenu.addSeparator();
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu settingsMenu = new JMenu("Beállítások");
        JMenuItem sizeItem = new JMenuItem("Rács mérete");
        JMenuItem rulesItem = new JMenuItem("Szabályok szerkesztése");

        sizeItem.addActionListener(e -> askNewGridSize());
        rulesItem.addActionListener(e -> showRuleEditorWindow());

        settingsMenu.add(sizeItem);
        settingsMenu.add(rulesItem);

        JMenu simMenu = new JMenu("Szimuláció");
        JMenuItem startItem = new JMenuItem("Indítás");
        JMenuItem pauseItem = new JMenuItem("Szünet");
        JMenuItem stepItem = new JMenuItem("Lépés");
        JMenuItem resetItem = new JMenuItem("Alaphelyzet");

        startItem.addActionListener(e -> startSimulation());
        pauseItem.addActionListener(e -> stopSimulation());
        stepItem.addActionListener(e -> stepSimulation());
        resetItem.addActionListener(e -> resetSimulation());

        simMenu.add(startItem);
        simMenu.add(pauseItem);
        simMenu.add(stepItem);
        simMenu.addSeparator();
        simMenu.add(resetItem);

        menuBar.add(fileMenu);
        menuBar.add(settingsMenu);
        menuBar.add(simMenu);
        setJMenuBar(menuBar);
    }

    // --- VEZÉRLŐ LOGIKA (Action Methods) ---
    // Ezeket hívják a gombok és a menük is. Így nincs kódismétlés.
    // Szimuláció indítása
    private void startSimulation() {
        timer.start();
    }
    // Szimuláció megállítása
    private void stopSimulation() {
        timer.stop();
    }
    // Egy lépés végrehajtása
    private void stepSimulation() {
        engine.step();
        simPanel.refresh();
    }
    // Kiválasztott minta betöltése
    private void loadSelectedPattern() {
        String selected = (String) patternBox.getSelectedItem();
        if (selected != null) {
            ruleManager.loadPreset(selected);
            resetSimulation();
            System.out.println("Minta váltva: " + selected);
        }
    }
    // Szimuláció alaphelyzetbe állítása
    private void resetSimulation() {
        timer.stop();
        for(int x=0; x<grid.getWidth(); x++) {
            for(int y=0; y<grid.getHeight(); y++) {
                grid.setColor(x, y, Color.WHITE);
            }
        }

        turmite.setX(grid.getWidth() / 2);
        turmite.setY(grid.getHeight() / 2);
        turmite.setDir(Direction.NORTH);
        turmite.setState(0);

        simPanel.refresh();
    }

    // --- FÁJLKEZELÉS ---
    // Szabályok mentése JSON fájlba
    private void handleSave() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("JSON fájlok", "json"));

        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".json")) {
                file = new File(file.getAbsolutePath() + ".json");
            }
            try {
                fileManager.saveRulesToJson(ruleManager, file);
                JOptionPane.showMessageDialog(this, "Sikeres mentés!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Hiba mentés közben: " + ex.getMessage());
            }
        }
    }
    // Szabályok betöltése JSON fájlból
    private void handleLoad() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("JSON fájlok", "json"));

        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                fileManager.loadRulesFromJson(ruleManager ,file);
                resetSimulation();
                JOptionPane.showMessageDialog(this, "Szabályok betöltve!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Hiba megnyitás közben: " + ex.getMessage());
            }
        }
    }

    // --- EGYÉB SEGÉDFÜGGVÉNYEK ---
    // Rács méretének bekérése és alkalmazása
    private void askNewGridSize() {
        String result = JOptionPane.showInputDialog(this, "Add meg az új méretet (5-200):", "Rács átméretezése", JOptionPane.QUESTION_MESSAGE);
        try {
            if (result != null) {
                int newSize = Integer.parseInt(result);
                if (newSize > 5 && newSize <= 200) {
                    applyNewGridSize(newSize);
                } else {
                    JOptionPane.showMessageDialog(this, "Kérlek 5 és 200 közötti számot adj meg!");
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ez nem egy érvényes szám!");
        }
    }
    // Új rácsméret alkalmazása
    private void applyNewGridSize(int newSize) {
        timer.stop();
        grid = new Grid(newSize, newSize);
        turmite = new Turmite(newSize / 2, newSize / 2);

        engine = new SimulationEngine(grid, turmite, ruleManager);

        remove(simPanel);
        simPanel = new SimulationPanel(grid, turmite);
        add(simPanel, BorderLayout.CENTER);

        revalidate();
        simPanel.refresh();
        JOptionPane.showMessageDialog(this, "Rács átméretezve: " + newSize + "x" + newSize);
    }
    // Új szabály hozzáadását kezelő ablak
    private void showAddRuleDialog() {
        Color[] colors = {Color.WHITE, Color.BLACK, Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.CYAN, Color.MAGENTA};
        String[] colorNames = {"Fehér", "Fekete", "Piros", "Kék", "Zöld", "Sárga", "Cián", "Lila"};

        JComboBox<String> oldColorBox = new JComboBox<>(colorNames);
        JComboBox<String> newColorBox = new JComboBox<>(colorNames);

        JComboBox<model.TurnType> turnBox = new JComboBox<>(model.TurnType.values());

        JSpinner oldStateSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        JSpinner newStateSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.add(new JLabel("Ha a mező színe:"));
        panel.add(oldColorBox);
        panel.add(new JLabel("És az állapot:"));
        panel.add(oldStateSpinner);
        panel.add(new JLabel("Akkor fesse át erre:"));
        panel.add(newColorBox);
        panel.add(new JLabel("Forduljon erre:"));
        panel.add(turnBox);
        panel.add(new JLabel("Új állapot legyen:"));
        panel.add(newStateSpinner);

        int result = JOptionPane.showConfirmDialog(this, panel, "Új szabály hozzáadása", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                Color oldColor = colors[oldColorBox.getSelectedIndex()];
                Color newColor = colors[newColorBox.getSelectedIndex()];
                int oldState = (int) oldStateSpinner.getValue();
                int newState = (int) newStateSpinner.getValue();
                model.TurnType turn = (model.TurnType) turnBox.getSelectedItem();

                model.Rule newRule = new model.Rule(oldColor, oldState, newColor, turn, newState);
                ruleManager.addRule(newRule);

                JOptionPane.showMessageDialog(this, "Szabály sikeresen hozzáadva!");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Hiba a szabály hozzáadásakor: " + ex.getMessage());
            }
        }
    }
    // Szabályok szerkesztését kezelő ablak
    private void showRuleEditorWindow() {
        JDialog editorDialog = new JDialog(this, "Szabályok szerkesztése", true);
        editorDialog.setSize(600, 400);
        editorDialog.setLayout(new BorderLayout());

        DefaultListModel<model.Rule> listModel = new DefaultListModel<>();

        if (ruleManager.getAllRules() != null) {
            for (model.Rule r : ruleManager.getAllRules().values()) {
                listModel.addElement(r);
            }
        }

        JList<model.Rule> ruleList = new JList<>(listModel);
        editorDialog.add(new JScrollPane(ruleList), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton addBtn = new JButton("Új szabály");
        JButton removeBtn = new JButton("Kijelölt törlése");
        JButton closeBtn = new JButton("Bezárás");

        addBtn.addActionListener(e -> {
            showAddRuleDialog();

            listModel.clear();
            for (model.Rule r : ruleManager.getAllRules().values()) {
                listModel.addElement(r);
            }
        });

        removeBtn.addActionListener(e -> {
            model.Rule selected = ruleList.getSelectedValue();
            if (selected != null) {
                ruleManager.getAllRules().remove(selected.getKey());
                listModel.removeElement(selected);
            } else {
                JOptionPane.showMessageDialog(editorDialog, "Válassz ki egy szabályt!");
            }
        });

        closeBtn.addActionListener(e -> editorDialog.dispose());

        btnPanel.add(addBtn);
        btnPanel.add(removeBtn);
        btnPanel.add(closeBtn);
        editorDialog.add(btnPanel, BorderLayout.SOUTH);

        editorDialog.setLocationRelativeTo(this);
        editorDialog.setVisible(true);
    }
}