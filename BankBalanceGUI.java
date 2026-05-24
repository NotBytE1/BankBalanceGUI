import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// Simple BankAccount class
class BankAccount {
    private double balance;

    // Constructor
    public BankAccount(double balance) {
        this.balance = balance;
    }

    // Add money
    public void deposit(double amount) {
        balance += amount;
    }

    // Remove money
    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // Return current balance
    public double getBalance() {
        return balance;
    }
}

public class BankBalanceGUI extends JFrame implements ActionListener {

    private JTextField startBalanceField;
    private JTextField amountField;

    private JButton createButton;
    private JButton depositButton;
    private JButton withdrawButton;

    private JLabel balanceLabel;

    private BankAccount account;

    public BankBalanceGUI() {

        setTitle("Bank Balance Application");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7, 1));

        // Text fields
        startBalanceField = new JTextField();
        amountField = new JTextField();

        // Buttons
        createButton = new JButton("Create Account");
        depositButton = new JButton("Deposit");
        withdrawButton = new JButton("Withdraw");

        // Label to show balance
        balanceLabel = new JLabel("Enter a starting balance.", SwingConstants.CENTER);

        // Add components to panel
        panel.add(new JLabel("Starting Balance:"));
        panel.add(startBalanceField);

        panel.add(new JLabel("Amount:"));
        panel.add(amountField);

        panel.add(createButton);
        panel.add(depositButton);
        panel.add(withdrawButton);

        add(panel, BorderLayout.CENTER);
        add(balanceLabel, BorderLayout.SOUTH);

        // Button listeners
        createButton.addActionListener(this);
        depositButton.addActionListener(this);
        withdrawButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Create account button
        if (e.getSource() == createButton) {

            try {
                double startBalance = Double.parseDouble(startBalanceField.getText());

                account = new BankAccount(startBalance);

                balanceLabel.setText("Balance: $" + account.getBalance());

            } catch (Exception ex) {
                balanceLabel.setText("Invalid starting balance.");
            }
        }

        // Deposit button
        if (e.getSource() == depositButton) {

            if (account == null) {
                balanceLabel.setText("Create account first.");
                return;
            }

            try {
                double amount = Double.parseDouble(amountField.getText());

                account.deposit(amount);

                balanceLabel.setText("Balance: $" + account.getBalance());

            } catch (Exception ex) {
                balanceLabel.setText("Invalid deposit amount.");
            }
        }

        // Withdraw button
        if (e.getSource() == withdrawButton) {

            if (account == null) {
                balanceLabel.setText("Create account first.");
                return;
            }

            try {
                double amount = Double.parseDouble(amountField.getText());

                boolean success = account.withdraw(amount);

                if (success) {
                    balanceLabel.setText("Balance: $" + account.getBalance());
                } else {
                    balanceLabel.setText("Not enough money.");
                }

            } catch (Exception ex) {
                balanceLabel.setText("Invalid withdrawal amount.");
            }
        }
    }

    public static void main(String[] args) {

        // Start the GUI
        BankBalanceGUI gui = new BankBalanceGUI();
        gui.setVisible(true);
    }
}