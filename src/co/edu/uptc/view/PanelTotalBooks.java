package co.edu.uptc.view;

import javax.swing.*;
import java.awt.*;

public class PanelTotalBooks extends JPanel {
    private JLabel lblTotal;

    public PanelTotalBooks() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255));
        initComponents();
    }

    private void initComponents() {
        JPanel panelTitle = new JPanel();
        panelTitle.setBackground(new Color(220, 20, 60));
        panelTitle.setPreferredSize(new Dimension(900, 60));
        JLabel title = new JLabel("LIBROS TOTALES");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        panelTitle.add(title);

        JPanel panelCenter = new JPanel(new GridBagLayout());
        panelCenter.setBackground(new Color(240, 248, 255));

        lblTotal = new JLabel("0");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 72));
        lblTotal.setForeground(new Color(220, 20, 60));
        panelCenter.add(lblTotal);

        add(panelTitle, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
    }

    public void updateTotal(String total) {
        lblTotal.setText(total);
    }
}