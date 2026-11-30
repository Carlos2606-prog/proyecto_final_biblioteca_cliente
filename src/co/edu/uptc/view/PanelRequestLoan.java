package co.edu.uptc.view;

import javax.swing.*;
import java.awt.*;

public class PanelRequestLoan extends JPanel {
    private DashBoard dashBoard;
    private JComboBox<String> cmbBooks;
    private JComboBox<String> cmbDays;

    public PanelRequestLoan(DashBoard dashBoard) {
        this.dashBoard = dashBoard;
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255));
        initComponents();
    }

    private void initComponents() {
        JPanel panelTitle = new JPanel();
        panelTitle.setBackground(new Color(100, 149, 237));
        panelTitle.setPreferredSize(new Dimension(900, 60));
        JLabel title = new JLabel("SOLICITAR PRÉSTAMO");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        panelTitle.add(title);

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel lblBook = new JLabel("Libro disponible:");
        lblBook.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(lblBook, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        cmbBooks = new JComboBox<>();
        cmbBooks.setFont(new Font("Arial", Font.PLAIN, 14));
        cmbBooks.setPreferredSize(new Dimension(450, 25));
        panelForm.add(cmbBooks, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel lblDays = new JLabel("Días de préstamo:");
        lblDays.setFont(new Font("Arial", Font.PLAIN, 14));
        panelForm.add(lblDays, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        cmbDays = new JComboBox<>(new String[] { "7", "14", "21", "30" });
        cmbDays.setFont(new Font("Arial", Font.PLAIN, 14));
        cmbDays.setPreferredSize(new Dimension(450, 25));
        panelForm.add(cmbDays, gbc);

        JButton btnRequest = new JButton("Solicitar Préstamo");
        btnRequest.setBackground(new Color(34, 139, 34));
        btnRequest.setForeground(Color.WHITE);
        btnRequest.setFont(new Font("Arial", Font.BOLD, 14));
        btnRequest.setFocusPainted(false);
        btnRequest.addActionListener(e -> requestLoan());
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panelForm.add(btnRequest, gbc);

        JTextArea txtRules = new JTextArea(
                "Reglas del préstamo:\n"
                + " • Estudiantes: máximo 3 préstamos activos.\n"
                + " • Otros usuarios: máximo 2 préstamos activos.\n"
                + " • Plazo máximo: 30 días.\n"
                + " • No puedes tener dos préstamos activos del mismo libro.");
        txtRules.setEditable(false);
        txtRules.setFont(new Font("Arial", Font.PLAIN, 13));
        txtRules.setBorder(BorderFactory.createTitledBorder("Información"));

        add(panelTitle, BorderLayout.NORTH);
        add(panelForm, BorderLayout.WEST);
        add(new JScrollPane(txtRules), BorderLayout.CENTER);
    }

    private void requestLoan() {
        if (cmbBooks.getSelectedIndex() <= 0) {
            dashBoard.showMessage("Seleccione un libro");
            return;
        }
        String selected = (String) cmbBooks.getSelectedItem();
        String code = selected.split(" - ")[0].trim();
        int days = Integer.parseInt((String) cmbDays.getSelectedItem());

        int option = JOptionPane.showConfirmDialog(this,
                "¿Confirmas el préstamo de:\n" + selected + "\npor " + days + " días?",
                "Confirmar préstamo", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            dashBoard.getController().requestLoan(code, days);
        }
    }

    public void updateBooksList(String[] books) {
        String previous = (String) cmbBooks.getSelectedItem();
        cmbBooks.removeAllItems();
        for (String book : books) {
            cmbBooks.addItem(book);
        }
        // conserva la selección si el libro sigue disponible
        if (previous != null && !previous.startsWith("--")) {
            String prevCode = previous.split(" - ")[0] + " - ";
            for (int i = 0; i < cmbBooks.getItemCount(); i++) {
                if (cmbBooks.getItemAt(i).startsWith(prevCode)) {
                    cmbBooks.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    public void clearForm() {
        if (cmbBooks.getItemCount() > 0) {
            cmbBooks.setSelectedIndex(0);
        }
        cmbDays.setSelectedIndex(0);
    }
}