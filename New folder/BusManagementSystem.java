import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

class Bus {
    int busNo, seats;
    String source, destination, driver;

    Bus(int no, String s, String d, String dr, int seat) {
        busNo = no;
        source = s;
        destination = d;
        driver = dr;
        seats = seat;
    }
}

class Booking {
    int ticketNo, busNo;
    String passenger;

    Booking(int t, int b, String p) {
        ticketNo = t;
        busNo = b;
        passenger = p;
    }
}

public class BusManagementSystem extends JFrame {

    JTextField noField, sourceField, destField, driverField, seatField;
    JTable busTable, ticketTable;
    DefaultTableModel busModel, ticketModel;

    ArrayList<Bus> buses = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();
    int ticketCount = 101;

    BusManagementSystem() {
        setTitle("Bus Management System");
        setSize(950, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(15, 15));
        root.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        root.setBackground(new Color(240, 244, 248));

        // Heading
        JLabel heading = new JLabel("BUS MANAGEMENT SYSTEM", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(new Color(20, 80, 120));
        heading.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));
        root.add(heading, BorderLayout.NORTH);

        // Form
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Bus Details"));
        form.setBackground(Color.WHITE);

        noField = new JTextField();
        sourceField = new JTextField();
        destField = new JTextField();
        driverField = new JTextField();
        seatField = new JTextField();

        form.add(new JLabel("Bus Number:"));
        form.add(noField);
        form.add(new JLabel("Source:"));
        form.add(sourceField);
        form.add(new JLabel("Destination:"));
        form.add(destField);
        form.add(new JLabel("Driver Name:"));
        form.add(driverField);
        form.add(new JLabel("Seats:"));
        form.add(seatField);

        // Buttons
        JButton addButton = new JButton("Add Bus");
        JButton clearButton = new JButton("Clear");
        JButton searchButton = new JButton("Search Bus");
        JButton bookButton = new JButton("Book Ticket");
        JButton cancelButton = new JButton("Cancel Ticket");

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        buttons.setBackground(new Color(240, 244, 248));
        buttons.add(addButton);
        buttons.add(clearButton);
        buttons.add(searchButton);
        buttons.add(bookButton);
        buttons.add(cancelButton);

        JPanel formSection = new JPanel(new BorderLayout(10, 10));
        formSection.setBackground(new Color(240, 244, 248));
        formSection.add(form, BorderLayout.CENTER);
        formSection.add(buttons, BorderLayout.SOUTH);

        // Bus table
        busModel = new DefaultTableModel(
            new String[]{"Bus No", "Source", "Destination", "Driver", "Seats"}, 0);
        busTable = new JTable(busModel);
        busTable.setRowHeight(25);
        busTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane busPane = new JScrollPane(busTable);
        busPane.setBorder(BorderFactory.createTitledBorder("Bus Records"));

        // Ticket table
        ticketModel = new DefaultTableModel(
            new String[]{"Ticket No", "Bus No", "Passenger"}, 0);
        ticketTable = new JTable(ticketModel);
        ticketTable.setRowHeight(25);
        ticketTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane ticketPane = new JScrollPane(ticketTable);
        ticketPane.setBorder(BorderFactory.createTitledBorder("Ticket Records"));

        // Tabs
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Bus Records", busPane);
        tabs.addTab("Ticket Records", ticketPane);

        // Center layout
        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setBackground(new Color(240, 244, 248));
        center.add(formSection, BorderLayout.NORTH);
        center.add(tabs, BorderLayout.CENTER);

        root.add(center, BorderLayout.CENTER);
        setContentPane(root);

        // Sample buses
        buses.add(new Bus(101, "Pune", "Mumbai", "Rahul", 40));
        buses.add(new Bus(102, "Pune", "Nashik", "Amit", 35));
        buses.add(new Bus(103, "Mumbai", "Goa", "Suresh", 30));
        updateBusTable();

        // Add bus
        addButton.addActionListener(e -> {
            try {
                int no = Integer.parseInt(noField.getText().trim());
                int seats = Integer.parseInt(seatField.getText().trim());

                if (findBus(no) != null) {
                    JOptionPane.showMessageDialog(this, "Bus already exists!");
                    return;
                }

                if (seats <= 0) {
                    JOptionPane.showMessageDialog(this, "Seats must be positive!");
                    return;
                }

                if (sourceField.getText().trim().isEmpty() ||
                    destField.getText().trim().isEmpty() ||
                    driverField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Fill all details!");
                    return;
                }

                buses.add(new Bus(no, sourceField.getText().trim(),
                    destField.getText().trim(), driverField.getText().trim(), seats));

                updateBusTable();
                clearFields();
                JOptionPane.showMessageDialog(this, "Bus added successfully!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Enter valid Bus Number and Seats!");
            }
        });

        // Clear
        clearButton.addActionListener(e -> clearFields());

        // Search
        searchButton.addActionListener(e -> {
            try {
                int no = Integer.parseInt(noField.getText().trim());
                Bus b = findBus(no);

                if (b == null) {
                    JOptionPane.showMessageDialog(this, "Bus not found!");
                } else {
                    sourceField.setText(b.source);
                    destField.setText(b.destination);
                    driverField.setText(b.driver);
                    seatField.setText(String.valueOf(b.seats));
                    JOptionPane.showMessageDialog(this, "Bus found!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter Bus Number!");
            }
        });

        // Book ticket
        bookButton.addActionListener(e -> {
            int row = busTable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a bus from Bus Records!");
                return;
            }

            int no = (int) busModel.getValueAt(row, 0);
            Bus b = findBus(no);

            if (b == null || b.seats <= 0) {
                JOptionPane.showMessageDialog(this, "No seats available!");
                return;
            }

            String name = JOptionPane.showInputDialog(this, "Enter Passenger Name:");

            if (name != null && !name.trim().isEmpty()) {
                bookings.add(new Booking(ticketCount++, no, name.trim()));
                b.seats--;
                updateBusTable();
                updateTicketTable();
                JOptionPane.showMessageDialog(this, "Ticket booked successfully!");
            }
        });

        // Cancel ticket
        cancelButton.addActionListener(e -> {
            int row = ticketTable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a ticket from Ticket Records!");
                return;
            }

            int ticket = (int) ticketModel.getValueAt(row, 0);
            Booking selected = null;

            for (Booking b : bookings) {
                if (b.ticketNo == ticket) {
                    selected = b;
                    break;
                }
            }

            if (selected != null) {
                Bus b = findBus(selected.busNo);
                if (b != null) b.seats++;

                bookings.remove(selected);
                updateBusTable();
                updateTicketTable();
                JOptionPane.showMessageDialog(this, "Ticket cancelled successfully!");
            }
        });
    }

    Bus findBus(int no) {
        for (Bus b : buses)
            if (b.busNo == no) return b;
        return null;
    }

    void updateBusTable() {
        busModel.setRowCount(0);
        for (Bus b : buses)
            busModel.addRow(new Object[]{
                b.busNo, b.source, b.destination, b.driver, b.seats
            });
    }

    void updateTicketTable() {
        ticketModel.setRowCount(0);
        for (Booking b : bookings)
            ticketModel.addRow(new Object[]{
                b.ticketNo, b.busNo, b.passenger
            });
    }

    void clearFields() {
        noField.setText("");
        sourceField.setText("");
        destField.setText("");
        driverField.setText("");
        seatField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BusManagementSystem().setVisible(true);
        });
    }
}