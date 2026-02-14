package MyCalculatorProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UI {
    private Calculator calculator;

    public UI(Calculator calculator) {
        this.calculator = calculator;
        render();
    }

    public void render() {
        JFrame frame = new JFrame("CALCULATOR");
        frame.setSize(367,418);

        //Background Colour Setting of Panel..........................................
        JPanel panel = new JPanel();
                //panel.setBackground(Color.orange);
        panel.setBackground(new Color(10, 40, 110)); //Create Colour of Panel
        frame.setContentPane(panel);

        JTextField textField = new JTextField();
        textField.setBounds(7,15,337,50);
        //textField.setHorizontalAlignment(JLabel.CENTER);
        textField.setFont(new Font("Arial",Font.BOLD,18)); //Create Colour of textField
        textField.setBackground(new Color(205, 255, 220));
        frame.add(textField);

        JTextArea textArea1 = new JTextArea();
        textArea1.setBounds(50, 40, 50, 40);


        //Create a Structure and set All Buttons......................................

        JButton button1 = new JButton("O/C");
        button1.setBounds(7,85,65,45);
        frame.add(button1);

        JButton button2 = new JButton("Sin");
        button2.setBounds(75,85,65,45);
        frame.add(button2);

        JButton button3 = new JButton("Cos");
        button3.setBounds(143,85,65,45);
        frame.add(button3);

        JButton button4 = new JButton("Tan");
        button4.setBounds(211,85,65,45);
        frame.add(button4);

        JButton button5 = new JButton("Log");
        button5.setBounds(279,85,65,45);
        frame.add(button5);

        JButton button6 = new JButton("x!");
        button6.setBounds(7,133,65,45);
        frame.add(button6);

        JButton button7 = new JButton("x\u00B2");
        button7.setBounds(75,133,65,45);
        frame.add(button7);

        JButton button8 = new JButton("x\u00B3");
        button8.setBounds(143,133,65,45);
        frame.add(button8);

        JButton button9 = new JButton("e\u02E3");
        button9.setBounds(211,133,65,45);
        frame.add(button9);

        JButton button10 = new JButton("\u221A");
        button10.setBounds(279,133,65,45);
        frame.add(button10);

        JButton button11 = new JButton("7");
        button11.setBounds(7,181,65,45);
        frame.add(button11);

        JButton button12 = new JButton("8");
        button12.setBounds(75,181,65,45);
        frame.add(button12);

        JButton button13 = new JButton("9");
        button13.setBounds(143,181,65,45);
        frame.add(button13);

        JButton button14 = new JButton("DEL");
        button14.setBounds(211,181,65,45);
        frame.add(button14);

        JButton button15 = new JButton("AC");
        button15.setBounds(279,181,65,45);
        frame.add(button15);

        JButton button16 = new JButton("4");
        button16.setBounds(7,229,65,45);
        frame.add(button16);

        JButton button17 = new JButton("5");
        button17.setBounds(75,229,65,45);
        frame.add(button17);

        JButton button18 = new JButton("6");
        button18.setBounds(143,229,65,45);
        frame.add(button18);

        JButton button19 = new JButton("\u00d7");
        button19.setBounds(211,229,65,45);
        frame.add(button19);

        JButton button20 = new JButton("\u00f7");
        button20.setBounds(279,229,65,45);
        frame.add(button20);

        JButton button21 = new JButton("1");
        button21.setBounds(7,277,65,45);
        frame.add(button21);

        JButton button22 = new JButton("2");
        button22.setBounds(75,277,65,45);
        frame.add(button22);

        JButton button23 = new JButton("3");
        button23.setBounds(143,277,65,45);
        frame.add(button23);

        JButton button24 = new JButton("+");
        button24.setBounds(211,277,65,45);
        frame.add(button24);

        JButton button25 = new JButton("-");
        button25.setBounds(279,277,65,45);
        frame.add(button25);

        JButton button26 = new JButton("0");
        button26.setBounds(7,325,65,45);
        frame.add(button26);

        JButton button27 = new JButton("+ / -");
        button27.setBounds(75,325,132,45);
        frame.add(button27);

        JButton button28 = new JButton(".");
        button28.setBounds(211,325,65,45);
        frame.add(button28);

        JButton button29 = new JButton("=");
        button29.setBounds(279,325,65,45);
        frame.add(button29);


        //Implement of All Buttons....................................................

        final boolean[] calculatorOn = {false};

        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!calculatorOn[0]) {
                    textField.setEnabled(true);
                    textField.setText("ON");
                    calculatorOn[0] = true;
                }
                else {
                    textField.setEnabled(false);
                    textField.setText("OFF");
                    calculatorOn[0] = false;
                }
            }
        });


        button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String textFieldValue = textField.getText();
                double value = Double.parseDouble(textFieldValue);

                double radians = Math.toRadians(value);
                double result = Math.sin(radians);

                textField.setText(String.valueOf(result));
            }
        });

        button3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String textFieldValue = textField.getText();
                double value = Double.parseDouble(textFieldValue);

                double radians = Math.toRadians(value);
                double result = Math.cos(radians);

                textField.setText(String.valueOf(result));
            }
        });

        button4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String textFieldValue = textField.getText();
                double value = Double.parseDouble(textFieldValue);

                double radians = Math.toRadians(value);
                double result = Math.tan(radians);

                textField.setText(String.valueOf(result));
            }
        });

        button5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String textFieldValue = textField.getText();
                double value = Double.parseDouble(textFieldValue);

                if (value > 0) {
                    double result = Math.log10(value);
                    textField.setText(String.valueOf(result));
                } else {
                    textField.setText("Invalid input");
                }
            }
        });

        button6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String textFieldValue = textField.getText();
                int value = Integer.parseInt(textFieldValue);
                double result = calculator.calculateFactorial(value);
                textField.setText(String.valueOf(result));
            }
        });

        button7.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String textFieldValue = textField.getText();
                double value = Double.parseDouble(textFieldValue);
                double result = value * value;
                textField.setText(String.valueOf(result));
            }
        });

        button8.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String textFieldValue = textField.getText();
                double value = Double.parseDouble(textFieldValue);
                double result = value * value * value;
                textField.setText(String.valueOf(result));
            }
        });

        button9.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String textFieldValue = textField.getText();
                double value = Double.parseDouble(textFieldValue);

                double result = Math.exp(value);
                textField.setText(String.valueOf(result));
            }
        });


        button10.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String textFieldValue = textField.getText();
                double value = Double.parseDouble(textFieldValue);

                if (value >= 0) {
                    double result = Math.sqrt(value);
                    textField.setText(String.valueOf(result));
                }
                else {
                    textField.setText("Infinity");
                }
            }
        });

        button11.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                textField.setText(textField.getText() + "7");
            }
        });

        button12.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                textField.setText(textField.getText() + "8");
            }
        });

        button13.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                textField.setText(textField.getText() + "9");
            }
        });

        button14.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String currentText = textField.getText();
                if (!currentText.isEmpty()) {
                    textField.setText(currentText.substring(0, currentText.length() - 1));
                }
            }
        });

        button15.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                textField.setText("");
            }
        });

        button16.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                textField.setText(textField.getText() + "4");
            }
        });

        button17.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                textField.setText(textField.getText() + "5");
            }
        });

        button18.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textField.setText(textField.getText() + "6");
            }
        });

        button19.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculator.setOperator("*");
                calculator.setOperand1(Double.parseDouble(textField.getText()));
                textField.setText("");
            }
        });

        button20.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculator.setOperator("/");
                calculator.setOperand1(Double.parseDouble(textField.getText()));
                textField.setText("");
            }
        });

        button21.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                textField.setText(textField.getText() + "1");
            }
        });

        button22.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                textField.setText(textField.getText() + "2");
            }
        });

        button23.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                textField.setText(textField.getText() + "3");
            }
        });

        button24.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculator.setOperator("+");
                calculator.setOperand1(Double.parseDouble(textField.getText()));
                textField.setText("");
            }
        });

        button25.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculator.setOperator("-");
                calculator.setOperand1(Double.parseDouble(textField.getText()));
                textField.setText("");
            }
        });

        button26.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                textField.setText(textField.getText() + "0");
            }
        });

        button27.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double currentValue = Double.parseDouble(textField.getText());
                textField.setText(String.valueOf(-currentValue));
            }
        });

        button28.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!textField.getText().contains(".")) {
                    textField.setText(textField.getText() + ".");
                }
            }
        });

        button29.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculator.setOperand2(Double.parseDouble(textField.getText()));
                double result = calculator.calculate();
                textField.setText(String.valueOf(result));
            }
        });

        //Colour, Font, Font Size......................................................

        button1.setBackground(Color.white);
        button1.setBackground(Color.red);
        ///button1.setBackground(new Color(0,128, 0));
        frame.add(button1);


        button1.setFont(new Font("Clarendon", Font.BOLD, 15));
        button2.setFont(new Font("Georgia", Font.BOLD, 15));
        button3.setFont(new Font("Georgia", Font.BOLD, 15));
        button4.setFont(new Font("Georgia", Font.BOLD, 15));
        button5.setFont(new Font("Coper Black", Font.BOLD, 15));
        button6.setFont(new Font("Coper Black", Font.BOLD, 15));
        button7.setFont(new Font("Coper Black", Font.BOLD, 15));
        button8.setFont(new Font("Coper Black", Font.BOLD, 15));
        button9.setFont(new Font("Coper Black", Font.BOLD, 15));
        button10.setFont(new Font("Coper Black", Font.BOLD, 15));
        button11.setFont(new Font("Coper Black", Font.BOLD, 15));
        button12.setFont(new Font("Coper Black", Font.BOLD, 15));
        button13.setFont(new Font("Recoleta", Font.BOLD, 15));
        button14.setFont(new Font("Time New Roman", Font.BOLD, 15));
        button15.setFont(new Font("Time New Roman", Font.BOLD, 15));
        button16.setFont(new Font("Time New Roman", Font.BOLD, 15));
        button17.setFont(new Font("Time New Roman", Font.BOLD, 15));
        button18.setFont(new Font("Coper Black", Font.BOLD, 15));
        button19.setFont(new Font("Coper Black", Font.BOLD, 15));
        button20.setFont(new Font("Coper Black", Font.BOLD, 15));
        button21.setFont(new Font("Coper Black", Font.BOLD, 15));
        button22.setFont(new Font("Coper Black", Font.BOLD, 15));
        button23.setFont(new Font("Coper Black", Font.BOLD, 15));
        button24.setFont(new Font("Coper Black", Font.BOLD, 15));
        button25.setFont(new Font("Coper Black", Font.BOLD, 15));
        button26.setFont(new Font("Coper Black", Font.BOLD, 15));
        button27.setFont(new Font("Coper Black", Font.BOLD, 15));
        button28.setFont(new Font("Coper Black", Font.BOLD, 15));
        button29.setFont(new Font("Coper Black", Font.BOLD, 15));


        frame.setLayout(null);
        frame.setVisible(true);
    }
}

