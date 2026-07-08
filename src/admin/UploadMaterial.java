package admin;

import dao.MaterialDAO;
import model.Material;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.io.File;
import java.time.LocalDate;
import java.util.List;

public class UploadMaterial extends JFrame {

    private JTextField txtMaterialId, txtCourseId, txtTitle, txtFile, txtDate;
    private JTable table;
    private DefaultTableModel model;
    private final MaterialDAO dao = new MaterialDAO();

    public UploadMaterial() {

        setTitle("Upload Learning Material");
        setSize(980,600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        addLabel("Material ID",20,20);
        txtMaterialId=text(140,20);

        addLabel("Course ID",20,60);
        txtCourseId=text(140,60);

        addLabel("Title",20,100);
        txtTitle=text(140,100);

        addLabel("File",20,140);
        txtFile=text(140,140);
        txtFile.setEditable(false);

        JButton btnBrowse=new JButton("Browse");
        btnBrowse.setBounds(330,140,90,25);
        add(btnBrowse);

        addLabel("Upload Date",20,180);
        txtDate=text(140,180);
        txtDate.setText(LocalDate.now().toString());

        JButton btnAdd=new JButton("Upload");
        JButton btnUpdate=new JButton("Update");
        JButton btnDelete=new JButton("Delete");
        JButton btnSearch=new JButton("Search");
        JButton btnClear=new JButton("Clear");
        JButton btnRefresh=new JButton("Refresh");
        JButton btnBack=new JButton("Back");

        JButton[] arr={btnAdd,btnUpdate,btnDelete,btnSearch,btnClear,btnRefresh,btnBack};
        int x=20;
        for(JButton b:arr){
            b.setBounds(x,240,100,32);
            add(b);
            x+=110;
        }

        model=new DefaultTableModel(
                new String[]{"ID","Course","Title","File","Upload Date"},0);

        table=new JTable(model);
        JScrollPane sp=new JScrollPane(table);
        sp.setBounds(430,20,520,500);
        add(sp);

        btnBrowse.addActionListener(e->browseFile());
        btnAdd.addActionListener(e->uploadMaterial());
        btnUpdate.addActionListener(e->updateMaterial());
        btnDelete.addActionListener(e->deleteMaterial());
        btnSearch.addActionListener(e->searchMaterial());
        btnClear.addActionListener(e->clearFields());
        btnRefresh.addActionListener(e->loadTable());
        btnBack.addActionListener(e->dispose());

        table.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent e){
                int r=table.getSelectedRow();
                txtMaterialId.setText(model.getValueAt(r,0).toString());
                txtCourseId.setText(model.getValueAt(r,1).toString());
                txtTitle.setText(model.getValueAt(r,2).toString());
                txtFile.setText(model.getValueAt(r,3).toString());
                txtDate.setText(model.getValueAt(r,4).toString());
            }
        });

        loadTable();
        setVisible(true);
    }

    private void browseFile(){
        JFileChooser chooser=new JFileChooser();
        if(chooser.showOpenDialog(this)==JFileChooser.APPROVE_OPTION){
            File file=chooser.getSelectedFile();
            txtFile.setText(file.getAbsolutePath());
        }
    }

    private Material getMaterial(){
        Material m=new Material();
        if(!txtMaterialId.getText().isBlank())
            m.setMaterialId(Integer.parseInt(txtMaterialId.getText()));
        m.setCourseId(Integer.parseInt(txtCourseId.getText()));
        m.setTitle(txtTitle.getText());
        m.setFileName(txtFile.getText());
        m.setUploadDate(txtDate.getText());
        return m;
    }

    private void uploadMaterial(){
        if(dao.addMaterial(getMaterial())){
            JOptionPane.showMessageDialog(this,"Material Uploaded");
            loadTable();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this,"Failed to upload material");
        }
    }

    private void updateMaterial(){
        if(dao.updateMaterial(getMaterial())){
            JOptionPane.showMessageDialog(this,"Material Updated");
            loadTable();
        } else {
            JOptionPane.showMessageDialog(this,"Failed to update material");
        }
    }

    private void deleteMaterial(){
        if(txtMaterialId.getText().isBlank()) return;
        if(dao.deleteMaterial(Integer.parseInt(txtMaterialId.getText()))){
            JOptionPane.showMessageDialog(this,"Material Deleted");
            loadTable();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this,"Failed to delete material");
        }
    }

    private void searchMaterial(){
        if(txtMaterialId.getText().isBlank()) return;
        Material m=dao.searchMaterial(Integer.parseInt(txtMaterialId.getText()));
        if(m==null){
            JOptionPane.showMessageDialog(this,"Material Not Found");
            return;
        }
        txtCourseId.setText(String.valueOf(m.getCourseId()));
        txtTitle.setText(m.getTitle());
        txtFile.setText(m.getFileName());
        txtDate.setText(m.getUploadDate());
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

    private void clearFields(){
        txtMaterialId.setText("");
        txtCourseId.setText("");
        txtTitle.setText("");
        txtFile.setText("");
        txtDate.setText(LocalDate.now().toString());
    }

    private void addLabel(String t,int x,int y){
        JLabel l=new JLabel(t);
        l.setBounds(x,y,110,25);
        add(l);
    }

    private JTextField text(int x,int y){
        JTextField f=new JTextField();
        f.setBounds(x,y,180,25);
        add(f);
        return f;
    }
}
