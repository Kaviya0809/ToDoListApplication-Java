package toDoClasses;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public class AppFrame extends JFrame {

    private TitleBar title;
    private classes.TaskList list;
    private ButtonPanel btnPanel;

    private JButton addTask;
    private JButton clear;
    private JButton sortDue;
    private JButton sortStat;


    //Constructor
    AppFrame(){
        this.setSize(400,700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);

        title = new TitleBar();
        list = new classes.TaskList();
        btnPanel = new ButtonPanel();

        this.add(title,BorderLayout.NORTH);
        this.add(btnPanel,BorderLayout.SOUTH);
        this.add(list,BorderLayout.CENTER);

        addTask = btnPanel.getAddTask();
        clear = btnPanel.getClear();
        sortDue = btnPanel.getSortDueDate();
        sortStat = btnPanel.getSortStatus();


        addListeners();
    }
    public void addListeners(){
        addTask.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Task task = new Task();

                String taskNameInput = JOptionPane.showInputDialog("Enter task name:");
                if (taskNameInput != null && !taskNameInput.trim().isEmpty()) {
                    task.setTaskName(taskNameInput.trim());
                } else {
                    JOptionPane.showMessageDialog(null, "❌ Task name cannot be empty!");
                    return; // stop adding empty task
                }

                String category = JOptionPane.showInputDialog("Enter category:");
                if(category != null) task.setCategory(category);

                String dateInput = JOptionPane.showInputDialog("Enter due date (YYYY-MM-DD):");
                if(dateInput != null && !dateInput.isEmpty()) {
                    try {
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("uuuu-MM-dd")
                                .withResolverStyle(ResolverStyle.STRICT);
                        LocalDate dueDate = LocalDate.parse(dateInput, formatter);
                        task.setDueDate(dueDate);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "❌ Invalid date format or impossible date!\nPlease enter date as YYYY-MM-DD", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }

                list.add(task);
                list.updateNumbers();

                task.getDone().addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        task.changeState();
                        revalidate();
                        super.mouseClicked(e);
                    }
                });
                revalidate();
                super.mouseClicked(e);
            }
        });
        clear.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                list.removeCompletedTasks();
                list.repaint();
                list.revalidate();
                super.mouseClicked(e);
            }
        });
        btnPanel.stats().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int total = list.getTotalTasks();
                int completed = list.getCompletedTasks();
                int overdue = list.getOverdueTasks();
                int pending = total - completed;

                String message = String.format(
                        "📊 Statistics:\n\nTotal tasks: %d\nCompleted: %d\nPending: %d\nOverdue: %d",
                        total, completed, pending, overdue
                );

                JOptionPane.showMessageDialog(null, message, "Task Statistics", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        sortDue.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                list.sortByDueDate();
            }
        });

        sortStat.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                list.sortByStatus();
            }
        });

    }
}
