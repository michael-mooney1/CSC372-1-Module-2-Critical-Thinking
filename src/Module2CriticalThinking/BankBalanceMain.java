package Module2CriticalThinking;

import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.NumberFormat;

public class BankBalanceMain extends JFrame implements ActionListener {
	private JFormattedTextField amountField;
	private JButton depositButton;
	private JButton withdrawalButton;
	private JLabel balanceLabel;
	private double totalAmount;
	
	BankBalanceMain() {
		setTitle("Bank Balance");
		
		totalAmount = 0.0;
		
		NumberFormat currencyFormat = NumberFormat.getCurrencyInstance();
	    currencyFormat.setMaximumFractionDigits(0);
	    amountField = new JFormattedTextField(currencyFormat);
	    amountField.setEditable(true);
	    amountField.setValue(0.0);
		
		depositButton = new JButton("Deposit");
		depositButton.addActionListener(this);
		withdrawalButton = new JButton("Withdrawal");
		withdrawalButton.addActionListener(this);
		
		balanceLabel = new JLabel("Bank Balance: $" + totalAmount);
		
	    setLayout(new GridBagLayout());

	    GridBagConstraints layoutConst = new GridBagConstraints();
	    layoutConst.insets = new Insets(10, 10, 10, 10);
	    layoutConst.fill = GridBagConstraints.HORIZONTAL;
	    layoutConst.gridx = 0;
	    layoutConst.gridy = 0;
	    layoutConst.gridwidth = 2;
	    add(amountField, layoutConst);

	    layoutConst = new GridBagConstraints();
	    layoutConst.insets = new Insets(10, 10, 10, 10);
	    layoutConst.fill = GridBagConstraints.HORIZONTAL;
	    layoutConst.gridx = 0;
	    layoutConst.gridy = 1;
	    add(depositButton, layoutConst);

	    layoutConst = new GridBagConstraints();
	    layoutConst.insets = new Insets(10, 10, 10, 10);
	    layoutConst.fill = GridBagConstraints.HORIZONTAL;
	    layoutConst.gridx = 1;
	    layoutConst.gridy = 1;
	    add(withdrawalButton, layoutConst);

	    layoutConst = new GridBagConstraints();
	    layoutConst.insets = new Insets(10, 10, 10, 10);
	    layoutConst.fill = GridBagConstraints.HORIZONTAL;
	    layoutConst.gridx = 0;
	    layoutConst.gridy = 2;
	    layoutConst.gridwidth = 2;
	    add(balanceLabel, layoutConst);
	}
	
	public static void main(String[] args) {
		BankBalanceMain frame = new BankBalanceMain();

	    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    frame.pack();
	    frame.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent event) {
		JButton sourceEvent = (JButton)event.getSource();
		// I tried to be clever with the currency format of the amount field
		// but I think this actually causes issues if you try to use it as a double
		// I'm guessing because of the precision, but I don't know how to fix it in java
		double amount = ((Number)amountField.getValue()).doubleValue();
		
		if (sourceEvent == depositButton) {
			totalAmount += amount;
			balanceLabel.setText("Bank Balance: $" + totalAmount);
		}
		else if (sourceEvent == withdrawalButton) {
			totalAmount -= amount;
			balanceLabel.setText("Bank Balance: $" + totalAmount);
		}
	}
}
