package co.edu.uptc.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.concurrent.Flow;

public class PanelSearchBooksAdmin extends JPanel {
    private DashBoard dashBoard;
    private JTextField txtSearch;
    private JComboBox<String> cmbCriterion;
    private JTable tblResults;
    private DefaultTableModel model;
    private JComboBox cmbDays;

    public PanelSearchBooksAdmin(DashBoard dashBoard) {
        this.dashBoard = dashBoard;
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255));
        initComponents(dashBoard);
    }

    private void initComponents(DashBoard dashBoard) {
        JPanel paneltitle = new JPanel();
        paneltitle.setBackground(new Color(220, 20, 60));
        paneltitle.setPreferredSize(new Dimension(900, 60));
        JLabel title = new JLabel("BUSCAR LIBROS");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        paneltitle.add(title);

        JPanel panelSearch = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        panelSearch.setBackground(new Color(240, 248, 255));

        panelSearch.add(new JLabel("Buscar por:"));
        cmbCriterion = new JComboBox<>(new String[] { "Título", "Autor", "Género", "Código" });
        panelSearch.add(cmbCriterion);

        txtSearch = new JTextField(25);
        panelSearch.add(txtSearch);

        JButton btnSearch = new JButton("Buscar");
        btnSearch.setBackground(new Color(34, 139, 34));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(e -> performSearch());
        panelSearch.add(btnSearch);

        String[] columns = { "Código", "Título", "Autor", "Género", "Año", "Total Copias", "Disponibles" };
        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblResults = new JTable(model);
        tblResults.setFont(new Font("Arial", Font.PLAIN, 13));
        tblResults.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(tblResults);

        add(paneltitle, BorderLayout.NORTH);
        add(panelSearch, BorderLayout.PAGE_START);
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelLoan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        panelLoan.setBackground(new Color(240, 248, 255));

        JLabel lblDays = new JLabel("Días de préstamo:");
        lblDays.setFont(new Font("Arial", Font.PLAIN, 14));
        cmbDays = new JComboBox<>(new String[] { "7", "14", "21", "30" });
        cmbDays.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton btnLoan = new JButton("Solicitar préstamo");
        btnLoan.setBackground(new Color(70, 130, 180));
        btnLoan.setForeground(Color.WHITE);
        btnLoan.setFont(new Font("Arial", Font.BOLD, 14));
        btnLoan.setFocusPainted(false);
        btnLoan.addActionListener(e -> requestLoan());

        panelLoan.add(lblDays);
        panelLoan.add(cmbDays);
        panelLoan.add(btnLoan);
        add(panelLoan, BorderLayout.SOUTH);

    }

    private void requestLoan() {
        int row = tblResults.getSelectedRow();
        if (row < 0) {
            dashBoard.showMessage("Seleccione un libro de la tabla");
            return;
        }
        String code = model.getValueAt(row, 0).toString();
        String title = model.getValueAt(row, 1).toString();
        int available = Integer.parseInt(model.getValueAt(row, 6).toString());
        if (available == 0) {
            dashBoard.showMessage("No hay copias disponibles de \"" + title + "\"");
            return;
        }
        int days = Integer.parseInt((String) cmbDays.getSelectedItem());
        int option = JOptionPane.showConfirmDialog(this,
                "¿Solicitar \"" + title + "\" por " + days + " días?",
                "Confirmar préstamo", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            dashBoard.getController().requestLoan(code, days);
        }
    }

    private void performSearch() {
        dashBoard.getController().searchBooks(
                cmbCriterion.getSelectedItem().toString(),
                txtSearch.getText(),
                true);
    }

    public void updateSearchResults(Object[][] data) {
        model.setRowCount(0);
        for (Object[] row : data) {
            model.addRow(row);
        }
    }
}
