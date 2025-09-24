import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.math.BigInteger;


public class TaskApp {
    private JFrame frame;
    private JTextField taskField;
    private  DefaultListModel<String> listModel;
    private JList<String> taskJlist;
    private ArrayList<String> tasks= new ArrayList<>();
    public  TaskApp(){
        createGUI();
    }
    private  void createGUI(){
        frame = new JFrame("Task App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.setSize(400, 400);
        frame.setLocationRelativeTo(null);
        taskField = new JTextField();
        taskField.setFont(new Font("Arial", Font.PLAIN, 16));
        taskField.setPreferredSize(new Dimension(200, 30));
        frame.add(taskField, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        taskJlist =  new JList<>(listModel);
        taskJlist.setFont(new Font("Arial", Font.PLAIN, 16));
        taskJlist.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(taskJlist);
        scrollPane.setPreferredSize(new Dimension(200, 200));
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        JButton addButton = new JButton("Add Task");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addTask();
            }
        });
        addButton.setFont(new Font("Arial", Font.BOLD, 14));
        JButton deleteButton = new JButton("Delete Task");
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                  deleteTask();

            }
        });
        deleteButton.setFont(new Font("Arial", Font.BOLD, 14));
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }
    private void addTask(){
        String task = taskField.getText();
        if(!task.isEmpty()){
            tasks.add(task);
            listModel.addElement(task);
            taskField.setText("");
        }
    }
    private void deleteTask(){
        int selectedIndex =  taskJlist.getSelectedIndex();
        if (selectedIndex != -1){
            tasks.remove(selectedIndex);
            listModel.remove(selectedIndex);
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TaskApp();
            }
        });
    }

}
