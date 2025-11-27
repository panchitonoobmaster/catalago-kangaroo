package Catalago;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;
import java.awt.Cursor;

// Imports necesarios para BD
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.awt.Toolkit;

// Imports para el nuevo diálogo estilizado
import javax.swing.JDialog;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.UIManager;

public class RegistrarProducto extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtIdTenis;
	private JTextField txtCantidad;
	private JTextField txtTallas;
	private JTextField txtTelefono;
	private JTextField txtColor;
	
	// ID del usuario activo, crucial para asignar el producto al usuario correcto.
	private final int ID_USUARIO_ACTIVO = MenuPrincipal.idUsuarioActivo; 
	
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
					RegistrarProducto frame = new RegistrarProducto();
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
	public RegistrarProducto() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Interfaces\\LogoG.jpg"));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 550);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(245, 245, 245));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		// 1. ENCABEZADO SUPERIOR
		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(COLOR_HEADER_FONDO); // Usa constante
		headerPanel.setBounds(0, 0, 700, 70);
		headerPanel.setLayout(null);
		contentPane.add(headerPanel);
		
		JLabel lblTitulo = new JLabel("REGISTRAR NUEVO PRODUCTO");
		lblTitulo.setBounds(10, 15, 680, 35);
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(255, 255, 255));
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 22));
		headerPanel.add(lblTitulo);
		
		// Fila 1: ID Tenis
		JLabel lblIdTenis = new JLabel("ID del tenis");
		lblIdTenis.setBounds(200, 90, 117, 20);
		lblIdTenis.setFont(new Font("Tahoma", Font.BOLD, 14));
		contentPane.add(lblIdTenis);
		
		txtIdTenis = new JTextField();
		txtIdTenis.setBounds(315, 85, 350, 30);
		txtIdTenis.setBorder(new LineBorder(new Color(192, 192, 192)));
		txtIdTenis.setColumns(10);
		contentPane.add(txtIdTenis);
		
		// Fila 2: Cantidad y Tallas
		JLabel lblCantidadDePares = new JLabel("Cantidad de pares");
		lblCantidadDePares.setBounds(200, 145, 135, 20);
		lblCantidadDePares.setFont(new Font("Tahoma", Font.BOLD, 14));
		contentPane.add(lblCantidadDePares);
		
		txtCantidad = new JTextField();
		txtCantidad.setBounds(335, 140, 100, 30);
		txtCantidad.setBorder(new LineBorder(new Color(192, 192, 192)));
		txtCantidad.setColumns(10);
		contentPane.add(txtCantidad);
		
		JLabel lblTallas = new JLabel("Talla");
		lblTallas.setBounds(460, 145, 50, 20);
		lblTallas.setFont(new Font("Tahoma", Font.BOLD, 14));
		contentPane.add(lblTallas);
		
		txtTallas = new JTextField();
		txtTallas.setBounds(520, 140, 145, 30);
		txtTallas.setBorder(new LineBorder(new Color(192, 192, 192)));
		txtTallas.setColumns(10);
		contentPane.add(txtTallas);
		
		// Fila 3: Teléfono
		JLabel lblTelefono = new JLabel("Teléfono");
		lblTelefono.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblTelefono.setBounds(200, 200, 117, 20);
		contentPane.add(lblTelefono);
		
		txtTelefono = new JTextField();
		txtTelefono.setColumns(10);
		txtTelefono.setBounds(315, 195, 350, 30);
		txtTelefono.setBorder(new LineBorder(new Color(192, 192, 192)));
		contentPane.add(txtTelefono);
		
		// Fila 4: Color
		JLabel lblColor = new JLabel("Color del par");
		lblColor.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblColor.setBounds(200, 255, 117, 20);
		contentPane.add(lblColor);
		
		txtColor = new JTextField();
		txtColor.setColumns(10);
		txtColor.setBounds(315, 250, 350, 30);
		txtColor.setBorder(new LineBorder(new Color(192, 192, 192)));
		contentPane.add(txtColor);

		// 3. BOTONES DE ACCIÓN
		
		// Botón Registrar
		JButton btnRegistrar = new JButton("REGISTRAR");
		btnRegistrar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnRegistrar.setBounds(460, 420, 205, 45);
		btnRegistrar.setForeground(Color.WHITE);
		btnRegistrar.setBackground(new Color(70, 130, 180));
		btnRegistrar.setBorderPainted(false);
		btnRegistrar.setFocusPainted(false);
		btnRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		
		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String idTenis = txtIdTenis.getText();
				String cantidadStr = txtCantidad.getText();
				String tallasStr = txtTallas.getText(); 
				String telefonoStr = txtTelefono.getText();
				String color = txtColor.getText();
				
				// 1. INICIO DE CONSOLIDACIÓN DE ERRORES (Frontend)
				StringBuilder errores = new StringBuilder();
				
				// Validación 1: Campos vacíos
				if (idTenis.isEmpty() || cantidadStr.isEmpty() || tallasStr.isEmpty() || telefonoStr.isEmpty() || color.isEmpty()) {
					errores.append("<li>Debe completar todos los campos obligatorios.</li>");
				}
				
				// Validación 2: Sesión activa
				if (ID_USUARIO_ACTIVO == -1) {
					errores.append("<li>Error de autenticación. Por favor, inicie sesión nuevamente.</li>");
				}
				
				// Validación 3: Color (Formato y Longitud)
				if (!color.isEmpty()) {
					if (color.length() > 45) {
						errores.append("<li>El Color no puede exceder los 45 caracteres.</li>");
					}
					if (!color.matches("[a-zA-Z\\s]+")) {
						errores.append("<li>El Color debe contener solo letras y espacios.</li>");
					}
				}
				
				// Validación 4: ID Tenis (Formato y Longitud)
				if (!idTenis.isEmpty()) {
					if (idTenis.length() > 20) {
						errores.append("<li>El ID del tenis no puede exceder los 20 caracteres.</li>");
					}
					if (!idTenis.matches("[a-zA-Z0-9]+")) {
						errores.append("<li>El ID del tenis debe contener solo letras y números.</li>");
					}
				}
				
				// 🛑 VALIDACIÓN 5: Tallas (Rango 22 a 29 y solo .0 o .5)
				if (!tallasStr.isEmpty()) {
					try {
						// Usamos Float para aceptar tallas medias (ej: 25.5)
						float talla = Float.parseFloat(tallasStr); 
						
						// Verificar rango 22.0 a 29.0
						if (talla < 22.0f || talla > 29.0f) {
							errores.append("<li>La Talla debe estar en el rango de 22.0 a 29.0.</li>");
						} else {
							// 💡 Validación adicional para permitir solo .0 o .5
							// Multiplicamos por 10 y verificamos si el módulo 5 es diferente de 0, 
                            // lo que indica que no termina en .0 ni en .5 (ej: 25.1, 25.2, 25.3, 25.4)
                            
                            // Primero, verificamos si es un número entero. Si lo es, 25.0 pasa.
                            if (talla != (int)talla) { 
                                // Si es decimal, verificamos que sea .5
                                float decimalPart = talla - (int)talla; // Obtiene la parte decimal (ej: 0.5 o 0.2)
                                
                                // Comparamos el flotante, pero es mejor usar un pequeño delta para evitar errores de precisión.
                                // O más fácil: Si la parte decimal NO es 0.5
                                if (Math.abs(decimalPart - 0.5f) > 0.001f) { 
                                    errores.append("<li>La Talla debe ser un número entero o terminar en .5 (ej. 25 o 25.5).</li>");
                                }
                            }
						}
					} catch (NumberFormatException ex_num) {
						errores.append("<li>La Talla ingresada no es un número válido. Debe ser entre 22.0 y 29.0, aceptando solo .5.</li>");
					}
				}
				
				// Validación 6: Teléfono (Longitud)
				if (!telefonoStr.isEmpty() && telefonoStr.length() != 10) {
					errores.append("<li>El campo Teléfono debe contener exactamente 10 dígitos.</li>");
				}
				
				// Validación 7: Conversión Cantidad y Teléfono, y Límite de Cantidad
				int cantidad = 0;
				long telefono = 0;
				
				try {
					if (!cantidadStr.isEmpty()) {
						cantidad = Integer.parseInt(cantidadStr);
						if (cantidad > 999 || cantidad < 1) {
							errores.append("<li>La Cantidad debe ser un número entre 1 y 999.</li>");
						}
					}
				} catch (NumberFormatException ex_num) {
					errores.append("<li>La Cantidad ingresada no es un número entero válido.</li>");
				}
				
				try {
					if (!telefonoStr.isEmpty()) {
						// Si ya validamos la longitud arriba, solo necesitamos parsear
						telefono = Long.parseLong(telefonoStr); 
					}
				} catch (NumberFormatException ex_num) {
					// Este error solo ocurriría si la longitud es 10 pero contiene caracteres no numéricos
					errores.append("<li>El Teléfono ingresado contiene caracteres no numéricos.</li>");
				}
				
				// FIN DE CONSOLIDACIÓN DE ERRORES. Si hay errores, mostrar diálogo único y retornar.
				if (errores.length() > 0) {
					String mensajeError = "<html><p style='font-weight: bold;'>Por favor, corrija los siguientes errores:</p><ul>" + errores.toString() + "</ul></html>";
					mostrarMensaje(RegistrarProducto.this, mensajeError, "⚠️ Errores de Validación", "ERROR");
					return;
				}
				// ----------------------------------------------------
				
				Connection con = null;
				PreparedStatement ps = null;
				
				// SQL de Inserción, incluyendo idUsuario.
				String sql = "INSERT INTO producto (idTenis, Cantidad, Tallas, Telefono, Color, idUsuario) VALUES (?, ?, ?, ?, ?, ?)";

				
				try {
					// 8. Conectar y ejecutar
					ConexionMySQL conexion = new ConexionMySQL();
					con = conexion.conectar();
					
					if (con == null) {
						// Error de Conexión
						mostrarMensaje(RegistrarProducto.this, "No se pudo establecer la conexión con la base de datos.",
								"Error de Conexión", "ERROR");
						return;
					}
					
					ps = con.prepareStatement(sql);
					
					ps.setString(1, idTenis);
					ps.setInt(2, cantidad);
					ps.setString(3, tallasStr); // Usamos tallasStr para insertar el valor (ej: "25.5")
					ps.setLong(4, telefono);
					ps.setString(5, color);
					ps.setInt(6, ID_USUARIO_ACTIVO); // Enlace del producto al usuario activo.
					
					int resultado = ps.executeUpdate();
					
					if (resultado > 0) {
						// Registro Exitoso
						mostrarMensaje(RegistrarProducto.this, "¡El producto con ID " + idTenis + " ha sido registrado exitosamente!",
								"Registro Exitoso", "SUCCESS");
						// Limpiar campos
						txtIdTenis.setText("");
						txtCantidad.setText("");
						txtTallas.setText("");
						txtTelefono.setText("");
						txtColor.setText("");
					} else {
						// Error de Inserción
						mostrarMensaje(RegistrarProducto.this, "Error: No se insertaron registros en la base de datos.",
								"Error de Inserción", "ERROR");
					}
					
				} catch (SQLException ex_sql) {
					// Manejo de Errores SQL Específicos
					String mensajeBD;
					if (ex_sql.getErrorCode() == 1062) {
						mensajeBD = "Error de integridad: El ID del tenis '" + idTenis + "' ya está registrado.";
					}
					else if (ex_sql.getErrorCode() == 1452) {
						mensajeBD = "Error de integridad: El ID de usuario activo no existe.";
					} else {
						mensajeBD = "Error de base de datos: " + ex_sql.getMessage();
					}
					mostrarMensaje(RegistrarProducto.this, mensajeBD, "Error de Base de Datos", "ERROR");
					ex_sql.printStackTrace();
				} finally {
					try {
						if (con != null) con.close();
					} catch (SQLException ex) {
						ex.printStackTrace();
					}
				}
			}
		});
		contentPane.add(btnRegistrar);
		
		// Botón Regresar
		JButton btnRegresar = new JButton("<- REGRESAR");
		btnRegresar.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnRegresar.setBounds(20, 420, 140, 45);
		btnRegresar.setBackground(new Color(192, 192, 192));
		btnRegresar.setForeground(Color.BLACK);
		btnRegresar.setBorderPainted(false);
		btnRegresar.setFocusPainted(false);
		btnRegresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		
		btnRegresar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// 🚀 LÍNEAS MODIFICADAS PARA REGRESAR AL MENÚ PRINCIPAL:
				MenuPrincipal menu = new MenuPrincipal();
				menu.setVisible(true);
				dispose();
			}
		});
		contentPane.add(btnRegresar);
		
		JLabel lblLogo = new JLabel("");
		lblLogo.setBounds(20, 90, 160, 185);
		contentPane.add(lblLogo);
		// Nota: La imagen se carga tal cual la tenías, asumiendo que funciona
		lblLogo.setIcon(new ImageIcon("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Interfaces\\WhatsApp Image 2025-10-08 at 1.50.50 PM.jpeg"));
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
			systemIcon = (ImageIcon) UIManager.getIcon("OptionPane.informationIcon");
		} else if ("ADVERTENCIA".equalsIgnoreCase(type)) {
			headerColor = COLOR_ADVERTENCIA;
			systemIcon = (ImageIcon) UIManager.getIcon("OptionPane.warningIcon"); 
		} else { // Default (INFORMACION)
			headerColor = COLOR_PRIMARIO;
			systemIcon = (ImageIcon) UIManager.getIcon("OptionPane.informationIcon");
		}

		// --- Configuración Básica del Diálogo ---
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

		JLabel lblMessage = new JLabel(message); 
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