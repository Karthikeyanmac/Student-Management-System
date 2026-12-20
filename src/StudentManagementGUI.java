
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.*;

public class StudentManagementGUI extends JFrame {

    // DATABASE CONNECTION DETAILS
    private static final String URL =
            "jdbc:mysql://localhost:3306/student_db";

    private static final String USER = "root";

    // Replace with your own MySQL root password
    private static final String PASSWORD = "YOUR_ACTUAL_MYSQL_PASSWORD";

    // STARLIGHT BLUE THEME

    private final Color NAVY = new Color(16, 27, 53);
    private final Color BLUE = new Color(35, 105, 216);
    private final Color SKY = new Color(114, 191, 255);
    private final Color BG = new Color(234, 241, 255);
    private final Color WHITE = Color.WHITE;

    // INPUT FIELDS
    private JTextField idField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField departmentField;
    private JTextField searchField;

    // TABLE COMPONENTS
    private JTable table;
    private DefaultTableModel model;

    // ORIGINAL ID OF SELECTED STUDENT
    private String selectedOriginalId = null;

    // DASHBOARD LABELS
    private JLabel totalStudentsLabel;
    private JLabel totalDepartmentsLabel;
    private JLabel latestStudentsLabel;
    private JLabel averageAgeLabel;


    // CONSTRUCTOR
    public StudentManagementGUI() {

        setTitle("Student Management System");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        getContentPane().setBackground(BG);


        // HEADER
        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(NAVY);

        header.setBorder(
                BorderFactory.createEmptyBorder(22, 30, 22, 30)
        );

        JLabel title = new JLabel(
                "STUDENT MANAGEMENT SYSTEM"
        );

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 24)
        );

        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
                "Academic Records Dashboard"
        );

        subtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        subtitle.setForeground(SKY);

        JPanel heading = new JPanel(
                new GridLayout(2, 1, 0, 5)
        );

        heading.setOpaque(false);

        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);


        // MAIN CONTENT
        JPanel main = new JPanel(
                new BorderLayout(15, 15)
        );

        main.setOpaque(false);

        main.setBorder(
                BorderFactory.createEmptyBorder(5, 25, 20, 25)
        );


        // STUDENT FORM
        JPanel form = new JPanel(
                new GridLayout(2, 4, 12, 12)
        );

        form.setBackground(WHITE);

        form.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 224, 245)
                        ),
                        BorderFactory.createEmptyBorder(
                                15, 15, 15, 15
                        )
                )
        );


        // INPUT FIELDS
        idField = new JTextField();

        idField.setEditable(true);

        idField.setToolTipText(
                "Leave empty for automatic ID"
        );

        nameField = new JTextField();
        ageField = new JTextField();
        departmentField = new JTextField();


        // FORM LABELS
        form.add(new JLabel("Student ID"));
        form.add(new JLabel("Student Name"));
        form.add(new JLabel("Age"));
        form.add(new JLabel("Department"));

        form.add(idField);
        form.add(nameField);
        form.add(ageField);
        form.add(departmentField);


        // BUTTON PANEL
        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 12)
        );

        buttons.setOpaque(false);


        JButton addButton =
                createButton("Add Student", BLUE);

        JButton updateButton =
                createButton("Update", NAVY);

        JButton deleteButton =
                createButton(
                        "Delete",
                        new Color(205, 65, 75)
                );

        JButton clearButton =
                createButton(
                        "Clear",
                        new Color(100, 120, 150)
                );

        JButton refreshButton =
                createButton(
                        "Refresh",
                        new Color(55, 145, 190)
                );


        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);
        buttons.add(refreshButton);


        // TOP SECTION
        JPanel top = new JPanel(
                new BorderLayout()
        );

        top.setOpaque(false);

        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);


        // DASHBOARD LABELS
        totalStudentsLabel = new JLabel("0");
        totalDepartmentsLabel = new JLabel("0");
        latestStudentsLabel = new JLabel("0");
        averageAgeLabel = new JLabel("0");


        // DASHBOARD PANEL
        JPanel dashboard = new JPanel(
                new GridLayout(1, 4, 12, 12)
        );

        dashboard.setOpaque(false);

        dashboard.add(
                createDashboardCard(
                        "Total Students",
                        totalStudentsLabel
                )
        );

        dashboard.add(
                createDashboardCard(
                        "Departments",
                        totalDepartmentsLabel
                )
        );

        dashboard.add(
                createDashboardCard(
                        "Latest 5 IDs",
                        latestStudentsLabel
                )
        );

        dashboard.add(
                createDashboardCard(
                        "Average Age",
                        averageAgeLabel
                )
        );


        // COMBINE FORM AND DASHBOARD
        JPanel upperSection = new JPanel(
                new BorderLayout(0, 12)
        );

        upperSection.setOpaque(false);

        upperSection.add(top, BorderLayout.NORTH);

        upperSection.add(
                dashboard,
                BorderLayout.SOUTH
        );

        main.add(
                upperSection,
                BorderLayout.NORTH
        );


        // SEARCH PANEL
        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        searchPanel.setBackground(WHITE);

        searchField = new JTextField(20);

        JButton searchButton =
                createButton("Search", BLUE);

        searchPanel.add(
                new JLabel("Search Student:")
        );

        searchPanel.add(searchField);
        searchPanel.add(searchButton);


        // TABLE MODEL
        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Name",
                        "Age",
                        "Department"
                },
                0
        ) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column
            ) {
                return false;
            }
        };


        // STUDENT TABLE
        table = new JTable(model);

        table.setRowHeight(32);

        table.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        table.setSelectionBackground(
                new Color(205, 225, 255)
        );

        table.setSelectionForeground(NAVY);

        table.setGridColor(
                new Color(225, 234, 248)
        );


        // TABLE HEADER
        JTableHeader tableHeader =
                table.getTableHeader();

        tableHeader.setBackground(NAVY);

        tableHeader.setForeground(WHITE);

        tableHeader.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        tableHeader.setPreferredSize(
                new Dimension(0, 38)
        );


        // TABLE PANEL
        JPanel tablePanel = new JPanel(
                new BorderLayout(0, 8)
        );

        tablePanel.setBackground(WHITE);

        tablePanel.setBorder(
                BorderFactory.createEmptyBorder(
                        12, 12, 12, 12
                )
        );

        tablePanel.add(
                searchPanel,
                BorderLayout.NORTH
        );

        tablePanel.add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        main.add(
                tablePanel,
                BorderLayout.CENTER
        );

        add(main, BorderLayout.CENTER);


        // BUTTON ACTIONS
        addButton.addActionListener(
                e -> addStudent()
        );

        updateButton.addActionListener(
                e -> updateStudent()
        );

        deleteButton.addActionListener(
                e -> deleteStudent()
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        refreshButton.addActionListener(
                e -> loadStudents()
        );

        searchButton.addActionListener(
                e -> searchStudents()
        );

        searchField.addActionListener(
                e -> searchStudents()
        );


        // SELECT STUDENT FROM TABLE
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && table.getSelectedRow() != -1) {

                int row = table.getSelectedRow();

                selectedOriginalId =
                        model.getValueAt(row, 0).toString();

                idField.setText(
                        model.getValueAt(row, 0).toString()
                );

                nameField.setText(
                        model.getValueAt(row, 1).toString()
                );

                ageField.setText(
                        model.getValueAt(row, 2).toString()
                );

                departmentField.setText(
                        model.getValueAt(row, 3).toString()
                );
            }
        });


        // LOAD DATABASE RECORDS
        loadStudents();
    }


    // CREATE BUTTON STYLE
    private JButton createButton(
            String text,
            Color color
    ) {

        JButton button = new JButton(text);

        button.setBackground(color);

        button.setForeground(WHITE);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        button.setFocusPainted(false);

        button.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 18, 10, 18
                )
        );

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }


    // CREATE DASHBOARD CARD
    private JPanel createDashboardCard(
            String title,
            JLabel valueLabel
    ) {

        JPanel card = new JPanel(
                new GridLayout(2, 1, 5, 5)
        );

        card.setBackground(WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 224, 245)
                        ),
                        BorderFactory.createEmptyBorder(
                                12, 18, 12, 18
                        )
                )
        );

        JLabel heading = new JLabel(title);

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        heading.setForeground(NAVY);

        valueLabel.setText("0");

        valueLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 25)
        );

        valueLabel.setForeground(BLUE);

        card.add(heading);
        card.add(valueLabel);

        return card;
    }


    // DATABASE CONNECTION
    private Connection connect() throws SQLException {

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }


    // VALIDATE INPUT FIELDS
    private boolean validateFields() {

        String name =
                nameField.getText().trim();

        String ageText =
                ageField.getText().trim();

        String department =
                departmentField.getText().trim();


        if (name.isEmpty()
                || ageText.isEmpty()
                || department.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all student details!"
            );

            return false;
        }


        try {

            int age = Integer.parseInt(ageText);

            if (age <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Age must be greater than zero!"
                );

                return false;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid age!"
            );

            return false;
        }

        return true;
    }


    // ADD STUDENT
    private void addStudent() {

        if (!validateFields()) {
            return;
        }

        String enteredId =
                idField.getText().trim();

        String sql;

        if (enteredId.isEmpty()) {

            sql = "INSERT INTO students(name, age, department) "
                    + "VALUES(?,?,?)";

        } else {

            sql = "INSERT INTO students(id, name, age, department) "
                    + "VALUES(?,?,?,?)";
        }


        try (Connection con = connect();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            if (enteredId.isEmpty()) {

                ps.setString(
                        1,
                        nameField.getText().trim()
                );

                ps.setInt(
                        2,
                        Integer.parseInt(
                                ageField.getText().trim()
                        )
                );

                ps.setString(
                        3,
                        departmentField.getText().trim()
                );

            } else {

                ps.setInt(
                        1,
                        Integer.parseInt(enteredId)
                );

                ps.setString(
                        2,
                        nameField.getText().trim()
                );

                ps.setInt(
                        3,
                        Integer.parseInt(
                                ageField.getText().trim()
                        )
                );

                ps.setString(
                        4,
                        departmentField.getText().trim()
                );
            }


            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Student Added Successfully!"
            );

            clearFields();

            loadStudents();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid numeric Student ID!"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + e.getMessage()
            );
        }
    }


    // DISPLAY STUDENTS
    private void loadStudents() {

        model.setRowCount(0);

        String sql =
                "SELECT * FROM students ORDER BY id";


        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                model.addRow(
                        new Object[]{
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getInt("age"),
                                rs.getString("department")
                        }
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + e.getMessage()
            );
        }

        // UPDATE DASHBOARD AFTER LOADING RECORDS
        loadDashboardStats();
    }


    // DASHBOARD STATISTICS
    private void loadDashboardStats() {

        String sql =
                "SELECT COUNT(*) AS total, "
                        + "COUNT(DISTINCT department) AS departments, "
                        + "AVG(age) AS averageAge "
                        + "FROM students";


        // Counts the five highest student IDs,
        // or fewer if the table has fewer than five records.
        String latestSql =
                "SELECT COUNT(*) FROM ("
                        + "SELECT id FROM students "
                        + "ORDER BY id DESC LIMIT 5"
                        + ") AS latest_students";


        try (Connection con = connect();
             Statement st = con.createStatement()) {

            // TOTAL, DEPARTMENTS AND AVERAGE AGE
            try (ResultSet rs =
                         st.executeQuery(sql)) {

                if (rs.next()) {

                    totalStudentsLabel.setText(
                            String.valueOf(
                                    rs.getInt("total")
                            )
                    );

                    totalDepartmentsLabel.setText(
                            String.valueOf(
                                    rs.getInt("departments")
                            )
                    );

                    double averageAge =
                            rs.getDouble("averageAge");

                    averageAgeLabel.setText(
                            rs.wasNull()
                                    ? "0.0"
                                    : String.format("%.1f", averageAge)
                    );
                }
            }


            // LATEST FIVE IDS
            try (ResultSet rs =
                         st.executeQuery(latestSql)) {

                if (rs.next()) {

                    latestStudentsLabel.setText(
                            String.valueOf(rs.getInt(1))
                    );
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Dashboard Error: " + e.getMessage()
            );
        }
    }


    // UPDATE STUDENT
    private void updateStudent() {

        if (selectedOriginalId == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student from the table first!"
            );

            return;
        }


        if (!validateFields()) {
            return;
        }


        try {

            int newId =
                    Integer.parseInt(
                            idField.getText().trim()
                    );

            int oldId =
                    Integer.parseInt(selectedOriginalId);


            String sql =
                    "UPDATE students "
                            + "SET id=?, name=?, age=?, department=? "
                            + "WHERE id=?";


            try (Connection con = connect();
                 PreparedStatement ps =
                         con.prepareStatement(sql)) {

                ps.setInt(1, newId);

                ps.setString(
                        2,
                        nameField.getText().trim()
                );

                ps.setInt(
                        3,
                        Integer.parseInt(
                                ageField.getText().trim()
                        )
                );

                ps.setString(
                        4,
                        departmentField.getText().trim()
                );

                ps.setInt(5, oldId);


                if (ps.executeUpdate() > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Student Updated Successfully!"
                    );

                    clearFields();

                    loadStudents();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Student Not Found!"
                    );
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid numeric Student ID!"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + e.getMessage()
            );
        }
    }


    // DELETE STUDENT
    private void deleteStudent() {

        if (selectedOriginalId == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student from the table first!"
            );

            return;
        }


        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );


        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }


        String sql =
                "DELETE FROM students WHERE id=?";


        try (Connection con = connect();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(
                    1,
                    Integer.parseInt(selectedOriginalId)
            );


            if (ps.executeUpdate() > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student Deleted Successfully!"
                );

                clearFields();

                loadStudents();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Student Not Found!"
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + e.getMessage()
            );
        }
    }


    // SEARCH STUDENT
    private void searchStudents() {

        model.setRowCount(0);

        String sql =
                "SELECT * FROM students "
                        + "WHERE name LIKE ? "
                        + "OR department LIKE ? "
                        + "ORDER BY id";


        try (Connection con = connect();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            String search =
                    "%" + searchField.getText().trim() + "%";


            ps.setString(1, search);
            ps.setString(2, search);


            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    model.addRow(
                            new Object[]{
                                    rs.getInt("id"),
                                    rs.getString("name"),
                                    rs.getInt("age"),
                                    rs.getString("department")
                            }
                    );
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + e.getMessage()
            );
        }
    }


    // CLEAR INPUT FIELDS
    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        departmentField.setText("");

        selectedOriginalId = null;

        table.clearSelection();
    }


    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            StudentManagementGUI gui =
                    new StudentManagementGUI();

            gui.setVisible(true);
        });
    }
}
