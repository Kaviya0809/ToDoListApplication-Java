package toDoClasses;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class Task extends JPanel {

    private JLabel index;
    private JLabel categoryLabel;
    private JTextField taskName;
    private JLabel dueDateLabel;
    private JButton done;
    private boolean checked;

    private LocalDate dueDate;
    private String category;

    // Constructor
    public Task() {
        this.setPreferredSize(new Dimension(400, 30));
        this.setBackground(Color.lightGray);

        // Row layout: index, category, task, due date, done
        this.setLayout(new GridLayout(1, 5));

        checked = false;

        index = new JLabel("");
        index.setHorizontalAlignment(JLabel.CENTER);
        this.add(index);

        categoryLabel = new JLabel("");
        categoryLabel.setHorizontalAlignment(JLabel.CENTER);
        this.add(categoryLabel);

        taskName = new JTextField("Your task here");
        taskName.setBorder(BorderFactory.createEmptyBorder());
        taskName.setBackground(Color.lightGray);
        this.add(taskName);

        dueDateLabel = new JLabel("");
        dueDateLabel.setHorizontalAlignment(JLabel.CENTER);
        this.add(dueDateLabel);

        done = new JButton("Completed");
        done.setBorder(BorderFactory.createEmptyBorder());
        done.setFocusPainted(false);
        this.add(done);
    }

    public JButton getDone() {
        return done;
    }

    public boolean getState() {
        return checked;
    }

    public void changeIndex(int num) {
        this.index.setText(String.valueOf(num));
        this.revalidate();
    }

    public void changeState() {
        this.setBackground(Color.green);
        taskName.setBackground(Color.green);
        checked = true;
        revalidate();
    }

    // --- Custom feature methods ---
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
        if (dueDate != null) {
            dueDateLabel.setText(dueDate.toString());
        }
        checkOverdue();
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    private void checkOverdue() {
        if (dueDate != null && !checked && dueDate.isBefore(LocalDate.now())) {
            taskName.setBackground(Color.red);
            this.setBackground(Color.red);
        }
    }

    public void setCategory(String category) {
        this.category = category;
        categoryLabel.setText(category != null ? category : "");
    }

    public String getCategory() {
        return category;
    }
    public void setTaskName(String name) {
        taskName.setText(name);
    }
}
