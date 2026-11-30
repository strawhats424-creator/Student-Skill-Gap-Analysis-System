
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.sql.*;
import java.util.ArrayList;

public class Dashboard extends JFrame {

    // THEME
    private final Color NAVY = new Color(24, 42, 76);
    private final Color BLUE = new Color(55, 112, 190);
    private final Color LIGHT_BLUE = new Color(230, 240, 255);
    private final Color BG = new Color(245, 247, 252);
    private final Color WHITE = Color.WHITE;
    private final Color GREEN = new Color(38, 155, 112);
    private final Color ORANGE = new Color(224, 145, 55);
    private final Color RED = new Color(205, 75, 75);
    private final Color TEXT = new Color(65, 75, 95);
    private final Color BORDER = new Color(225, 230, 240);

    // Enter your NEW MySQL password here.
    private final String DB_PASSWORD = "YOUR_MYSQL_PASSWORD";

    private JPanel contentPanel;
    private CardLayout cardLayout;

    public Dashboard() {
        setTitle("Student Skill Gap Analysis System");
        setSize(1200, 780);
        setMinimumSize(new Dimension(1000, 680));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        add(createSidebar(), BorderLayout.WEST);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BG);
        contentPanel.add(createHomePanel(), "HOME");

        add(contentPanel, BorderLayout.CENTER);
        cardLayout.show(contentPanel, "HOME");
    }

    // DATABASE CONNECTION
    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            throw new SQLException(
                    "MySQL Connector/J was not found. Add the connector JAR to IntelliJ.");
        }

        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/uu", "root", DB_PASSWORD);
    }

    // SIDEBAR
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setBackground(NAVY);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(28, 16, 22, 16));

        JLabel logo = new JLabel("SKILL");
        logo.setFont(new Font("Arial", Font.BOLD, 30));
        logo.setForeground(WHITE);

        JLabel logo2 = new JLabel("GAP ANALYSIS");
        logo2.setFont(new Font("Arial", Font.BOLD, 13));
        logo2.setForeground(new Color(170, 195, 230));

        JLabel menu = new JLabel("MAIN MENU");
        menu.setFont(new Font("Arial", Font.BOLD, 11));
        menu.setForeground(new Color(160, 180, 210));

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(3));
        sidebar.add(logo2);
        sidebar.add(Box.createVerticalStrut(45));
        sidebar.add(menu);
        sidebar.add(Box.createVerticalStrut(17));

        addSidebarButton(sidebar, "Dashboard", "HOME");
        addSidebarButton(sidebar, "Student Records", "STUDENTS");
        addSidebarButton(sidebar, "Manage Skills", "SKILLS");
        addSidebarButton(sidebar, "Career Selection", "CAREERS");
        addSidebarButton(sidebar, "Skill Gap Analysis", "ANALYSIS");
        addSidebarButton(sidebar, "Recommendations", "RECOMMENDATIONS");

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel(
                "<html>STUDENT DEVELOPMENT<br><br>Student Project</html>");
        footer.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.setForeground(new Color(170, 190, 220));
        sidebar.add(footer);

        return sidebar;
    }

    private void addSidebarButton(JPanel sidebar, String text, String action) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(205, 45));
        button.setPreferredSize(new Dimension(205, 45));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(WHITE);
        button.setBackground(NAVY);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 10));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        button.addActionListener(e -> openFeature(action));

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(9));
    }

    // NAVIGATION
    private void openFeature(String action) {
        switch (action) {
            case "HOME":
                refreshHome();
                cardLayout.show(contentPanel, "HOME");
                break;
            case "STUDENTS":
                showStudentRecords();
                break;
            case "SKILLS":
                showSkills();
                break;
            case "CAREERS":
                showCareers();
                break;
            case "ANALYSIS":
                analyzeSkillGap();
                break;
            case "RECOMMENDATIONS":
                showRecommendations();
                break;
        }
    }

    // HOME DASHBOARD
    private JPanel createHomePanel() {
        JPanel page = new JPanel(new BorderLayout(18, 18));
        page.setBackground(BG);
        page.setBorder(BorderFactory.createEmptyBorder(25, 28, 22, 28));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(17, 22, 17, 22)));

        JPanel heading = new JPanel(new GridLayout(2, 1, 4, 4));
        heading.setBackground(WHITE);

        JLabel title = new JLabel("Student Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(NAVY);

        JLabel subtitle = new JLabel(
                "Manage student skills and explore career opportunities.");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(TEXT);

        heading.add(title);
        heading.add(subtitle);

        JLabel portal = new JLabel(" STUDENT PORTAL ");
        portal.setFont(new Font("Arial", Font.BOLD, 11));
        portal.setForeground(BLUE);
        portal.setOpaque(true);
        portal.setBackground(LIGHT_BLUE);
        portal.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        header.add(heading, BorderLayout.WEST);
        header.add(portal, BorderLayout.EAST);

        JPanel welcome = new JPanel(new BorderLayout(15, 10));
        welcome.setBackground(NAVY);
        welcome.setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));

        JPanel welcomeText = new JPanel(new GridLayout(2, 1, 7, 7));
        welcomeText.setBackground(NAVY);

        JLabel welcomeTitle = new JLabel(
                "Welcome to Your Skill Development Journey!");
        welcomeTitle.setFont(new Font("Arial", Font.BOLD, 21));
        welcomeTitle.setForeground(WHITE);

        JLabel welcomeSub = new JLabel(
                "Discover your strengths, identify skill gaps and prepare for your career.");
        welcomeSub.setFont(new Font("Arial", Font.PLAIN, 12));
        welcomeSub.setForeground(new Color(215, 225, 245));

        welcomeText.add(welcomeTitle);
        welcomeText.add(welcomeSub);

        JButton progressButton = new JButton("MY PROGRESS");
        styleButton(progressButton, GREEN);
        progressButton.addActionListener(e -> showDashboardProgress());

        welcome.add(welcomeText, BorderLayout.CENTER);
        welcome.add(progressButton, BorderLayout.EAST);

        JPanel stats = new JPanel(new GridLayout(1, 4, 13, 13));
        stats.setBackground(BG);

        int[] counts = getDashboardCounts();

        stats.add(createStatCard("TOTAL STUDENTS", counts[0], BLUE));
        stats.add(createStatCard("AVAILABLE SKILLS", counts[1], GREEN));
        stats.add(createStatCard("CAREER OPTIONS", counts[2], ORANGE));
        stats.add(createStatCard("RECOMMENDATIONS", counts[3], BLUE));

        JPanel featureHeading = new JPanel(new BorderLayout());
        featureHeading.setBackground(BG);

        JLabel featureTitle = new JLabel("Explore System Features");
        featureTitle.setFont(new Font("Arial", Font.BOLD, 19));
        featureTitle.setForeground(NAVY);

        JLabel featureSub = new JLabel("Choose an option to continue.");
        featureSub.setFont(new Font("Arial", Font.PLAIN, 12));
        featureSub.setForeground(TEXT);

        JPanel featureLabels = new JPanel(new GridLayout(2, 1, 3, 3));
        featureLabels.setBackground(BG);
        featureLabels.add(featureTitle);
        featureLabels.add(featureSub);

        featureHeading.add(featureLabels, BorderLayout.WEST);

        JPanel cards = new JPanel(new GridLayout(2, 3, 14, 14));
        cards.setBackground(BG);

        String[] names = {
                "Student Records", "Manage Skills", "Career Selection",
                "Skill Gap Analysis", "Recommendations"
        };

        String[] descriptions = {
                "View registered student information.",
                "Explore available technical skills.",
                "Explore different career opportunities.",
                "Compare skills with career requirements.",
                "View and complete recommended skills."
        };

        String[] actions = {
                "STUDENTS", "SKILLS", "CAREERS", "ANALYSIS", "RECOMMENDATIONS"
        };

        Color[] accents = {BLUE, GREEN, ORANGE, BLUE, GREEN};

        for (int i = 0; i < names.length; i++) {
            final String action = actions[i];

            JPanel card = new JPanel(new BorderLayout(8, 10));
            card.setBackground(WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER),
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)));

            JLabel number = new JLabel("0" + (i + 1));
            number.setFont(new Font("Arial", Font.BOLD, 22));
            number.setForeground(accents[i]);

            JLabel name = new JLabel(names[i]);
            name.setFont(new Font("Arial", Font.BOLD, 14));
            name.setForeground(NAVY);

            JLabel description = new JLabel(
                    "<html><div style='width:170px'>" +
                            descriptions[i] + "</div></html>");
            description.setFont(new Font("Arial", Font.PLAIN, 12));
            description.setForeground(TEXT);

            JPanel details = new JPanel(new GridLayout(3, 1, 6, 6));
            details.setBackground(WHITE);
            details.add(number);
            details.add(name);
            details.add(description);

            JButton open = new JButton("OPEN FEATURE");
            styleButton(open, accents[i]);
            open.addActionListener(e -> openFeature(action));

            card.add(details, BorderLayout.CENTER);
            card.add(open, BorderLayout.SOUTH);
            cards.add(card);
        }

        JPanel empty = new JPanel();
        empty.setBackground(BG);
        cards.add(empty);

        JPanel center = new JPanel();
        center.setBackground(BG);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        center.add(welcome);
        center.add(Box.createVerticalStrut(17));
        center.add(stats);
        center.add(Box.createVerticalStrut(20));
        center.add(featureHeading);
        center.add(Box.createVerticalStrut(12));
        center.add(cards);

        JScrollPane scroll = new JScrollPane(center);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(15);
        scroll.getViewport().setBackground(BG);

        page.add(header, BorderLayout.NORTH);
        page.add(scroll, BorderLayout.CENTER);

        JLabel footer = new JLabel(
                "Student Skill Gap Analysis System", SwingConstants.CENTER);
        footer.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.setForeground(TEXT);

        page.add(footer, BorderLayout.SOUTH);

        return page;
    }

    private void refreshHome() {
        contentPanel.removeAll();
        contentPanel.add(createHomePanel(), "HOME");
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private int[] getDashboardCounts() {
        int[] counts = new int[4];

        String[] queries = {
                "SELECT COUNT(*) FROM btech_cse",
                "SELECT COUNT(*) FROM skills",
                "SELECT COUNT(*) FROM careers",
                "SELECT COUNT(*) FROM recommendations"
        };

        try (Connection con = getConnection()) {
            for (int i = 0; i < queries.length; i++) {
                try (Statement stmt = con.createStatement();
                     ResultSet rs = stmt.executeQuery(queries[i])) {
                    if (rs.next()) counts[i] = rs.getInt(1);
                }
            }
        } catch (Exception ex) {
            showError(ex);
        }

        return counts;
    }

    private JPanel createStatCard(String heading, int count, Color accent) {
        JPanel card = new JPanel(new GridLayout(2, 1, 6, 6));
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)));

        JLabel number = new JLabel(String.valueOf(count));
        number.setFont(new Font("Arial", Font.BOLD, 28));
        number.setForeground(accent);

        JLabel label = new JLabel(heading);
        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setForeground(TEXT);

        card.add(number);
        card.add(label);

        return card;
    }

    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setBackground(color);
        button.setForeground(WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(11, 14, 11, 14));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
    }

    // TABLE DESIGN
    private JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(38);
        table.setGridColor(BORDER);
        table.setSelectionBackground(LIGHT_BLUE);
        table.setSelectionForeground(NAVY);
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);

        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(100, 40));

        return table;
    }

    // SEQUENTIAL SERIAL NUMBER RENDERER
    private void addSerialNumberRenderer(JTable table, int columnIndex) {
        table.getColumnModel().getColumn(columnIndex)
                .setCellRenderer(new DefaultTableCellRenderer() {
                    @Override
                    public Component getTableCellRendererComponent(
                            JTable t, Object value, boolean selected,
                            boolean focused, int row, int column) {

                        Component component =
                                super.getTableCellRendererComponent(
                                        t, value, selected, focused, row, column);

                        setText(String.valueOf(row + 1));
                        setHorizontalAlignment(SwingConstants.CENTER);

                        return component;
                    }
                });
    }

    // REUSABLE TABLE WINDOW WITH SEARCH AND SERIAL NUMBERS
    private void showTableWindow(String title, String[] columns, Object[][] data) {
        JDialog dialog = new JDialog(this, title, true);
        dialog.setSize(950, 620);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(12, 12));
        dialog.getContentPane().setBackground(BG);

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(NAVY);
        heading.setBorder(BorderFactory.createEmptyBorder(20, 22, 5, 22));

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG);

        JLabel countLabel = new JLabel("Total records: " + data.length);
        countLabel.setFont(new Font("Arial", Font.BOLD, 12));
        countLabel.setForeground(TEXT);

        JTextField search = new JTextField();
        search.setPreferredSize(new Dimension(240, 34));
        search.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel searchPanel = new JPanel(new BorderLayout(8, 0));
        searchPanel.setBackground(BG);
        searchPanel.add(new JLabel("Search: "), BorderLayout.WEST);
        searchPanel.add(search, BorderLayout.CENTER);

        JPanel info = new JPanel(new BorderLayout());
        info.setBackground(BG);
        info.setBorder(BorderFactory.createEmptyBorder(8, 22, 8, 22));
        info.add(countLabel, BorderLayout.WEST);
        info.add(searchPanel, BorderLayout.EAST);

        top.add(heading, BorderLayout.NORTH);
        top.add(info, BorderLayout.SOUTH);

        String[] newColumns = new String[columns.length + 1];
        newColumns[0] = "S.No.";
        System.arraycopy(columns, 0, newColumns, 1, columns.length);

        DefaultTableModel model = new DefaultTableModel(newColumns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (int i = 0; i < data.length; i++) {
            Object[] newRow = new Object[data[i].length + 1];
            newRow[0] = i + 1;
            System.arraycopy(data[i], 0, newRow, 1, data[i].length);
            model.addRow(newRow);
        }

        JTable table = createStyledTable(model);

        TableRowSorter<DefaultTableModel> sorter =
                new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        addSerialNumberRenderer(table, 0);

        search.getDocument().addDocumentListener(new DocumentListener() {
            private void filter() {
                String value = search.getText().trim();

                if (value.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter(
                            "(?i)" + java.util.regex.Pattern.quote(value)));
                }

                countLabel.setText("Showing records: "
                        + table.getRowCount() + " of " + data.length);
            }

            public void insertUpdate(DocumentEvent e) {
                filter();
            }

            public void removeUpdate(DocumentEvent e) {
                filter();
            }

            public void changedUpdate(DocumentEvent e) {
                filter();
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(5, 22, 5, 22));

        JButton close = new JButton("CLOSE");
        styleButton(close, BLUE);
        close.addActionListener(e -> dialog.dispose());

        JPanel bottom = new JPanel();
        bottom.setBackground(BG);
        bottom.setBorder(BorderFactory.createEmptyBorder(5, 20, 18, 20));
        bottom.add(close);

        dialog.add(top, BorderLayout.NORTH);
        dialog.add(scroll, BorderLayout.CENTER);
        dialog.add(bottom, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    // STUDENT RECORDS
    private void showStudentRecords() {
        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT student_id, student_name, city, course, branch " +
                             "FROM btech_cse ORDER BY student_id")) {

            ArrayList<Object[]> rows = new ArrayList<>();

            while (rs.next()) {
                rows.add(new Object[]{
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("city"),
                        rs.getString("course"),
                        rs.getString("branch")
                });
            }

            showTableWindow("STUDENT RECORDS",
                    new String[]{
                            "Student ID", "Student Name", "City", "Course", "Branch"
                    },
                    rows.toArray(new Object[0][]));

        } catch (Exception ex) {
            showError(ex);
        }
    }

    // MANAGE SKILLS
    private void showSkills() {
        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT * FROM skills ORDER BY skill_id")) {

            ArrayList<Object[]> rows = new ArrayList<>();

            while (rs.next()) {
                rows.add(new Object[]{
                        rs.getInt("skill_id"),
                        rs.getString("skill_name"),
                        rs.getString("skill_category")
                });
            }

            showTableWindow("AVAILABLE TECHNICAL SKILLS",
                    new String[]{"Skill ID", "Skill Name", "Category"},
                    rows.toArray(new Object[0][]));

        } catch (Exception ex) {
            showError(ex);
        }
    }

    // CAREER SELECTION
    private void showCareers() {
        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT * FROM careers ORDER BY career_id")) {

            ArrayList<Object[]> rows = new ArrayList<>();

            while (rs.next()) {
                rows.add(new Object[]{
                        rs.getInt("career_id"),
                        rs.getString("career_name"),
                        rs.getString("career_description")
                });
            }

            showTableWindow("EXPLORE CAREER OPTIONS",
                    new String[]{"Career ID", "Career Name", "Description"},
                    rows.toArray(new Object[0][]));

        } catch (Exception ex) {
            showError(ex);
        }
    }

    // SKILL GAP ANALYSIS
    private void analyzeSkillGap() {
        String input = JOptionPane.showInputDialog(
                this, "Enter your Student ID:",
                "START SKILL GAP ANALYSIS",
                JOptionPane.QUESTION_MESSAGE);

        if (input == null) return;

        try {
            int studentId = Integer.parseInt(input);

            if (studentId <= 0) {
                JOptionPane.showMessageDialog(
                        this, "Enter a valid positive Student ID.");
                return;
            }

            try (Connection con = getConnection()) {
                String studentName;

                try (PreparedStatement check = con.prepareStatement(
                        "SELECT student_name FROM btech_cse WHERE student_id = ?")) {

                    check.setInt(1, studentId);

                    try (ResultSet rs = check.executeQuery()) {
                        if (!rs.next()) {
                            JOptionPane.showMessageDialog(
                                    this, "Student ID not found!");
                            return;
                        }

                        studentName = rs.getString("student_name");
                    }
                }

                ArrayList<String> careers = new ArrayList<>();

                try (Statement stmt = con.createStatement();
                     ResultSet rs = stmt.executeQuery(
                             "SELECT career_name FROM careers ORDER BY career_name")) {

                    while (rs.next()) {
                        careers.add(rs.getString("career_name"));
                    }
                }

                if (careers.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            this, "No careers available.");
                    return;
                }

                String career = (String) JOptionPane.showInputDialog(
                        this,
                        "Student: " + studentName +
                                "\nChoose your target career:",
                        "SELECT YOUR CAREER",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        careers.toArray(),
                        careers.get(0));

                if (career == null) return;

                String sql = "SELECT s.skill_id, s.skill_name, " +
                        "cs.required_level, ss.proficiency " +
                        "FROM career_skills cs " +
                        "JOIN careers c ON cs.career_id = c.career_id " +
                        "JOIN skills s ON cs.skill_id = s.skill_id " +
                        "LEFT JOIN student_skills ss ON ss.skill_id = cs.skill_id " +
                        "AND ss.student_id = ? " +
                        "WHERE c.career_name = ? " +
                        "ORDER BY s.skill_id";

                ArrayList<Object[]> haveSkills = new ArrayList<>();
                ArrayList<Object[]> gapSkills = new ArrayList<>();

                ArrayList<String> chartNames = new ArrayList<>();
                ArrayList<Integer> chartCurrent = new ArrayList<>();
                ArrayList<Integer> chartRequired = new ArrayList<>();

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, studentId);
                    ps.setString(2, career);

                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            int skillId = rs.getInt("skill_id");
                            String skillName = rs.getString("skill_name");
                            String required = rs.getString("required_level");
                            String current = rs.getString("proficiency");

                            chartNames.add(skillName);
                            chartCurrent.add(
                                    current == null ? 0 : levelRank(current));
                            chartRequired.add(levelRank(required));

                            if (current == null) {
                                gapSkills.add(new Object[]{
                                        skillId,
                                        skillName,
                                        "Not recorded",
                                        required,
                                        "This skill has not been added yet."
                                });

                            } else if (levelRank(current) < levelRank(required)) {
                                gapSkills.add(new Object[]{
                                        skillId,
                                        skillName,
                                        current,
                                        required,
                                        "Your proficiency needs improvement."
                                });

                            } else {
                                haveSkills.add(new Object[]{
                                        skillName, current, required
                                });
                            }
                        }
                    }
                }

                int totalRequired = haveSkills.size() + gapSkills.size();

                if (totalRequired == 0) {
                    JOptionPane.showMessageDialog(
                            this,
                            "No skill requirements have been added for this career yet.");
                    return;
                }

                showAnalysisResults(studentId, career, haveSkills, gapSkills,
                        chartNames, chartCurrent, chartRequired);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this, "Please enter a valid Student ID.");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    // PROFICIENCY LEVEL COMPARISON
    private int levelRank(String level) {
        if (level == null) return 0;

        switch (level.trim().toLowerCase()) {
            case "beginner":
            case "basic":
                return 1;
            case "intermediate":
                return 2;
            case "advanced":
                return 3;
            case "expert":
                return 4;
            default:
                return 0;
        }
    }

    // SKILL GAP RESULTS
    private void showAnalysisResults(
            int studentId, String career,
            ArrayList<Object[]> haveSkills,
            ArrayList<Object[]> gapSkills,
            ArrayList<String> chartNames,
            ArrayList<Integer> chartCurrent,
            ArrayList<Integer> chartRequired) {

        JDialog dialog = new JDialog(this, "SKILL GAP ANALYSIS", true);
        dialog.setSize(1050, 760);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(12, 12));
        dialog.getContentPane().setBackground(BG);

        JPanel header = new JPanel(new GridLayout(3, 1, 6, 6));
        header.setBackground(NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("YOUR SKILL GAP ANALYSIS");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(WHITE);

        JLabel careerLabel = new JLabel("Target Career: " + career);
        careerLabel.setFont(new Font("Arial", Font.BOLD, 15));
        careerLabel.setForeground(WHITE);

        JLabel explanation = new JLabel(
                "Comparison of your current skills with career requirements.");
        explanation.setFont(new Font("Arial", Font.PLAIN, 13));
        explanation.setForeground(new Color(220, 230, 245));

        header.add(title);
        header.add(careerLabel);
        header.add(explanation);

        JPanel summary = new JPanel(new GridLayout(1, 2, 12, 0));
        summary.setBackground(BG);
        summary.setBorder(BorderFactory.createEmptyBorder(15, 20, 12, 20));

        summary.add(createSummaryCard(
                "SKILLS YOU ALREADY HAVE",
                String.valueOf(haveSkills.size()), GREEN));

        summary.add(createSummaryCard(
                "SKILLS TO LEARN OR IMPROVE",
                String.valueOf(gapSkills.size()), ORANGE));

        // SKILLS YOU HAVE TABLE WITH SERIAL NUMBERS
        DefaultTableModel haveModel = new DefaultTableModel(
                new String[]{
                        "S.No.", "Skill", "Your Level", "Required Level"
                }, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (int i = 0; i < haveSkills.size(); i++) {
            Object[] row = haveSkills.get(i);

            haveModel.addRow(new Object[]{
                    i + 1, row[0], row[1], row[2]
            });
        }

        // SKILLS TO LEARN TABLE WITH SERIAL NUMBERS
        DefaultTableModel gapModel = new DefaultTableModel(
                new String[]{
                        "S.No.", "Skill ID", "Skill", "Your Level",
                        "Required Level", "Reason"
                }, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (int i = 0; i < gapSkills.size(); i++) {
            Object[] row = gapSkills.get(i);

            gapModel.addRow(new Object[]{
                    i + 1, row[0], row[1], row[2], row[3], row[4]
            });
        }

        JTable haveTable = createStyledTable(haveModel);
        JTable gapTable = createStyledTable(gapModel);

        addSerialNumberRenderer(haveTable, 0);
        addSerialNumberRenderer(gapTable, 0);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Arial", Font.BOLD, 13));

        tabs.addTab("Skills You Have", new JScrollPane(haveTable));
        tabs.addTab("Skills To Learn", new JScrollPane(gapTable));

        tabs.addTab("Skill Comparison",
                new JScrollPane(
                        new SkillBarChart(
                                chartNames, chartCurrent, chartRequired)));

        JLabel note = new JLabel(
                "<html><b>Next step:</b> Create your learning plan from the skills you need to learn or improve.</html>");
        note.setFont(new Font("Arial", Font.PLAIN, 13));
        note.setForeground(NAVY);
        note.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JButton save = new JButton("CREATE LEARNING PLAN");
        styleButton(save, GREEN);
        save.setEnabled(!gapSkills.isEmpty());

        save.addActionListener(
                e -> saveGapRecommendations(dialog, studentId, career));

        JButton close = new JButton("CLOSE");
        styleButton(close, BLUE);
        close.addActionListener(e -> dialog.dispose());

        JPanel buttons = new JPanel();
        buttons.setBackground(BG);
        buttons.add(save);
        buttons.add(close);

        JPanel analysisTop = new JPanel(new BorderLayout());
        analysisTop.setBackground(BG);
        analysisTop.add(summary, BorderLayout.CENTER);

        JPanel resultContent = new JPanel(new BorderLayout(8, 8));
        resultContent.setBackground(BG);
        resultContent.add(analysisTop, BorderLayout.NORTH);
        resultContent.add(tabs, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(BG);
        bottom.add(note, BorderLayout.NORTH);
        bottom.add(buttons, BorderLayout.SOUTH);

        dialog.add(header, BorderLayout.NORTH);
        dialog.add(resultContent, BorderLayout.CENTER);
        dialog.add(bottom, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    // SUMMARY CARD
    private JPanel createSummaryCard(
            String heading, String count, Color accent) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(15, 18, 15, 18)));

        JLabel number = new JLabel(count);
        number.setFont(new Font("Arial", Font.BOLD, 30));
        number.setForeground(accent);

        JLabel label = new JLabel(heading);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(NAVY);

        card.add(number);
        card.add(label);

        return card;
    }

    // SAVE CAREER-SPECIFIC RECOMMENDATIONS
    private void saveGapRecommendations(
            JDialog dialog, int studentId, String career) {

        String sql = "INSERT INTO recommendations " +
                "(student_id, skill_id, recommendation_text, career_id) " +
                "SELECT ?, s.skill_id, CONCAT('Learn or improve ', s.skill_name, " +
                "' to meet the requirements for ', c.career_name), c.career_id " +
                "FROM career_skills cs " +
                "JOIN careers c ON cs.career_id = c.career_id " +
                "JOIN skills s ON cs.skill_id = s.skill_id " +
                "LEFT JOIN student_skills ss ON ss.skill_id = cs.skill_id " +
                "AND ss.student_id = ? " +
                "WHERE c.career_name = ? " +
                "AND (ss.skill_id IS NULL OR " +
                "CASE LOWER(ss.proficiency) " +
                "WHEN 'beginner' THEN 1 WHEN 'basic' THEN 1 " +
                "WHEN 'intermediate' THEN 2 WHEN 'advanced' THEN 3 " +
                "WHEN 'expert' THEN 4 ELSE 0 END < " +
                "CASE LOWER(cs.required_level) " +
                "WHEN 'beginner' THEN 1 WHEN 'basic' THEN 1 " +
                "WHEN 'intermediate' THEN 2 WHEN 'advanced' THEN 3 " +
                "WHEN 'expert' THEN 4 ELSE 0 END) " +
                "AND NOT EXISTS (" +
                "SELECT 1 FROM recommendations r " +
                "WHERE r.student_id = ? " +
                "AND r.skill_id = s.skill_id " +
                "AND r.career_id = c.career_id)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, studentId);
            ps.setString(3, career);
            ps.setInt(4, studentId);

            int saved = ps.executeUpdate();

            if (saved > 0) {
                JOptionPane.showMessageDialog(
                        dialog,
                        saved + " skill recommendations created!\n\n" +
                                "Your learning plan is now saved in the database.");
            } else {
                JOptionPane.showMessageDialog(
                        dialog,
                        "No new recommendations were added.\n\n" +
                                "Recommendations for these skills and this career may already exist.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    dialog,
                    "Unable to save recommendations:\n" + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // VIEW RECOMMENDATIONS
    private void showRecommendations() {
        String input = JOptionPane.showInputDialog(
                this, "Enter your Student ID:",
                "VIEW SKILL RECOMMENDATIONS",
                JOptionPane.QUESTION_MESSAGE);

        if (input == null) return;

        try {
            int studentId = Integer.parseInt(input);

            if (studentId <= 0) {
                JOptionPane.showMessageDialog(
                        this, "Enter a valid positive Student ID.");
                return;
            }

            try (Connection con = getConnection()) {

                String sql = "SELECT r.recommendation_id, s.skill_name, " +
                        "COALESCE(c.career_name, 'Not linked') AS career_name, " +
                        "r.recommendation_text, r.status " +
                        "FROM recommendations r " +
                        "JOIN skills s ON r.skill_id = s.skill_id " +
                        "LEFT JOIN careers c ON r.career_id = c.career_id " +
                        "WHERE r.student_id = ? " +
                        "ORDER BY r.recommendation_id";

                ArrayList<Object[]> rows = new ArrayList<>();

                int total = 0;
                int completed = 0;

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, studentId);

                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            String status = rs.getString("status");

                            total++;

                            if ("Completed".equalsIgnoreCase(status)) {
                                completed++;
                            }

                            rows.add(new Object[]{
                                    rs.getInt("recommendation_id"),
                                    rs.getString("skill_name"),
                                    rs.getString("career_name"),
                                    rs.getString("recommendation_text"),
                                    status
                            });
                        }
                    }
                }

                if (rows.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            this,
                            "No recommendations found for this student.\n" +
                                    "First complete Skill Gap Analysis.");
                    return;
                }

                showRecommendationsWindow(
                        studentId, rows, total, completed);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this, "Please enter a valid Student ID.");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    // RECOMMENDATIONS AND PROGRESS
    private void showRecommendationsWindow(
            int studentId, ArrayList<Object[]> rows,
            int total, int completed) {

        JDialog dialog = new JDialog(
                this, "YOUR SKILL PROGRESS", true);

        dialog.setSize(1050, 720);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(12, 12));
        dialog.getContentPane().setBackground(BG);

        int progress = total == 0 ? 0 : (completed * 100) / total;

        JLabel heading = new JLabel("YOUR LEARNING PLAN");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(WHITE);

        JLabel studentLabel = new JLabel(
                "Student ID: " + studentId + " | " +
                        completed + " of " + total + " skills completed");

        studentLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        studentLabel.setForeground(WHITE);

        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setValue(progress);
        progressBar.setStringPainted(true);
        progressBar.setString(progress + "% Completed");
        progressBar.setForeground(GREEN);
        progressBar.setBackground(new Color(225, 230, 238));
        progressBar.setPreferredSize(new Dimension(100, 27));

        JPanel headerText = new JPanel(new GridLayout(2, 1, 8, 8));
        headerText.setBackground(NAVY);
        headerText.add(heading);
        headerText.add(studentLabel);

        JPanel header = new JPanel(new BorderLayout(15, 5));
        header.setBackground(NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        header.add(headerText, BorderLayout.CENTER);
        header.add(progressBar, BorderLayout.SOUTH);

        // RECOMMENDATIONS TABLE WITH SERIAL NUMBERS
        DefaultTableModel model = new DefaultTableModel(
                new String[]{
                        "S.No.", "Recommendation ID", "Skill",
                        "Career", "Recommendation", "Status"
                }, 0) {

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (int i = 0; i < rows.size(); i++) {
            Object[] row = rows.get(i);

            model.addRow(new Object[]{
                    i + 1,
                    row[0],
                    row[1],
                    row[2],
                    row[3],
                    row[4]
            });
        }

        JTable table = createStyledTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        addSerialNumberRenderer(table, 0);

        table.getColumnModel().getColumn(5)
                .setCellRenderer(new DefaultTableCellRenderer() {

                    public Component getTableCellRendererComponent(
                            JTable t, Object value,
                            boolean selected, boolean focused,
                            int row, int column) {

                        Component component =
                                super.getTableCellRendererComponent(
                                        t, value, selected, focused, row, column);

                        if (!selected) {
                            if ("Completed".equalsIgnoreCase(
                                    String.valueOf(value))) {
                                component.setForeground(GREEN);
                            } else {
                                component.setForeground(ORANGE);
                            }
                        }

                        setHorizontalAlignment(SwingConstants.CENTER);
                        setFont(new Font("Arial", Font.BOLD, 12));

                        return component;
                    }
                });

        table.getColumnModel().getColumn(0).setPreferredWidth(55);
        table.getColumnModel().getColumn(1).setPreferredWidth(110);
        table.getColumnModel().getColumn(2).setPreferredWidth(120);
        table.getColumnModel().getColumn(3).setPreferredWidth(140);
        table.getColumnModel().getColumn(4).setPreferredWidth(390);
        table.getColumnModel().getColumn(5).setPreferredWidth(100);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JButton completeButton =
                new JButton("MARK SKILL AS COMPLETED");
        styleButton(completeButton, GREEN);

        JButton closeButton = new JButton("CLOSE");
        styleButton(closeButton, BLUE);

        completeButton.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(
                        dialog, "Please select a skill first.");
                return;
            }

            int modelRow = table.convertRowIndexToModel(selectedRow);

            // Actual database ID is in column 1, not S.No.
            int recommendationId = Integer.parseInt(
                    model.getValueAt(modelRow, 1).toString());

            String status = model.getValueAt(modelRow, 5).toString();

            if ("Completed".equalsIgnoreCase(status)) {
                JOptionPane.showMessageDialog(
                        dialog, "This skill is already completed.");
                return;
            }

            try (Connection con = getConnection();
                 PreparedStatement update = con.prepareStatement(
                         "UPDATE recommendations SET status = 'Completed' " +
                                 "WHERE recommendation_id = ? AND student_id = ?")) {

                update.setInt(1, recommendationId);
                update.setInt(2, studentId);

                int updated = update.executeUpdate();

                if (updated > 0) {

                    model.setValueAt("Completed", modelRow, 5);

                    int newCompleted = 0;

                    for (int i = 0; i < model.getRowCount(); i++) {
                        if ("Completed".equalsIgnoreCase(
                                model.getValueAt(i, 5).toString())) {
                            newCompleted++;
                        }
                    }

                    int newProgress =
                            (newCompleted * 100) / model.getRowCount();

                    progressBar.setValue(newProgress);
                    progressBar.setString(newProgress + "% Completed");

                    studentLabel.setText(
                            "Student ID: " + studentId + " | " +
                                    newCompleted + " of " +
                                    model.getRowCount() + " skills completed");

                    JOptionPane.showMessageDialog(
                            dialog,
                            "Skill marked as completed successfully!");
                }

            } catch (Exception ex) {
                showError(ex);
            }
        });

        closeButton.addActionListener(e -> dialog.dispose());

        JPanel buttons = new JPanel();
        buttons.setBackground(BG);
        buttons.setBorder(BorderFactory.createEmptyBorder(5, 20, 18, 20));
        buttons.add(completeButton);
        buttons.add(closeButton);

        dialog.add(header, BorderLayout.NORTH);
        dialog.add(scroll, BorderLayout.CENTER);
        dialog.add(buttons, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    // DASHBOARD PROGRESS
    private void showDashboardProgress() {
        String input = JOptionPane.showInputDialog(
                this, "Enter your Student ID:",
                "MY SKILL PROGRESS",
                JOptionPane.QUESTION_MESSAGE);

        if (input == null) return;

        try {
            int studentId = Integer.parseInt(input);

            if (studentId <= 0) {
                JOptionPane.showMessageDialog(
                        this, "Enter a valid positive Student ID.");
                return;
            }

            String sql = "SELECT COUNT(*) AS total, " +
                    "COALESCE(SUM(CASE WHEN status = 'Completed' " +
                    "THEN 1 ELSE 0 END), 0) AS completed " +
                    "FROM recommendations WHERE student_id = ?";

            try (Connection con = getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, studentId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {

                        int total = rs.getInt("total");
                        int completed = rs.getInt("completed");

                        if (total == 0) {
                            JOptionPane.showMessageDialog(
                                    this,
                                    "No learning plan found.\n" +
                                            "First complete Skill Gap Analysis.");
                            return;
                        }

                        int percentage = (completed * 100) / total;
                        int pending = total - completed;

                        CircularChart progressChart =
                                new CircularChart(
                                        percentage, "Completed", GREEN);

                        JPanel panel = new JPanel();
                        panel.setLayout(
                                new BoxLayout(panel, BoxLayout.Y_AXIS));
                        panel.setBackground(WHITE);
                        panel.setBorder(
                                BorderFactory.createEmptyBorder(
                                        22, 25, 22, 25));

                        JLabel title = new JLabel("YOUR SKILL PROGRESS");
                        title.setFont(
                                new Font("Arial", Font.BOLD, 20));
                        title.setForeground(NAVY);

                        JLabel student =
                                new JLabel("Student ID: " + studentId);

                        JLabel completedLabel =
                                new JLabel("Skills completed: " + completed);

                        JLabel pendingLabel =
                                new JLabel("Skills remaining: " + pending);

                        JLabel totalLabel =
                                new JLabel("Total recommended skills: " + total);

                        title.setAlignmentX(Component.LEFT_ALIGNMENT);
                        student.setAlignmentX(Component.LEFT_ALIGNMENT);
                        completedLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
                        pendingLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
                        totalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
                        progressChart.setAlignmentX(Component.LEFT_ALIGNMENT);

                        panel.add(title);
                        panel.add(Box.createVerticalStrut(18));
                        panel.add(student);
                        panel.add(Box.createVerticalStrut(12));
                        panel.add(progressChart);
                        panel.add(Box.createVerticalStrut(18));
                        panel.add(completedLabel);
                        panel.add(Box.createVerticalStrut(8));
                        panel.add(pendingLabel);
                        panel.add(Box.createVerticalStrut(8));
                        panel.add(totalLabel);

                        JOptionPane.showMessageDialog(
                                this, panel, "MY SKILL PROGRESS",
                                JOptionPane.PLAIN_MESSAGE);
                    }
                }
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this, "Please enter a valid Student ID.");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    // CIRCULAR PROGRESS CHART
    private class CircularChart extends JPanel {
        private int percentage;
        private String label;
        private Color chartColor;

        public CircularChart(
                int percentage, String label, Color chartColor) {

            this.percentage = Math.max(0, Math.min(100, percentage));
            this.label = label;
            this.chartColor = chartColor;

            setPreferredSize(new Dimension(180, 180));
            setMinimumSize(new Dimension(150, 150));
            setBackground(WHITE);
        }

        public void setPercentage(int percentage) {
            this.percentage = Math.max(0, Math.min(100, percentage));
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int size = Math.min(getWidth(), getHeight()) - 35;
            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;

            g2.setStroke(new BasicStroke(
                    15, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            g2.setColor(new Color(230, 235, 243));
            g2.draw(new Ellipse2D.Double(x, y, size, size));

            g2.setColor(chartColor);
            g2.draw(new Arc2D.Double(
                    x, y, size, size, 90,
                    -percentage * 3.6, Arc2D.OPEN));

            g2.setColor(NAVY);
            g2.setFont(new Font("Arial", Font.BOLD, 27));

            String value = percentage + "%";
            FontMetrics fm = g2.getFontMetrics();

            g2.drawString(
                    value,
                    (getWidth() - fm.stringWidth(value)) / 2,
                    getHeight() / 2 + 5);

            g2.setFont(new Font("Arial", Font.PLAIN, 12));
            g2.setColor(TEXT);

            fm = g2.getFontMetrics();

            g2.drawString(
                    label,
                    (getWidth() - fm.stringWidth(label)) / 2,
                    getHeight() / 2 + 27);

            g2.dispose();
        }
    }

    // SKILL COMPARISON BAR CHART
    private class SkillBarChart extends JPanel {
        private ArrayList<String> names;
        private ArrayList<Integer> currentLevels;
        private ArrayList<Integer> requiredLevels;

        public SkillBarChart(
                ArrayList<String> names,
                ArrayList<Integer> currentLevels,
                ArrayList<Integer> requiredLevels) {

            this.names = names;
            this.currentLevels = currentLevels;
            this.requiredLevels = requiredLevels;

            setBackground(WHITE);
            setPreferredSize(new Dimension(
                    700, Math.max(260, names.size() * 55 + 80)));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int startX = 180;
            int barWidth = Math.max(100, getWidth() - 260);
            int startY = 48;
            int rowHeight = 55;

            g2.setFont(new Font("Arial", Font.BOLD, 12));

            g2.setColor(BLUE);
            g2.drawString("Current level", startX, 22);

            g2.setColor(GREEN);
            g2.drawString("Required level", startX + 105, 22);

            for (int i = 0; i < names.size(); i++) {
                int y = startY + i * rowHeight;

                g2.setColor(TEXT);
                g2.setFont(new Font("Arial", Font.PLAIN, 12));
                g2.drawString(names.get(i), 15, y + 15);

                int current = currentLevels.get(i);
                int required = requiredLevels.get(i);

                int currentWidth = (current * barWidth) / 4;
                int requiredWidth = (required * barWidth) / 4;

                g2.setColor(new Color(230, 235, 243));
                g2.fillRoundRect(
                        startX, y, barWidth, 13, 8, 8);

                g2.setColor(BLUE);
                g2.fillRoundRect(
                        startX, y, currentWidth, 13, 8, 8);

                g2.setColor(new Color(230, 235, 243));
                g2.fillRoundRect(
                        startX, y + 20, barWidth, 13, 8, 8);

                g2.setColor(GREEN);
                g2.fillRoundRect(
                        startX, y + 20, requiredWidth, 13, 8, 8);
            }

            g2.dispose();
        }
    }

    // ERROR MESSAGE
    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(
                this,
                "Something went wrong:\n" + ex.getMessage(),
                "Application Error",
                JOptionPane.ERROR_MESSAGE);
    }

    // MAIN METHOD
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Dashboard dashboard = new Dashboard();
            dashboard.setVisible(true);
        });
    }
}
