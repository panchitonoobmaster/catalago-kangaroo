package Catalago;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Cursor;
import java.awt.Toolkit;

public class MenuPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	// ID del usuario actualmente logueado. Se utiliza para la gestión de sesiones.
	public static int idUsuarioActivo = -1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MenuPrincipal frame = new MenuPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MenuPrincipal() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Interfaces\\LogoG.jpg"));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 790, 497);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(245, 245, 245));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		// 1. ENCABEZADO SUPERIOR
		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(new Color(25, 25, 112));
		headerPanel.setBounds(0, 0, 790, 70);
		headerPanel.setLayout(null);
		contentPane.add(headerPanel);
		
		JLabel lblTitulo = new JLabel("Kangaroo");
		lblTitulo.setBounds(20, 5, 300, 60);
		lblTitulo.setHorizontalAlignment(SwingConstants.LEFT);
		lblTitulo.setForeground(new Color(255, 255, 255));
		lblTitulo.setFont(new Font("Segoe Script", Font.BOLD, 40));
		headerPanel.add(lblTitulo);
		
		// 2. BOTÓN CERRAR SESIÓN
		JButton btnCerrarSesion = new JButton("Cerrar Sesión");
		btnCerrarSesion.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnCerrarSesion.setBackground(new Color(220, 20, 60));
		btnCerrarSesion.setForeground(new Color(255, 255, 255));
		btnCerrarSesion.setBorderPainted(false);
		btnCerrarSesion.setFocusPainted(false);
		btnCerrarSesion.setBounds(650, 20, 120, 35);
		btnCerrarSesion.setCursor(new Cursor(Cursor.HAND_CURSOR));
		
		btnCerrarSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				idUsuarioActivo = -1;
				InicioDeSesion inicio = new InicioDeSesion();
				inicio.setVisible(true);
				dispose();
			}
		});
		headerPanel.add(btnCerrarSesion);
		
		// 3. SECCIÓN PRINCIPAL DE ACCIONES
		
		JLabel lblInstruccion = new JLabel("Seleccione una opción:");
		lblInstruccion.setHorizontalAlignment(SwingConstants.CENTER);
		lblInstruccion.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblInstruccion.setBounds(10, 85, 754, 24);
		contentPane.add(lblInstruccion);
		
		// PANEL CENTRAL DE ACCIONES
		JPanel actionPanel = new JPanel();
		actionPanel.setBackground(new Color(245, 245, 245));
		actionPanel.setBounds(50, 130, 680, 290);
		actionPanel.setLayout(null);
		contentPane.add(actionPanel);
		
		// 3.1 BOTÓN VER PEDIDOS
		JButton btnVerPedidos = new JButton("<html><center>Ver<br>Pedidos</center></html>");
		btnVerPedidos.setHorizontalTextPosition(SwingConstants.CENTER);
		btnVerPedidos.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnVerPedidos.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnVerPedidos.setBackground(new Color(255, 255, 255));
		btnVerPedidos.setBorder(new EmptyBorder(10, 10, 10, 10));
		btnVerPedidos.setBounds(100, 20, 220, 220);
		btnVerPedidos.setCursor(new Cursor(Cursor.HAND_CURSOR));

		ImageIcon iconoPedidos = new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Interfaces\\WhatsApp Image 2025-10-08 at 1.50.50 PM.jpeg");
		btnVerPedidos.setIcon(resizeIcon(iconoPedidos, 150, 150));

		btnVerPedidos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Pedidos ventanaPedidos = new Pedidos();
				ventanaPedidos.setVisible(true);
				dispose();
			}
		});
		actionPanel.add(btnVerPedidos);
		
		// 3.2 BOTÓN AGREGAR PRODUCTO
		JButton btnAgregar = new JButton("<html><center>Agregar<br>Producto</center></html>");
		btnAgregar.setHorizontalTextPosition(SwingConstants.CENTER);
		btnAgregar.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnAgregar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnAgregar.setBackground(new Color(255, 255, 255));
		btnAgregar.setBorder(new EmptyBorder(10, 10, 10, 10));
		btnAgregar.setBounds(360, 20, 220, 220);
		btnAgregar.setCursor(new Cursor(Cursor.HAND_CURSOR));

		ImageIcon iconoAgregar = new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Interfaces\\mas2.jpeg");
		btnAgregar.setIcon(resizeIcon(iconoAgregar, 150, 150));
		
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RegistrarProducto rp = new RegistrarProducto();
				rp.setVisible(true);
				dispose();
			}
		});
		actionPanel.add(btnAgregar);
	}
	
	// Método auxiliar para redimensionar ImageIcons.
	private ImageIcon resizeIcon(ImageIcon icon, int width, int height) {
		if (icon == null) return null;
		java.awt.Image img = icon.getImage();
		java.awt.Image resizedImg = img.getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH);
		return new ImageIcon(resizedImg);
	}
}