package admin;

import dao.TrainerDAO;
import model.Trainer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class AddTrainer extends JFrame {

    private JTextField txtId, txtName, txtSpecialization, txtQualification,
            txtExperience, txtEmail, txtPhone;

    private JButton btnAdd, btnUpdate, btnDelete,
            btnSearch, btnClear, btnRefresh, btnBack;

    private JTable table;
    private DefaultTableModel model;

    private final TrainerDAO dao = new TrainerDAO();

    public AddTrainer() {
        setTitle("Trainer Management");
        setSize(980,600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel l1=new JLabel("Trainer ID"); l1.setBounds(20,20,100,25); add(l1);
        txtId=new JTextField(); txtId.setBounds(130,20,180,25); add(txtId);

        JLabel l2=new JLabel("Name"); l2.setBounds(20,60,100,25); add(l2);
        txtName=new JTextField(); txtName.setBounds(130,60,180,25); add(txtName);

        JLabel l3=new JLabel("Specialization"); l3.setBounds(20,100,100,25); add(l3);
        txtSpecialization=new JTextField(); txtSpecialization.setBounds(130,100,180,25); add(txtSpecialization);

        JLabel l4=new JLabel("Qualification"); l4.setBounds(20,140,100,25); add(l4);
        txtQualification=new JTextField(); txtQualification.setBounds(130,140,180,25); add(txtQualification);

        JLabel l5=new JLabel("Experience"); l5.setBounds(20,180,100,25); add(l5);
        txtExperience=new JTextField(); txtExperience.setBounds(130,180,180,25); add(txtExperience);

        JLabel l6=new JLabel("Email"); l6.setBounds(20,220,100,25); add(l6);
        txtEmail=new JTextField(); txtEmail.setBounds(130,220,180,25); add(txtEmail);

        JLabel l7=new JLabel("Phone"); l7.setBounds(20,260,100,25); add(l7);
        txtPhone=new JTextField(); txtPhone.setBounds(130,260,180,25); add(txtPhone);

        btnAdd=new JButton("Add");
        btnUpdate=new JButton("Update");
        btnDelete=new JButton("Delete");
        btnSearch=new JButton("Search");
        btnClear=new JButton("Clear");
        btnRefresh=new JButton("Refresh");
        btnBack=new JButton("Back");

        JButton[] b={btnAdd,btnUpdate,btnDelete,btnSearch,btnClear,btnRefresh,btnBack};
        int x=20;
        for(JButton j:b){ j.setBounds(x,320,100,30); add(j); x+=110; }

        model=new DefaultTableModel(
                new String[]{"ID","Name","Specialization","Qualification","Experience","Email","Phone"},0);
        table=new JTable(model);
        JScrollPane sp=new JScrollPane(table);
        sp.setBounds(340,20,620,500);
        add(sp);

        loadTable();

        btnAdd.addActionListener(e->addTrainer());
        btnUpdate.addActionListener(e->updateTrainer());
        btnDelete.addActionListener(e->deleteTrainer());
        btnSearch.addActionListener(e->searchTrainer());
        btnClear.addActionListener(e->clearFields());
        btnRefresh.addActionListener(e->loadTable());
        btnBack.addActionListener(e->dispose());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r=table.getSelectedRow();
                txtId.setText(model.getValueAt(r,0).toString());
                txtName.setText(model.getValueAt(r,1).toString());
                txtSpecialization.setText(model.getValueAt(r,2).toString());
                txtQualification.setText(model.getValueAt(r,3).toString());
                txtExperience.setText(model.getValueAt(r,4).toString());
                txtEmail.setText(model.getValueAt(r,5).toString());
                txtPhone.setText(model.getValueAt(r,6).toString());
            }
        });

        setVisible(true);
    }

    private Trainer getTrainer() {
        Trainer t=new Trainer();
        if(!txtId.getText().trim().isEmpty())
            t.setTrainerId(Integer.parseInt(txtId.getText()));
        t.setTrainerName(txtName.getText());
        t.setSpecialization(txtSpecialization.getText());
        t.setQualification(txtQualification.getText());
        t.setExperience(Integer.parseInt(txtExperience.getText()));
        t.setEmail(txtEmail.getText());
        t.setPhone(txtPhone.getText());
        return t;
    }

    private void addTrainer(){
        if(dao.addTrainer(getTrainer())){
            JOptionPane.showMessageDialog(this,"Trainer Added");
            loadTable(); clearFields();
        }
    }

    private void updateTrainer(){
        if(dao.updateTrainer(getTrainer())){
            JOptionPane.showMessageDialog(this,"Trainer Updated");
            loadTable();
        }
    }

    private void deleteTrainer(){
        if(txtId.getText().isEmpty()) return;
        if(dao.deleteTrainer(Integer.parseInt(txtId.getText()))){
            JOptionPane.showMessageDialog(this,"Trainer Deleted");
            loadTable(); clearFields();
        }
    }

    private void searchTrainer(){
        if(txtId.getText().isEmpty()) return;
        Trainer t=dao.searchTrainer(Integer.parseInt(txtId.getText()));
        if(t==null){ JOptionPane.showMessageDialog(this,"Not Found"); return; }
        txtName.setText(t.getTrainerName());
        txtSpecialization.setText(t.getSpecialization());
        txtQualification.setText(t.getQualification());
        txtExperience.setText(String.valueOf(t.getExperience()));
        txtEmail.setText(t.getEmail());
        txtPhone.setText(t.getPhone());
    }

    private void loadTable(){
        model.setRowCount(0);
        List<Trainer> list=dao.getAllTrainers();
        for(Trainer t:list){
            model.addRow(new Object[]{
                    t.getTrainerId(),t.getTrainerName(),t.getSpecialization(),
                    t.getQualification(),t.getExperience(),t.getEmail(),t.getPhone()
            });
        }
    }

    private void clearFields(){
        txtId.setText("");
        txtName.setText("");
        txtSpecialization.setText("");
        txtQualification.setText("");
        txtExperience.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
    }
}
