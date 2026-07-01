
// File: BankGUI.java
import javax.swing.*;
import java.awt.*;

public class BankGUI extends JFrame {
    private JTextArea outputArea;

    public BankGUI() {
        setTitle("Bank Queue Simulation - Group Project");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(outputArea);

        JButton runButton = new JButton("Run Simulation");
        runButton.setFont(new Font("Arial", Font.BOLD, 14));

        // This is where Person C connects to Person B's Engine
        runButton.addActionListener(e -> executeSimulation());

        JPanel inputPanel = new JPanel();
        inputPanel.add(runButton);
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void executeSimulation() {
        SimulationEngine engine = new SimulationEngine();
        engine.run(); // Call Person B's logic

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-10s %-15s %-15s %-15s %-15s %-15s %-15s\n",
                "Customer", "Inter-Arrival", "Arrival Time", "Service Time", "Service Start",
                "Service End", "Wait Time"));
        sb.append("-".repeat(105)).append("\n");

        // Loop through Person A's Customer objects
        for (Customer c : engine.getCustomers()) {
            sb.append(String.format("%-10d %-15.2f %-15.2f %-15.2f %-15.2f %-15.2f %-15.2f\n",
                    c.getId(), c.getInterArrivalTime(), c.getArrivalTime(), c.getServiceTime(),
                    c.getServiceStartTime(), c.getServiceEndTime(), c.getWaitTime()));
        }

        sb.append("\n=============================\n");
        sb.append("      QUEUE STATISTICS       \n");
        sb.append("=============================\n");
        sb.append(String.format("Average Wait Time       : %.2f minutes\n", engine.getAvgWaitTime()));
        sb.append(String.format("Average Service Time    : %.2f minutes\n", engine.getAvgServiceTime()));
        sb.append(String.format("Average Time in System  : %.2f minutes\n", engine.getAvgSystemTime()));
        sb.append(String.format("Server Utilization      : %.2f%%\n", engine.getUtilization()));

        outputArea.setText(sb.toString());
        outputArea.setCaretPosition(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BankGUI().setVisible(true);
        });
    }
}