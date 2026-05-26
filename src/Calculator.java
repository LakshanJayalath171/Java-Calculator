import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {

//    defining border dimension
    int borderWidth = 360;
    int borderHeight = 540;
//defining the colors
    Color customLightGray = new Color(212,212,210);
    Color customDarkGray = new Color(80,80,80);
    Color customBlack = new Color(28,28,28);
    Color customOrange = new Color(255,140,10);

//    defining arrays
    String [] buttonValues = {
            "AC","+/-","%","/",
            "7","8","9","x",
            "4","5","6","-",
            "1","2","3","+",
            "0","00",".","=",
    };

    String [] rightSymbol = {"+","x","-","+","=","/"};
    String [] topSymbol = {"AC" , "+/-","%"};
//    defining pannel
    JLabel displayLabel = new JLabel();
    JPanel displayPannel = new JPanel();
    JPanel buttonPannel = new JPanel();

//    defining variables
    String A = "0";
    String operator = null;
    String B =null;

//    defining frames
    JFrame frame = new JFrame("Calculator");

    Calculator(){

        frame.setResizable(true);
        frame.setSize(borderWidth,borderHeight);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial",Font.PLAIN,80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPannel.setLayout(new BorderLayout());
        displayPannel.add(displayLabel);
        frame.add(displayPannel,BorderLayout.NORTH);

//        setting up the button pannel
        buttonPannel.setLayout(new GridLayout(5,4));
        buttonPannel.setBackground(customBlack);
        frame.add(buttonPannel);

//        iterating the buttons values
        for(int i=0;i<buttonValues.length;i++){
            JButton button = new JButton();

            String buttonValue = buttonValues[i];
            button.setFont(new Font("Arial",Font.PLAIN,30));
            button.setText(buttonValue);
            button.setFocusable(false);
            if(Arrays.asList(rightSymbol).contains(buttonValue)){
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            }
            else if(Arrays.asList(topSymbol).contains(buttonValue)){
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            }
            else{
                button.setBackground(customDarkGray);
                button.setForeground(Color.white);
            }
            buttonPannel.add(button);

            button.addActionListener(new ActionListener() {

                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    String buttonValue = button.getText();

//                    function for the top symbol
                    if(Arrays.asList(topSymbol).contains(buttonValue)){
                        if(buttonValue == "AC"){
                            clearAll();
                            displayLabel.setText(A);
                        }
                        else if(buttonValue == "+/-"){
                            double numDisplay = Double.parseDouble(displayLabel.getText());
                            numDisplay *= -1;
                            displayLabel.setText(removeZeroDecimal(numDisplay));

                        }
                        else if(buttonValue == "%"){
                            A = displayLabel.getText();
                            displayLabel.setText("0");
                            operator = buttonValue;
                        }
                    }

//                    function for the right symbol
                    else if(Arrays.asList(rightSymbol).contains(buttonValue)){
                        if (buttonValue == "="){
                            if(A != null){
                                B = displayLabel.getText();
                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);

                                if(operator == "+"){
                                    displayLabel.setText(removeZeroDecimal(numA+numB));
                                }
                                else if(operator == "-"){
                                    displayLabel.setText(removeZeroDecimal(numA-numB));
                                }
                                else if(operator == "x"){
                                    displayLabel.setText(removeZeroDecimal(numA*numB));
                                }
                                else if (operator == "/"){
                                    displayLabel.setText(removeZeroDecimal(numA/numB));
                                }
                                else if(operator == "%"){
                                    displayLabel.setText(removeZeroDecimal(numA%numB));
                                }
                            }
                        }
                        else if("/-+x".contains(buttonValue)){
                            if (operator == null){
                                A = displayLabel.getText();
                                displayLabel.setText("0");
                                B = "0";
                            }
                            operator = buttonValue;
                        }
                    }

//                    function for the numerical buttons
                    else{
//                        setting the point mark
                        if(buttonValue == "."){
                            if(displayLabel.getText().contains(buttonValue)){
                                displayLabel.setText(displayLabel.getText());
                            }
                            else{
                                displayLabel.setText(displayLabel.getText()+buttonValue);
                            }
                        }
//                        setting the input for enter numericle values
                        else if("0,1,2,3,4,5,6,7,8,9".contains(buttonValue)){
//                            checking if the number contains 0
                            if(displayLabel.getText().contains("0")){
                                displayLabel.setText(buttonValue);
                            }
                            else{
                                displayLabel.setText(displayLabel.getText()+ buttonValue);
                            }
                        }
                    }
                }
            });
        }
        frame.setVisible(true);

    }

    void clearAll(){
        A = "0";
        operator = null;
        B = null;
    }

    String removeZeroDecimal(double numDisplay){
        if(numDisplay%1 ==0 ){
            return Integer.toString((int) numDisplay);
        }
        else{
            return Double.toString(numDisplay);
        }
    }
}
