package SwingUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Calculator extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Calculator frame = new Calculator();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Calculator() {

		setTitle("Calculator");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Number 1");
		lblNewLabel.setBounds(54, 34, 80, 14);
		contentPane.add(lblNewLabel);

		textField = new JTextField();
		textField.setBounds(130, 31, 96, 20);
		contentPane.add(textField);
		textField.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("Number 2");
		lblNewLabel_1.setBounds(54, 74, 80, 14);
		contentPane.add(lblNewLabel_1);

		textField_1 = new JTextField();
		textField_1.setBounds(130, 71, 96, 20);
		contentPane.add(textField_1);
		textField_1.setColumns(10);

		// ComboBox for operations
		JComboBox<String> comboBox = new JComboBox<String>();
		comboBox.addItem("+");
		comboBox.addItem("-");
		comboBox.addItem("*");
		comboBox.addItem("/");
		comboBox.setBounds(130, 102, 50, 22);
		contentPane.add(comboBox);

		JLabel lblNewLabel_2 = new JLabel("Output");
		lblNewLabel_2.setBounds(54, 149, 80, 14);
		contentPane.add(lblNewLabel_2);

		textField_2 = new JTextField();
		textField_2.setBounds(130, 146, 96, 20);
		contentPane.add(textField_2);
		textField_2.setColumns(10);

		JButton btnNewButton = new JButton("Calculate");

		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				double num1 = Double.parseDouble(textField.getText());
				double num2 = Double.parseDouble(textField_1.getText());

				String operation = comboBox.getSelectedItem().toString();

				double result = 0;

				if (operation.equals("+")) {
					result = num1 + num2;
				}

				else if (operation.equals("-")) {
					result = num1 - num2;
				}

				else if (operation.equals("*")) {
					result = num1 * num2;
				}

				else if (operation.equals("/")) {
					result = num1 / num2;
				}

				textField_2.setText(String.valueOf(result));
			}
		});

		btnNewButton.setBounds(86, 199, 120, 30);
		contentPane.add(btnNewButton);
	}
}