package main;

import javax.swing.*;
import java.awt.*;

public class BookListWindow extends JFrame {

    private Library library;

    private JTextArea txtBooks;

    private JButton btnRefresh;
    private JButton btnBack;

    public BookListWindow(Library library) {

        this.library = library;

        configureWindow();

        initializeComponents();

        registerEvents();

        loadBooks();

        setVisible(true);
    }

    private void configureWindow() {

        setTitle("Alexandria - Listagem de Livros");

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
                        "Acervo da Biblioteca",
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
        // ÁREA DE LISTAGEM
        //----------------------------------

        txtBooks =
                new JTextArea();

        txtBooks.setEditable(false);

        txtBooks.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        14
                )
        );

        JScrollPane scrollPane =
                new JScrollPane(
                        txtBooks
                );

        add(
                scrollPane,
                BorderLayout.CENTER
        );

        //----------------------------------
        // BOTÕES
        //----------------------------------

        JPanel buttonPanel =
                new JPanel();

        btnRefresh =
                new JButton(
                        "Atualizar Lista"
                );

        btnBack =
                new JButton(
                        "Voltar"
                );

        buttonPanel.add(
                btnRefresh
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
        // ATUALIZAR LISTA
        //----------------------------------

        btnRefresh.addActionListener(e -> {

            loadBooks();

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

    private void loadBooks() {

        txtBooks.setText("");

        if(library.getBooks().isEmpty()) {

            txtBooks.setText(
                    "Nenhum livro cadastrado."
            );

            return;
        }

        for(Book book : library.getBooks()) {

            txtBooks.append(
                    "Título: "
                            + book.getTitle()
                            + "\n"
            );

            txtBooks.append(
                    "Autor: "
                            + book.getAuthor()
                            + "\n"
            );

            txtBooks.append(
                    "Ano de Lançamento: "
                            + book.getReleaseYear()
                            + "\n"
            );

            txtBooks.append(
                    "Número de Páginas: "
                            + book.getPageNumber()
                            + "\n"
            );

            txtBooks.append(
                    "Quantidade Disponível: "
                            + book.getAvailableQuantity()
                            + "\n"
            );

            txtBooks.append(
                    "Sinopse:\n"
                            + book.getSynopsis()
                            + "\n"
            );

            txtBooks.append(
                    "\n====================================================\n\n"
            );
        }

    }

}