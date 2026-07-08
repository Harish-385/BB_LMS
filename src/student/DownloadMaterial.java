package student;

import dao.MaterialDAO;
import model.Material;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Desktop;
import java.io.File;
import java.awt.event.*;
import java.util.List;

public class DownloadMaterial extends JFrame {

    private JTextField txtMaterialId;
    private JTable table;
    private DefaultTableModel model;
    private final MaterialDAO dao = new MaterialDAO();

    public DownloadMaterial(){

        setTitle("Learning Materials");
        setSize(900,550);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lbl=new JLabel("Material ID");
        lbl.setBounds(20,20,100,25);
        add(lbl);

        txtMaterialId=new JTextField();
        txtMaterialId.setBounds(120,20,120,25);
        add(txtMaterialId);

        JButton btnSearch=new JButton("Search");
        btnSearch.setBounds(20,60,100,30);
        add(btnSearch);

        JButton btnOpen=new JButton("Open");
        btnOpen.setBounds(130,60,100,30);
        add(btnOpen);

        JButton btnRefresh=new JButton("Refresh");
        btnRefresh.setBounds(20,100,100,30);
        add(btnRefresh);

        JButton btnBack=new JButton("Back");
        btnBack.setBounds(130,100,100,30);
        add(btnBack);

        model=new DefaultTableModel(
                new String[]{"ID","Course ID","Title","File","Upload Date"},0);

        table=new JTable(model);
        JScrollPane sp=new JScrollPane(table);
        sp.setBounds(270,20,600,460);
        add(sp);

        btnSearch.addActionListener(e->searchMaterial());
        btnRefresh.addActionListener(e->loadTable());
        btnBack.addActionListener(e->dispose());
        btnOpen.addActionListener(e->openSelected());

        table.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent e){
                int row=table.getSelectedRow();
                txtMaterialId.setText(model.getValueAt(row,0).toString());
            }
        });

        loadTable();
        setVisible(true);
    }

    private void loadTable(){
        model.setRowCount(0);
        List<Material> list=dao.getAllMaterials();
        for(Material m:list){
            model.addRow(new Object[]{
                    m.getMaterialId(),
                    m.getCourseId(),
                    m.getTitle(),
                    m.getFileName(),
                    m.getUploadDate()
            });
        }
    }

    private void searchMaterial(){
        if(txtMaterialId.getText().isBlank()) return;

        Material m=dao.searchMaterial(Integer.parseInt(txtMaterialId.getText()));

        model.setRowCount(0);

        if(m!=null){
            model.addRow(new Object[]{
                    m.getMaterialId(),
                    m.getCourseId(),
                    m.getTitle(),
                    m.getFileName(),
                    m.getUploadDate()
            });
        }else{
            JOptionPane.showMessageDialog(this,"Material Not Found");
        }
    }

    private void openSelected(){
        int row=table.getSelectedRow();

        if(row==-1){
            JOptionPane.showMessageDialog(this,"Select a material first.");
            return;
        }

        String path=model.getValueAt(row,3).toString();

        try{
            File file=new File(path);

            if(file.exists()){
                Desktop.getDesktop().open(file);
            }else{
                JOptionPane.showMessageDialog(this,"File not found:\\n"+path);
            }

        }catch(Exception ex){
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,"Unable to open file.");
        }
    }
}
