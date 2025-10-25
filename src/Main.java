import javax.swing.*;
import java.awt.*;
public class Main {
        JFrame fCalc;
        JButton b1 , b2 , b3, b4, b5, b6, b7, b8, b9, b0;
        JButton bPlus, bMinus, bMul, bPoint, bEqual, bClear;
        JTextField tfAnswer;
        JPanel pButtons;
        JLabel lMyCalc;

        public void initGUI(){
            fCalc = new JFrame("My Calc");
            b0 = new JButton("0");
            b1 = new JButton("1");
            b2 = new JButton("2");
            b3 = new JButton("3");
            b4 = new JButton("4");
            b5 = new JButton("5");
            b6 = new JButton("6");
            b7 = new JButton("7");
            b8 = new JButton("8");
            b9 = new JButton("9");
            bPlus = new JButton("+");
            bMinus = new JButton("-");
            bMul = new JButton("*");
            bPoint = new JButton(".");
            bEqual = new JButton("=");
            bClear = new JButton("C");
            tfAnswer = new JTextField(10);
            lMyCalc = new JLabel("My Calc");

            pButtons = new JPanel(new GridLayout(4, 4));

            pButtons.add(b1);
            pButtons.add(b2);
            pButtons.add(b3);
            pButtons.add(bClear);
            pButtons.add(b4);
            pButtons.add(b5);
            pButtons.add(b6);
            pButtons.add(bMul);
            pButtons.add(b7);
            pButtons.add(b8);
            pButtons.add(b9);
            pButtons.add(bMinus);
            pButtons.add(b0);
            pButtons.add(bPoint);
            pButtons.add(bPlus);
            pButtons.add(bEqual);

            Container c = fCalc.getContentPane();
            c.setLayout(new BorderLayout());

            c.add(tfAnswer, BorderLayout.NORTH);
            c.add(lMyCalc, BorderLayout.SOUTH);
            c.add(pButtons, BorderLayout.CENTER);


            fCalc.setSize(300, 300);
            fCalc.setVisible(true);
            fCalc.setLocationRelativeTo(null);
            fCalc.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }

        public Main(){
            initGUI();
        }

    public static  void  main (String [] args){
        Main m = new Main();
    }
}
