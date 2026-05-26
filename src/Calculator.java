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

    String [] rightSymbol = {"+","X","-","+","="};
    String [] topSymbol = {"AC" , "+/-","%"};
//    defining pannel
    JLabel displayLabel = new JLabel();
    JPanel displayPannel = new JPanel();
    JPanel buttonPannel = new JPanel();
//    defining frames
    JFrame frame = new JFrame("Calculator");

    Calculator(){
        frame.setVisible(true);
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
            buttonPannel.add(button);
        }
    }
}
