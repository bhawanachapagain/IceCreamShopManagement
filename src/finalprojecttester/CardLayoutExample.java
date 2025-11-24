package finalprojecttester;

import javax.swing.*;

import finalprojecttester.ICSManager;
import finalprojecttester.ICSManager.IceCreamFlavor;
import finalprojecttester.ICSManager.Threshold;
import finalprojecttester.ICSManager.ClockedIn;
import finalprojecttester.ICSManager.Position;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CardLayoutExample extends JFrame implements ActionListener {
    JPanel cardPanel;
    CardLayout cardLayout;
    JButton btn1, btn2, btn3, btn4;

    private static ICSManager iceCreamManager = new ICSManager();
    private static JTextArea displayArea, displayArea2, displayArea3, displayArea4;
    private static JTextField typeField, dateField, timeField;
    private static JComboBox<IceCreamFlavor> flavorComboBox;
    private static JComboBox<Threshold> thresholdComboBox;
    private static JComboBox<ClockedIn> clockedIn;
    private static JComboBox<Position> position;

    public CardLayoutExample() {
        setTitle("CardLayout Example");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);

        cardPanel = new JPanel();
        cardLayout = new CardLayout();
        cardPanel.setLayout(cardLayout);

        JPanel panel1 = new JPanel();
        panel1.setLayout(null);
        panel1.setBackground(Color.LIGHT_GRAY);


        JPanel panel2 = new JPanel();
        panel2.setLayout(null);
        panel2.setBackground(Color.LIGHT_GRAY);


        JPanel panel3 = new JPanel();
        panel3.setLayout(null);
        panel3.setBackground(Color.LIGHT_GRAY);


        JPanel panel4 = new JPanel();
        panel4.setLayout(null);
        panel4.setBackground(Color.LIGHT_GRAY);


        cardPanel.add(panel1, "1");
        cardPanel.add(panel2, "2");
        cardPanel.add(panel3, "3");
        cardPanel.add(panel4, "4");

        btn1 = new JButton("Sales");
        btn2 = new JButton("Inventory");
        btn3 = new JButton("Orders");
        btn4 = new JButton("Employees");

        btn1.addActionListener(this);
        btn2.addActionListener(this);
        btn3.addActionListener(this);
        btn4.addActionListener(this);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btn1);
        buttonPanel.add(btn2);
        buttonPanel.add(btn3);
        buttonPanel.add(btn4);

        add(cardPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.NORTH);

        setVisible(true);
        //panel 1 Sales
        JLabel dateStartLabel = new JLabel("Date Start:");
        dateStartLabel.setBounds(10, 10, 80, 20);
        panel1.add(dateStartLabel);

        JLabel dateEndLabel = new JLabel("Date End:");
        dateEndLabel.setBounds(10, 40, 80, 20);
        panel1.add(dateEndLabel);

        JLabel flavorLabel = new JLabel("Flavor:");
        flavorLabel.setBounds(10, 70, 80, 20);
        panel1.add(flavorLabel);

        typeField = new JTextField();
        typeField.setBounds(90, 10, 100, 20);
        panel1.add(typeField);

        dateField = new JTextField();
        dateField.setBounds(90, 40, 100, 20);
        panel1.add(dateField);

        flavorComboBox = new JComboBox<>(IceCreamFlavor.values());
        flavorComboBox.setBounds(90, 70, 150, 20);
        panel1.add(flavorComboBox);
        //buttons on GUI
        JButton filterButton = new JButton("Filter");
        filterButton.setBounds(10, 130, 100, 30);
        panel1.add(filterButton);

        JButton removeButton = new JButton("Remove Filter");
        removeButton.setBounds(120, 130, 120, 30);
        panel1.add(removeButton);

        JButton sortByDateButton = new JButton("Sort by Date");
        sortByDateButton.setBounds(380, 130, 120, 30);
        panel1.add(sortByDateButton);

        JButton sortByPriceButton = new JButton("Sort by Price");
        sortByPriceButton.setBounds(250, 130, 120, 30);
        panel1.add(sortByPriceButton);
        //creates display area an makes it read only
        displayArea = new JTextArea();
        displayArea.setEditable(false);

        // Wrap the displayArea in a JScrollPane
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(10, 170, 1000, 400);
        panel1.add(scrollPane);

        //Panel 2 Inventory
        JLabel flavor2Label = new JLabel("Flavor:");
        flavor2Label.setBounds(10, 10, 80, 20);
        panel2.add(flavor2Label);

        JLabel thresholdLabel = new JLabel("Threshold:");
        thresholdLabel.setBounds(10, 40, 80, 20);
        panel2.add(thresholdLabel);

        flavorComboBox = new JComboBox<>(IceCreamFlavor.values());
        flavorComboBox.setBounds(90, 10, 150, 20);
        panel2.add(flavorComboBox);

        thresholdComboBox = new JComboBox<>(Threshold.values());
        thresholdComboBox.setBounds(90, 40, 150, 20);
        panel2.add(thresholdComboBox);
        //buttons on GUI
        JButton filterButton2 = new JButton("Filter");
        filterButton2.setBounds(10, 130, 100, 30);
        panel2.add(filterButton2);

        JButton removeButton2 = new JButton("Remove Filter");
        removeButton2.setBounds(120, 130, 120, 30);
        panel2.add(removeButton2);

        JButton sortByQuantityButton = new JButton("Sort by Quantity");
        sortByQuantityButton.setBounds(380, 130, 140, 30);
        panel2.add(sortByQuantityButton);

        JButton sortByAgeButton = new JButton("Sort by Price");
        sortByAgeButton.setBounds(250, 130, 120, 30);
        panel2.add(sortByAgeButton);
        //creates display area an makes it read only
        displayArea2 = new JTextArea();
        displayArea2.setEditable(false);

        // Wrap the displayArea in a JScrollPane
        JScrollPane scrollPane2 = new JScrollPane(displayArea2);
        scrollPane2.setBounds(10, 170, 1000, 400);
        panel2.add(scrollPane2);

        //Panel 3 Orders
        JLabel timeStartLabel = new JLabel("Time Start:");
        timeStartLabel.setBounds(10, 10, 80, 20);
        panel3.add(timeStartLabel);

        JLabel timeEndLabel = new JLabel("Time End:");
        timeEndLabel.setBounds(10, 40, 80, 20);
        panel3.add(timeEndLabel);

        JLabel flavorLabel3 = new JLabel("Flavor:");
        flavorLabel3.setBounds(10, 70, 80, 20);
        panel3.add(flavorLabel3);

        JTextField timeStartField= new JTextField();
        timeStartField.setBounds(90, 10, 100, 20);
        panel3.add(timeStartField);

        JTextField timeEndField = new JTextField();
        timeEndField.setBounds(90, 40, 100, 20);
        panel3.add(timeEndField);

        JComboBox<IceCreamFlavor> flavorComboBox3 = new JComboBox<>(IceCreamFlavor.values());
        flavorComboBox3.setBounds(90, 70, 150, 20);
        panel3.add(flavorComboBox3);
        //buttons on GUI

        JButton filterButton3 = new JButton("Filter");
        filterButton3.setBounds(10, 130, 100, 30);
        panel3.add(filterButton3);

        JButton removeButton3 = new JButton("Remove Filter");
        removeButton3.setBounds(120, 130, 120, 30);
        panel3.add(removeButton3);

        JButton sortByTimeButton = new JButton("Sort by Time");
        sortByTimeButton.setBounds(380, 130, 120, 30);
        panel3.add(sortByTimeButton);

        JButton sortByPriceButton3 = new JButton("Sort by Price");
        sortByPriceButton3.setBounds(250, 130, 120, 30);
        panel3.add(sortByPriceButton3);
        //creates display area an makes it read only
        displayArea = new JTextArea();
        displayArea.setEditable(false);

        // Wrap the displayArea in a JScrollPane
        JScrollPane scrollPane3 = new JScrollPane(displayArea3);
        scrollPane3.setBounds(10, 170, 1000, 400);
        panel3.add(scrollPane3);

        //Panel 4 Employees
        JLabel positionLabel = new JLabel("Position:");
        positionLabel.setBounds(10, 10, 80, 20);
        panel4.add(positionLabel);


        JLabel clockInLabel = new JLabel("Clocked In:");
        clockInLabel.setBounds(10, 40, 80, 20);
        panel4.add(clockInLabel);

        JComboBox<Position> position = new JComboBox<>(Position.values());
        position.setBounds(90, 10, 100, 20);
        panel4.add(position);

        JComboBox<ClockedIn> clockedIn = new JComboBox<>(ClockedIn.values());
        clockedIn.setBounds(90, 40, 100, 20);
        panel4.add(clockedIn);
        //buttons on GUI

        JButton filterButton4 = new JButton("Filter");
        filterButton4.setBounds(10, 130, 100, 30);
        panel4.add(filterButton4);

        JButton removeButton4 = new JButton("Remove Filter");
        removeButton4.setBounds(120, 130, 120, 30);
        panel4.add(removeButton4);

        JButton sortByNameButton = new JButton("Sort by Name");
        sortByNameButton.setBounds(380, 130, 120, 30);
        panel4.add(sortByNameButton);

        JButton sortByWageButton = new JButton("Sort by Wage");
        sortByWageButton.setBounds(250, 130, 120, 30);
        panel4.add(sortByWageButton);
        //creates display area an makes it read only
        displayArea = new JTextArea();
        displayArea.setEditable(false);

        // Wrap the displayArea in a JScrollPane
        JScrollPane scrollPane4 = new JScrollPane(displayArea4);
        scrollPane4.setBounds(10, 170, 1000, 400);
        panel4.add(scrollPane4);

        filterButton.addActionListener(e -> filterTable());
        removeButton.addActionListener(e -> removeFilter());
        sortByDateButton.addActionListener(e -> sortByDate());
        sortByPriceButton.addActionListener(e -> sortByPrice());
        sortByQuantityButton.addActionListener(e -> sortByQuantity());
        sortByTimeButton.addActionListener(e -> sortByTime());
    }

    private static void filterTable()
    {

    }
    private static void removeFilter()
    {

    }
    private static void sortByDate()
    {

    }
    private static void sortByPrice()
    {

    }
    private static void sortByQuantity()
    {

    }
    private static void sortByTime()
    {

    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == btn1)
        {
            cardLayout.show(cardPanel, "1");
        }
        else if (e.getSource() == btn2)
        {
            cardLayout.show(cardPanel, "2");
        }
        else if (e.getSource() == btn3)
        {
            cardLayout.show(cardPanel, "3");
        }
        else if (e.getSource() == btn4)
        {
            cardLayout.show(cardPanel,  "4");
        }
    }

    public static void main(String[] args) {
        new CardLayoutExample();
    }
}

