package student;

import dao.MaterialDAO;
import model.Material;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Desktop;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.util.List;

public class StudentDownloadMaterial extends JFrame {

    private JTextField txtSearch;
    private JTable table;
    private DefaultTableModel model;
    private final MaterialDAO dao = new MaterialDAO();

    public StudentDownloadMaterial() {

        setTitle("Download Learning Materials");
        setSize(1000, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lblTitle = new JLabel("Available Learning Materials");
        lblTitle.setBounds(20, 10, 200, 25);
        add(lblTitle);

        JLabel lblSearch = new JLabel("Search by Title:");
        lblSearch.setBounds(20, 50, 100, 25);
        add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setBounds(130, 50, 200, 25);
        add(txtSearch);

        JButton btnSearch = new JButton("Search");
        btnSearch.setBounds(340, 50, 100, 25);
        add(btnSearch);

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(450, 50, 100, 25);
        add(btnRefresh);

        model = new DefaultTableModel(
                new String[]{"ID", "Course ID", "Title", "File", "Upload Date"}, 0);
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 90, 950, 380);
        add(sp);

        JButton btnDownload = new JButton("Download/Open");
        btnDownload.setBounds(20, 490, 150, 35);
        add(btnDownload);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(850, 490, 120, 35);
        add(btnBack);

        btnSearch.addActionListener(e -> searchMaterial());
        btnRefresh.addActionListener(e -> loadAllMaterials());
        btnDownload.addActionListener(e -> openSelected());
        btnBack.addActionListener(e -> dispose());

        txtSearch.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent evt) {
                if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
                    searchMaterial();
                }
            }
        });

        loadAllMaterials();
        setVisible(true);
    }

    private void loadAllMaterials() {
        model.setRowCount(0);
        List<Material> list = dao.getAllMaterials();
        for (Material m : list) {
            model.addRow(new Object[]{
                    m.getMaterialId(),
                    m.getCourseId(),
                    m.getTitle(),
                    m.getFileName(),
                    m.getUploadDate()
            });
        }
    }

    private void searchMaterial() {
        String searchText = txtSearch.getText().trim().toLowerCase();

        if (searchText.isEmpty()) {
            loadAllMaterials();
            return;
        }

        model.setRowCount(0);
        List<Material> list = dao.getAllMaterials();

        for (Material m : list) {
            if (m.getTitle().toLowerCase().contains(searchText) ||
                    m.getCourseName().toLowerCase().contains(searchText)) {
                model.addRow(new Object[]{
                        m.getMaterialId(),
                        m.getCourseId(),
                        m.getTitle(),
                        m.getFileName(),
                        m.getUploadDate()
                });
            }
        }

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No materials found matching: " + txtSearch.getText());
            loadAllMaterials();
        }
    }

    private void openSelected() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a material to download");
            return;
        }

        String filePath = model.getValueAt(row, 3).toString();
        String fileName = model.getValueAt(row, 2).toString();

        try {
            File file = new File(filePath);

            if (file.exists()) {
                Desktop.getDesktop().open(file);
                JOptionPane.showMessageDialog(this, "Opening: " + fileName);
            } else {
                JOptionPane.showMessageDialog(this, "File not found at:\n" + filePath + "\n\nPlease contact admin");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Unable to open file: " + ex.getMessage());
        }
    }
}
