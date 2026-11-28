
package oop_ui;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.HyperlinkEvent;
import java.awt.*;
import java.awt.Desktop;
import java.net.URI;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;


public class Main extends JFrame {

    // COLORS
    private final Color BLUE = new Color(83, 112, 174);
    private final Color DARK_BLUE = new Color(29, 55, 103);
    private final Color LIGHT_BLUE = new Color(222, 237, 255);
    private final Color BG = new Color(245, 247, 251);

    // NAVIGATION
    private CardLayout cardLayout;
    private JPanel mainPanel;

    // APPOINTMENT INFORMATION
    private String purpose = "";
    private String region = "";
    private String outlet = "";

    private String firstName = "";
    private String middleName = "";
    private String lastName = "";
    private String email = "";
    private String mobile = "";

    // DATA STRUCTURES
//    private final List<CertificateInfo> certificates =
//            new ArrayList<>();
//
//    private final List<CertificateForm> certificateForms =
//            new ArrayList<>();
//
//    private final BookingManager bookingManager =
//            new BookingManager();
//
//    private Appointment currentAppointment;

    private LocalDate selectedDate;
    private String selectedTime = "";

    // FORM COMPONENTS
    private JComboBox<String> purposeBox;
    private JComboBox<String> regionBox;
    private JComboBox<String> outletBox;

    private JTextField firstField;
    private JTextField middleField;
    private JTextField lastField;
    private JTextField emailField;
    private JTextField mobileField;

    private JPanel certificateListPanel;
    private JCheckBox agreeInstructions;

    private JPanel calendarGrid;
    private JLabel monthLabel;
    private YearMonth currentMonth = YearMonth.now();

    private JPanel timeGrid;
    private JLabel selectedDateLabel;
    private JTextArea summaryArea;

    private final String[] TIMES = {
        "7:00 AM", "8:00 AM", "9:00 AM",
        "10:00 AM", "11:00 AM", "12:00 PM",
        "1:00 PM", "2:00 PM", "3:00 PM"
    };

    // CONSTRUCTOR
    public Main() {

        setTitle("Civil Registration Service Appointment System");
        setSize(1000, 750);
        setMinimumSize(new Dimension(800, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createWelcomePage(), "Welcome");
        mainPanel.add(createPurposePage(), "Purpose");
        //mainPanel.add(createRegionPage(), "Region");
//        mainPanel.add(createInstructionsPage(), "Instructions");
//        mainPanel.add(createPersonalPage(), "Personal");
//        mainPanel.add(createCertificatePage(), "Certificate");
//        mainPanel.add(createDatePage(), "Date");
//        mainPanel.add(createTimePage(), "Time");
//        mainPanel.add(createConfirmationPage(), "Confirmation");

        add(mainPanel);

        cardLayout.show(mainPanel, "Welcome");

        setVisible(true);
    }

    // ==========================================
    // REUSABLE UI METHODS
    // ==========================================

    private JPanel createPage(String title, String subtitle) {

        JPanel page = new JPanel(new BorderLayout(15, 15));
        page.setBackground(BG);
        page.setBorder(new EmptyBorder(25, 35, 25, 35));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(DARK_BLUE);

        JLabel subheading = new JLabel(subtitle);
        subheading.setFont(new Font("Arial", Font.PLAIN, 14));
        subheading.setForeground(Color.DARK_GRAY);

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.setBackground(BG);
        header.add(heading);
        header.add(subheading);

        page.add(header, BorderLayout.NORTH);

        return page;
    }

    private JPanel createContentPanel() {

        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);

        panel.setBorder(new CompoundBorder(
                new LineBorder(new Color(210, 218, 230)),
                new EmptyBorder(22, 22, 22, 22)));

        return panel;
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(BLUE);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 22, 10, 22));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private JTextField createTextField() {

        JTextField field = new JTextField(25);

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(250, 35));

        field.setBorder(new CompoundBorder(
                new LineBorder(BLUE),
                new EmptyBorder(5, 8, 5, 8)));

        return field;
    }

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(DARK_BLUE);

        return label;
    }

    private JPanel navigation(JButton back, JButton next) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG);

        if (back != null) {
            panel.add(back, BorderLayout.WEST);
        }

        if (next != null) {
            panel.add(next, BorderLayout.EAST);
        }

        return panel;
    }

    private void showPage(String page) {
        cardLayout.show(mainPanel, page);
    }

    // ==========================================
    // PAGE 1 - WELCOME
    // ==========================================

    private JPanel createWelcomePage() {

        JPanel page = new JPanel(new GridBagLayout());
        page.setBackground(Color.WHITE);

        JPanel content = new JPanel(new GridBagLayout());

        content.setBackground(new Color(172, 218, 255));
        content.setBorder(new LineBorder(BLUE, 2));
        content.setPreferredSize(new Dimension(780, 390));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.insets = new Insets(15, 20, 15, 20);

        JLabel welcome = new JLabel("Welcome to the");
        welcome.setFont(new Font("Arial", Font.PLAIN, 24));

        JLabel title = new JLabel(
                "<html><center>Civil Registration Service<br>"
                + "Appointment System</center></html>");

        title.setFont(new Font("Serif", Font.BOLD, 32));
        title.setForeground(DARK_BLUE);

        JButton bookButton = createButton("Book Appointment");

        gbc.gridy = 0;
        content.add(welcome, gbc);

        gbc.gridy = 1;
        content.add(title, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(60, 20, 20, 20);

        content.add(bookButton, gbc);

        page.add(content);

        bookButton.addActionListener(e -> showPage("Purpose"));

        return page;
    }

    // ==========================================
    // PAGE 2 - APPOINTMENT PURPOSE
    // ==========================================

    private JPanel createPurposePage() {

        JPanel page = createPage(
                "Appointment Purpose",
                "Please select the purpose of your appointment.");

        JPanel content = createContentPanel();
        content.setLayout(new GridBagLayout());

        String[] purposes = {
            "-- Select Purpose --",
            "Get copy/ies of civil registry document/s and certification/s",
            "For first-time Court Decrees and Legal Instruments (CDLI) request",
            "For consultation through Public Assistance and Complaints Desk",
            "For submission of compliance of supporting documents per PSA Feedback Form",
            "For Delayed Registration",
            "Mobile Application Service",
            "Birth Registration Assistance Project",
            "Others, specify"
        };

        purposeBox = new JComboBox<>(purposes);

        purposeBox.setFont(new Font("Arial", Font.PLAIN, 14));

        JTextField otherPurposeField = createTextField();
        otherPurposeField.setEnabled(false);

        JPanel form = new JPanel(new GridLayout(4, 1, 10, 10));
        form.setBackground(Color.WHITE);

        form.add(createLabel("What is the purpose of your appointment?"));
        form.add(purposeBox);

        form.add(createLabel(
                "If you selected 'Others, specify', enter your purpose:"));

        form.add(otherPurposeField);

        purposeBox.addActionListener(e -> {

            boolean isOther = "Others, specify".equals(
                    purposeBox.getSelectedItem());

            otherPurposeField.setEnabled(isOther);

            if (!isOther) {
                otherPurposeField.setText("");
            }
        });

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(20, 20, 20, 20);

        content.add(form, gbc);

        JButton back = createButton("Back");
        JButton next = createButton("Next");

        back.addActionListener(e -> showPage("Welcome"));

        next.addActionListener(e -> {

            if (purposeBox.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(this,
                        "Please select an appointment purpose.");

                return;
            }

            String selectedPurpose =
                    purposeBox.getSelectedItem().toString();

            if ("Others, specify".equals(selectedPurpose)) {

                String customPurpose =
                        otherPurposeField.getText().trim();

                if (customPurpose.isEmpty()) {

                    JOptionPane.showMessageDialog(this,
                            "Please specify your appointment purpose.");

                    otherPurposeField.requestFocusInWindow();

                    return;
                }

                purpose = "Others, specify: " + customPurpose;

            } else {

                purpose = selectedPurpose;
            }

            showPage("Region");
        });

        page.add(content, BorderLayout.CENTER);
        page.add(navigation(back, next), BorderLayout.SOUTH);

     return page;
    
    }
     public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {

                new Main();
            }
        });
    }
}