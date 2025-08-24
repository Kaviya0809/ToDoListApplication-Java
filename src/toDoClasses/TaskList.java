package classes;

import toDoClasses.Task;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class TaskList extends JPanel {

    public TaskList() {
        GridLayout layout = new GridLayout(10, 1);
        layout.setVgap(5);
        this.setLayout(layout);
    }

    public void updateNumbers() {
        Component[] listItems = this.getComponents();

        for (int i = 0; i < listItems.length; i++) {
            if (listItems[i] instanceof Task) {
                ((Task) listItems[i]).changeIndex(i + 1);
            }
        }
    }

    public void removeCompletedTasks() {
        for (Component c : this.getComponents()) {
            if (c instanceof Task && ((Task) c).getState()) {
                this.remove(c);
            }
        }
        updateNumbers();
        revalidate();
        repaint();
    }

    // ✅ Sort by Due Date
    public void sortByDueDate() {
        java.util.List<Task> tasks = new ArrayList<>();
        for (Component c : getComponents()) {
            if (c instanceof Task) tasks.add((Task) c);
        }

        tasks.sort(Comparator.comparing(Task::getDueDate,
                Comparator.nullsLast(Comparator.naturalOrder())));

        removeAll();
        for (Task t : tasks) add(t);

        updateNumbers();
        revalidate();
        repaint();
    }

    // ✅ Sort by Status
    public void sortByStatus() {
        java.util.List<Task> tasks = new ArrayList<>();
        for (Component c : getComponents()) {
            if (c instanceof Task) tasks.add((Task) c);
        }

        tasks.sort(Comparator.comparing(Task::getState));

        removeAll();
        for (Task t : tasks) add(t);

        updateNumbers();
        revalidate();
        repaint();
    }
    public int getTotalTasks() {
        int count = 0;
        for (Component c : getComponents()) {
            if (c instanceof Task) count++;
        }
        return count;
    }

    public int getCompletedTasks() {
        int count = 0;
        for (Component c : getComponents()) {
            if (c instanceof Task && ((Task) c).getState()) count++;
        }
        return count;
    }

    public int getOverdueTasks() {
        int count = 0;
        for (Component c : getComponents()) {
            if (c instanceof Task task && !task.getState()) {
                LocalDate due = task.getDueDate();
                if (due != null && due.isBefore(LocalDate.now())) count++;
            }
        }
        return count;
    }

}
