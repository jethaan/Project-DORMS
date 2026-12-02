import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Main extends JFrame {

    // Backend Controller
    private final DormitoryManager manager = new DormitoryManager();

    // Header & Navigation Components
    private JPanel headerPanel;
    private JLabel titleLabel;
    private JPanel sidebarPanel;
    private JButton btnResidents;
    private JButton btnRooms;
    private JButton btnOccupancy;
    private JButton btnAssignments;
    private JButton btnPayments;
    private JButton btnExit;

    // Subheader
    private JPanel subHeaderPanel;
    private JLabel subHeaderLabel;

    // Workspace Panels
    private JPanel contentContainer;
    private JPanel residentPanel;
    private JPanel roomPanel;
    private JPanel occupancyPanel;
    private JPanel assignmentPanel;
    private JPanel paymentPanel;

    // 1. Resident Panel Fields
    private JTextField txtResId, txtResName, txtResContact;
    private JCheckBox chkIsStudent;
    private JLabel lblResStatus;
    private JTable tblResOutput;
    private DefaultTableModel resTableModel;

    // 2. Room Panel Fields
    private JTextField txtRoomNo, txtRoomRate, txtInitialOcc;
    private JComboBox<String> cmbRoomType;
    private JLabel lblRoomStatus;
    private JTextArea txtRoomOutput;

    // 3. Occupancy Panel Fields
    private JTextField txtOccRoomNo;
    private JLabel lblOccupancyStatus;
    private JTextArea txtOccupancyOutput;

    // 4. Assignment Panel Fields
    private JTextField txtAssignResId, txtAssignRoomNo;
    private JLabel lblAssignStatus;
    private JTextArea txtAssignOutput;

    // 5. Payment Panel Fields
    private JTextField txtPayResId, txtPayAmount, txtValidUntil;
    private JLabel lblPayStatus;
    private JTextArea txtPayOutput;

    public Main() {
        initComponents();
    }

    private void initComponents() {
        setTitle("DORMS: DORMITORY MANAGEMENT SYSTEM");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        Color green = new Color(0, 128, 0);
        Color everGreen = new Color(5, 71, 42);
        Color mintGreen = new Color(173, 235, 179);
        Font titleFont = new Font("Arial", Font.BOLD, 24);
        Font subHeaderFont = new Font("Arial", Font.BOLD, 16);
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);
        Font btnFont = new Font("Arial", Font.BOLD, 13);

        // 1. top header banner
        headerPanel = new JPanel(null);
        headerPanel.setBounds(0, 0, 1000, 75);
        headerPanel.setBackground(green);
        titleLabel = new JLabel("DORMITORY MANAGEMENT SYSTEM", SwingConstants.CENTER);
        titleLabel.setBounds(0, 15, 1000, 45);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(titleFont);
        headerPanel.add(titleLabel);
        add(headerPanel);

        // 2. sidebar (left)
        sidebarPanel = new JPanel(null);
        sidebarPanel.setBounds(0, 80, 200, 570);
        sidebarPanel.setBackground(green);

        btnResidents = createMenuButton("Residents", 25, 25, btnFont);
        btnRooms = createMenuButton("Rooms", 25, 80, btnFont);
        btnOccupancy = createMenuButton("Occupancy", 25, 135, btnFont);
        btnAssignments = createMenuButton("Assignments", 25, 190, btnFont);
        btnPayments = createMenuButton("Payments & Rent", 25, 245, btnFont);
        btnExit = createMenuButton("EXIT", 25, 465, btnFont);

        sidebarPanel.add(btnResidents);
        sidebarPanel.add(btnRooms);
        sidebarPanel.add(btnOccupancy);
        sidebarPanel.add(btnAssignments);
        sidebarPanel.add(btnPayments);
        sidebarPanel.add(btnExit);
        add(sidebarPanel);

        // 3. subheader banner
        subHeaderPanel = new JPanel(null);
        subHeaderPanel.setBounds(205, 80, 795, 40);
        subHeaderPanel.setBackground(everGreen);
        subHeaderLabel = new JLabel("Resident Information", SwingConstants.CENTER);
        subHeaderLabel.setBounds(0, 5, 795, 30);
        subHeaderLabel.setForeground(Color.WHITE);
        subHeaderLabel.setFont(subHeaderFont);
        subHeaderPanel.add(subHeaderLabel);
        add(subHeaderPanel);

        // 4. content container
        contentContainer = new JPanel(null);
        contentContainer.setBounds(205, 120, 795, 530);
        contentContainer.setBackground(Color.WHITE);
        add(contentContainer);

        buildResidentPanel(mintGreen, everGreen, labelFont, fieldFont, btnFont);
        buildRoomPanel(mintGreen, everGreen, labelFont, fieldFont, btnFont);
        buildOccupancyPanel(mintGreen, everGreen, labelFont, fieldFont, btnFont);
        buildAssignmentPanel(mintGreen, everGreen, labelFont, fieldFont, btnFont);
        buildPaymentPanel(mintGreen, everGreen, labelFont, fieldFont, btnFont);

        contentContainer.add(residentPanel);
        contentContainer.add(roomPanel);
        contentContainer.add(occupancyPanel);
        contentContainer.add(assignmentPanel);
        contentContainer.add(paymentPanel);

        showPanel(residentPanel, "Resident Information");

        // sidebar navigation listeners
        btnResidents.addActionListener(e -> {
            refreshResidentTable();
            showPanel(residentPanel, "Resident Information");
        });
        btnRooms.addActionListener(e -> showPanel(roomPanel, "Room Management"));
        btnOccupancy.addActionListener(e -> showPanel(occupancyPanel, "Occupancy & Room Availability"));
        btnAssignments.addActionListener(e -> showPanel(assignmentPanel, "Room Assignments, Transfer & Check-Out"));
        btnPayments.addActionListener(e -> showPanel(paymentPanel, "Payments & Rent Calculation"));
        btnExit.addActionListener(e -> System.exit(0));
    }

    private JButton createMenuButton(String text, int x, int y, Font font) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 150, 40);
        btn.setBackground(Color.WHITE);
        btn.setForeground(Color.BLACK);
        btn.setFont(font);
        btn.setFocusPainted(false);
        btn.setMargin(new Insets(2, 6, 2, 6));
        return btn;
    }

    private JButton createActionButton(String text, int x, int y, int w, int h, Font font) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, w, h);
        btn.setBackground(Color.WHITE);
        btn.setForeground(Color.BLACK);
        btn.setFont(font);
        btn.setFocusPainted(false);
        btn.setMargin(new Insets(2, 6, 2, 6));
        return btn;
    }

    private void showPanel(JPanel target, String headerText) {
        residentPanel.setVisible(false);
        roomPanel.setVisible(false);
        occupancyPanel.setVisible(false);
        assignmentPanel.setVisible(false);
        paymentPanel.setVisible(false);
        target.setVisible(true);
        subHeaderLabel.setText(headerText);
    }

    private JTextArea createOutputArea() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        return area;
    }

    private JLabel createStatusBanner(Color bg, int x, int y, int w) {
        JLabel lbl = new JLabel("Ready", SwingConstants.CENTER);
        lbl.setBounds(x, y, w, 35);
        lbl.setOpaque(true);
        lbl.setBackground(bg);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        return lbl;
    }

    // ==================== 1. RESIDENT PANEL ====================
    private void buildResidentPanel(Color green, Color slate, Font lblFont, Font fldFont, Font btnFont) {
        residentPanel = new JPanel(null);
        residentPanel.setBounds(0, 0, 795, 530);
        residentPanel.setBackground(Color.WHITE);

        JPanel leftBox = new JPanel(null);
        leftBox.setBounds(0, 0, 430, 530);
        leftBox.setBackground(green);

        JLabel l1 = new JLabel("Resident ID"); l1.setBounds(30, 35, 110, 30); l1.setFont(lblFont);
        txtResId = new JTextField(); txtResId.setBounds(145, 35, 155, 30); txtResId.setFont(fldFont);
        JButton btnSearchRes = createActionButton("Search", 308, 35, 92, 30, btnFont);

        JLabel l2 = new JLabel("Full Name"); l2.setBounds(30, 90, 110, 30); l2.setFont(lblFont);
        txtResName = new JTextField(); txtResName.setBounds(145, 90, 255, 30); txtResName.setFont(fldFont);

        JLabel l3 = new JLabel("Contact No."); l3.setBounds(30, 145, 110, 30); l3.setFont(lblFont);
        txtResContact = new JTextField(); txtResContact.setBounds(145, 145, 255, 30); txtResContact.setFont(fldFont);

        JLabel l4 = new JLabel("Student?"); l4.setBounds(30, 200, 110, 30); l4.setFont(lblFont);
        chkIsStudent = new JCheckBox("Student Discount Eligible");
        chkIsStudent.setBounds(145, 200, 255, 30);
        chkIsStudent.setBackground(green);
        chkIsStudent.setFont(fldFont);

        JButton btnAddRes = createActionButton("Add Resident", 30, 270, 178, 38, btnFont);
        JButton btnUpdateRes = createActionButton("Update Resident", 222, 270, 178, 38, btnFont);
        JButton btnRemoveRes = createActionButton("Remove Resident", 30, 322, 178, 38, btnFont);
        JButton btnResetRes = createActionButton("Clear", 222, 322, 178, 38, btnFont);

        leftBox.add(l1); leftBox.add(txtResId); leftBox.add(btnSearchRes);
        leftBox.add(l2); leftBox.add(txtResName);
        leftBox.add(l3); leftBox.add(txtResContact);
        leftBox.add(l4); leftBox.add(chkIsStudent);
        leftBox.add(btnAddRes); leftBox.add(btnUpdateRes);
        leftBox.add(btnRemoveRes); leftBox.add(btnResetRes);

        JPanel rightBox = new JPanel(null);
        rightBox.setBounds(435, 0, 360, 530);
        rightBox.setBackground(green);

        JLabel lOut = new JLabel("Resident Details"); lOut.setBounds(25, 25, 310, 28); lOut.setFont(lblFont);

        String[] resColumns = {"ID", "Name", "Contact", "Student", "Room", "Payment Status"};
        resTableModel = new DefaultTableModel(resColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblResOutput = new JTable(resTableModel);
        tblResOutput.setFont(new Font("Arial", Font.PLAIN, 12));
        tblResOutput.setRowHeight(24);
        tblResOutput.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tblResOutput.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblResOutput.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // Enables horizontal scrolling

        tblResOutput.getColumnModel().getColumn(0).setPreferredWidth(60);  // ID
        tblResOutput.getColumnModel().getColumn(1).setPreferredWidth(120); // Name
        tblResOutput.getColumnModel().getColumn(2).setPreferredWidth(95);  // Contact
        tblResOutput.getColumnModel().getColumn(3).setPreferredWidth(60);  // Student
        tblResOutput.getColumnModel().getColumn(4).setPreferredWidth(60);  // Room
        tblResOutput.getColumnModel().getColumn(5).setPreferredWidth(110); // Payment Status

        JScrollPane scrollRes = new JScrollPane(
                tblResOutput,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );
        scrollRes.setBounds(25, 60, 310, 335);
        lblResStatus = createStatusBanner(slate, 25, 415, 310);

        rightBox.add(lOut); rightBox.add(scrollRes); rightBox.add(lblResStatus);

        residentPanel.add(leftBox);
        residentPanel.add(rightBox);

        // CLICK ROW TO LOAD RESIDENT INTO FORM
        tblResOutput.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblResOutput.getSelectedRow() != -1) {
                int row = tblResOutput.getSelectedRow();
                String id = resTableModel.getValueAt(row, 0).toString();
                Resident r = manager.searchResident(id);
                if (r != null) {
                    txtResId.setText(r.getId());
                    txtResId.setEditable(false);
                    txtResName.setText(r.getName());
                    txtResContact.setText(r.getContact());
                    chkIsStudent.setSelected(r.isStudent());
                    lblResStatus.setText("Selected Resident (" + r.getId() + ")");
                }
            }
        });

        // SEARCH FIRST
        btnSearchRes.addActionListener(e -> {
            String id = txtResId.getText().trim();
            if (id.isEmpty()) {
                lblResStatus.setText("Enter a Resident ID to search");
                return;
            }
            Resident r = manager.searchResident(id);
            if (r != null) {
                txtResId.setText(r.getId());
                txtResId.setEditable(false);
                txtResName.setText(r.getName());
                txtResContact.setText(r.getContact());
                chkIsStudent.setSelected(r.isStudent());

                upsertResidentRow(r);
                selectResidentRow(r.getId());
                lblResStatus.setText("Resident Loaded (" + r.getId() + ")");
            } else {
                tblResOutput.clearSelection();
                lblResStatus.setText("Resident Not Found");
            }
        });

        // ADD RESIDENT
        btnAddRes.addActionListener(e -> {
            if (!txtResId.isEditable()) {
                lblResStatus.setText("Click Clear before adding a new resident");
                return;
            }
            String id = txtResId.getText().trim();
            String name = txtResName.getText().trim();
            String contact = txtResContact.getText().trim();
            boolean isStudent = chkIsStudent.isSelected();

            if (id.isEmpty() || name.isEmpty() || contact.isEmpty()) {
                lblResStatus.setText("Fill in ID, Name, and Contact");
                return;
            }
            if (manager.searchResident(id) != null) {
                lblResStatus.setText("Error: Resident ID already exists");
                return;
            }

            Resident r = new Resident(id, name, contact, isStudent);
            manager.addResident(r);
            upsertResidentRow(r);
            selectResidentRow(r.getId());
            lblResStatus.setText("Resident Added Successfully");
            clearResidentForm();
        });

        // UPDATE RESIDENT
        btnUpdateRes.addActionListener(e -> {
            String id = txtResId.getText().trim();
            String name = txtResName.getText().trim();
            String contact = txtResContact.getText().trim();

            if (id.isEmpty() || txtResId.isEditable()) {
                lblResStatus.setText("Search or select a Resident first");
                return;
            }
            if (name.isEmpty() || contact.isEmpty()) {
                lblResStatus.setText("Name and Contact cannot be empty");
                return;
            }

            Resident r = manager.searchResident(id);
            if (r != null) {
                manager.updateResident(id, new String[]{name, contact});
                r.setStudent(chkIsStudent.isSelected());
                upsertResidentRow(r);
                selectResidentRow(r.getId());
                lblResStatus.setText("Resident Updated Successfully");
                clearResidentForm();
            } else {
                lblResStatus.setText("Resident Not Found");
            }
        });

        // REMOVE RESIDENT
        btnRemoveRes.addActionListener(e -> {
            String id = txtResId.getText().trim();
            if (id.isEmpty() || txtResId.isEditable()) {
                lblResStatus.setText("Search or select a Resident first");
                return;
            }
            Resident r = manager.searchResident(id);
            if (r == null) {
                lblResStatus.setText("Resident Not Found");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Remove Resident " + r.getName() + " (" + id + ")?",
                    "Confirm Removal", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (!r.getRoomNo().equals("None")) {
                    manager.checkOut(id);
                }
                manager.removeResident(id);
                removeResidentRow(id);
                lblResStatus.setText("Resident Removed Successfully");
                clearResidentForm();
            }
        });

        // CLEAR
        btnResetRes.addActionListener(e -> {
            clearResidentForm();
            tblResOutput.clearSelection();
            lblResStatus.setText("Ready");
        });
    }

    private void upsertResidentRow(Resident r) {
        Object[] rowData = {
            r.getId(),
            r.getName(),
            r.getContact(),
            r.isStudent() ? "Yes" : "No",
            r.getRoomNo(),
            r.getStatus()
        };
        for (int i = 0; i < resTableModel.getRowCount(); i++) {
            if (resTableModel.getValueAt(i, 0).toString().equals(r.getId())) {
                for (int col = 0; col < rowData.length; col++) {
                    resTableModel.setValueAt(rowData[col], i, col);
                }
                return;
            }
        }
        resTableModel.addRow(rowData);
    }

    private void removeResidentRow(String id) {
        for (int i = 0; i < resTableModel.getRowCount(); i++) {
            if (resTableModel.getValueAt(i, 0).toString().equals(id)) {
                resTableModel.removeRow(i);
                return;
            }
        }
    }

    private void selectResidentRow(String id) {
        for (int i = 0; i < resTableModel.getRowCount(); i++) {
            if (resTableModel.getValueAt(i, 0).toString().equals(id)) {
                tblResOutput.setRowSelectionInterval(i, i);
                tblResOutput.scrollRectToVisible(tblResOutput.getCellRect(i, 0, true));
                return;
            }
        }
    }

    private void refreshResidentTable() {
        for (int i = 0; i < resTableModel.getRowCount(); i++) {
            String id = resTableModel.getValueAt(i, 0).toString();
            Resident r = manager.searchResident(id);
            if (r != null) {
                resTableModel.setValueAt(r.getName(), i, 1);
                resTableModel.setValueAt(r.getContact(), i, 2);
                resTableModel.setValueAt(r.isStudent() ? "Yes" : "No", i, 3);
                resTableModel.setValueAt(r.getRoomNo(), i, 4);
                resTableModel.setValueAt(r.getStatus(), i, 5);
            }
        }
    }

    private void clearResidentForm() {
        txtResId.setText("");
        txtResId.setEditable(true);
        txtResName.setText("");
        txtResContact.setText("");
        chkIsStudent.setSelected(false);
    }

    // ==================== 2. ROOM PANEL ====================
    private void buildRoomPanel(Color gray, Color slate, Font lblFont, Font fldFont, Font btnFont) {
        roomPanel = new JPanel(null);
        roomPanel.setBounds(0, 0, 795, 530);
        roomPanel.setBackground(Color.WHITE);

        JPanel leftBox = new JPanel(null);
        leftBox.setBounds(0, 0, 430, 530);
        leftBox.setBackground(gray);

        JLabel l1 = new JLabel("Room No."); l1.setBounds(30, 35, 110, 30); l1.setFont(lblFont);
        txtRoomNo = new JTextField(); txtRoomNo.setBounds(145, 35, 155, 30); txtRoomNo.setFont(fldFont);
        JButton btnSearchRoom = createActionButton("Search", 308, 35, 92, 30, btnFont);

        JLabel l2 = new JLabel("Room Type"); l2.setBounds(30, 90, 110, 30); l2.setFont(lblFont);
        cmbRoomType = new JComboBox<>(new String[]{"DoubleRoom (2 Beds)", "QuadrupleRoom (4 Beds)"});
        cmbRoomType.setBounds(145, 90, 255, 30); cmbRoomType.setFont(fldFont);

        JLabel l3 = new JLabel("Base Rate"); l3.setBounds(30, 145, 110, 30); l3.setFont(lblFont);
        txtRoomRate = new JTextField(); txtRoomRate.setBounds(145, 145, 255, 30); txtRoomRate.setFont(fldFont);

        JLabel l4 = new JLabel("Occupants"); l4.setBounds(30, 200, 110, 30); l4.setFont(lblFont);
        txtInitialOcc = new JTextField("0"); txtInitialOcc.setBounds(145, 200, 255, 30); txtInitialOcc.setFont(fldFont);

        JButton btnAddRoom = createActionButton("Add Room", 30, 270, 178, 38, btnFont);
        JButton btnUpdateRoom = createActionButton("Update Room", 222, 270, 178, 38, btnFont);
        JButton btnRemoveRoom = createActionButton("Remove Room", 30, 322, 178, 38, btnFont);
        JButton btnResetRoom = createActionButton("Clear", 222, 322, 178, 38, btnFont);

        leftBox.add(l1); leftBox.add(txtRoomNo); leftBox.add(btnSearchRoom);
        leftBox.add(l2); leftBox.add(cmbRoomType);
        leftBox.add(l3); leftBox.add(txtRoomRate);
        leftBox.add(l4); leftBox.add(txtInitialOcc);
        leftBox.add(btnAddRoom); leftBox.add(btnUpdateRoom);
        leftBox.add(btnRemoveRoom); leftBox.add(btnResetRoom);

        JPanel rightBox = new JPanel(null);
        rightBox.setBounds(435, 0, 360, 530);
        rightBox.setBackground(gray);

        JLabel lOut = new JLabel("Room Details"); lOut.setBounds(25, 25, 310, 28); lOut.setFont(lblFont);
        txtRoomOutput = createOutputArea();
        JScrollPane scrollRoom = new JScrollPane(txtRoomOutput);
        scrollRoom.setBounds(25, 60, 310, 335);
        lblRoomStatus = createStatusBanner(slate, 25, 415, 310);

        rightBox.add(lOut); rightBox.add(scrollRoom); rightBox.add(lblRoomStatus);

        roomPanel.add(leftBox);
        roomPanel.add(rightBox);

        // SEARCH FIRST
        btnSearchRoom.addActionListener(e -> {
            String roomNo = txtRoomNo.getText().trim();
            if (roomNo.isEmpty()) {
                lblRoomStatus.setText("Enter a Room No. to search");
                return;
            }
            Room rm = manager.searchRoom(roomNo);
            if (rm != null) {
                txtRoomNo.setText(rm.getRoomNo());
                txtRoomNo.setEditable(false);
                cmbRoomType.setSelectedIndex(rm.getCapacity() == 2 ? 0 : 1);
                cmbRoomType.setEnabled(false);
                txtRoomRate.setText(String.valueOf(rm.getRate()));
                txtInitialOcc.setText(String.valueOf(rm.getOccupantCount()));

                String avail = rm.hasVacancy() ? "Room available" : "Room full";
                txtRoomOutput.setText("ROOM FOUND:\n" + rm + "\nStatus: " + avail);
                lblRoomStatus.setText(avail);
            } else {
                txtRoomOutput.setText("No room found with No.: " + roomNo);
                lblRoomStatus.setText("Room Not Found");
            }
        });

        // ADD ROOM
        btnAddRoom.addActionListener(e -> {
            if (!txtRoomNo.isEditable()) {
                lblRoomStatus.setText("Click Clear before adding a new room");
                return;
            }
            String roomNo = txtRoomNo.getText().trim();
            if (roomNo.isEmpty()) {
                lblRoomStatus.setText("Enter a Room Number");
                return;
            }
            if (manager.searchRoom(roomNo) != null) {
                lblRoomStatus.setText("Error: Room No. already exists");
                return;
            }
            try {
                double rate = Double.parseDouble(txtRoomRate.getText().trim());
                int occ = Integer.parseInt(txtInitialOcc.getText().trim());
                int capacity = (cmbRoomType.getSelectedIndex() == 0) ? 2 : 4;
                if (rate < 0 || occ < 0 || occ > capacity) {
                    lblRoomStatus.setText("Occupants must be 0 to " + capacity);
                    return;
                }
                Room room = (cmbRoomType.getSelectedIndex() == 0)
                        ? new DoubleRoom(roomNo, occ, rate)
                        : new QuadrupleRoom(roomNo, occ, rate);

                manager.addRoom(room);
                txtRoomOutput.setText("ADDED ROOM:\n" + room);
                lblRoomStatus.setText("Room Added (Vacant: " + room.getVacantBeds() + ")");
                clearRoomForm();
            } catch (NumberFormatException ex) {
                lblRoomStatus.setText("Enter valid numbers for Rate & Occupants");
            }
        });

        // UPDATE ROOM
        btnUpdateRoom.addActionListener(e -> {
            String roomNo = txtRoomNo.getText().trim();
            if (roomNo.isEmpty() || txtRoomNo.isEditable()) {
                lblRoomStatus.setText("Search the Room No. first");
                return;
            }
            Room rm = manager.searchRoom(roomNo);
            if (rm == null) {
                lblRoomStatus.setText("Room Not Found");
                return;
            }
            try {
                int newOcc = Integer.parseInt(txtInitialOcc.getText().trim());
                int capacity = rm.getCapacity();
                if (newOcc < 0 || newOcc > capacity) {
                    lblRoomStatus.setText("Occupants must be 0 to " + capacity);
                    return;
                }
                int newVacant = capacity - newOcc;
                manager.updateRoom(roomNo, capacity, newVacant, newOcc);
                txtRoomOutput.setText("UPDATED ROOM:\n" + rm);
                lblRoomStatus.setText("Room Updated (Vacant: " + rm.getVacantBeds() + ")");
                clearRoomForm();
            } catch (NumberFormatException ex) {
                lblRoomStatus.setText("Enter a valid occupant count");
            }
        });

        // REMOVE ROOM
        btnRemoveRoom.addActionListener(e -> {
            String roomNo = txtRoomNo.getText().trim();
            if (roomNo.isEmpty() || txtRoomNo.isEditable()) {
                lblRoomStatus.setText("Search the Room No. first");
                return;
            }
            Room rm = manager.searchRoom(roomNo);
            if (rm == null) {
                lblRoomStatus.setText("Room Not Found");
                return;
            }
            if (rm.getOccupantCount() > 0) {
                lblRoomStatus.setText("Cannot remove: Room still has occupants");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Delete Room " + roomNo + "?", "Confirm Room Removal", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                manager.removeRoom(roomNo);
                txtRoomOutput.setText("REMOVED ROOM NO.: " + roomNo);
                lblRoomStatus.setText("Room Removed Successfully");
                clearRoomForm();
            }
        });

        // CLEAR
        btnResetRoom.addActionListener(e -> {
            clearRoomForm();
            txtRoomOutput.setText("");
            lblRoomStatus.setText("Ready");
        });
    }

    private void clearRoomForm() {
        txtRoomNo.setText("");
        txtRoomNo.setEditable(true);
        cmbRoomType.setSelectedIndex(0);
        cmbRoomType.setEnabled(true);
        txtRoomRate.setText("");
        txtInitialOcc.setText("0");
    }

    // ==================== 3. OCCUPANCY PANEL ====================
    private void buildOccupancyPanel(Color gray, Color slate, Font lblFont, Font fldFont, Font btnFont) {
        occupancyPanel = new JPanel(null);
        occupancyPanel.setBounds(0, 0, 795, 530);
        occupancyPanel.setBackground(Color.WHITE);

        JPanel leftBox = new JPanel(null);
        leftBox.setBounds(0, 0, 430, 530);
        leftBox.setBackground(gray);

        JLabel l1 = new JLabel("Room No."); l1.setBounds(30, 45, 110, 30); l1.setFont(lblFont);
        txtOccRoomNo = new JTextField(); txtOccRoomNo.setBounds(145, 45, 255, 30); txtOccRoomNo.setFont(fldFont);

        JButton btnCheckAvail = createActionButton("Check Room Availability", 30, 95, 370, 38, btnFont);

        JLabel lFilter = new JLabel("Filter Room Lists:"); lFilter.setBounds(30, 165, 250, 28); lFilter.setFont(lblFont);
        JButton btnShowVacant = createActionButton("Display Vacant Rooms", 30, 200, 370, 38, btnFont);
        JButton btnShowOccupied = createActionButton("Display Occupied Rooms", 30, 250, 370, 38, btnFont);
        JButton btnResetOcc = createActionButton("Clear", 30, 315, 370, 38, btnFont);

        leftBox.add(l1); leftBox.add(txtOccRoomNo);
        leftBox.add(btnCheckAvail); leftBox.add(lFilter);
        leftBox.add(btnShowVacant); leftBox.add(btnShowOccupied); leftBox.add(btnResetOcc);

        JPanel rightBox = new JPanel(null);
        rightBox.setBounds(435, 0, 360, 530);
        rightBox.setBackground(gray);

        JLabel lOut = new JLabel("Occupancy Results"); lOut.setBounds(25, 25, 310, 28); lOut.setFont(lblFont);
        txtOccupancyOutput = createOutputArea();
        JScrollPane scrollOcc = new JScrollPane(txtOccupancyOutput);
        scrollOcc.setBounds(25, 60, 310, 335);
        lblOccupancyStatus = createStatusBanner(slate, 25, 415, 310);

        rightBox.add(lOut); rightBox.add(scrollOcc); rightBox.add(lblOccupancyStatus);

        occupancyPanel.add(leftBox);
        occupancyPanel.add(rightBox);

        btnCheckAvail.addActionListener(e -> {
            String roomNo = txtOccRoomNo.getText().trim();
            if (roomNo.isEmpty()) {
                lblOccupancyStatus.setText("Enter a Room Number");
                return;
            }
            Room rm = manager.searchRoom(roomNo);
            if (rm == null) {
                txtOccupancyOutput.setText("Room " + roomNo + " not found.");
                lblOccupancyStatus.setText("Room Not Found");
                return;
            }
            boolean available = manager.checkRoomAvailability(roomNo);
            txtOccupancyOutput.setText("AVAILABILITY CHECK:\n" + rm
                    + "\nResult: " + (available ? "Room available" : "Room full"));
            lblOccupancyStatus.setText(available ? "Display: Room available" : "Display: Room full");
        });

        btnShowVacant.addActionListener(e -> {
            List<Room> vacant = manager.displayVacantRooms();
            StringBuilder sb = new StringBuilder("=== VACANT ROOMS LIST ===\n\n");
            if (vacant.isEmpty()) {
                sb.append("No vacant rooms available.");
            } else {
                for (Room rm : vacant) sb.append(rm).append("\n\n");
            }
            txtOccupancyOutput.setText(sb.toString());
            lblOccupancyStatus.setText("Vacant Rooms: " + vacant.size());
        });

        btnShowOccupied.addActionListener(e -> {
            List<Room> occupied = manager.displayOccupiedRooms();
            StringBuilder sb = new StringBuilder("=== OCCUPIED ROOMS LIST ===\n\n");
            if (occupied.isEmpty()) {
                sb.append("No occupied rooms found.");
            } else {
                for (Room rm : occupied) sb.append(rm).append("\n\n");
            }
            txtOccupancyOutput.setText(sb.toString());
            lblOccupancyStatus.setText("Occupied Rooms: " + occupied.size());
        });

        btnResetOcc.addActionListener(e -> {
            txtOccRoomNo.setText("");
            txtOccupancyOutput.setText("");
            lblOccupancyStatus.setText("Ready");
        });
    }

    // ==================== 4. ASSIGNMENT PANEL ====================
    private void buildAssignmentPanel(Color gray, Color slate, Font lblFont, Font fldFont, Font btnFont) {
        assignmentPanel = new JPanel(null);
        assignmentPanel.setBounds(0, 0, 795, 530);
        assignmentPanel.setBackground(Color.WHITE);

        JPanel leftBox = new JPanel(null);
        leftBox.setBounds(0, 0, 430, 530);
        leftBox.setBackground(gray);

        JLabel l1 = new JLabel("Resident ID/Name"); l1.setBounds(30, 45, 135, 30); l1.setFont(lblFont);
        txtAssignResId = new JTextField(); txtAssignResId.setBounds(170, 45, 230, 30); txtAssignResId.setFont(fldFont);

        JLabel l2 = new JLabel("Target Room No."); l2.setBounds(30, 105, 135, 30); l2.setFont(lblFont);
        txtAssignRoomNo = new JTextField(); txtAssignRoomNo.setBounds(170, 105, 230, 30); txtAssignRoomNo.setFont(fldFont);

        JButton btnAssign = createActionButton("Assign Room", 30, 180, 178, 40, btnFont);
        JButton btnTransfer = createActionButton("Transfer Room", 222, 180, 178, 40, btnFont);
        JButton btnCheckout = createActionButton("Check Out Resident", 30, 235, 178, 40, btnFont);
        JButton btnResetAssign = createActionButton("Clear", 222, 235, 178, 40, btnFont);

        leftBox.add(l1); leftBox.add(txtAssignResId);
        leftBox.add(l2); leftBox.add(txtAssignRoomNo);
        leftBox.add(btnAssign); leftBox.add(btnTransfer);
        leftBox.add(btnCheckout); leftBox.add(btnResetAssign);

        JPanel rightBox = new JPanel(null);
        rightBox.setBounds(435, 0, 360, 530);
        rightBox.setBackground(gray);

        JLabel lOut = new JLabel("Assignment Details"); lOut.setBounds(25, 25, 310, 28); lOut.setFont(lblFont);
        txtAssignOutput = createOutputArea();
        JScrollPane scrollAssign = new JScrollPane(txtAssignOutput);
        scrollAssign.setBounds(25, 60, 310, 335);
        lblAssignStatus = createStatusBanner(slate, 25, 415, 310);

        rightBox.add(lOut); rightBox.add(scrollAssign); rightBox.add(lblAssignStatus);

        assignmentPanel.add(leftBox);
        assignmentPanel.add(rightBox);

        btnAssign.addActionListener(e -> {
            String idOrName = txtAssignResId.getText().trim();
            String roomNo = txtAssignRoomNo.getText().trim();
            if (idOrName.isEmpty() || roomNo.isEmpty()) {
                lblAssignStatus.setText("Enter Resident ID/Name & Room No.");
                return;
            }
            Room rm = manager.searchRoom(roomNo);
            if (rm == null) {
                lblAssignStatus.setText("Target Room Not Found");
                return;
            }
            if (!rm.hasVacancy()) {
                txtAssignOutput.setText("Room " + roomNo + " has no vacant beds.");
                lblAssignStatus.setText("Display: Room full");
                return;
            }
            boolean ok = manager.assignRoom(idOrName, roomNo);
            if (ok) {
                txtAssignOutput.setText("ASSIGNED:\nResident: " + idOrName
                        + "\nRoom: " + rm.getRoomNo()
                        + "\nVacant Beds Left: " + rm.getVacantBeds());
                lblAssignStatus.setText("Resident Linked to Room");
            } else {
                lblAssignStatus.setText("Resident Not Found");
            }
        });

        btnTransfer.addActionListener(e -> {
            String id = txtAssignResId.getText().trim();
            String newRoomNo = txtAssignRoomNo.getText().trim();
            if (id.isEmpty() || newRoomNo.isEmpty()) {
                lblAssignStatus.setText("Enter Resident ID & New Room No.");
                return;
            }
            Resident r = manager.searchResident(id);
            Room newRoom = manager.searchRoom(newRoomNo);
            if (r == null) {
                lblAssignStatus.setText("Resident ID Not Found");
                return;
            }
            if (newRoom == null) {
                lblAssignStatus.setText("New Room Not Found");
                return;
            }
            if (!newRoom.hasVacancy()) {
                txtAssignOutput.setText("Room " + newRoomNo + " is already full.");
                lblAssignStatus.setText("Display: new room full");
                return;
            }
            String oldRoom = r.getRoomNo();
            boolean ok = manager.transferResident(id, newRoomNo);
            if (ok) {
                txtAssignOutput.setText("TRANSFERRED:\nResident: " + r.getName() + " (" + id + ")"
                        + "\nOld Room: " + oldRoom
                        + "\nNew Room: " + newRoom.getRoomNo());
                lblAssignStatus.setText("Resident Transferred");
            }
        });

        btnCheckout.addActionListener(e -> {
            String id = txtAssignResId.getText().trim();
            if (id.isEmpty()) {
                lblAssignStatus.setText("Enter Resident ID to Check Out");
                return;
            }
            Resident r = manager.searchResident(id);
            if (r == null) {
                lblAssignStatus.setText("Resident ID Not Found");
                return;
            }
            String oldRoom = r.getRoomNo();
            boolean ok = manager.checkOut(id);
            if (ok) {
                txtAssignOutput.setText("CHECKED OUT:\nResident: " + r.getName() + " (" + id + ")"
                        + "\nVacated Room: " + oldRoom);
                lblAssignStatus.setText("Resident Checked Out");
            } else {
                lblAssignStatus.setText("Resident is not assigned to a room");
            }
        });

        btnResetAssign.addActionListener(e -> {
            txtAssignResId.setText("");
            txtAssignRoomNo.setText("");
            txtAssignOutput.setText("");
            lblAssignStatus.setText("Ready");
        });
    }

    // ==================== 5. PAYMENT PANEL ====================
    private void buildPaymentPanel(Color gray, Color slate, Font lblFont, Font fldFont, Font btnFont) {
        paymentPanel = new JPanel(null);
        paymentPanel.setBounds(0, 0, 795, 530);
        paymentPanel.setBackground(Color.WHITE);

        JPanel leftBox = new JPanel(null);
        leftBox.setBounds(0, 0, 430, 530);
        leftBox.setBackground(gray);

        JLabel l1 = new JLabel("Resident ID"); l1.setBounds(30, 35, 125, 30); l1.setFont(lblFont);
        txtPayResId = new JTextField(); txtPayResId.setBounds(160, 35, 240, 30); txtPayResId.setFont(fldFont);

        JLabel l2 = new JLabel("Rent / Amount"); l2.setBounds(30, 90, 125, 30); l2.setFont(lblFont);
        txtPayAmount = new JTextField(); txtPayAmount.setBounds(160, 90, 240, 30); txtPayAmount.setFont(fldFont);

        JLabel l3 = new JLabel("Valid Until"); l3.setBounds(30, 145, 125, 30); l3.setFont(lblFont);
        txtValidUntil = new JTextField(LocalDate.now().plusMonths(1).toString());
        txtValidUntil.setBounds(160, 145, 240, 30); txtValidUntil.setFont(fldFont);

        JButton btnCalcRent = createActionButton("Calculate Rent", 30, 215, 178, 38, btnFont);
        JButton btnRecordPay = createActionButton("Record Payment", 222, 215, 178, 38, btnFont);
        JButton btnViewHist = createActionButton("View History", 30, 268, 178, 38, btnFont);
        JButton btnResetPay = createActionButton("Clear", 222, 268, 178, 38, btnFont);

        leftBox.add(l1); leftBox.add(txtPayResId);
        leftBox.add(l2); leftBox.add(txtPayAmount);
        leftBox.add(l3); leftBox.add(txtValidUntil);
        leftBox.add(btnCalcRent); leftBox.add(btnRecordPay);
        leftBox.add(btnViewHist); leftBox.add(btnResetPay);

        JPanel rightBox = new JPanel(null);
        rightBox.setBounds(435, 0, 360, 530);
        rightBox.setBackground(gray);

        JLabel lOut = new JLabel("Billing & Payment History"); lOut.setBounds(25, 25, 310, 28); lOut.setFont(lblFont);
        txtPayOutput = createOutputArea();
        JScrollPane scrollPay = new JScrollPane(txtPayOutput);
        scrollPay.setBounds(25, 60, 310, 335);
        lblPayStatus = createStatusBanner(slate, 25, 415, 310);

        rightBox.add(lOut); rightBox.add(scrollPay); rightBox.add(lblPayStatus);

        paymentPanel.add(leftBox);
        paymentPanel.add(rightBox);

        btnCalcRent.addActionListener(e -> {
            String id = txtPayResId.getText().trim();
            if (id.isEmpty()) {
                lblPayStatus.setText("Enter Resident ID to calculate");
                return;
            }
            Resident r = manager.searchResident(id);
            if (r == null) {
                lblPayStatus.setText("Resident ID Not Found");
                return;
            }
            try {
                double baseRent = Double.parseDouble(txtPayAmount.getText().trim());
                if (baseRent < 0) {
                    lblPayStatus.setText("Base rent cannot be negative");
                    return;
                }
                double finalRent = manager.calculateRent(id, baseRent);
                txtPayAmount.setText(String.format("%.2f", finalRent));

                txtPayOutput.setText("RENT CALCULATION:\nResident: " + r.getName() + " (" + id + ")"
                        + "\nRole: " + r.getRole()
                        + "\nBase Rent: " + String.format("%.2f", baseRent)
                        + "\nDiscount: " + (r.isStudent() ? "10% Student Discount Applied" : "None")
                        + "\nFinal Rent Charge: " + String.format("%.2f", finalRent));
                lblPayStatus.setText("Final Rent: " + String.format("%.2f", finalRent));
            } catch (NumberFormatException ex) {
                lblPayStatus.setText("Enter a valid numeric Base Rent");
            }
        });

        btnRecordPay.addActionListener(e -> {
            String id = txtPayResId.getText().trim();
            if (id.isEmpty()) {
                lblPayStatus.setText("Enter Resident ID");
                return;
            }
            Resident r = manager.searchResident(id);
            if (r == null) {
                lblPayStatus.setText("Resident ID Not Found");
                return;
            }
            try {
                double amount = Double.parseDouble(txtPayAmount.getText().trim());
                LocalDate validUntil = LocalDate.parse(txtValidUntil.getText().trim());
                if (amount <= 0) {
                    lblPayStatus.setText("Amount must be greater than 0");
                    return;
                }
                manager.recordPayment(id, amount, validUntil);
                txtPayOutput.setText("PAYMENT RECORDED:\nResident: " + r.getName() + " (" + id + ")"
                        + "\nAmount Paid: " + String.format("%.2f", amount)
                        + "\nValid Until: " + validUntil
                        + "\nStatus: " + r.getStatus());
                lblPayStatus.setText("Payment Saved (" + r.getStatus() + ")");
            } catch (NumberFormatException ex) {
                lblPayStatus.setText("Enter a valid numeric Amount");
            } catch (DateTimeParseException ex) {
                lblPayStatus.setText("Use YYYY-MM-DD date format");
            }
        });

        btnViewHist.addActionListener(e -> {
            String id = txtPayResId.getText().trim();
            if (id.isEmpty()) {
                lblPayStatus.setText("Enter Resident ID to view history");
                return;
            }
            List<Payment> history = manager.viewPaymentHistory(id);
            StringBuilder sb = new StringBuilder("=== PAYMENT HISTORY (" + id + ") ===\n\n");
            if (history.isEmpty()) {
                sb.append("No payment logs found.");
            } else {
                for (Payment p : history) sb.append(p).append("\n\n");
            }
            txtPayOutput.setText(sb.toString());
            lblPayStatus.setText("Records Found: " + history.size());
        });

        btnResetPay.addActionListener(e -> {
            txtPayResId.setText("");
            txtPayAmount.setText("");
            txtValidUntil.setText(LocalDate.now().plusMonths(1).toString());
            txtPayOutput.setText("");
            lblPayStatus.setText("Ready");
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
