// File: BankGUI.java
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class BankGUI extends JFrame {
    private JTextArea outputArea;
    private JTextField numCustomersField;
    private JTextField minArrivalField;
    private JTextField maxArrivalField;
    private JTextField minServiceField;
    private JTextField maxServiceField;
    private JButton runButton;
    private JButton resetButton;

    public BankGUI() {
        setTitle("Interactive Bank Queue Simulation (1 Server) - Group Project");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window on screen
        
        // Define Custom Palette (Modern Dark Theme)
        Color bgColor = new Color(28, 28, 30);
        Color sidePanelColor = new Color(38, 38, 41);
        Color cardColor = new Color(44, 44, 48);
        Color textColor = new Color(240, 240, 245);
        Color accentColor = new Color(10, 132, 255); // SF Blue
        Color inputBg = new Color(54, 54, 58);
        Color borderCol = new Color(72, 72, 74);

        // Root panel layout
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(bgColor);
        setContentPane(mainContainer);

        // Sidebar Panel (West)
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(sidePanelColor);
        sidebar.setPreferredSize(new Dimension(340, 700));
        sidebar.setBorder(new EmptyBorder(15, 15, 15, 15));

        // 1. Story Card
        JPanel storyCard = new JPanel(new BorderLayout());
        storyCard.setBackground(cardColor);
        storyCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(borderCol, 1, true),
                new EmptyBorder(12, 12, 12, 12)
        ));
        
        String storyHtml = "<html><body style='width: 250px; font-family: sans-serif; color: #E5E5EA;'>"
                + "<h2 style='margin-top:0; color:#0A84FF;'>Bank Queue Simulation</h2>"
                + "<p>This simulator models a <b>Single-Server (1 Server)</b> bank queue system.</p>"
                + "<p>Customer arrivals and service times are generated using continuous <b>Uniform Distributions</b>:</p>"
                + "<ul>"
                + "<li><b>Inter-Arrival Times:</b> U(min, max) minutes</li>"
                + "<li><b>Service Times:</b> U(min, max) minutes</li>"
                + "</ul>"
                + "<p style='margin-bottom:0;'>Adjust the limits below to see how arrival patterns and service speeds impact average wait times and server utilization.</p>"
                + "</body></html>";
        JLabel storyLabel = new JLabel(storyHtml);
        storyCard.add(storyLabel, BorderLayout.CENTER);
        sidebar.add(storyCard);
        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));

        // 2. Configuration Panel
        JPanel configCard = new JPanel(new GridBagLayout());
        configCard.setBackground(cardColor);
        configCard.setBorder(BorderFactory.createCompoundBorder(
                new TitledBorder(new LineBorder(borderCol, 1, true), "Simulation Parameters", 
                        TitledBorder.LEFT, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 13), accentColor),
                new EmptyBorder(10, 10, 10, 10)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 6, 6, 6);

        Font labelFont = new Font("SansSerif", Font.BOLD, 12);
        
        // Add Inputs
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblCustomers = createLabel("Total Customers:", labelFont, textColor);
        configCard.add(lblCustomers, gbc);
        gbc.gridx = 1;
        numCustomersField = createTextField("100", inputBg, textColor, borderCol);
        configCard.add(numCustomersField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblMinArrival = createLabel("Min Inter-Arrival (min):", labelFont, textColor);
        configCard.add(lblMinArrival, gbc);
        gbc.gridx = 1;
        minArrivalField = createTextField("0.5", inputBg, textColor, borderCol);
        configCard.add(minArrivalField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblMaxArrival = createLabel("Max Inter-Arrival (min):", labelFont, textColor);
        configCard.add(lblMaxArrival, gbc);
        gbc.gridx = 1;
        maxArrivalField = createTextField("3.0", inputBg, textColor, borderCol);
        configCard.add(maxArrivalField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        JLabel lblMinService = createLabel("Min Service Time (min):", labelFont, textColor);
        configCard.add(lblMinService, gbc);
        gbc.gridx = 1;
        minServiceField = createTextField("1.0", inputBg, textColor, borderCol);
        configCard.add(minServiceField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        JLabel lblMaxService = createLabel("Max Service Time (min):", labelFont, textColor);
        configCard.add(lblMaxService, gbc);
        gbc.gridx = 1;
        maxServiceField = createTextField("4.0", inputBg, textColor, borderCol);
        configCard.add(maxServiceField, gbc);

        sidebar.add(configCard);
        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));

        // 3. Actions Panel
        JPanel actionsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        actionsPanel.setBackground(sidePanelColor);
        actionsPanel.setMaximumSize(new Dimension(320, 45));

        runButton = new JButton("Run Simulation");
        runButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        runButton.setBackground(accentColor);
        runButton.setForeground(Color.WHITE);
        runButton.setFocusPainted(false);
        runButton.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        runButton.addActionListener(e -> executeSimulation());

        resetButton = new JButton("Reset");
        resetButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        resetButton.setBackground(borderCol);
        resetButton.setForeground(textColor);
        resetButton.setFocusPainted(false);
        resetButton.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        resetButton.addActionListener(e -> resetInputs());

        actionsPanel.add(resetButton);
        actionsPanel.add(runButton);

        sidebar.add(actionsPanel);
        sidebar.add(Box.createVerticalGlue());

        add(sidebar, BorderLayout.WEST);

        // Output Area Panel (Center)
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBackground(bgColor);
        outputPanel.setBorder(new EmptyBorder(15, 0, 15, 15));

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setBackground(new Color(20, 20, 22));
        outputArea.setForeground(new Color(230, 230, 235));
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        outputArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(new LineBorder(borderCol, 1, true));
        outputPanel.add(scrollPane, BorderLayout.CENTER);

        add(outputPanel, BorderLayout.CENTER);
        
        // Run once automatically at start with default values
        executeSimulation();
    }

    private JLabel createLabel(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }

    private JTextField createTextField(String text, Color bg, Color fg, Color borderCol) {
        JTextField tf = new JTextField(text, 6);
        tf.setBackground(bg);
        tf.setForeground(fg);
        tf.setCaretColor(fg);
        tf.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(borderCol, 1, true),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)
        ));
        return tf;
    }

    private void resetInputs() {
        numCustomersField.setText("100");
        minArrivalField.setText("0.5");
        maxArrivalField.setText("3.0");
        minServiceField.setText("1.0");
        maxServiceField.setText("4.0");
    }

    private void executeSimulation() {
        int numCustomers;
        double minArrival, maxArrival, minService, maxService;

        try {
            numCustomers = Integer.parseInt(numCustomersField.getText().trim());
            minArrival = Double.parseDouble(minArrivalField.getText().trim());
            maxArrival = Double.parseDouble(maxArrivalField.getText().trim());
            minService = Double.parseDouble(minServiceField.getText().trim());
            maxService = Double.parseDouble(maxServiceField.getText().trim());

            if (numCustomers <= 0 || minArrival <= 0 || maxArrival <= 0 || minService <= 0 || maxService <= 0) {
                throw new IllegalArgumentException("All values must be positive and non-zero.");
            }
            if (minArrival >= maxArrival) {
                throw new IllegalArgumentException("Min Inter-Arrival time must be less than Max Inter-Arrival time.");
            }
            if (minService >= maxService) {
                throw new IllegalArgumentException("Min Service time must be less than Max Service time.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Please enter valid numeric values for all parameters.", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, 
                e.getMessage(), 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        SimulationEngine engine = new SimulationEngine(numCustomers, minArrival, maxArrival, minService, maxService);
        engine.run();

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("=========================================================================================\n"));
        sb.append(String.format("                   BANK QUEUE SIMULATION LOG (UNIFORM DISTRIBUTIONS)                     \n"));
        sb.append(String.format("=========================================================================================\n\n"));
        
        sb.append(String.format("Simulation Setup Details:\n"));
        sb.append(String.format("  - Total Customers       : %d\n", numCustomers));
        sb.append(String.format("  - Inter-Arrival Range   : U(%.2f, %.2f) minutes\n", minArrival, maxArrival));
        sb.append(String.format("  - Service Duration Range: U(%.2f, %.2f) minutes\n", minService, maxService));
        sb.append(String.format("  - Number of Servers     : 1 (Single Server Queue)\n\n"));

        sb.append(String.format("%-10s %-15s %-15s %-15s %-15s %-15s %-15s\n",
                "Customer", "Inter-Arrival", "Arrival Time", "Service Time", "Service Start",
                "Service End", "Wait Time"));
        sb.append("-".repeat(105)).append("\n");

        for (Customer c : engine.getCustomers()) {
            sb.append(String.format("%-10d %-15.2f %-15.2f %-15.2f %-15.2f %-15.2f %-15.2f\n",
                    c.getId(), c.getInterArrivalTime(), c.getArrivalTime(), c.getServiceTime(),
                    c.getServiceStartTime(), c.getServiceEndTime(), c.getWaitTime()));
        }

        sb.append("\n=========================================================================================\n");
        sb.append("                                    QUEUE STATISTICS                                     \n");
        sb.append("=========================================================================================\n");
        sb.append(String.format("  Average Wait Time in Queue: %.2f minutes\n", engine.getAvgWaitTime()));
        sb.append(String.format("  Average Service Time      : %.2f minutes\n", engine.getAvgServiceTime()));
        sb.append(String.format("  Average Time in System    : %.2f minutes\n", engine.getAvgSystemTime()));
        sb.append(String.format("  Server Utilization        : %.2f%%\n", engine.getUtilization()));
        sb.append("=========================================================================================\n");

        outputArea.setText(sb.toString());
        outputArea.setCaretPosition(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BankGUI().setVisible(true);
        });
    }
}