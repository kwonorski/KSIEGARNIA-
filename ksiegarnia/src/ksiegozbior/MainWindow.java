package ksiegozbior;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {

    private CRUD dao = new CRUD();

    private JTable table;
    private DefaultTableModel model;

    private JTextField tId, tTytul, tAutor, tRok;

    public MainWindow() {
        setTitle("Księgozbiór - JDBC + Swing");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new String[]{"ID", "Tytuł", "Autor", "Rok"}, 0);
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        tId = new JTextField(5);
        tTytul = new JTextField(10);
        tAutor = new JTextField(10);
        tRok = new JTextField(5);

        JButton bAdd = new JButton("Dodaj");
        JButton bDelete = new JButton("Usuń");
        JButton bUpdate = new JButton("Aktualizuj");

        JPanel panel = new JPanel();
        panel.add(new JLabel("ID:"));
        panel.add(tId);
        panel.add(new JLabel("Tytuł:"));
        panel.add(tTytul);
        panel.add(new JLabel("Autor:"));
        panel.add(tAutor);
        panel.add(new JLabel("Rok:"));
        panel.add(tRok);

        panel.add(bAdd);
        panel.add(bDelete);
        panel.add(bUpdate);

        add(scroll, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        loadBooks();

        bAdd.addActionListener(e -> {
            try {
                dao.addBook(tTytul.getText(), tAutor.getText(), Integer.parseInt(tRok.getText()));
                loadBooks();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Wprowadź poprawne dane!");
            }
        });

        bDelete.addActionListener(e -> {
            try {
                dao.deleteBook(Integer.parseInt(tId.getText()));
                loadBooks();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Podaj poprawne ID!");
            }
        });

        bUpdate.addActionListener(e -> {
            try {
                dao.updateBook(
                        Integer.parseInt(tId.getText()),
                        tTytul.getText(),
                        tAutor.getText(),
                        Integer.parseInt(tRok.getText())
                );
                loadBooks();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Podaj poprawne dane!");
            }
        });
    }

    private void loadBooks() {
        model.setRowCount(0);
        List<String[]> books = dao.getAllBooks();
        for (String[] row : books) {
            model.addRow(row);
        }
    }
}
