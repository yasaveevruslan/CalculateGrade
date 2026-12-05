import javax.swing.*;

public class CalculateGrade {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Среднее значение");
        frame.setSize(500, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(null);

        JTextField[] fields = new JTextField[6];
        for (int i = 0; i < 6; i++) {
            fields[i] = new JTextField();
            fields[i].setBounds(150, 50 + (i * 75), 200, 50);
            frame.add(fields[i]);
        }

        JButton button = new JButton("Счет");
        button.setBounds(150, 500, 200, 50);
        frame.add(button);

        button.addActionListener(e -> {
            double sum = 0;
            for (int i = 0; i < 5; i++) {
                sum += Double.parseDouble(fields[i].getText());
            }
            fields[5].setText(sum / 5 + "");
        });

        frame.setVisible(true);
    }
}
