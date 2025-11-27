package Catalago;

import java.awt.EventQueue;
import java.awt.GridLayout;
import javax.swing.JTextField;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Cursor;
import javax.swing.border.LineBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.JOptionPane;
import Catalago.MenuPrincipal;
import java.awt.Toolkit;

// Imports para la nueva funcionalidad
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.util.ArrayList; // Necesario para la lista de IDs

// Imports para el nuevo diálogo estilizado
import javax.swing.JDialog;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.UIManager; 
import javax.swing.ImageIcon;

// Asegúrate de que tienes la clase 'ConexionMySQL' en el paquete 'Catalago' o donde corresponda.

public class Pedidos extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblContador;
	private JTable tablePedidos;
	private DefaultTableModel modeloTabla;
	
	private JButton editar; 
	private JButton eliminar; 
	
	private ConexionMySQL conector;
	
	// ID del usuario activo para filtrar todos los datos.
	private final int ID_USUARIO_ACTIVO;
	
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
	 * Constructor del Frame.
	 */
	public Pedidos() {
		// Ajusta esta ruta si es necesario.
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\bryan\\Desktop\\eclipse\\programas de java\\Interfaces\\LogoG.jpg"));
		// Debe obtener el ID del usuario logueado.
		this.ID_USUARIO_ACTIVO = MenuPrincipal.idUsuarioActivo;

		// Control de Sesión.
		if (ID_USUARIO_ACTIVO == -1) {
			mostrarMensaje(this, "Error de sesión. Debe iniciar sesión primero.", "Acceso Denegado", "ERROR");
			dispose();
			return;
		}
		
		// Inicializa el conector a la base de datos.
		conector = new ConexionMySQL(); 
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 836, 550);
		contentPane = new JPanel();
		contentPane.setBackground(COLOR_FONDO_PRINCIPAL);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		// 1. ENCABEZADO SUPERIOR
		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(COLOR_HEADER_FONDO);
		headerPanel.setBounds(0, 0, 836, 70);
		headerPanel.setLayout(null);
		contentPane.add(headerPanel);

		JLabel lblTitulo = new JLabel("MIS PEDIDOS REGISTRADOS");
		lblTitulo.setBounds(120, 15, 600, 35);
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 26));
		headerPanel.add(lblTitulo);
		
		// Botón Regresar
		JButton regresar = new JButton("<- Menú");
		regresar.setFont(new Font("Tahoma", Font.BOLD, 12));
		regresar.setBackground(new Color(47, 79, 79));
		regresar.setForeground(Color.WHITE);
		regresar.setBorder(new LineBorder(Color.WHITE));
		regresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		regresar.setBounds(10, 15, 100, 35);
		
		regresar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MenuPrincipal menu = new MenuPrincipal();
				menu.setVisible(true);
				dispose();
			}
		});
		headerPanel.add(regresar);
		
		
		// 2. ÁREA DE ESTADÍSTICAS Y ACCIONES
		
		JLabel lblPedidosLabel = new JLabel("Total de pedidos:");
		lblPedidosLabel.setHorizontalAlignment(SwingConstants.LEFT);
		lblPedidosLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblPedidosLabel.setBounds(15, 80, 150, 29);
		contentPane.add(lblPedidosLabel);
		
		// CONTADOR
		lblContador = new JLabel("0");
		lblContador.setHorizontalAlignment(SwingConstants.LEFT);
		lblContador.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblContador.setForeground(COLOR_ERROR);
		lblContador.setBounds(175, 75, 50, 35);
		contentPane.add(lblContador);
		
		// PANEL DE BOTONES DE ACCIÓN
		JPanel actionPanel = new JPanel();
		actionPanel.setBackground(COLOR_FONDO_PRINCIPAL);
		actionPanel.setLayout(new GridLayout(1, 2, 15, 0));
		actionPanel.setBounds(580, 75, 230, 45);
		contentPane.add(actionPanel);
		
		// Botón Editar
		editar = new JButton("EDITAR ");
		editar.setFont(new Font("Tahoma", Font.BOLD, 12));
		editar.setBackground(new Color(70, 130, 180));
		editar.setForeground(Color.WHITE);
		editar.setBorderPainted(false);
		editar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		editar.setEnabled(false); // 🛑 INICIALMENTE DESACTIVADO
		
		editar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int filaSeleccionada = tablePedidos.getSelectedRow();
				
				if (filaSeleccionada == -1) {
					mostrarMensaje(Pedidos.this, "Por favor, selecciona un pedido para editar.", "Error de Selección", "ADVERTENCIA");
					return;
				}
				
				// El resto de la lógica del botón editar...
				try {
					// 1. Obtener datos de la fila seleccionada.
					int idProducto = Integer.parseInt(modeloTabla.getValueAt(filaSeleccionada, 0).toString());
					String idTenis = modeloTabla.getValueAt(filaSeleccionada, 1).toString();
					String cantidad = modeloTabla.getValueAt(filaSeleccionada, 2).toString();
					String tallas = modeloTabla.getValueAt(filaSeleccionada, 3).toString();
					String telefono = modeloTabla.getValueAt(filaSeleccionada, 4).toString();
					String color = modeloTabla.getValueAt(filaSeleccionada, 5).toString();

					// 2. Crear panel flotante para edición.
					JPanel editPanel = new JPanel(new GridLayout(0, 2, 5, 5));
					
					JTextField txtIdTenis = new JTextField(idTenis);
					JTextField txtCantidad = new JTextField(cantidad);
					JTextField txtTallas = new JTextField(tallas);
					JTextField txtTelefono = new JTextField(telefono);
					JTextField txtColor = new JTextField(color);
					
					editPanel.add(new JLabel("ID Tenis:"));
					editPanel.add(txtIdTenis);
					editPanel.add(new JLabel("Cantidad:"));
					editPanel.add(txtCantidad);
					editPanel.add(new JLabel("Tallas (ej. MX5):"));
					editPanel.add(txtTallas);
					editPanel.add(new JLabel("Teléfono (10 dig.):"));
					editPanel.add(txtTelefono);
					editPanel.add(new JLabel("Color:"));
					editPanel.add(txtColor);

					// 3. Mostrar diálogo de confirmación/edición (CUSTOM DIALOG)
					int result = mostrarDialogoEdicion(Pedidos.this, editPanel, "Editar Pedido");

					// 4. Procesar datos al presionar "OK".
					if (result == JOptionPane.OK_OPTION) {
						String nuevoIdTenis = txtIdTenis.getText().trim();
						String nuevaCantidadStr = txtCantidad.getText().trim();
						String nuevasTallas = txtTallas.getText().trim();
						String nuevoTelefonoStr = txtTelefono.getText().trim();
						String nuevoColor = txtColor.getText().trim();
						
						// --- VALIDACIONES ---
						
						if (nuevoIdTenis.isEmpty() || nuevaCantidadStr.isEmpty() || nuevasTallas.isEmpty() || nuevoTelefonoStr.isEmpty() || nuevoColor.isEmpty()) {
							mostrarMensaje(Pedidos.this, "Todos los campos son obligatorios.", "Campos Vacíos", "ERROR");
							return;
						}
						
						if (nuevoIdTenis.length() > 20 || !nuevoIdTenis.matches("[a-zA-Z0-9]+")) {
							 mostrarMensaje(Pedidos.this, "El ID del tenis es incorrecto.", "Error de Formato", "ERROR");
							return;
						}
						
						if (nuevoColor.length() > 45 || !nuevoColor.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+")) {
							mostrarMensaje(Pedidos.this, "El Color es incorrecto.", "Error de Formato", "ERROR");
							return;
						}
						
						String tallasUpper = nuevasTallas.toUpperCase();
						if (!tallasUpper.startsWith("MX") && !tallasUpper.startsWith("MEX")) {
							mostrarMensaje(Pedidos.this, "Formato de tallas incorrecto. Debe empezar con 'MX' o 'MEX'.", "Error de Formato", "ERROR");
							return;
						}
						
						if (nuevoTelefonoStr.length() != 10) {
							mostrarMensaje(Pedidos.this, "El campo Teléfono debe contener exactamente 10 dígitos.", "Error de Formato", "ERROR");
							return;
						}

						// --- CONVERSIÓN NUMÉRICA ---
						Connection con = null;
						PreparedStatement ps = null;
						int nuevaCantidad = 0;
						long nuevoTelefono = 0;
						
						try {
							// 4. Convertir Cantidad y validar rango.
							try {
								nuevaCantidad = Integer.parseInt(nuevaCantidadStr);
							} catch (NumberFormatException nfe) {
								mostrarMensaje(Pedidos.this, "Error: La Cantidad no es un número entero válido.", "Error de Formato Numérico", "ERROR");
								return;
							}
							if (nuevaCantidad <= 0 || nuevaCantidad > 999) {
								mostrarMensaje(Pedidos.this, "La Cantidad debe ser un número entre 1 y 999.", "Error de Límite", "ERROR");
								return;
							}
							
							// 5. Convertir Teléfono.
							try {
								nuevoTelefono = Long.parseLong(nuevoTelefonoStr);
							} catch (NumberFormatException nfe) {
								mostrarMensaje(Pedidos.this, "Error: El Teléfono no es un número válido.", "Error de Formato Numérico", "ERROR");
								return;
							}
							
							// 6. SQL de ACTUALIZACIÓN (UPDATE)
							String sql = "UPDATE producto SET idTenis = ?, Cantidad = ?, Tallas = ?, "
									 + "Telefono = ?, Color = ? WHERE idProducto = ? AND idUsuario = ?";
							
							con = conector.conectar();
							ps = con.prepareStatement(sql);
							ps.setString(1, nuevoIdTenis);
							ps.setInt(2, nuevaCantidad);
							// Asumiendo que la columna Tallas de la BD ya incluye el prefijo (ej: MX 25.5)
							ps.setString(3, nuevasTallas); 
							ps.setLong(4, nuevoTelefono);
							ps.setString(5, nuevoColor);
							ps.setInt(6, idProducto);
							ps.setInt(7, ID_USUARIO_ACTIVO);
							
							int resultado = ps.executeUpdate();
							
							// 7. Mostrar resultado y recargar
							if (resultado > 0) {
								mostrarMensaje(Pedidos.this, "¡Pedido actualizado exitosamente! ✨", "Éxito", "SUCCESS");
								cargarDatos();
								cargarConteo();
							} else {
								mostrarMensaje(Pedidos.this, "No se pudo actualizar el pedido.", "Error de Actualización", "ERROR");
							}
						
						} catch (SQLException ex) {
							// Manejo de error de ID de tenis duplicado (1062)
							if (ex.getErrorCode() == 1062) {
								mostrarMensaje(Pedidos.this, "Error: El ID del tenis ya está registrado en otro pedido.", "ID Duplicado", "ERROR");
							} else {
								mostrarMensaje(Pedidos.this, "Error de base de datos: " + ex.getMessage(), "Error SQL", "ERROR");
							}
						} finally {
							try {
								if (ps != null) ps.close();
								if (con != null) con.close();
							} catch (SQLException ex) {
								ex.printStackTrace();
							}
						}
					}
				} catch (Exception ex) {
					mostrarMensaje(Pedidos.this, "Error al procesar datos: " + ex.getMessage(), "Error General", "ERROR");
				}
			}
		});
		actionPanel.add(editar);

		// Botón Eliminar
		eliminar = new JButton("ELIMINAR ");
		eliminar.setFont(new Font("Tahoma", Font.BOLD, 12));
		eliminar.setBackground(COLOR_ERROR); // Usa constante
		eliminar.setForeground(Color.WHITE);
		eliminar.setBorderPainted(false);
		eliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		eliminar.setEnabled(false); // 🛑 INICIALMENTE DESACTIVADO
		
		eliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				// 🛑 CAMBIO CLAVE 3: Obtener la lista de IDs seleccionados
				ArrayList<Integer> idsSeleccionados = obtenerIdsSeleccionados();
				
				if (idsSeleccionados.isEmpty()) {
					mostrarMensaje(Pedidos.this, "Por favor, selecciona al menos un pedido para eliminar.", "Error de Selección", "ADVERTENCIA");
					return;
				}
				
				// 4. Mostrar diálogo de confirmación de eliminación (CUSTOM DIALOG)
				String mensajeConfirmacion = "¿Estás seguro de que quieres eliminar **" + idsSeleccionados.size() + " pedido(s)** de forma permanente?";
				int confirmacion = mostrarDialogoConfirmacion(Pedidos.this,
					mensajeConfirmacion,
					"Confirmar Eliminación Múltiple");
				
				if (confirmacion == JOptionPane.YES_OPTION) {
					
					Connection con = null;
					PreparedStatement ps = null;
					int eliminadosExitosos = 0;
					int erroresBD = 0;
					
					// SQL de Eliminación.
					String sql = "DELETE FROM producto WHERE idProducto = ? AND idUsuario = ?";
					
					try {
						con = conector.conectar();
						
						// 🛑 CAMBIO CLAVE 4: Iterar y eliminar cada ID
						for (int idProducto : idsSeleccionados) {
							ps = con.prepareStatement(sql);
							ps.setInt(1, idProducto);
							ps.setInt(2, ID_USUARIO_ACTIVO);
							
							int resultado = ps.executeUpdate();
							
							if (resultado > 0) {
								eliminadosExitosos++;
							} else {
								// Esto podría indicar que el registro ya no existe o que el idUsuario no coincide
								erroresBD++; 
							}
							if (ps != null) ps.close(); // Cerrar statement después de cada uso
						}
						// 🛑 FIN CAMBIO CLAVE 4
						
						// 5. Mostrar resumen
						if (eliminadosExitosos > 0) {
							mostrarMensaje(Pedidos.this, 
								"Se eliminaron exitosamente " + eliminadosExitosos + " pedido(s).", 
								"Éxito en Eliminación", "SUCCESS");
						} else if (erroresBD > 0) {
							mostrarMensaje(Pedidos.this, 
								"No se pudo eliminar ningún pedido. Puede que ya no existan o haya errores de permisos.", 
								"Error de Eliminación", "ERROR");
						}
						
						// Recargar datos siempre para reflejar el estado actual
						cargarDatos();
						cargarConteo();
						
					} catch (SQLException ex) {
						// Manejo de error de clave externa (dependencia).
						if (ex.getErrorCode() == 1451) {
							mostrarMensaje(Pedidos.this, "Error: No se puede eliminar por dependencia de otros datos. Intente eliminar uno por uno.", "Bloqueo de Dependencia", "ERROR");
						} else {
							mostrarMensaje(Pedidos.this, "Error de base de datos general: " + ex.getMessage(), "Error SQL", "ERROR");
						}
					} finally {
						try {
							// La conexión se cierra al final de la operación
							if (con != null) con.close();
						} catch (SQLException ex) {
							ex.printStackTrace();
						}
					}
				}
			}
		});
		actionPanel.add(eliminar);
		
		
		// 3. TABLA DE DATOS
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(15, 130, 800, 360);
		scrollPane.setBorder(new LineBorder(new Color(150, 150, 150)));
		contentPane.add(scrollPane);
		
		// Configuración del modelo (celdas no editables).
		modeloTabla = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tablePedidos = new JTable(modeloTabla);
		
		// --- FORMATO DE LA TABLA ---
		tablePedidos.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 13));
		tablePedidos.getTableHeader().setBackground(new Color(47, 79, 79));
		tablePedidos.getTableHeader().setForeground(Color.WHITE);
		((DefaultTableCellRenderer)tablePedidos.getTableHeader().getDefaultRenderer()).setHorizontalAlignment(JLabel.CENTER);
		
		tablePedidos.setRowHeight(28);
		tablePedidos.setFont(new Font("Tahoma", Font.PLAIN, 13));
		tablePedidos.setGridColor(new Color(230, 230, 230));
		tablePedidos.setShowGrid(true);
		tablePedidos.setSelectionBackground(new Color(176, 196, 222));
		tablePedidos.setSelectionForeground(Color.BLACK);
		
		scrollPane.setViewportView(tablePedidos);
		
		// 🛑 CAMBIO CLAVE 1: Añadir el ListSelectionListener a la tabla
		tablePedidos.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    actualizarEstadoBotones();
                }
            }
        });
		// 🛑 FIN CAMBIO CLAVE 1
		
		cargarConteo();
		cargarDatos();
	}
	
	// ******************************************************
	// 🛑 NUEVO MÉTODO: Obtiene IDs de las filas seleccionadas
	// ******************************************************
	private ArrayList<Integer> obtenerIdsSeleccionados() {
	    ArrayList<Integer> ids = new ArrayList<>();
	    int[] filasSeleccionadas = tablePedidos.getSelectedRows();
	    
	    for (int fila : filasSeleccionadas) {
	        try {
	            // La columna 0 es el ID_INTERNO (idProducto)
	            int id = Integer.parseInt(modeloTabla.getValueAt(fila, 0).toString());
	            ids.add(id);
	        } catch (NumberFormatException | NullPointerException ex) {
	            System.err.println("Error al leer el ID de la fila seleccionada.");
	            // Opcional: mostrarMensaje(this, "Error al leer ID del producto", "Error Interno", "ERROR");
	        }
	    }
	    return ids;
	}
	
	// ******************************************************
	// MÉTODO: Controla el estado de los botones
	// ******************************************************
	private void actualizarEstadoBotones() {
        int filasSeleccionadas = tablePedidos.getSelectedRowCount();

        // 1. Botón ELIMINAR: Se activa si se selecciona UNA O MÁS filas.
        eliminar.setEnabled(filasSeleccionadas >= 1);

        // 2. Botón EDITAR: Se activa SÓLO si se selecciona EXACTAMENTE UNA fila.
        editar.setEnabled(filasSeleccionadas == 1);
    }
	
	// ******************************************************
	// MÉTODOS DE BASE DE DATOS
	// ******************************************************

	/**
	 * Cuenta los registros del usuario activo.
	 */
	private void cargarConteo() {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT COUNT(*) FROM producto WHERE idUsuario = ?";
		
		try {
			// ... (Lógica de conexión y conteo)
			con = conector.conectar();
			ps = con.prepareStatement(sql);
			ps.setInt(1, ID_USUARIO_ACTIVO);
			rs = ps.executeQuery();
			
			if (rs.next()) {
				lblContador.setText(String.valueOf(rs.getInt(1)));
			}
			
		} catch (SQLException e) {
			System.out.println("Error al contar registros: " + e.toString());
			lblContador.setText("Error SQL");
		} catch (NullPointerException e) {
			System.out.println("Error de conexión (Null).");
			lblContador.setText("Error");
		} finally {
			try {
				if (rs != null) rs.close();
				if (ps != null) ps.close();
				if (con != null) con.close();
			} catch (SQLException e) {
				System.out.println("Error al cerrar conexión: " + e.toString());
			}
		}
	}
	
	/**
	 * Carga todos los datos del usuario activo, usa nombres amigables y formatea la tabla.
	 */
	private void cargarDatos() {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT idProducto, idTenis, Cantidad, Tallas, Telefono, Color FROM producto WHERE idUsuario = ?";

		try {
			// ... (Lógica de conexión y carga de datos)
			con = conector.conectar();
			ps = con.prepareStatement(sql);
			ps.setInt(1, ID_USUARIO_ACTIVO);
			rs = ps.executeQuery();
			
			ResultSetMetaData rsmd = rs.getMetaData();
			int columnCount = rsmd.getColumnCount();
			
			modeloTabla.setRowCount(0);
			modeloTabla.setColumnCount(0);
			
			// 1. Nombres amigables para las columnas
			// 🛑 CAMBIO 1: El encabezado de columna TALLAS ahora es TALLA
			String[] nombresColumnas = {"ID_INTERNO", "ID TENIS", "CANTIDAD", "TALLA", "TELÉFONO", "COLOR"};
			
			for (String nombre : nombresColumnas) {
				modeloTabla.addColumn(nombre);
			}
			
			// Añadir filas
			while (rs.next()) {
				Object[] fila = new Object[columnCount];
				for (int i = 0; i < columnCount; i++) {
					// 🛑 CAMBIO 2: Si es la columna Tallas (índice 3, que es la posición 4 en el ResultSet)
					if (i + 1 == 4) {
						String talla = rs.getString(i + 1);
						// Aseguramos que la talla se muestre con el prefijo "MX "
						fila[i] = "MX " + talla; 
					} else {
						fila[i] = rs.getObject(i + 1);
					}
				}
				modeloTabla.addRow(fila);
			}
			
			// 2. CONFIGURACIÓN DE APARIENCIA DE COLUMNAS (Ancho y Alineación)
			if (tablePedidos.getColumnModel().getColumnCount() > 0) {
				TableColumnModel tcm = tablePedidos.getColumnModel();
				
				// Oculta la columna 0 (idProducto)
				tcm.getColumn(0).setPreferredWidth(0);
				tcm.getColumn(0).setMinWidth(0);
				tcm.getColumn(0).setMaxWidth(0);
				
				// Definir Renderer de Centrado
				DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
				centerRenderer.setHorizontalAlignment(JLabel.CENTER);
				
				// Aplicar anchos y alineaciones (TODO CENTRADO)
				
				tcm.getColumn(1).setPreferredWidth(100); // ID TENIS (Centrado)
				tcm.getColumn(1).setCellRenderer(centerRenderer);
				
				tcm.getColumn(2).setPreferredWidth(80); // CANTIDAD (Centrado)
				tcm.getColumn(2).setCellRenderer(centerRenderer);
				
				tcm.getColumn(3).setPreferredWidth(100); // TALLA (Centrado)
				tcm.getColumn(3).setCellRenderer(centerRenderer);
				
				tcm.getColumn(4).setPreferredWidth(100); // TELÉFONO (Centrado)
				tcm.getColumn(4).setCellRenderer(centerRenderer);
				
				tcm.getColumn(5).setPreferredWidth(150); // COLOR (Centrado)
				tcm.getColumn(5).setCellRenderer(centerRenderer);
			}
			
		} catch (SQLException e) {
			System.out.println("Error al cargar datos de la tabla: " + e.toString());
		} catch (NullPointerException e) {
			System.out.println("Error de conexión (Null).");
			modeloTabla.setRowCount(0);
			modeloTabla.setColumnCount(0);
			modeloTabla.addColumn("Error de Conexión");
		} finally {
			try {
				if (rs != null) rs.close();
				if (ps != null) ps.close();
				if (con != null) con.close();
			} catch (SQLException e) {
				System.out.println("Error al cerrar conexión: " + e.toString());
			}
		}
		// Asegurarse de que el estado inicial de los botones sea correcto
		actualizarEstadoBotones(); 
	}
	// ******************************************************
	// MÉTODOS DE DIÁLOGO ESTILIZADO (Mantenidos)
	// ******************************************************

	/**
	 * Muestra un mensaje estilizado de error, éxito o advertencia (JDialog).
	 */
	private void mostrarMensaje(java.awt.Component parentComponent, String message, String title, String type) {
		// --- Definición de Estilos y Símbolos ---
		Color headerColor;
		ImageIcon systemIcon = null; 
		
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

		// 1. Header
		JPanel header = new JPanel(new GridBagLayout());
		header.setBackground(headerColor);
		header.setBorder(new EmptyBorder(10, 10, 10, 10));
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(0, 5, 0, 5);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		if (systemIcon != null) {
			JLabel lblIcon = new JLabel(systemIcon);
			gbc.gridx = 0;
			gbc.anchor = GridBagConstraints.CENTER;
			header.add(lblIcon, gbc);
		}
		
		JLabel lblTitle = new JLabel(title.toUpperCase());
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		gbc.gridx = 1;
		gbc.weightx = 1.0;
		header.add(lblTitle, gbc);

		mainPanel.add(header, BorderLayout.NORTH);

		// 2. Contenido
		JPanel content = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
		content.setBackground(Color.WHITE);
		content.setBorder(new EmptyBorder(20, 30, 10, 30));

		JLabel lblMessage = new JLabel("<html><div style='text-align: center;'>" + message + "</div></html>");
		lblMessage.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblMessage.setForeground(COLOR_TEXTO_PRINCIPAL);
		content.add(lblMessage);
		mainPanel.add(content, BorderLayout.CENTER);

		// 3. Botón de Aceptar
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
	
	/**
	 * Muestra un diálogo de CONFIRMACIÓN personalizado (Sí/No).
	 */
	private int mostrarDialogoConfirmacion(java.awt.Component parentComponent, String message, String title) {
		
		JDialog confirmDialog = new JDialog((JFrame) parentComponent, true);
		confirmDialog.setTitle(title);
		confirmDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		confirmDialog.setResizable(false);

		JPanel mainPanel = new JPanel(new BorderLayout());
		mainPanel.setBackground(Color.WHITE);

		// Header (Mismo estilo que ERROR para la confirmación de eliminación)
		JPanel header = new JPanel(new GridBagLayout());
		header.setBackground(COLOR_ERROR); 
		header.setBorder(new EmptyBorder(10, 10, 10, 10));
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(0, 5, 0, 5);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		// Ícono de Pregunta o Advertencia
		ImageIcon systemIcon = (ImageIcon) UIManager.getIcon("OptionPane.questionIcon");
		if (systemIcon != null) {
			JLabel lblIcon = new JLabel(systemIcon);
			gbc.gridx = 0;
			gbc.anchor = GridBagConstraints.CENTER;
			header.add(lblIcon, gbc);
		}
		
		JLabel lblTitle = new JLabel(title.toUpperCase());
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		gbc.gridx = 1;
		gbc.weightx = 1.0;
		header.add(lblTitle, gbc);
		mainPanel.add(header, BorderLayout.NORTH);

		// Contenido del mensaje
		JPanel content = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
		content.setBackground(Color.WHITE);
		content.setBorder(new EmptyBorder(20, 30, 10, 30));

		JLabel lblMessage = new JLabel("<html><div style='text-align: center;'>" + message + "</div></html>");
		lblMessage.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblMessage.setForeground(COLOR_TEXTO_PRINCIPAL);
		content.add(lblMessage);
		mainPanel.add(content, BorderLayout.CENTER);

		// Botones SI / NO (Layout personalizado)
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
		buttonPanel.setBackground(COLOR_FONDO_PRINCIPAL);
		
		// Usaremos un array para capturar el resultado.
		final int[] result = new int[1];
		result[0] = JOptionPane.CANCEL_OPTION; // Default: CANCEL (si se cierra la ventana)

		// Botón NO (Cancel)
		JButton btnNo = new JButton("NO");
		btnNo.setBackground(Color.LIGHT_GRAY);
		btnNo.setForeground(Color.BLACK);
		btnNo.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnNo.setPreferredSize(new java.awt.Dimension(120, 35));
		btnNo.addActionListener(e -> {
			result[0] = JOptionPane.NO_OPTION;
			confirmDialog.dispose();
		});
		buttonPanel.add(btnNo);

		// Botón SÍ (Aceptar/Yes)
		JButton btnYes = new JButton("SÍ, ELIMINAR");
		btnYes.setBackground(COLOR_ERROR); 
		btnYes.setForeground(Color.WHITE);
		btnYes.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnYes.setPreferredSize(new java.awt.Dimension(150, 35));
		btnYes.addActionListener(e -> {
			result[0] = JOptionPane.YES_OPTION;
			confirmDialog.dispose();
		});
		buttonPanel.add(btnYes);
		
		mainPanel.add(buttonPanel, BorderLayout.SOUTH);

		confirmDialog.setContentPane(mainPanel);
		confirmDialog.pack();
		confirmDialog.setLocationRelativeTo(parentComponent);
		confirmDialog.setVisible(true);
		
		return result[0];
	}
	
	/**
	 * Muestra un diálogo de EDICIÓN personalizado (OK/Cancelar) que contiene un JPanel.
	 */
	private int mostrarDialogoEdicion(java.awt.Component parentComponent, JPanel inputPanel, String title) {
		
		JDialog editDialog = new JDialog((JFrame) parentComponent, true);
		editDialog.setTitle(title);
		editDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		editDialog.setResizable(false);

		JPanel mainPanel = new JPanel(new BorderLayout());
		mainPanel.setBackground(Color.WHITE);

		// Header (Mismo estilo que ADVERTENCIA para la edición)
		JPanel header = new JPanel(new GridBagLayout());
		header.setBackground(COLOR_ADVERTENCIA); 
		header.setBorder(new EmptyBorder(10, 10, 10, 10));
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(0, 5, 0, 5);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		// Ícono de Edición/Advertencia
		ImageIcon systemIcon = (ImageIcon) UIManager.getIcon("OptionPane.warningIcon");
		if (systemIcon != null) {
			JLabel lblIcon = new JLabel(systemIcon);
			gbc.gridx = 0;
			gbc.anchor = GridBagConstraints.CENTER;
			header.add(lblIcon, gbc);
		}
		
		JLabel lblTitle = new JLabel(title.toUpperCase());
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		gbc.gridx = 1;
		gbc.weightx = 1.0;
		header.add(lblTitle, gbc);
		mainPanel.add(header, BorderLayout.NORTH);

		// Contenido del Panel de Input (el JPanel original con los JTextFields)
		JPanel contentWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
		contentWrapper.setBackground(Color.WHITE);
		contentWrapper.setBorder(new EmptyBorder(20, 30, 10, 30));
		
		// Configura el panel de entrada de datos (el que tiene el GridLayout)
		inputPanel.setBorder(new EmptyBorder(0, 0, 0, 0)); 
		contentWrapper.add(inputPanel); 
		mainPanel.add(contentWrapper, BorderLayout.CENTER);

		// Botones OK / CANCELAR
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
		buttonPanel.setBackground(COLOR_FONDO_PRINCIPAL);
		
		final int[] result = new int[1];
		result[0] = JOptionPane.CANCEL_OPTION; 

		// Botón CANCELAR
		JButton btnCancel = new JButton("CANCELAR");
		btnCancel.setBackground(Color.LIGHT_GRAY);
		btnCancel.setForeground(Color.BLACK);
		btnCancel.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnCancel.setPreferredSize(new java.awt.Dimension(120, 35));
		btnCancel.addActionListener(e -> {
			result[0] = JOptionPane.CANCEL_OPTION;
			editDialog.dispose();
		});
		buttonPanel.add(btnCancel);

		// Botón OK (Guardar)
		JButton btnOk = new JButton("GUARDAR CAMBIOS");
		btnOk.setBackground(COLOR_ADVERTENCIA); 
		btnOk.setForeground(Color.WHITE);
		btnOk.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnOk.setPreferredSize(new java.awt.Dimension(200, 35));
		btnOk.addActionListener(e -> {
			result[0] = JOptionPane.OK_OPTION;
			editDialog.dispose();
		});
		buttonPanel.add(btnOk);
		
		mainPanel.add(buttonPanel, BorderLayout.SOUTH);

		editDialog.setContentPane(mainPanel);
		editDialog.pack();
		editDialog.setLocationRelativeTo(parentComponent);
		editDialog.setVisible(true);
		
		return result[0];
	}
}