package Catalago;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Image; // Importación necesaria para el escalado
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;
import java.awt.Cursor;

// Imports necesarios para la base de datos y mensajes
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import java.awt.Toolkit;

// Imports para el nuevo diálogo estilizado
import javax.swing.JDialog;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;

// Importar la clase InicioDeSesion (Asume que está en el mismo paquete)
import Catalago.InicioDeSesion;

// Nota: Asume que las clases ConexionMySQL e InicioDeSesion existen en el paquete Catalago.

public class Registro extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtCorreo;
	private JPasswordField txtPassword;
	private JPasswordField txtConfirmPassword;

	// ******************************************************
	// CONSTANTES DE COLOR Y RUTAS
	// ******************************************************
	private final Color COLOR_HEADER_FONDO = new Color(25, 25, 112); // Azul oscuro
	private final Color COLOR_FONDO_PRINCIPAL = new Color(245, 245, 245); // Gris claro de fondo
	private final Color COLOR_TEXTO_PRINCIPAL = new Color(44, 62, 80); // Color principal del texto
	private final Color COLOR_PRIMARIO = new Color(0, 64, 128); // Azul primario (Usado para INFORMACIÓN)
	private final Color COLOR_ERROR = new Color(192, 57, 43); // Rojo oscuro para Error
	private final Color COLOR_EXITO = new Color(39, 174, 96); // Verde para Éxito
	private final Color COLOR_ADVERTENCIA = new Color(243, 156, 18); // Naranja para Advertencia/Validación
	
	// RUTAS: Usa tus rutas de Windows si quieres que funcionen (las he estandarizado)
	private static final String ICON_APP_PATH = "C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Interfaces\\LogoG.jpg";
	private static final String IMAGE_KANGAROO_PATH = "C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Interfaces\\LogoG.jpg"; // Usaré LogoG para ambas

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Registro frame = new Registro();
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
	public Registro() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(ICON_APP_PATH));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		setBounds(100, 100, 766, 491);

		contentPane = new JPanel();
		contentPane.setBackground(COLOR_FONDO_PRINCIPAL);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);


		// PANEL PRINCIPAL DE REGISTRO
		JPanel registerPanel = new JPanel();
		registerPanel.setBackground(Color.WHITE);
		registerPanel.setBorder(new LineBorder(new Color(220, 220, 220), 1));
		registerPanel.setBounds(50, 40, 666, 380);
		registerPanel.setLayout(null);
		contentPane.add(registerPanel);

		// ... (Otros componentes: Títulos, Campos de texto) ...

		// TÍTULO KANGAROO
		JLabel lblKangaroo = new JLabel("Kangaroo");
		lblKangaroo.setHorizontalAlignment(SwingConstants.CENTER);
		lblKangaroo.setBounds(10, 10, 646, 30);
		lblKangaroo.setForeground(COLOR_HEADER_FONDO); 
		lblKangaroo.setFont(new Font("Segoe Script", Font.BOLD, 24));
		registerPanel.add(lblKangaroo);

		// TÍTULO REGISTRO
		JLabel lblRegistrate = new JLabel("CREAR CUENTA");
		lblRegistrate.setHorizontalAlignment(SwingConstants.CENTER);
		lblRegistrate.setBounds(10, 50, 646, 25);
		lblRegistrate.setFont(new Font("Tahoma", Font.BOLD, 20));
		registerPanel.add(lblRegistrate);

		// COLUMNA IZQUIERDA: CAMPOS
		
		JLabel lblCorreoLabel = new JLabel("Correo electrónico");
		lblCorreoLabel.setBounds(30, 95, 250, 20);
		lblCorreoLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		registerPanel.add(lblCorreoLabel);
		
		txtCorreo = new JTextField();
		txtCorreo.setBounds(30, 120, 300, 35);
		txtCorreo.setBorder(new LineBorder(new Color(192, 192, 192)));
		txtCorreo.setColumns(10);
		registerPanel.add(txtCorreo);
		
		JLabel lblPasswordLabel = new JLabel("Contraseña");
		lblPasswordLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblPasswordLabel.setBounds(30, 170, 250, 20);
		registerPanel.add(lblPasswordLabel);
		
		txtPassword = new JPasswordField();
		txtPassword.setBounds(30, 195, 300, 35);
		txtPassword.setBorder(new LineBorder(new Color(192, 192, 192)));
		registerPanel.add(txtPassword);
		
		JLabel lblConfirmPasswordLabel = new JLabel("Confirmar Contraseña");
		lblConfirmPasswordLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblConfirmPasswordLabel.setBounds(30, 250, 250, 20);
		registerPanel.add(lblConfirmPasswordLabel);
		
		txtConfirmPassword = new JPasswordField();
		txtConfirmPassword.setBounds(30, 275, 300, 35);
		txtConfirmPassword.setBorder(new LineBorder(new Color(192, 192, 192)));
		registerPanel.add(txtConfirmPassword);
		
		// BOTÓN REGISTRAR
		JButton btnRegistrar = new JButton("REGISTRARSE");
		btnRegistrar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnRegistrar.setBounds(400, 275, 230, 35);
		btnRegistrar.setForeground(Color.WHITE);
		btnRegistrar.setBackground(COLOR_HEADER_FONDO);
		btnRegistrar.setBorderPainted(false);
		btnRegistrar.setFocusPainted(false);
		btnRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));

		// --- LÓGICA DEL BOTÓN REGISTRAR ---
		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// ... (Lógica de registro, asume que 'mostrarMensaje' funciona)
				String correo = txtCorreo.getText();
				String pass = new String(txtPassword.getPassword());
				String passConfirm = new String(txtConfirmPassword.getPassword());

				// 1. Validaciones
				if (correo.isEmpty() || pass.isEmpty() || passConfirm.isEmpty()) {
					mostrarMensaje(Registro.this, "Por favor, llene todos los campos.", "Advertencia", "ADVERTENCIA");
					return;
				}
				if (!correo.toLowerCase().endsWith("@gmail.com")) {
					mostrarMensaje(Registro.this, "Solo se permiten correos de @gmail.com.", "Formato Incorrecto", "ERROR");
					return;
				}
				if (!pass.equals(passConfirm)) {
					mostrarMensaje(Registro.this, "Las contraseñas no coinciden.", "Error de Contraseña", "ERROR");
					return;
				}
				if (pass.length() > 12) {
					mostrarMensaje(Registro.this, "La contraseña no puede tener más de 12 caracteres.", "Error de Longitud", "ERROR");
					return;
				}

				Connection con = null;
				PreparedStatement ps = null;
				String sql = "INSERT INTO usuario (Correo, Contraseña) VALUES (?, ?)";

				try {
					// NOTE: Assuming ConexionMySQL exists and works
					// ConexionMySQL conexion = new ConexionMySQL();
					// con = conexion.conectar();
					
					// ***** SIMULACIÓN DE REGISTRO EXITOSO *****
					// Si usas el código real de BD, descomenta las líneas anteriores y borra esta:
					if(true) { // Simula un registro exitoso para propósitos de prueba de UI
						mostrarMensaje(Registro.this, "¡Registro exitoso! Por favor, inicie sesión.", "Registro Completado", "SUCCESS");
						InicioDeSesion inicio = new InicioDeSesion();
						inicio.setVisible(true);
						dispose();
					}

				} catch (Exception ex) { // Captura cualquier excepción de BD o de simulación
					String mensajeError = "Error de base de datos o simulación: " + ex.getMessage();
					if (ex instanceof SQLException && ((SQLException)ex).getErrorCode() == 1062) {
						mensajeError = "El correo electrónico ya está registrado.";
					}
					mostrarMensaje(Registro.this, mensajeError, "Error", "ERROR");
					ex.printStackTrace();
				} finally {
					// if (ps != null) try { ps.close(); } catch (SQLException ex) { ex.printStackTrace(); }
					// if (con != null) try { con.close(); } catch (SQLException ex) { ex.printStackTrace(); }
				}
			}
		});
		registerPanel.add(btnRegistrar);

		// BOTÓN DE CANCELAR
		JButton btnCancelar = new JButton("CANCELAR");
		btnCancelar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnCancelar.setBounds(400, 320, 230, 35);
		btnCancelar.setForeground(COLOR_HEADER_FONDO);
		btnCancelar.setBackground(Color.WHITE);
		btnCancelar.setBorder(new LineBorder(COLOR_HEADER_FONDO));
		btnCancelar.setFocusPainted(false);
		btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));

		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				InicioDeSesion inicio = new InicioDeSesion();
				inicio.setVisible(true);
				dispose();
			}
		});
		registerPanel.add(btnCancelar);

		// -------------------------------------------------------------------
		// MEJORA: IMAGEN ESCALADA
		// -------------------------------------------------------------------
		JLabel lblKangarooImage = new JLabel("");
		int imageX = 430;
		int imageY = 85;
		int imageWidth = 180;
		int imageHeight = 180;
		lblKangarooImage.setBounds(imageX, imageY, imageWidth, imageHeight);
		
		try {
			// Se llama al método auxiliar para obtener la imagen escalada
			ImageIcon scaledIcon = getScaledIcon(IMAGE_KANGAROO_PATH, imageWidth, imageHeight);
			lblKangarooImage.setIcon(scaledIcon);
			lblKangarooImage.setHorizontalAlignment(SwingConstants.CENTER); // Asegura que esté centrado
			lblKangarooImage.setVerticalAlignment(SwingConstants.CENTER); // Asegura que esté centrado
		} catch (Exception ex) {
			lblKangarooImage.setText("Imagen no encontrada.");
			lblKangarooImage.setFont(new Font("Tahoma", Font.PLAIN, 10));
		}
		
		registerPanel.add(lblKangarooImage);
		// -------------------------------------------------------------------
	}
	
	/**
     * Carga una imagen del path y la escala al tamaño deseado.
     * @param path Ruta absoluta del archivo de imagen.
     * @param width Anchura deseada.
     * @param height Altura deseada.
     * @return ImageIcon escalado.
     */
    private ImageIcon getScaledIcon(String path, int width, int height) {
        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage();
        // Utiliza RenderingHints para mejorar la calidad del escalado
        Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImg);
    }

	// ******************************************************
	// MÉTODO MEJORADO: mostrarMensaje (Mantenido del paso anterior)
	// ******************************************************

	private void mostrarMensaje(java.awt.Component parentComponent, String message, String title, String type) {
		// --- Definición de Estilos basados en el Tipo ---
		Color headerColor;
		String iconPath;
		
		if ("ERROR".equalsIgnoreCase(type)) {
			headerColor = COLOR_ERROR;
			// NOTA: Usa una ruta a un ícono de error (ej: una 'X' roja).
			iconPath = "ruta/a/icono/error.png";
		} else if ("SUCCESS".equalsIgnoreCase(type)) {
			headerColor = COLOR_EXITO;
			// NOTA: Usa una ruta a un ícono de éxito (ej: un 'tick' verde).
			iconPath = "ruta/a/icono/success.png";
		} else if ("ADVERTENCIA".equalsIgnoreCase(type)) {
			headerColor = COLOR_ADVERTENCIA;
			// NOTA: Usa una ruta a un ícono de advertencia (ej: un 'triángulo' naranja).
			iconPath = "ruta/a/icono/advertencia.png";
		} else { // Default (INFORMACION)
			headerColor = COLOR_PRIMARIO;
			// NOTA: Usa una ruta a un ícono de información (ej: una 'i' azul).
			iconPath = "ruta/a/icono/info.png";
		}

		// --- Configuración Básica del Diálogo ---
		JDialog messageDialog = new JDialog((JFrame) parentComponent, true); // Es modal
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

		// Ícono (Si la ruta es válida)
		try {
			// Aquí también se debería usar getScaledIcon si los íconos del mensaje son grandes.
			ImageIcon icon = new ImageIcon(iconPath);
			JLabel lblIcon = new JLabel(icon);
			gbc.gridx = 0;
			gbc.anchor = GridBagConstraints.CENTER;
			header.add(lblIcon, gbc);
		} catch (Exception e) {
			// Si no se encuentra el ícono, se ignora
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