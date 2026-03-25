import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TaxUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Income Tax Calculation System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(850, 600);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        frame.add(panel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font titleFont = new Font("Segoe UI", Font.BOLD, 22);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font inputFont = new Font("Segoe UI", Font.PLAIN, 14);

        JLabel title = new JLabel("Income Tax Calculation System");
        title.setFont(titleFont);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setForeground(new Color(33, 90, 167));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.weightx = 1;
        panel.add(title, gbc);

        gbc.gridwidth = 1;

        JLabel numEmpLabel = new JLabel("Number of Employees:");
        numEmpLabel.setFont(labelFont);

        JTextField numEmpField = new JTextField();
        numEmpField.setFont(inputFont);

        JButton generateButton = new JButton("Generate Table");
        styleButton(generateButton);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(numEmpLabel, gbc);
        gbc.gridx = 1;
        panel.add(numEmpField, gbc);
        gbc.gridx = 2;
        panel.add(generateButton, gbc);

        String[] columns = {"Employee Name", "Annual Salary", "Deductions", "Taxable Income", "Calculated Tax"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column >= 0 && column <= 2;
            }
        };

        JTable table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        table.setRowHeight(28);
        table.setFont(inputFont);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 4;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(scrollPane, gbc);

        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JButton calcButton = new JButton("Calculate Tax");
        styleButton(calcButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(calcButton, gbc);

        JLabel hintLabel = new JLabel("Tax = (Annual Salary - Deductions) * 10%.");
        hintLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        hintLabel.setForeground(new Color(80, 80, 80));

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        panel.add(hintLabel, gbc);

        generateButton.addActionListener(e -> {
            String text = numEmpField.getText().trim();
            if (text.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter number of employees.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int count;
            try {
                count = Integer.parseInt(text);
                if (count <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter a valid positive integer for number of employees.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }

            tableModel.setRowCount(0);
            for (int i = 0; i < count; i++) {
                tableModel.addRow(new Object[]{"", "", "", "", ""});
            }
        });

        calcButton.addActionListener(e -> {
            int rows = tableModel.getRowCount();
            if (rows == 0) {
                JOptionPane.showMessageDialog(frame, "Generate the table first.", "No Employees", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            for (int i = 0; i < rows; i++) {
                String name = String.valueOf(tableModel.getValueAt(i, 0)).trim();
                String salaryText = String.valueOf(tableModel.getValueAt(i, 1)).trim();
                String deductionText = String.valueOf(tableModel.getValueAt(i, 2)).trim();

                if (name.isEmpty() || salaryText.isEmpty() || deductionText.isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "Please fill Employee Name, Annual Salary, and Deductions for all rows.",
                            "Missing Data", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                double salary;
                double deductions;
                try {
                    salary = Double.parseDouble(salaryText);
                    deductions = Double.parseDouble(deductionText);
                    if (salary < 0 || deductions < 0) throw new NumberFormatException();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Annual Salary and Deductions must be non-negative numbers.",
                            "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double taxableIncome = Math.max(0, salary - deductions);
                double calculatedTax = taxableIncome * 0.1;

                tableModel.setValueAt(String.format("%.2f", taxableIncome), i, 3);
                tableModel.setValueAt(String.format("%.2f", calculatedTax), i, 4);
            }

            JOptionPane.showMessageDialog(frame, "Tax calculated successfully!", "Done", JOptionPane.INFORMATION_MESSAGE);
        });

        frame.setVisible(true);
    }

    private static void styleButton(JButton button) {
        button.setBackground(new Color(41, 128, 185));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    }
}
