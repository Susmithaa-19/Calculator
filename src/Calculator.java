import java.awt.*;
import java.awt.event.*;//for grafix library and events handiling
import java.util.Arrays;//we will be working with arrays for listing out buttons

import javax.swing.*;
import javax.swing.border.LineBorder;//for modifying the boarder of the button

public class Calculator {
    //we are going to create window for calculator
    int boardWidth = 360;//we call windows as board
    int boardHeight = 540;

    //we are going give some custom colour(i phone calculator)
    Color customLightGray =new Color(212,212,210);
    Color customDarkGray = new Color(80,80,80);
    Color customBlack = new Color(28,28,28);
    Color customOrange = new Color(255,149,0);


    String[] buttonValues = {
        "AC", "+/-", "%", "÷", 
        "7", "8", "9", "×", 
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "="
    };
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};


    JFrame frame = new JFrame("Calculator");//this will be the text in the top of the window
    JLabel displayLabel = new JLabel();//we r going to put text inside label.and place the label inside the panel
    JPanel displayPanel = new JPanel();//and place the panel inside the window (which is the jframe)
    //we r creating another panel for button
    JPanel buttonsPanel= new JPanel();

    //create three variables
    //A+B,A-B,A*B,A/B
    String A ="0";
    String operator = null;
    String B = null;

        //lets create a constructor
    Calculator(){
        //frame.setVisible(true);//as we set it true we can see the window
        frame.setSize(boardWidth,boardHeight);
        frame.setLocationRelativeTo(null);//this is going to centre the window
        frame.setResizable(false);
        //so the user cannott drag on the sides to change the width and height
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //when the user clicks on the x of the window the program will be terminated
        frame.setLayout(new BorderLayout());
        //with the boarderlayout i can set components north,south,east or west on the window

        //lets add some styling for the label and panel
        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial",Font.PLAIN,80));
        //we want to display the text to the right
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        //lets work on panel
        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);//putting the text label inside the panel in our window(frame)
        frame.add(displayPanel,BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5,4));
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel);

        for(int i=0; i< buttonValues.length;i++){
            JButton button = new JButton();
            String buttonValue = buttonValues[i];
            //properties for the button
            button.setFont(new Font("Arial",Font.PLAIN,30));
            button.setText(buttonValue);
            //for getting rid of rectanglr brightness when we click on number
            button.setFocusable(false);
            //we r serring border for button(it was blue)
            button.setBorder(new LineBorder(customBlack));

            //stylingup buttons(there r 3 catoriges of button)
            if(Arrays.asList(topSymbols).contains(buttonValue)){
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            }
            else if(Arrays.asList(rightSymbols).contains(buttonValue)){
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            }
            else{
                button.setBackground(customDarkGray);
                button.setForeground(Color.white);
            }


            buttonsPanel.add(button);
            //we r going to make the buttons work
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e){//e is action event
                    JButton button = (JButton)e.getSource();//souce is where the souce comes from
                    //to identify which button is clicked(we need get the symbol)
                    String buttonValue = button.getText();
                    if (Arrays.asList(rightSymbols).contains(buttonValue))
                    {
                        if (buttonValue =="="){
                            if(A != null){
                                B = displayLabel.getText();
                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);

                                if (operator == "+"){
                                    displayLabel.setText(removeZeroDecimal(numA+numB));
                                }
                                else if (operator == "-"){
                                    displayLabel.setText(removeZeroDecimal(numA-numB));
                                }
                                else if (operator == "×"){
                                    displayLabel.setText(removeZeroDecimal(numA*numB));
                                }
                                else if (operator == "÷"){
                                    displayLabel.setText(removeZeroDecimal(numA/numB));
                                }
                                clearAll();
                            }

                        }
                        else if("+-×÷".contains(buttonValue)){
                            if(operator ==null){
                                A = displayLabel.getText();
                                displayLabel.setText("0");
                                B = "0";

                            }
                            operator = buttonValue;
                        }

                    }
                    else if(Arrays.asList(topSymbols).contains(buttonValue)){
                        if(buttonValue == "AC"){
                            clearAll();
                            displayLabel.setText("0");
                        }
                        else if(buttonValue =="+/-"){
                            double numDisplay = Double.parseDouble(displayLabel.getText());
                            numDisplay *= -1;
                            displayLabel.setText(removeZeroDecimal(numDisplay));
                        }
                        else if(buttonValue == "%"){
                            double numDisplay = Double.parseDouble(displayLabel.getText());
                            numDisplay /= 100;;
                            displayLabel.setText(removeZeroDecimal(numDisplay));

                        }

                    }
                    else{//digits or .
                        if(buttonValue =="."){
                            if(!displayLabel.getText().contains(buttonValue)){
                                 displayLabel.setText(displayLabel.getText()+ buttonValue);
                            }

                        }
                        else if("0123456789".contains(buttonValue)){
                            if(displayLabel.getText()=="0"){
                                displayLabel.setText(buttonValue);//5
                            }
                            else{
                                displayLabel.setText(displayLabel.getText()+ buttonValue);
                            }
                        }

                    }

                }
            });
            frame.setVisible(true);//open this commend if u face issue with display while running the numbers are unordered
        }  


    }
   
    void clearAll(){
        A ="0";
        operator= null;
        B= null;
    }
    String removeZeroDecimal(double numDisplay){
        if (numDisplay % 1 ==0){
            return Integer.toString((int) numDisplay);

        }
        return Double.toString(numDisplay);
    }


}
