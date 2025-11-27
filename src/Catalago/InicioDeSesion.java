package Catalago;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder; 
import java.awt.Cursor; 

// Imports necesarios para el diálogo estilizado
import javax.swing.JDialog;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.UIManager; // Importación clave para usar íconos del sistema
import javax.swing.ImageIcon;

// --- IMPORTS BBDD ---
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.awt.Toolkit;
// --- FIN DE IMPORTS ---

// Nota: Asume que las clases MenuPrincipal, Registro y ConexionMySQL existen en el paquete Catalago.

public class InicioDeSesion extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField Correo;
	private JPasswordField Contraseña;
	
	// ******************************************************
	// CONSTANTES DE COLOR
	// ******************************************************
	private final Color COLOR_HEADER_FONDO = new Color(25, 25, 112); // Azul oscuro corporativo
	private final Color COLOR_FONDO_PRINCIPAL = new Color(245, 245, 245); // Gris claro de fondo
	private final Color COLOR_TEXTO_PRINCIPAL = new Color(44, 62, 80); // Color principal del texto
	private final Color COLOR_PRIMARIO = new Color(0, 64, 128); // Azul primario (INFORMACION)
	private final Color COLOR_ERROR = new Color(192, 57, 43); // Rojo oscuro para Error
	private final Color COLOR_EXITO = new Color(39, 174, 96); // Verde para Éxito
	private final Color COLOR_ADVERTENCIA = new Color(243, 156, 18); // Naranja para Advertencia/Validación


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InicioDeSesion frame = new InicioDeSesion();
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
	public InicioDeSesion() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Interfaces\\LogoG.jpg"));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 678, 477);
		
		// Panel principal con un fondo más suave
		contentPane = new JPanel();
		contentPane.setBackground(new Color(245, 245, 245)); 
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		// PANEL CENTRAL DE LOGIN (Da mejor estructura)
		JPanel loginPanel = new JPanel();
		loginPanel.setBackground(new Color(255, 255, 255));
		loginPanel.setBorder(new LineBorder(new Color(220, 220, 220), 1));
		loginPanel.setBounds(150, 50, 370, 350); // Centralizado y tamaño fijo
		loginPanel.setLayout(null);
		contentPane.add(loginPanel);
		
		// --- TÍTULO KANGAROO ---
		JLabel lblKangaroo = new JLabel("Kangaroo");
		lblKangaroo.setHorizontalAlignment(SwingConstants.CENTER);
		lblKangaroo.setBounds(10, 15, 350, 30);
		lblKangaroo.setForeground(new Color(25, 25, 112)); // Azul oscuro
		lblKangaroo.setFont(new Font("Segoe Script", Font.BOLD, 24));
		loginPanel.add(lblKangaroo);
		
		JLabel lblInicioSesion = new JLabel("INICIAR SESIÓN");
		lblInicioSesion.setHorizontalAlignment(SwingConstants.CENTER);
		lblInicioSesion.setBounds(10, 50, 350, 20);
		lblInicioSesion.setFont(new Font("Tahoma", Font.BOLD, 18));
		loginPanel.add(lblInicioSesion);
		
		// --- ETIQUETA CORREO ---
		JLabel lblCorreoLabel = new JLabel("Correo Electrónico");
		lblCorreoLabel.setBounds(30, 90, 310, 20);
		lblCorreoLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		loginPanel.add(lblCorreoLabel);
		
		// --- CAMPO CORREO ---
		Correo = new JTextField();
		Correo.setBounds(30, 115, 310, 35);
		Correo.setBorder(new LineBorder(new Color(192, 192, 192)));
		Correo.setColumns(10);
		loginPanel.add(Correo);
		
		// --- ETIQUETA CONTRASEÑA ---
		JLabel lblContrasenaLabel = new JLabel("Contraseña");
		lblContrasenaLabel.setBounds(30, 165, 310, 20);
		lblContrasenaLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		loginPanel.add(lblContrasenaLabel);
		
		// --- CAMPO CONTRASEÑA ---
		Contraseña = new JPasswordField();
		Contraseña.setBounds(30, 190, 310, 35);
		Contraseña.setBorder(new LineBorder(new Color(192, 192, 192)));
		loginPanel.add(Contraseña);
		
		// --- BOTÓN INICIAR SESIÓN ---
		JButton btnIniciarSesion = new JButton("INICIAR SESIÓN");
		btnIniciarSesion.setBounds(30, 250, 310, 38);
		btnIniciarSesion.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnIniciarSesion.setForeground(Color.WHITE);
		btnIniciarSesion.setBackground(new Color(25, 25, 112)); // Azul oscuro corporativo
		btnIniciarSesion.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnIniciarSesion.setBorderPainted(false);
		btnIniciarSesion.setFocusPainted(false);
		
		// --- LÓGICA DEL BOTÓN "INICIAR SESION" ---
		btnIniciarSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String correo = Correo.getText();
				String pass = new String(Contraseña.getPassword());
				
				if (correo.isEmpty() || pass.isEmpty()) {
					mostrarMensaje(InicioDeSesion.this, "Debe ingresar su correo y contraseña.", "Campos Vacíos", "ADVERTENCIA");
					return;
				}
				
				Connection con = null;
				PreparedStatement ps = null;
				ResultSet rs = null; 
				String sql = "SELECT idUsuario FROM usuario WHERE Correo = ? AND Contraseña = ?";

				try {
					ConexionMySQL conexion = new ConexionMySQL();
					con = conexion.conectar();
                    
                    // Si la conexión es nula, el error ya se manejó en ConexionMySQL
                    if (con == null) {
                        mostrarMensaje(InicioDeSesion.this, "No se pudo establecer la conexión con la base de datos. Verifique el servidor.", "Error de Conexión", "ERROR");
                        return;
                    }
					
					ps = con.prepareStatement(sql);
					ps.setString(1, correo);
					ps.setString(2, pass); 
					rs = ps.executeQuery();
					
					if (rs.next()) {
						int idUsuario = rs.getInt("idUsuario");
						
						MenuPrincipal.idUsuarioActivo = idUsuario; // Establece el ID del usuario activo
						
						mostrarMensaje(InicioDeSesion.this, "¡Inicio de sesión exitoso!", "Bienvenido", "SUCCESS");
						
						MenuPrincipal menu = new MenuPrincipal(); // Crea la ventana del menú
						menu.setVisible(true); // Muestra el menú principal
						dispose(); // Cierra la ventana actual de Login
						
					} else {
						mostrarMensaje(InicioDeSesion.this, "Correo o contraseña incorrectos. Intente de nuevo.", "Credenciales Inválidas", "ERROR");
					}
					
				} catch (SQLException ex) {
                    mostrarMensaje(InicioDeSesion.this, "Error al procesar la solicitud de login: " + ex.getMessage(), "Error de Base de Datos", "ERROR");
					ex.printStackTrace();
				} finally {
					try {
						if (rs != null) rs.close();
						if (ps != null) ps.close();
						if (con != null) con.close();
					} catch (SQLException ex) {
						ex.printStackTrace();
					}
				}
			}
		});
		loginPanel.add(btnIniciarSesion);
		
		// --- SECCIÓN REGISTRO ---
		JLabel lblNoTienesCuenta = new JLabel("¿No tienes cuenta?");
		lblNoTienesCuenta.setBounds(30, 305, 120, 18);
		lblNoTienesCuenta.setFont(new Font("Tahoma", Font.PLAIN, 14));
		loginPanel.add(lblNoTienesCuenta);
		
		JButton btnRegistrate = new JButton("Regístrate aquí");
		btnRegistrate.setBounds(155, 300, 150, 28);
		btnRegistrate.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnRegistrate.setForeground(new Color(25, 25, 112));
		btnRegistrate.setBackground(Color.WHITE);
		btnRegistrate.setBorderPainted(false);
		btnRegistrate.setFocusPainted(false);
		btnRegistrate.setCursor(new Cursor(Cursor.HAND_CURSOR));
		
		btnRegistrate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// 🚀 LÍNEAS HABILITADAS PARA LA TRANSICIÓN
				Registro registro = new Registro();
				registro.setVisible(true);
				dispose();
			}
		});
		loginPanel.add(btnRegistrate);
	}
	
	// ******************************************************
	// MÉTODO: mostrarMensaje (DIÁLOGO ESTILIZADO)
	// ******************************************************

	/**
	 * Muestra un mensaje estilizado de error, éxito o advertencia usando un JDialog
	 * personalizado y modal. Utiliza íconos de UIManager (sistema) para evitar errores de ruta.
	 */
	private void mostrarMensaje(java.awt.Component parentComponent, String message, String title, String type) {
		// --- Definición de Estilos y Símbolos ---
		Color headerColor;
		ImageIcon systemIcon = null; 
		
		// Usamos UIManager.getIcon para obtener íconos integrados de Swing.
		if ("ERROR".equalsIgnoreCase(type)) {
			headerColor = COLOR_ERROR;
			systemIcon = (ImageIcon) UIManager.getIcon("OptionPane.errorIcon"); 
		} else if ("SUCCESS".equalsIgnoreCase(type)) {
			headerColor = COLOR_EXITO;
			// Usamos el icono de información para éxito, ya que no hay un icono de "éxito" estándar.
			systemIcon = (ImageIcon) UIManager.getIcon("OptionPane.informationIcon");
		} else if ("ADVERTENCIA".equalsIgnoreCase(type)) {
			headerColor = COLOR_ADVERTENCIA;
			systemIcon = (ImageIcon) UIManager.getIcon("OptionPane.warningIcon"); 
		} else { // Default (INFORMACION)
			headerColor = COLOR_PRIMARIO;
			systemIcon = (ImageIcon) UIManager.getIcon("OptionPane.informationIcon");
		}

		// --- Configuración Básica del Diálogo ---
		// El parentComponent es necesario para que el JDialog sea modal al JFrame.
		JDialog messageDialog = new JDialog((JFrame) parentComponent, true); 
		messageDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		messageDialog.setResizable(false);

		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BorderLayout());
		mainPanel.setBackground(Color.WHITE);

		// 1. Header del diálogo de mensaje (Barra de título estilizada con ícono)
		JPanel header = new JPanel(new GridBagLayout());
		header.setBackground(headerColor);
		header.setBorder(new EmptyBorder(10, 10, 10, 10));
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(0, 5, 0, 5);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		// Ícono
		if (systemIcon != null) {
			JLabel lblIcon = new JLabel(systemIcon);
			gbc.gridx = 0;
			gbc.anchor = GridBagConstraints.CENTER;
			header.add(lblIcon, gbc);
		}
		
		// Título
		JLabel lblTitle = new JLabel(title.toUpperCase());
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		gbc.gridx = 1;
		gbc.weightx = 1.0;
		header.add(lblTitle, gbc);

		mainPanel.add(header, BorderLayout.NORTH);

		// 2. Contenido del mensaje
		JPanel content = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
		content.setBackground(Color.WHITE);
		content.setBorder(new EmptyBorder(20, 30, 10, 30));

		JLabel lblMessage = new JLabel("<html><div style='text-align: center;'>" + message + "</div></html>");
		lblMessage.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblMessage.setForeground(COLOR_TEXTO_PRINCIPAL);
		content.add(lblMessage);
		mainPanel.add(content, BorderLayout.CENTER);

		// 3. Botón de Aceptar (Estilizado)
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		buttonPanel.setBackground(COLOR_FONDO_PRINCIPAL);
		buttonPanel.setBorder(new EmptyBorder(10, 0, 15, 0));

		JButton btnAceptar = new JButton("ACEPTAR");
		btnAceptar.setBackground(headerColor);
		btnAceptar.setForeground(Color.WHITE);
		btnAceptar.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnAceptar.setFocusPainted(false);
		btnAceptar.setBorderPainted(false);
		btnAceptar.setPreferredSize(new java.awt.Dimension(150, 35));
		btnAceptar.setCursor(new Cursor(Cursor.HAND_CURSOR));

		btnAceptar.addActionListener(e -> messageDialog.dispose());
		buttonPanel.add(btnAceptar);
		mainPanel.add(buttonPanel, BorderLayout.SOUTH);

		messageDialog.setContentPane(mainPanel);
		messageDialog.pack();
		messageDialog.setLocationRelativeTo(parentComponent);
		messageDialog.setVisible(true);
	}
}