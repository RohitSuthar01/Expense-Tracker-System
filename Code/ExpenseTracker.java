import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.util.HashMap;

// ================= LOGIN PAGE =================
class LoginPage extends JFrame {

    JTextField username;
    JPasswordField password;

    public LoginPage() {

        setTitle("Login - Expense Tracker");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(30, 30, 30));

        JLabel title = new JLabel("Login System");
        title.setBounds(120, 20, 200, 30);
        title.setForeground(Color.CYAN);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 80, 100, 25);
        userLabel.setForeground(Color.WHITE);
        add(userLabel);

        username = new JTextField();
        username.setBounds(150, 80, 150, 25);
        add(username);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 120, 100, 25);
        passLabel.setForeground(Color.WHITE);
        add(passLabel);

        password = new JPasswordField();
        password.setBounds(150, 120, 150, 25);
        add(password);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(130, 180, 120, 35);
        styleButton(loginBtn, new Color(0,150,136));
        add(loginBtn);

        // LOGIN LOGIC
        loginBtn.addActionListener(e -> {
            String user = username.getText();
            String pass = new String(password.getPassword());

            if(user.equals("admin") && pass.equals("1234")) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                dispose();
                new ExpenseTracker();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login!");
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Button styling with hover
    void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(color.brighter());
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(color);
            }
        });
    }
}

// ================= MAIN SYSTEM =================
public class ExpenseTracker extends JFrame {

    JTextField amountField;
    JComboBox<String> categoryBox;
    DefaultTableModel model;
    JTable table;

    public ExpenseTracker() {

        setTitle("Expense Tracker System");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(18,18,18));

        Font font = new Font("Segoe UI", Font.BOLD, 14);

        JLabel heading = new JLabel("Expense Tracker Dashboard");
        heading.setBounds(250, 10, 300, 30);
        heading.setForeground(Color.CYAN);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panel.add(heading);

        // Amount
        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(30, 60, 100, 25);
        amountLabel.setForeground(Color.WHITE);
        amountLabel.setFont(font);
        panel.add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(100, 60, 120, 25);
        panel.add(amountField);

        // Category
        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setBounds(250, 60, 100, 25);
        categoryLabel.setForeground(Color.WHITE);
        categoryLabel.setFont(font);
        panel.add(categoryLabel);

        categoryBox = new JComboBox<>(new String[]{"Food", "Travel", "Bills", "Shopping"});
        categoryBox.setBounds(330, 60, 120, 25);
        panel.add(categoryBox);

        JButton addButton = new JButton("Add Expense");
        addButton.setBounds(500, 60, 180, 30);
        styleButton(addButton, new Color(0,150,136));
        panel.add(addButton);

        // Table
        String[] columns = {"Date", "Amount", "Category"};
        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);
        table.setBackground(new Color(40,40,40));
        table.setForeground(Color.WHITE);
        table.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(30, 120, 720, 250);
        panel.add(scroll);

        // Buttons
        JButton monthlyBtn = new JButton("Monthly Report");
        JButton yearlyBtn = new JButton("Yearly Report");
        JButton wasteBtn = new JButton("Find Waste");
        JButton deleteBtn = new JButton("Delete");

        monthlyBtn.setBounds(50, 400, 150, 35);
        yearlyBtn.setBounds(220, 400, 150, 35);
        wasteBtn.setBounds(390, 400, 150, 35);
        deleteBtn.setBounds(560, 400, 150, 35);

        styleButton(monthlyBtn, new Color(33,150,243));
        styleButton(yearlyBtn, new Color(76,175,80));
        styleButton(wasteBtn, new Color(255,87,34));
        styleButton(deleteBtn, new Color(244,67,54));

        panel.add(monthlyBtn);
        panel.add(yearlyBtn);
        panel.add(wasteBtn);
        panel.add(deleteBtn);

        // ================= ACTIONS =================

        addButton.addActionListener(e -> {
            String amount = amountField.getText();
            String category = categoryBox.getSelectedItem().toString();

            if(amount.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Enter amount!");
                return;
            }

            model.addRow(new Object[]{
                    LocalDate.now(),
                    amount,
                    category
            });

            amountField.setText("");
        });

        monthlyBtn.addActionListener(e -> {
            String m = JOptionPane.showInputDialog("Enter Month (MM):");
            double total = 0;

            for(int i=0;i<model.getRowCount();i++) {
                String date = model.getValueAt(i,0).toString();
                if(date.substring(5,7).equals(m)) {
                    total += Double.parseDouble(model.getValueAt(i,1).toString());
                }
            }

            JOptionPane.showMessageDialog(null,"Monthly Total = "+total);
        });

        yearlyBtn.addActionListener(e -> {
            String y = JOptionPane.showInputDialog("Enter Year (YYYY):");
            double total = 0;

            for(int i=0;i<model.getRowCount();i++) {
                String date = model.getValueAt(i,0).toString();
                if(date.substring(0,4).equals(y)) {
                    total += Double.parseDouble(model.getValueAt(i,1).toString());
                }
            }

            JOptionPane.showMessageDialog(null,"Yearly Total = "+total);
        });

        wasteBtn.addActionListener(e -> {
            HashMap<String,Double> map = new HashMap<>();

            for(int i=0;i<model.getRowCount();i++) {
                String cat = model.getValueAt(i,2).toString();
                double amt = Double.parseDouble(model.getValueAt(i,1).toString());

                map.put(cat, map.getOrDefault(cat,0.0)+amt);
            }

            String maxCat="";
            double max=0;

            for(String k: map.keySet()) {
                if(map.get(k)>max) {
                    max=map.get(k);
                    maxCat=k;
                }
            }

            JOptionPane.showMessageDialog(null,"Max Spending: "+maxCat+" = "+max);
        });

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row!=-1) model.removeRow(row);
            else JOptionPane.showMessageDialog(null,"Select row!");
        });

        add(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Button styling
    void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(color.brighter());
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(color);
            }
        });
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}