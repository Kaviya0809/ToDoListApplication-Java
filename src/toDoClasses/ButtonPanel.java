package toDoClasses;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class ButtonPanel extends JPanel {

    private JButton addTask;
    private JButton clear;
    private JButton stats;
    private JButton sortDueDate;
    private JButton sortStatus;

    Border emptyBorder = BorderFactory.createEmptyBorder();

    //Constructor
    ButtonPanel(){
        this.setPreferredSize(new Dimension(300, 80));
        this.setBackground(Color.pink);

        addTask = new JButton("Add Task");
        addTask.setBorder(emptyBorder);
        addTask.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        addTask.setVerticalAlignment(JButton.BOTTOM);
        this.add(addTask);

        this.add(Box.createHorizontalStrut(20));
        clear = new JButton("Clear finished tasks");
        clear.setFont(new Font("Times New Roman",Font.PLAIN, 16));
        clear.setBorder(emptyBorder);
        this.add(clear);

        this.add(Box.createHorizontalStrut(20));
        stats = new JButton("Statistics");
        stats.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        stats.setBorder(emptyBorder);
        this.add(stats);

        this.add(Box.createVerticalStrut(20));
        sortDueDate = new JButton("Sort by Due Date");
        sortDueDate.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        sortDueDate.setBorder(emptyBorder);
        this.add(sortDueDate);

        this.add(Box.createHorizontalStrut(15));
        sortStatus = new JButton("Sort by Status");
        sortStatus.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        sortStatus.setBorder(emptyBorder);
        this.add(sortStatus);
    }

    public JButton getAddTask(){
        return addTask;
    }
    public JButton getClear(){
        return clear;
    }
    public JButton stats(){
        return stats;
    }
    public JButton getSortDueDate() {
        return sortDueDate;
    }
    public JButton getSortStatus() {
        return sortStatus;
    }

}
