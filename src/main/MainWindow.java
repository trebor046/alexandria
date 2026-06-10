package main;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

	private Library library;

	private JButton btnRegisterBook;
	private JButton btnListBooks;

	private JTextArea txtRecentBooks;

	public MainWindow(Library library) {

		this.library = library;

		initializeComponents();

		configureWindow();

		registerEvents();

		setVisible(true);
	}

	private void configureWindow() {

		setTitle("Alexandria");

		setSize(WindowConfig.WIDTH, WindowConfig.HEIGHT);

		setResizable(false);

		setLocationRelativeTo(null);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

	private void initializeComponents() {

		setLayout(new BorderLayout());

		// ----------------------------------
		// TOPO
		// ----------------------------------

		JLabel lblTitle = new JLabel("ALEXANDRIA", SwingConstants.CENTER);

		lblTitle.setFont(new Font("Arial", Font.BOLD, 36));

		add(lblTitle, BorderLayout.NORTH);

		// ----------------------------------
		// CENTRO
		// ----------------------------------

		JPanel centerPanel = new JPanel();

		centerPanel.setLayout(new GridLayout(1, 2, 30, 30));

		// ----------------------------------
		// MENU ESQUERDA
		// ----------------------------------

		JPanel menuPanel = new JPanel();

		menuPanel.setLayout(new GridLayout(2, 1, 10, 10));

		btnRegisterBook = new JButton("Cadastro de Livros");

		btnListBooks = new JButton("Listagem de Livros");

		menuPanel.add(btnRegisterBook);

		menuPanel.add(btnListBooks);

		// ----------------------------------
		// LIVROS RECENTES
		// ----------------------------------

		JPanel recentPanel = new JPanel(new BorderLayout());

		JLabel lblRecent = new JLabel("Últimos Livros Adicionados", SwingConstants.CENTER);

		txtRecentBooks = new JTextArea();

		txtRecentBooks.setEditable(false);

		JScrollPane scrollPane = new JScrollPane(txtRecentBooks);

		recentPanel.add(lblRecent, BorderLayout.NORTH);

		recentPanel.add(scrollPane, BorderLayout.CENTER);

		// ----------------------------------
		// MONTA TELA
		// ----------------------------------

		centerPanel.add(menuPanel);

		centerPanel.add(recentPanel);

		add(centerPanel, BorderLayout.CENTER);

		updateRecentBooks();

	}

	private void registerEvents() {

		btnRegisterBook.addActionListener(e -> {

			new BookRegisterWindow(library);

			dispose();

		});

		btnListBooks.addActionListener(e -> {

			new BookListWindow(library);

			dispose();

		});

	}

	private void updateRecentBooks() {

		txtRecentBooks.setText(library.getRecentBooks());

	}

}