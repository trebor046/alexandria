package main;

import javax.swing.*;
import java.awt.*;

public class BookRegisterWindow extends JFrame {

    private Library library;

    private JTextField txtTitle;
    private JTextField txtAuthor;
    private JTextField txtYear;
    private JTextField txtPages;
    private JTextField txtQuantity;

    private JTextArea txtSynopsis;

    private JButton btnSave;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnBack;

    public BookRegisterWindow(Library library) {

        this.library = library;

        configureWindow();

        initializeComponents();

        registerEvents();

        setVisible(true);
    }

    private void configureWindow() {

        setTitle("Alexandria - Cadastro de Livros");

        setSize(
                WindowConfig.WIDTH,
                WindowConfig.HEIGHT
        );

        setResizable(false);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );
    }

    private void initializeComponents() {

        setLayout(new BorderLayout());

        //----------------------------------
        // TÍTULO
        //----------------------------------

        JLabel lblTitle =
                new JLabel(
                        "Cadastro de Livros",
                        SwingConstants.CENTER
                );

        lblTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        add(
                lblTitle,
                BorderLayout.NORTH
        );

        //----------------------------------
        // FORMULÁRIO
        //----------------------------------

        JPanel formPanel =
                new JPanel();

        formPanel.setLayout(
                new GridLayout(
                        12,
                        1,
                        5,
                        5
                )
        );

        formPanel.add(
                new JLabel("Título")
        );

        txtTitle =
                new JTextField();

        formPanel.add(
                txtTitle
        );

        formPanel.add(
                new JLabel("Autor")
        );

        txtAuthor =
                new JTextField();

        formPanel.add(
                txtAuthor
        );

        formPanel.add(
                new JLabel("Ano de Lançamento")
        );

        txtYear =
                new JTextField();

        formPanel.add(
                txtYear
        );

        formPanel.add(
                new JLabel("Número de Páginas")
        );

        txtPages =
                new JTextField();

        formPanel.add(
                txtPages
        );

        formPanel.add(
                new JLabel("Quantidade Disponível")
        );

        txtQuantity =
                new JTextField();

        formPanel.add(
                txtQuantity
        );

        formPanel.add(
                new JLabel("Sinopse")
        );

        txtSynopsis =
                new JTextArea(6, 20);

        JScrollPane synopsisScroll =
                new JScrollPane(
                        txtSynopsis
                );

        formPanel.add(
                synopsisScroll
        );

        add(
                formPanel,
                BorderLayout.CENTER
        );

        //----------------------------------
        // BOTÕES
        //----------------------------------

        JPanel buttonPanel =
                new JPanel();

        btnSave =
                new JButton(
                        "Cadastrar"
                );

        btnUpdate =
                new JButton(
                        "Atualizar"
                );

        btnDelete =
                new JButton(
                        "Excluir"
                );

        btnBack =
                new JButton(
                        "Voltar"
                );

        buttonPanel.add(
                btnSave
        );

        buttonPanel.add(
                btnUpdate
        );

        buttonPanel.add(
                btnDelete
        );

        buttonPanel.add(
                btnBack
        );

        add(
                buttonPanel,
                BorderLayout.SOUTH
        );
    }

    private void registerEvents() {

        //----------------------------------
        // CADASTRAR
        //----------------------------------

        btnSave.addActionListener(e -> {

            try {

                String title =
                        txtTitle.getText();

                String author =
                        txtAuthor.getText();

                int year =
                        Integer.parseInt(
                                txtYear.getText()
                        );

                int pages =
                        Integer.parseInt(
                                txtPages.getText()
                        );

                int quantity =
                        Integer.parseInt(
                                txtQuantity.getText()
                        );

                String synopsis =
                        txtSynopsis.getText();

                Book book =
                        new Book(
                                title,
                                author,
                                year,
                                synopsis,
                                pages,
                                quantity
                        );

                library.addBook(book);

                JOptionPane.showMessageDialog(
                        null,
                        "Livro cadastrado com sucesso!"
                );

                clearFields();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Verifique os dados informados."
                );

            }

        });

        //----------------------------------
        // ATUALIZAR
        //----------------------------------

        btnUpdate.addActionListener(e -> {

            try {

                String oldTitle =
                        JOptionPane.showInputDialog(
                                "Digite o título do livro a atualizar:"
                        );

                String newTitle =
                        txtTitle.getText();

                String newAuthor =
                        txtAuthor.getText();

                int newYear =
                        Integer.parseInt(
                                txtYear.getText()
                        );

                int newPages =
                        Integer.parseInt(
                                txtPages.getText()
                        );

                int newQuantity =
                        Integer.parseInt(
                                txtQuantity.getText()
                        );

                String newSynopsis =
                        txtSynopsis.getText();

                boolean updated =
                        library.updateBook(
                                oldTitle,
                                newTitle,
                                newAuthor,
                                newYear,
                                newSynopsis,
                                newPages,
                                newQuantity
                        );

                if(updated) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Livro atualizado!"
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Livro não encontrado."
                    );

                }

                clearFields();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Erro ao atualizar."
                );

            }

        });

        //----------------------------------
        // EXCLUIR
        //----------------------------------

        btnDelete.addActionListener(e -> {

            String title =
                    JOptionPane.showInputDialog(
                            "Digite o título do livro:"
                    );

            boolean removed =
                    library.removeBook(title);

            if(removed) {

                JOptionPane.showMessageDialog(
                        null,
                        "Livro removido."
                );

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Livro não encontrado."
                );

            }

        });

        //----------------------------------
        // VOLTAR
        //----------------------------------

        btnBack.addActionListener(e -> {

            new MainWindow(
                    library
            );

            dispose();

        });

    }

    private void clearFields() {

        txtTitle.setText("");

        txtAuthor.setText("");

        txtYear.setText("");

        txtPages.setText("");

        txtQuantity.setText("");

        txtSynopsis.setText("");
    }

}