package student;

import dao.ResultDAO;
import model.Result;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ViewResult extends JFrame{

    private JTextField txtResultId;
    private JTable table;
    private DefaultTableModel model;
    private final ResultDAO dao=new ResultDAO();

    public ViewResult(){

        setTitle("View Results");
        setSize(850,500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel l=new JLabel("Result ID");
        l.setBounds(20,20,80,25);
        add(l);

        txtResultId=new JTextField();
        txtResultId.setBounds(100,20,100,25);
        add(txtResultId);

        JButton btnSearch=new JButton("Search");
        btnSearch.setBounds(20,60,90,30);
        add(btnSearch);

        JButton btnRefresh=new JButton("Refresh");
        btnRefresh.setBounds(120,60,90,30);
        add(btnRefresh);

        JButton btnBack=new JButton("Back");
        btnBack.setBounds(220,60,90,30);
        add(btnBack);

        model=new DefaultTableModel(
                new String[]{"Result ID","Student","Course","Score","Percentage","Status"},0);

        table=new JTable(model);
        JScrollPane sp=new JScrollPane(table);
        sp.setBounds(330,20,490,400);
        add(sp);

        btnSearch.addActionListener(e->search());
        btnRefresh.addActionListener(e->load());
        btnBack.addActionListener(e->dispose());

        load();
        setVisible(true);
    }

    private void load(){
        model.setRowCount(0);
        List<Result> list=dao.getAllResults();
        for(Result r:list){
            model.addRow(new Object[]{r.getResultId(),r.getStudentId(),r.getCourseId(),r.getScore(),r.getPercentage(),r.getStatus()});
        }
    }

    private void search(){
        if(txtResultId.getText().isBlank()) return;
        Result r=dao.searchResult(Integer.parseInt(txtResultId.getText()));
        model.setRowCount(0);
        if(r==null){
            JOptionPane.showMessageDialog(this,"Result Not Found");
            return;
        }
        model.addRow(new Object[]{r.getResultId(),r.getStudentId(),r.getCourseId(),r.getScore(),r.getPercentage(),r.getStatus()});
    }
}
