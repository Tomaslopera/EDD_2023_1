package Principal;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SingleSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import java.awt.event.WindowFocusListener;
import java.awt.event.WindowEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.Color;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GimnasioInterfaz1 {

	private JFrame frame;
	private JTextField txtBienvenidoAlGimnasio;
	private JTextField txtSeleccioneSegunSu;
	private JTextField txtCedula;
	private JTextField textField;
	private JTextField txtDatos;
	private JButton btnNewButton_1;
	
	DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");  
	LocalDateTime now = LocalDateTime.now();
	java.util.Date date = new java.util.Date();
	private JTable tablaReservas;
	private JComboBox<String> comboBoxRutinas;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField_6;
	private JTextField textField_7;
	private JTextField textField_8;
	private JTextField textField_9;
	private JTextField textField_11;
	private JTextField textField_12;
	private JTextField textField_13;
	private JTextField textField_14;
	private JTextField textField_15;
	private JTextField textField_16;
	private JTextField textField_17;
	private JTextField textField_18;
	private JTextField textField_19;
	private final String claveAdm="12345";
	private JComboBox EntrenadorRutinas;
	private JTextField textField_5;
	private JComboBox ventaProductos;
	private JComboBox ventaClientes;
	private JTextField textField_10;
	private JTextField textField_20;
	private JTextField textField_21;
	private JTextField textField_22;
	private JTextField textField_23;
	private JTable tablaClientes;
	private JTable tablaEmpleados;
	private JTable tablaRutinas;
	private JTable tablaVentas;
	private JTable tablaProductos;
	private JTextField textField_24;
	private JTextField textField_27;
	private JComboBox EntrenadorRutinas2;
	private JComboBox FechasRutinas1;
	private JLabel dia_1;
	private JTextField textField_25;
	private JTextField textField_26;
	private JTextField textField_28;
	private JTable tableMembresia;
	private JTextField textField_29;
	private JTextField textField_30;
	private JTextField textField_31;
	private JTextField textField_32;
	private JComboBox escogerMembresia;
	private JLabel dia_1_1;
	private JLabel Tipo;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GimnasioInterfaz1 window = new GimnasioInterfaz1();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public GimnasioInterfaz1() {
		
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		Gimnasio gimnasio = new Gimnasio();
		try {
			gimnasio.leerClientes("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Clientes");
			gimnasio.leerEmpleados("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Empleados");
			gimnasio.leerMembresias("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Membresias");
			gimnasio.leerProductos("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Productos");
			gimnasio.leerReservas("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Reservas");
			gimnasio.leerRutinas("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Rutinas");
			gimnasio.leerVentas("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Ventas");
		} catch (ClassNotFoundException | IOException e4) {
			JOptionPane.showMessageDialog(null, "Error de Ficheros");
		}
		
		/* Este código solo lo ejecuté una vez en el programa para que se guardara en el fichero el tipo de la membresia
		Si se quisiera agregar mas membresias se crearía un botón de agregar dentro el apartado de membresias
		que permitiría ingresar la información, pero en este caso decidimos que el gimnasio solo tenia 2 membresias
		try {
			gimnasio.agregarMembresiaEstandar("Estandar", 59900, 3);
			gimnasio.agregarMembresiaPlus("Plus", 79900, 8, 3);
			gimnasio.escribirMembresias("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Membresias");
		} catch (EParametrosNoValidos e2) {
			// TODO Auto-generated catch block
			JOptionPane.showMessageDialog(null, e2.getMessage());
		} catch (IOException e2) {
			JOptionPane.showMessageDialog(null, "Error de Ficheros");
		} */
		
		frame = new JFrame();
		frame.setForeground(Color.WHITE);
		frame.setResizable(false);
		frame.setBounds(0, 0, 1280, 720);
		frame.getContentPane().setLayout(null);
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(0, 0, 1264, 681);
		tabbedPane.setEnabled(false);
		frame.getContentPane().add(tabbedPane);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(30, 144, 255));
		tabbedPane.addTab("Inicio", null, panel, null);
		panel.setLayout(null);
		
		txtBienvenidoAlGimnasio = new JTextField();
		txtBienvenidoAlGimnasio.setForeground(Color.WHITE);
		txtBienvenidoAlGimnasio.setEditable(false);
		txtBienvenidoAlGimnasio.setBackground(new Color(30, 144, 255));
		txtBienvenidoAlGimnasio.setBorder(null);
		txtBienvenidoAlGimnasio.setHorizontalAlignment(SwingConstants.CENTER);
		txtBienvenidoAlGimnasio.setFont(new Font("Verdana", Font.BOLD, 32));
		txtBienvenidoAlGimnasio.setText("Bienvenido al Gimnasio Virtual");
		txtBienvenidoAlGimnasio.setBounds(10, 11, 1239, 72);
		panel.add(txtBienvenidoAlGimnasio);
		txtBienvenidoAlGimnasio.setColumns(10);
		
		txtSeleccioneSegunSu = new JTextField();
		txtSeleccioneSegunSu.setForeground(Color.WHITE);
		txtSeleccioneSegunSu.setEditable(false);
		txtSeleccioneSegunSu.setBackground(new Color(30, 144, 255));
		txtSeleccioneSegunSu.setBorder(null);
		txtSeleccioneSegunSu.setFont(new Font("Verdana", Font.PLAIN, 12));
		txtSeleccioneSegunSu.setHorizontalAlignment(SwingConstants.CENTER);
		txtSeleccioneSegunSu.setText("Seleccione segun su necesidad");
		txtSeleccioneSegunSu.setBounds(10, 105, 1239, 34);
		panel.add(txtSeleccioneSegunSu);
		txtSeleccioneSegunSu.setColumns(10);
		
		// Administrado (Botones)
		
		JPanel panel_2 = new JPanel();
		tabbedPane.addTab("Administrador", null, panel_2, null);
		panel_2.setLayout(null);
		panel_2.setBackground(new Color(30, 144, 255));
		
		JButton btnEmpleado = new JButton("Administrador");
		btnEmpleado.setForeground(Color.BLUE);
		btnEmpleado.setBackground(Color.WHITE);
		btnEmpleado.setBounds(798, 205, 200, 200);
		panel.add(btnEmpleado);
		btnEmpleado.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				String clave;
				clave = JOptionPane.showInputDialog("Ingrese la clave de administrador");
				if(e.getSource() == btnEmpleado && clave.compareTo(claveAdm)==0){
					tabbedPane.setSelectedIndex(1);
				}else if(clave.compareTo(claveAdm)!=0) {
					JOptionPane.showMessageDialog(null, "La clave es incorrecta");
				}
			}
		}); 
		
		JButton btnNewButton_4 = new JButton("Agregar Cliente");
		btnNewButton_4.setForeground(Color.BLUE);
		btnNewButton_4.setBounds(40, 120, 182, 50);
		panel_2.add(btnNewButton_4);
		btnNewButton_4.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == btnNewButton_4){
					for (int i = 0; i < gimnasio.getMembresias().length; i++) {
						escogerMembresia.addItem(gimnasio.getMembresias()[i].getNombre());
					}
					tabbedPane.setSelectedIndex(3);
					frame.setBounds(0, 0, 500, 720);
				}
			}
		});
		
		JButton btnNewButton_4_1 = new JButton("Agregar Empleado");
		btnNewButton_4_1.setForeground(Color.BLUE);
		btnNewButton_4_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == btnNewButton_4_1){
					tabbedPane.setSelectedIndex(4);
					frame.setBounds(0, 0, 500, 720);
				}
			}
		});
		btnNewButton_4_1.setBounds(270, 120, 182, 50);
		panel_2.add(btnNewButton_4_1);
		
		JButton btnNewButton_4_2 = new JButton("Agregar Producto");
		btnNewButton_4_2.setForeground(Color.BLUE);
		btnNewButton_4_2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == btnNewButton_4_2){
					tabbedPane.setSelectedIndex(5);
					frame.setBounds(0, 0, 500, 720);
				}
			}
		});
		btnNewButton_4_2.setBounds(520, 120, 182, 50);
		panel_2.add(btnNewButton_4_2);
		
		JButton btnNewButton_4_3 = new JButton("Agregar Venta");
		btnNewButton_4_3.setForeground(Color.BLUE);
		btnNewButton_4_3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == btnNewButton_4_3){
					for (int i = 0; i < gimnasio.getProductos().length ; i++) {
						if (gimnasio.getProductos()[i].isActivo()) {
							ventaProductos.addItem(gimnasio.getProductos()[i].getNombre());
						}
					}
					for (int i = 0 ; i < gimnasio.getClientes().length; i++) {
						if (gimnasio.getClientes()[i].isActivo()) {
							ventaClientes.addItem(gimnasio.getClientes()[i].getNombre() + " / " 
									+ gimnasio.getClientes()[i].getCedula());
						}
					}
					tabbedPane.setSelectedIndex(7);
					frame.setBounds(0, 0, 500, 720);
				}
			}
		});
		btnNewButton_4_3.setBounds(770, 120, 182, 50);
		panel_2.add(btnNewButton_4_3);
		
		JButton btnNewButton_4_4 = new JButton("Agregar Rutina");
		btnNewButton_4_4.setForeground(Color.BLUE);
		btnNewButton_4_4.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == btnNewButton_4_4){
					for (int i = 0; i < gimnasio.getEmpleados().length; i++) {
						if (gimnasio.getEmpleados()[i] instanceof Entrenador && gimnasio.getEmpleados()[i].isActivo()) {
							EntrenadorRutinas.addItem(gimnasio.getEmpleados()[i].getNombre());
						}
					}
					tabbedPane.setSelectedIndex(6);
					frame.setBounds(0, 0, 500, 720);
				}
			}
		});
		btnNewButton_4_4.setBounds(1020, 120, 182, 50);
		panel_2.add(btnNewButton_4_4);
		
		JButton btnNewButton_4_5 = new JButton("Información");
		btnNewButton_4_5.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {			
				tabbedPane.setSelectedIndex(10);
			}
		});
		btnNewButton_4_5.setForeground(Color.BLUE);
		btnNewButton_4_5.setBounds(520, 500, 182, 50);
		panel_2.add(btnNewButton_4_5);
		
		JButton btnNewButton_4_6 = new JButton("Modificar Cliente");
		btnNewButton_4_6.setForeground(Color.BLUE);
		btnNewButton_4_6.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				tabbedPane.setSelectedIndex(9);
				frame.setBounds(0, 0, 500, 720);
			}
		});
		btnNewButton_4_6.setBounds(40, 500, 182, 50);
		panel_2.add(btnNewButton_4_6);
		
		JButton btnNewButton_4_7 = new JButton("Modificar Empleado");
		btnNewButton_4_7.setForeground(Color.BLUE);
		btnNewButton_4_7.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				tabbedPane.setSelectedIndex(8);
				frame.setBounds(0, 0, 500, 720);
			}
		});
		btnNewButton_4_7.setBounds(270, 500, 182, 50);
		panel_2.add(btnNewButton_4_7);
		
		JButton btnNewButton_4_8 = new JButton("Modificar Producto");
		btnNewButton_4_8.setForeground(Color.BLUE);
		btnNewButton_4_8.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				tabbedPane.setSelectedIndex(12);
				frame.setBounds(0, 0, 500, 720);
			}
		});
		btnNewButton_4_8.setBounds(770, 500, 182, 50);
		panel_2.add(btnNewButton_4_8);
		
		JButton btnNewButton_3_2 = new JButton("Volver");
		btnNewButton_3_2.setForeground(Color.BLUE);
		btnNewButton_3_2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				tabbedPane.setSelectedIndex(0);
				frame.setBounds(0, 0, 1280, 720);
			}
		});
		btnNewButton_3_2.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnNewButton_3_2.setBackground(new Color(135, 206, 235));
		btnNewButton_3_2.setBounds(10, 11, 89, 23);
		panel_2.add(btnNewButton_3_2);
		
		JButton btnNewButton_4_8_1 = new JButton("Modificar Rutina");
		btnNewButton_4_8_1.setForeground(Color.BLUE);
		btnNewButton_4_8_1.setBounds(1020, 500, 182, 50);
		panel_2.add(btnNewButton_4_8_1);
		btnNewButton_4_8_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				for (int i = 0; i < gimnasio.getEmpleados().length; i++) {
					if (gimnasio.getEmpleados()[i] instanceof Entrenador && gimnasio.getEmpleados()[i].isActivo()) {
						EntrenadorRutinas2.addItem(gimnasio.getEmpleados()[i].getNombre());
					}
				}
				tabbedPane.setSelectedIndex(11);
				frame.setBounds(0, 0, 500, 720);
			}
		});
		
		// Usuario
		
		JButton btnNewButton = new JButton("Usuario");
		btnNewButton.setForeground(Color.BLUE);
		btnNewButton.setBackground(Color.WHITE);
		btnNewButton.setBounds(240, 205, 200, 200);
		panel.add(btnNewButton);
		btnNewButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == btnNewButton){
					try {
						gimnasio.leerClientes("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Clientes");
					} catch (ClassNotFoundException | IOException e1) {
						// TODO Auto-generated catch block
						JOptionPane.showMessageDialog(null, "Error de Ficheros");
					}
					for (int i = 0; i < gimnasio.getRutinas().length; i++) {
						if (gimnasio.getRutinas()[i].isActivo()) {
							comboBoxRutinas.addItem(gimnasio.getRutinas()[i].getNombre() + ", Fecha: " + 
									 gimnasio.getRutinas()[i].retornoDia(gimnasio.getRutinas()[i].getFecha()) + "´S");
						}
					}
					tabbedPane.setSelectedIndex(2);
					frame.setBounds(0, 0, 500, 720);
				}
			}
		});
		
		JPanel panel_3 = new JPanel();
		panel_3.setBounds(10, 84, 1227, 10);
		panel.add(panel_3);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(30, 144, 255));
		tabbedPane.addTab("Usuario", null, panel_1, null);
		panel_1.setLayout(null);
		
		txtCedula = new JTextField();
		txtCedula.setForeground(Color.WHITE);
		txtCedula.setBounds(50, 65, 47, 20);
		txtCedula.setEditable(false);
		txtCedula.setBorder(null);
		txtCedula.setBackground(new Color(30, 144, 255));
		txtCedula.setFont(new Font("Tahoma", Font.BOLD, 11));
		txtCedula.setText("Cedula:");
		panel_1.add(txtCedula);
		txtCedula.setColumns(10);
		
		textField = new JTextField();
		textField.setBackground(Color.WHITE);
		textField.setBounds(107, 65, 109, 20);
		panel_1.add(textField);
		textField.setColumns(10);
		textField.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				int key = e.getKeyChar();
			    boolean numeros = key >= 48 && key <= 57;    
			    if (!numeros){
			        e.consume();
			    }
			    if (textField.getText().trim().length() == 10) {
			        e.consume();
			    } 
			}
		});
		
		txtDatos = new JTextField();
		txtDatos.setForeground(Color.WHITE);
		txtDatos.setBounds(50, 96, 47, 20);
		txtDatos.setEditable(false);
		txtDatos.setBackground(new Color(30, 144, 255));
		txtDatos.setBorder(null);
		txtDatos.setFont(new Font("Tahoma", Font.BOLD, 11));
		txtDatos.setText("Datos:");
		panel_1.add(txtDatos);
		txtDatos.setColumns(10);
			
		JLabel lblNewLabel = new JLabel("Nombre");
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setBounds(50, 128, 56, 14);
		panel_1.add(lblNewLabel);
				
		JLabel lblNewLabel_2 = new JLabel("Direccion");
		lblNewLabel_2.setForeground(Color.WHITE);
		lblNewLabel_2.setBounds(50, 206, 62, 14);
		panel_1.add(lblNewLabel_2);
					
		JLabel lblNewLabel_1 = new JLabel("Cedula");
		lblNewLabel_1.setForeground(Color.WHITE);
		lblNewLabel_1.setBounds(50, 154, 56, 14);
		panel_1.add(lblNewLabel_1);
				
		JLabel lblNewLabel_1_1 = new JLabel("Telefono");
		lblNewLabel_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1.setBounds(50, 180, 56, 14);
		panel_1.add(lblNewLabel_1_1);
				
		JLabel lblNewLabel_3 = new JLabel("Membresia");
		lblNewLabel_3.setForeground(Color.WHITE);
		lblNewLabel_3.setBounds(50, 232, 68, 14);
		panel_1.add(lblNewLabel_3);
					
		JLabel labelNombre = new JLabel();
		labelNombre.setForeground(Color.WHITE);
		labelNombre.setBounds(107, 128, 141, 14);
		panel_1.add(labelNombre);
					
		JLabel labelCedula = new JLabel();
		labelCedula.setForeground(Color.WHITE);
		labelCedula.setBounds(107, 154, 141, 14);
		panel_1.add(labelCedula);
					
		JLabel labelTelefono = new JLabel();
		labelTelefono.setForeground(Color.WHITE);
		labelTelefono.setBounds(118, 180, 154, 14);
		panel_1.add(labelTelefono);
					
		JLabel labelDireccion = new JLabel();
		labelDireccion.setForeground(Color.WHITE);
		labelDireccion.setBounds(124, 206, 251, 14);
		panel_1.add(labelDireccion);
					
		JLabel labelMembresia = new JLabel();
		labelMembresia.setForeground(Color.WHITE);
		labelMembresia.setBounds(130, 232, 86, 14);
		panel_1.add(labelMembresia);	
		
		btnNewButton_1 = new JButton("Buscar");
		btnNewButton_1.setForeground(Color.BLUE);
		btnNewButton_1.setBackground(new Color(135, 206, 235));
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnNewButton_1.setBounds(229, 65, 89, 23);
		btnNewButton_1.addMouseListener(new MouseAdapter() {
		@Override
		public void mouseClicked(MouseEvent e) {
				int i = gimnasio.buscarCliente(textField.getText());
				if(i != -1 && gimnasio.getClientes()[i].isActivo()) {
					DefaultTableModel model = (DefaultTableModel) tablaReservas.getModel();
					model.setRowCount(0);
					labelNombre.setText(gimnasio.getClientes()[i].getNombre());
					labelCedula.setText(gimnasio.getClientes()[i].getCedula());
					labelTelefono.setText(gimnasio.getClientes()[i].getTelefono());
					labelDireccion.setText(gimnasio.getClientes()[i].getDireccion());
					labelMembresia.setText(gimnasio.getClientes()[i].getMembresia().getNombre());
				}else {
					JOptionPane.showMessageDialog(null, "No hay usuarios con esta cedula.");
				}
			}
		});
			panel_1.add(btnNewButton_1);
			
			JButton btnNewButton_3 = new JButton("Volver");
			btnNewButton_3.setForeground(Color.BLUE);
			btnNewButton_3.setBackground(new Color(135, 206, 235));
			btnNewButton_3.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					DefaultTableModel model = (DefaultTableModel) tablaReservas.getModel();
					model.setRowCount(0);
					comboBoxRutinas.removeAllItems();
					textField.setText("");
					tabbedPane.setSelectedIndex(0);
					frame.setBounds(0, 0, 1280, 720);
					labelNombre.setText("");
					labelCedula.setText("");
					labelTelefono.setText("");
					labelDireccion.setText("");
					labelMembresia.setText("");
				}
			});
			btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 11));
			btnNewButton_3.setBounds(10, 11, 89, 23);
			panel_1.add(btnNewButton_3);
			
			JLabel lblNewLabel_4 = new JLabel("Rutinas:");
			lblNewLabel_4.setForeground(Color.WHITE);
			lblNewLabel_4.setBounds(50, 285, 103, 14);
			panel_1.add(lblNewLabel_4);
			 
			JButton btnNewButton_2 = new JButton("Reservar");
			btnNewButton_2.setForeground(Color.BLUE);
			btnNewButton_2.setBackground(new Color(135, 206, 235));
			btnNewButton_2.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					int i = comboBoxRutinas.getSelectedIndex();
					if (textField.getText() == null) {
						JOptionPane.showMessageDialog(null, "No hay usuario seleccionado.");
					}
					int j = gimnasio.buscarCliente(textField.getText());
					if(gimnasio.getRutinas()[i].getCupo() != 0 && gimnasio.getClientes()[j].getMembresia().getCantReservas() != 0) {
						try {
							gimnasio.agregarReserva(gimnasio.getRutinas()[i], gimnasio.getClientes()[j], 
									gimnasio.getRutinas()[i].getFecha()[0]);
							JOptionPane.showMessageDialog(null, "Se reservo correctamente.");
							gimnasio.escribirClientes("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Clientes");
							gimnasio.escribirReservas("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Reservas");
							gimnasio.escribirRutinas("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Rutinas");
						} catch (EParametrosNoValidos e1) {
							JOptionPane.showMessageDialog(null, "Parametros no validos");
						} catch (ENoDisponible e1) {
							JOptionPane.showMessageDialog(null, "No se reservo correctamente.");
						} catch (IOException e1) {
							JOptionPane.showMessageDialog(null, "Error de Ficheros");
						}
					}else {
						JOptionPane.showMessageDialog(null, "No hay cupos disponibles o ya tiene el maximo de reservas.");
					}
				}
			});
			btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 11));
			btnNewButton_2.setBounds(356, 283, 89, 23);
			panel_1.add(btnNewButton_2);
			
			JPanel panel_4 = new JPanel();
			panel_4.setBounds(50, 268, 396, 5);
			panel_1.add(panel_4);
			
			JPanel panel_4_1 = new JPanel();
			panel_4_1.setBounds(50, 348, 396, 5);
			panel_1.add(panel_4_1);
			
			comboBoxRutinas = new JComboBox<String>();
			comboBoxRutinas.setBounds(107, 280, 251, 27);
			panel_1.add(comboBoxRutinas);
			
			JScrollPane scrollPane = new JScrollPane();
			scrollPane.setBounds(50, 400, 396, 150);
			panel_1.add(scrollPane);
			
			tablaReservas = new JTable();
			scrollPane.setViewportView(tablaReservas);
			tablaReservas.setModel(new DefaultTableModel(
					new Object[][] {	
					},
					new String[] {
							"CEDULA", "RUTINA", "ENTRENADOR", "FECHA"
					}
			));
			
			JButton btnNewButton_2_1 = new JButton("Mostrar Reservas");
			btnNewButton_2_1.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					try {
						Reserva[] llenar = gimnasio.buscarClienteReserva(textField.getText());
						DefaultTableModel model = (DefaultTableModel) tablaReservas.getModel();
						model.setRowCount(0);
						for (int i = 0; i < llenar.length; i++) {
							Object[] fila = {llenar[i].getCliente().getCedula(), llenar[i].getRutina().getNombre(), 
									llenar[i].getRutina().getEntrenador().getNombre(), llenar[i].getFechaReserva()};
							model.addRow(fila);
						}
						tablaReservas.setModel(model);
						} catch (ENoEncontrado e) {
						JOptionPane.showMessageDialog(null, "El usuario no tiene reservas");
					}
				}
			});
			btnNewButton_2_1.setForeground(Color.BLUE);
			btnNewButton_2_1.setFont(new Font("Tahoma", Font.BOLD, 11));
			btnNewButton_2_1.setBackground(new Color(135, 206, 235));
			btnNewButton_2_1.setBounds(50, 365, 396, 23);
			panel_1.add(btnNewButton_2_1);
			
			// Agregar Cliente
			
			JPanel panel_addCliente = new JPanel();
			panel_addCliente.setBackground(new Color(30, 144, 255));
			tabbedPane.addTab("Cliente", null, panel_addCliente, null);
			panel_addCliente.setLayout(null);
			JLabel t1,t2,t3,t4,t5,t6;
			JButton boton1;
			JTextField txtNombre,txtCC,txtTel,txtDir;
			
			t1=new JLabel("Agregar Cliente");
			t1.setForeground(Color.WHITE);
			t1.setBounds(139,31,200,20);
			t2=new JLabel("Nombre ");
			t2.setForeground(Color.WHITE);
			t2.setBounds(40,80,180,20);
			t3=new JLabel("Cedula ");
			t3.setForeground(Color.WHITE);
			t3.setBounds(40,120,180,20);
			t4=new JLabel("Telefono ");
			t4.setForeground(Color.WHITE);
			t4.setBounds(40,160,180,20);
			t5=new JLabel("Direccion ");
			t5.setForeground(Color.WHITE);
			t5.setBounds(40,200,180,20);
			t6=new JLabel("Membresia");
			t6.setForeground(Color.WHITE);
			t6.setBounds(40,240,180,20);
			
			txtNombre=new JTextField();
			txtNombre.setBounds(100,80,180,20);
			txtNombre.addKeyListener(new KeyAdapter() {
				@Override
				public void keyTyped(KeyEvent e) {
					
					int key = e.getKeyChar();
				    boolean mayusculas = key >= 65 && key <= 90;
				    boolean minusculas = key >= 97 && key <= 122;
				    boolean espacio = key == 32;
				            
				     if (!(minusculas || mayusculas || espacio))
				    {
				        e.consume();
				    }
					
				}
			});
			
			txtCC=new JTextField();
			txtCC.setBounds(100,120,180,20);
			txtCC.addKeyListener(new KeyAdapter() {
				@Override
				public void keyTyped(KeyEvent e) {
					int key = e.getKeyChar();
				    boolean numeros = key >= 48 && key <= 57;    
				    if (!numeros){
				        e.consume();
				    }
				    if (txtCC.getText().trim().length() == 10) {
				        e.consume();
				    } 
				}
			});
			
			txtTel=new JTextField();
			txtTel.setBounds(100,160,180,20);
			txtTel.addKeyListener(new KeyAdapter() {
				@Override
				public void keyTyped(KeyEvent e) {
					int key = e.getKeyChar();
				    boolean numeros = key >= 48 && key <= 57;    
				    if (!numeros){
				        e.consume();
				    }
				    if (txtTel.getText().trim().length() == 10) {
				        e.consume();
				    } 
				}
			});
			
			txtDir=new JTextField();
			txtDir.setBounds(100,200,180,20);
			boton1=new JButton("Agregar");
			boton1.setForeground(Color.BLUE);
			boton1.setBounds(200,270,80,20);
			
			panel_addCliente.add(t1);
			panel_addCliente.add(t2);
			panel_addCliente.add(t3);
			panel_addCliente.add(t4);
			panel_addCliente.add(t5);
			panel_addCliente.add(t6);
			panel_addCliente.add(txtNombre);
			panel_addCliente.add(txtCC);
			panel_addCliente.add(txtTel);
			panel_addCliente.add(txtDir);
			panel_addCliente.add(boton1);
			
			JButton btnNewButton_3_1 = new JButton("Volver");
			btnNewButton_3_1.setForeground(Color.BLUE);
			btnNewButton_3_1.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					escogerMembresia.removeAllItems();
					txtNombre.setText("");
					txtCC.setText("");
					txtTel.setText("");
					txtDir.setText("");
					tabbedPane.setSelectedIndex(1);
					frame.setBounds(0, 0, 1280, 720);
				}
			});
			btnNewButton_3_1.setFont(new Font("Tahoma", Font.BOLD, 11));
			btnNewButton_3_1.setBackground(new Color(135, 206, 235));
			btnNewButton_3_1.setBounds(10, 30, 89, 23);
			panel_addCliente.add(btnNewButton_3_1);
			
			escogerMembresia = new JComboBox();
			escogerMembresia.setBounds(110, 240, 180, 22);
			panel_addCliente.add(escogerMembresia);
			
			boton1.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					String nombre,cc,telefono,direccion;
					nombre = txtNombre.getText();
					cc = txtCC.getText();
					telefono = txtTel.getText();
					direccion = txtDir.getText();
					int i = escogerMembresia.getSelectedIndex();
					try {
						gimnasio.agregarCliente(nombre, cc, telefono, direccion, gimnasio.getMembresias()[i]);
						JOptionPane.showMessageDialog(null, "Cliente agregado exitosamente");
						txtNombre.setText("");
						txtCC.setText("");
						txtTel.setText("");
						txtDir.setText("");
						gimnasio.agregarVentasMembresia(gimnasio.getClientes()[gimnasio.getClientes().length - 1]
								, gimnasio.getMembresias()[i]);
						gimnasio.escribirClientes("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Clientes");
						gimnasio.escribirVentas("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Ventas");
					} catch (EParametrosNoValidos e1) {
						JOptionPane.showMessageDialog(null, e1.getMessage());
					} catch (IOException e4) {
						JOptionPane.showMessageDialog(null, "Error de Ficheros");
					}
				}
			});
			
			// Agregar Empleado
			
			JPanel panel_addEmpleado = new JPanel();
			panel_addEmpleado.setBackground(new Color(30, 144, 255));
			tabbedPane.addTab("Empleado", null, panel_addEmpleado, null);
			panel_addEmpleado.setLayout(null);
			
			JButton btnNewButton_3_1_1 = new JButton("Volver");
			btnNewButton_3_1_1.setForeground(Color.BLUE);
			btnNewButton_3_1_1.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					textField_1.setText("");
					textField_2.setText("");
					textField_3.setText("");
					textField_4.setText("");
					tabbedPane.setSelectedIndex(1);
					frame.setBounds(0, 0, 1280, 720);
				}
			});
			btnNewButton_3_1_1.setFont(new Font("Tahoma", Font.BOLD, 11));
			btnNewButton_3_1_1.setBackground(new Color(135, 206, 235));
			btnNewButton_3_1_1.setBounds(22, 30, 89, 23);
			panel_addEmpleado.add(btnNewButton_3_1_1);
			
			JLabel lblAgregarEmpleado = new JLabel("Agregar Empleado");
			lblAgregarEmpleado.setForeground(Color.WHITE);
			lblAgregarEmpleado.setBounds(136, 29, 200, 20);
			panel_addEmpleado.add(lblAgregarEmpleado);
			
			JLabel t2_1 = new JLabel("Nombre ");
			t2_1.setForeground(Color.WHITE);
			t2_1.setBounds(42, 87, 180, 20);
			panel_addEmpleado.add(t2_1);
			
			textField_1 = new JTextField();
			textField_1.setBounds(103, 87, 180, 20);
			panel_addEmpleado.add(textField_1);
			textField_1.addKeyListener(new KeyAdapter() {
				@Override
				public void keyTyped(KeyEvent e) {
					
					int key = e.getKeyChar();
				    boolean mayusculas = key >= 65 && key <= 90;
				    boolean minusculas = key >= 97 && key <= 122;
				    boolean espacio = key == 32;
				            
				     if (!(minusculas || mayusculas || espacio))
				    {
				        e.consume();
				    }
					
				}
			});
			
			JLabel t3_1 = new JLabel("Cedula ");
			t3_1.setForeground(Color.WHITE);
			t3_1.setBounds(42, 135, 180, 20);
			panel_addEmpleado.add(t3_1);
			
			textField_2 = new JTextField();
			textField_2.setBounds(103, 135, 180, 20);
			panel_addEmpleado.add(textField_2);
			textField_2.addKeyListener(new KeyAdapter() {
				@Override
				public void keyTyped(KeyEvent e) {
					int key = e.getKeyChar();
				    boolean numeros = key >= 48 && key <= 57;    
				    if (!numeros){
				        e.consume();
				    }
				    if (textField_2.getText().trim().length() == 10) {
				        e.consume();
				    } 
				}
			});
			
			JLabel t4_1 = new JLabel("Telefono ");
			t4_1.setForeground(Color.WHITE);
			t4_1.setBounds(42, 186, 180, 20);
			panel_addEmpleado.add(t4_1);
			
			textField_3 = new JTextField();
			textField_3.setBounds(103, 186, 180, 20);
			panel_addEmpleado.add(textField_3);
			textField_3.addKeyListener(new KeyAdapter() {
				@Override
				public void keyTyped(KeyEvent e) {
					int key = e.getKeyChar();
				    boolean numeros = key >= 48 && key <= 57;    
				    if (!numeros){
				        e.consume();
				    }
				    if (textField_3.getText().trim().length() == 10) {
				        e.consume();
				    } 
				}
			});
			
			JLabel lblSueldo = new JLabel("Sueldo");
			lblSueldo.setForeground(Color.WHITE);
			lblSueldo.setBounds(42, 235, 180, 20);
			panel_addEmpleado.add(lblSueldo);
			
			textField_4 = new JTextField();
			textField_4.setBounds(103, 235, 180, 20);
			panel_addEmpleado.add(textField_4);
			textField_4.addKeyListener(new KeyAdapter() {
				@Override
				public void keyTyped(KeyEvent e) {
					int key = e.getKeyChar();
				    boolean numeros = key >= 48 && key <= 57;    
				    if (!numeros){
				        e.consume();
				    }
				}
			});
			
			JLabel lblTipoDeEmpleado = new JLabel("Tipo");
			lblTipoDeEmpleado.setForeground(Color.WHITE);
			lblTipoDeEmpleado.setBounds(42, 279, 180, 20);
			panel_addEmpleado.add(lblTipoDeEmpleado);
			
			JComboBox escogerTipoEmpleado = new JComboBox();
			escogerTipoEmpleado.setModel(new DefaultComboBoxModel(new String[] {"Entrenador", "Recepcionista"}));
			escogerTipoEmpleado.setBounds(103, 279, 180, 22);
			panel_addEmpleado.add(escogerTipoEmpleado);
			
			JButton boton1_1 = new JButton("Agregar");
			boton1_1.setForeground(Color.BLUE);
			boton1_1.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					String nombre,cc,telefono,sueldo;
					String opcion;
					opcion = escogerTipoEmpleado.getSelectedItem().toString();
					nombre = textField_1.getText();
					cc = textField_2.getText();
					telefono = textField_3.getText();
					sueldo = textField_4.getText();
					if(opcion.equals("Entrenador")) {
						try {
							JOptionPane.showMessageDialog(null, "Empleado agregado exitosamente");
							gimnasio.agregarEmpleadoEntrenador(nombre, cc, telefono, Double.parseDouble(sueldo), false);
							gimnasio.escribirEmpleados("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Empleados");
							textField_1.setText("");
							textField_2.setText("");
							textField_3.setText("");
							textField_4.setText("");		
						} catch (NumberFormatException e1) {
							// TODO Auto-generated catch block
							e1.getLocalizedMessage();
						} catch (EParametrosNoValidos e1) {
							// TODO Auto-generated catch block
							JOptionPane.showMessageDialog(null, e1.getMessage());
						} catch (IOException e1) {
							JOptionPane.showMessageDialog(null, "Error de Ficheros");
						}
					}else if(opcion.equals("Recepcionista")){
						try {
							JOptionPane.showMessageDialog(null, "Empleado agregado exitosamente");
							gimnasio.agregarEmpleadoRecepcionista(nombre, cc, telefono, Double.parseDouble(sueldo));
							gimnasio.escribirEmpleados("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Empleados");
							textField_1.setText("");
							textField_2.setText("");
							textField_3.setText("");
							textField_4.setText("");
						} catch (NumberFormatException e1) {
							// TODO Auto-generated catch block
							e1.getLocalizedMessage();
						} catch (EParametrosNoValidos e1) {
							// TODO Auto-generated catch block
							JOptionPane.showMessageDialog(null, e1.getMessage());
						} catch (IOException e1) {
							JOptionPane.showMessageDialog(null, "Error de Ficheros");
						}
					}
				}
			});
			boton1_1.setBounds(202, 309, 80, 20);
			panel_addEmpleado.add(boton1_1);
			
			btnNewButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getSource() == btnNewButton){
					tabbedPane.setSelectedIndex(2);
					frame.setBounds(0, 0, 500, 720);
				}
			}
		});
		
		// Agregar Producto	
		
		JPanel panel_addProducto = new JPanel();
		panel_addProducto.setBackground(new Color(30, 144, 255));
		tabbedPane.addTab("Procucto", null, panel_addProducto, null);
		panel_addProducto.setLayout(null);
		
		JLabel lblAgregarProducto = new JLabel("Agregar Producto");
		lblAgregarProducto.setForeground(Color.WHITE);
		lblAgregarProducto.setBounds(147, 15, 200, 20);
		panel_addProducto.add(lblAgregarProducto);
		
		JButton btnNewButton_3_1_1_1 = new JButton("Volver");
		btnNewButton_3_1_1_1.setForeground(Color.BLUE);
		btnNewButton_3_1_1_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				textField_6.setText("");
				textField_7.setText("");
				textField_8.setText("");
				tabbedPane.setSelectedIndex(1);
				frame.setBounds(0, 0, 1280, 720);
			}
		});
		btnNewButton_3_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnNewButton_3_1_1_1.setBackground(new Color(135, 206, 235));
		btnNewButton_3_1_1_1.setBounds(6, 16, 89, 23);
		panel_addProducto.add(btnNewButton_3_1_1_1);
		
		JLabel t3_1_1 = new JLabel("Nombre");
		t3_1_1.setForeground(Color.WHITE);
		t3_1_1.setBounds(43, 75, 180, 20);
		panel_addProducto.add(t3_1_1);
		
		JLabel t3_1_1_1 = new JLabel("Categoria");
		t3_1_1_1.setForeground(Color.WHITE);
		t3_1_1_1.setBounds(43, 107, 180, 20);
		panel_addProducto.add(t3_1_1_1);
		
		textField_6 = new JTextField();
		textField_6.setBounds(112, 75, 180, 20);
		panel_addProducto.add(textField_6);
		
		JLabel t3_1_1_1_1 = new JLabel("Precio");
		t3_1_1_1_1.setForeground(Color.WHITE);
		t3_1_1_1_1.setBounds(43, 139, 180, 20);
		panel_addProducto.add(t3_1_1_1_1);
		
		textField_7 = new JTextField();
		textField_7.setBounds(112, 139, 180, 20);
		panel_addProducto.add(textField_7);
		textField_7.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				int key = e.getKeyChar();
			    boolean numeros = key >= 48 && key <= 57;    
			    if (!numeros){
			        e.consume();
			    }
			}
		});
		
		JLabel t3_1_1_1_1_1 = new JLabel("Cantidad");
		t3_1_1_1_1_1.setForeground(Color.WHITE);
		t3_1_1_1_1_1.setBounds(43, 171, 180, 20);
		panel_addProducto.add(t3_1_1_1_1_1);
		
		textField_8 = new JTextField();
		textField_8.setBounds(112, 171, 180, 20);
		panel_addProducto.add(textField_8);
		textField_8.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				int key = e.getKeyChar();
			    boolean numeros = key >= 48 && key <= 57;    
			    if (!numeros){
			        e.consume();
			    }
			}
		});
		
		JComboBox escogerCategoria = new JComboBox();
		escogerCategoria.setModel(new DefaultComboBoxModel(new String[] {"Suplemento", "Ropa", "Indumentaria"}));
		escogerCategoria.setBounds(112, 107, 180, 22);
		panel_addProducto.add(escogerCategoria);
		
		JButton boton1_1_1 = new JButton("Agregar");
		boton1_1_1.setForeground(Color.BLUE);
		boton1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String nombre = textField_6.getText();
				String precio = textField_7.getText();
				String cantidad = textField_8.getText();
				String categoria = escogerCategoria.getSelectedItem().toString();
			
				try {	
					gimnasio.agregarProducto(nombre, gimnasio.retornoCategoria(categoria), 
								Double.parseDouble(precio), Integer.parseInt(cantidad));
					JOptionPane.showMessageDialog(null, "Producto agregado exitosamente");
					gimnasio.escribirProductos("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Productos");
					textField_6.setText("");
					textField_7.setText("");
					textField_8.setText("");
				} catch (EParametrosNoValidos e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
				} catch (NumberFormatException | IOException e) {
					JOptionPane.showMessageDialog(null, "Error de Ficheros");
				}
			}
		});
		boton1_1_1.setBounds(212, 203, 80, 20);
		panel_addProducto.add(boton1_1_1);
		
		//Agregar Rutinas
		
		JPanel panel_addRutina = new JPanel();
		panel_addRutina.setForeground(Color.BLUE);
		panel_addRutina.setBackground(new Color(30, 144, 255));
		tabbedPane.addTab("Rutina", null, panel_addRutina, null);
		panel_addRutina.setLayout(null);
		JLabel t7,t8,t9,t10;
		JButton boton2;
		JTextField txtNombre2, txtCupo;
		
		t7=new JLabel("Agregar Rutina");
		t7.setBounds(143, 19, 97, 16);
		t7.setForeground(Color.WHITE);
		t8=new JLabel("Nombre ");
		t8.setBounds(40, 80, 54, 16);
		t8.setForeground(Color.WHITE);
		t9=new JLabel("Entrenador");
		t9.setBounds(40, 116, 93, 16);
		t9.setForeground(Color.WHITE);
		t10=new JLabel("Fechas");
		t10.setBounds(40, 152, 59, 16);
		t10.setForeground(Color.WHITE);
		
		txtNombre2 = new JTextField();
		txtNombre2.setBounds(112, 75, 166, 26);
//		txtNombre2.addKeyListener(new KeyAdapter() {
//			@Override
//			public void keyTyped(KeyEvent e) {
//				
//				int key = e.getKeyChar();
//			    boolean mayusculas = key >= 65 && key <= 90;
//			    boolean minusculas = key >= 97 && key <= 122;
//			    boolean espacio = key == 32;
//			            
//			     if (!(minusculas || mayusculas || espacio))
//			    {
//			        e.consume();
//			    }
//				
//			}
//		});
		
		txtCupo = new JTextField();
		txtCupo.setBounds(112, 187, 166, 26);
		txtCupo.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				int key = e.getKeyChar();
			    boolean numeros = key >= 48 && key <= 57;    
			    if (!numeros){
			        e.consume();
			    }
			}
		});
		
		
		panel_addRutina.add(t7);
		panel_addRutina.add(t8);
		panel_addRutina.add(t9);
		panel_addRutina.add(t10);
		panel_addRutina.add(txtNombre2);
		panel_addRutina.add(txtCupo);
		
		JLabel lblCupo = new JLabel("Cupo");
		lblCupo.setForeground(Color.WHITE);
		lblCupo.setBounds(40, 192, 59, 16);
		panel_addRutina.add(lblCupo);
		
		EntrenadorRutinas = new JComboBox();
		EntrenadorRutinas.setBounds(112, 113, 166, 27);
		panel_addRutina.add(EntrenadorRutinas);
		
		JComboBox FechasRutinas = new JComboBox();
		FechasRutinas.setBounds(111, 148, 166, 27);
		panel_addRutina.add(FechasRutinas);
		FechasRutinas.setModel(new DefaultComboBoxModel(new String[] {"Monday", "Tuesday", "Wednesday", "Thursday"
				, "Friday", "Saturday", "Sunday"}));
		
		boton2=new JButton("Agregar");
		boton2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String nombre, cupo, dia;
				nombre = txtNombre2.getText();
				cupo = txtCupo.getText();
				dia = FechasRutinas.getSelectedItem().toString();
				int i = EntrenadorRutinas.getSelectedIndex();
				try {
					if (dia.equals("Monday"))
						gimnasio.agregarRutina(nombre, gimnasio.retornoEntrenadores()[i], gimnasio.agregarFechas(26, DayOfWeek.MONDAY), Integer.parseInt(cupo));
					else if (dia.equals("Tuesday"))
						gimnasio.agregarRutina(nombre, gimnasio.retornoEntrenadores()[i], gimnasio.agregarFechas(26, DayOfWeek.TUESDAY), Integer.parseInt(cupo));
					else if (dia.equals("Wednesday"))
						gimnasio.agregarRutina(nombre, gimnasio.retornoEntrenadores()[i], gimnasio.agregarFechas(26, DayOfWeek.WEDNESDAY), Integer.parseInt(cupo));
					else if (dia.equals("Thursday"))
						gimnasio.agregarRutina(nombre, gimnasio.retornoEntrenadores()[i], gimnasio.agregarFechas(26, DayOfWeek.THURSDAY), Integer.parseInt(cupo));
					else if (dia.equals("Friday"))
						gimnasio.agregarRutina(nombre, gimnasio.retornoEntrenadores()[i], gimnasio.agregarFechas(26, DayOfWeek.FRIDAY), Integer.parseInt(cupo));
					else if (dia.equals("Saturday"))
						gimnasio.agregarRutina(nombre, gimnasio.retornoEntrenadores()[i], gimnasio.agregarFechas(26, DayOfWeek.SATURDAY), Integer.parseInt(cupo));
					else
						gimnasio.agregarRutina(nombre, gimnasio.retornoEntrenadores()[i], gimnasio.agregarFechas(26, DayOfWeek.SUNDAY), Integer.parseInt(cupo));
					JOptionPane.showMessageDialog(null, "Rutina agregada exitosamente");
					gimnasio.escribirRutinas("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Rutinas");	
					txtNombre2.setText("");
					txtCupo.setText("");
				} catch (NumberFormatException e) {
					JOptionPane.showMessageDialog(null, "Error en el formato de dias");
				} catch (EParametrosNoValidos e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
				} catch (ENoEncontrado e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
				} catch (IOException e) {
					// TODO Auto-generated catch block
					JOptionPane.showMessageDialog(null, "Error de Ficheros");
				}
			}
		});
		boton2.setBounds(185, 223, 93, 29);
		boton2.setForeground(Color.BLUE);
		panel_addRutina.setLayout(null);
		panel_addRutina.add(boton2);
		
		JButton btnNewButton_3_1_1_1_1 = new JButton("Volver");
		btnNewButton_3_1_1_1_1.setForeground(Color.BLUE);
		btnNewButton_3_1_1_1_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				txtNombre2.setText("");
				txtCupo.setText("");
				EntrenadorRutinas.removeAllItems();
				tabbedPane.setSelectedIndex(1);
				frame.setBounds(0, 0, 1280, 720);
			}
		});
		btnNewButton_3_1_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnNewButton_3_1_1_1_1.setBackground(new Color(135, 206, 235));
		btnNewButton_3_1_1_1_1.setBounds(6, 18, 89, 23);
		panel_addRutina.add(btnNewButton_3_1_1_1_1);
	
		// Agregar Ventas
		
		JPanel panel_addVenta = new JPanel();
		panel_addVenta.setForeground(Color.BLUE);
		panel_addVenta.setBackground(new Color(30, 144, 255));
		tabbedPane.addTab("Venta", null, panel_addVenta, null);
		panel_addVenta.setLayout(null);
		
		JButton btnNewButton_3_1_1_1_1_1 = new JButton("Volver");
		btnNewButton_3_1_1_1_1_1.addMouseListener(new MouseAdapter() {
			
				
				public void mouseClicked(MouseEvent e) {
					textField_5.setText("");
					ventaClientes.removeAllItems();
					ventaProductos.removeAllItems();
					tabbedPane.setSelectedIndex(1);
					frame.setBounds(0, 0, 1280, 720);
				}
			
		});
		btnNewButton_3_1_1_1_1_1.setForeground(Color.BLUE);
		btnNewButton_3_1_1_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnNewButton_3_1_1_1_1_1.setBackground(new Color(135, 206, 235));
		btnNewButton_3_1_1_1_1_1.setBounds(16, 17, 89, 23);
		panel_addVenta.add(btnNewButton_3_1_1_1_1_1);
		
		JLabel lblAgregarVenta = new JLabel("Agregar Venta");
		lblAgregarVenta.setForeground(Color.WHITE);
		lblAgregarVenta.setBounds(161, 18, 97, 16);
		panel_addVenta.add(lblAgregarVenta);
		
		JLabel lblProducto = new JLabel("Producto");
		lblProducto.setForeground(Color.WHITE);
		lblProducto.setBounds(51, 71, 97, 16);
		panel_addVenta.add(lblProducto);
		
		JLabel lblCliente = new JLabel("Cliente");
		lblCliente.setForeground(Color.WHITE);
		lblCliente.setBounds(51, 99, 97, 16);
		panel_addVenta.add(lblCliente);
		
		JLabel lblCantidad = new JLabel("Cantidad");
		lblCantidad.setForeground(Color.WHITE);
		lblCantidad.setBounds(51, 128, 97, 16);
		panel_addVenta.add(lblCantidad);
		
		textField_5 = new JTextField();
		textField_5.setBounds(116, 123, 233, 26);
		panel_addVenta.add(textField_5);
		textField_5.setColumns(10);
		textField_5.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				int key = e.getKeyChar();
			    boolean numeros = key >= 48 && key <= 57;    
			    if (!numeros){
			        e.consume();
			    }
			}
		});
		
		
		ventaClientes = new JComboBox();
		ventaClientes.setBounds(119, 95, 230, 27);
		panel_addVenta.add(ventaClientes);
		
		ventaProductos = new JComboBox();
		ventaProductos.setBounds(119, 67, 230, 27);
		panel_addVenta.add(ventaProductos);
		
		JButton boton1_2 = new JButton("Agregar");
		boton1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String cantidad = textField_5.getText();
				int i = ventaClientes.getSelectedIndex();
				String producto = ventaProductos.getSelectedItem().toString();
				try {
					gimnasio.agregarVentasProductos(gimnasio.getClientes()[i], producto, Integer.parseInt(cantidad));
					gimnasio.getProductos()[i].setActivo(true);
					gimnasio.escribirVentas("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Ventas");
					gimnasio.escribirProductos("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Productos");
					JOptionPane.showMessageDialog(null, "Venta agregada exitosamente");
					textField_5.setText("");
				} catch (EParametrosNoValidos e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
				} catch (ENoEncontrado e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
				} catch (IOException e) {
					JOptionPane.showMessageDialog(null, "Error de Ficheros");
				}
			}
		});
		boton1_2.setForeground(Color.BLUE);
		boton1_2.setBounds(269, 161, 80, 20);
		panel_addVenta.add(boton1_2);
		
		//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++\\
				//AQUI EMPIEZA LOS MODIFICAR\\
		
				// Modificar Empleado
				
				JPanel panel_modificarEmpleado = new JPanel();
				tabbedPane.addTab("modEmpleado", null, panel_modificarEmpleado, null);
				panel_modificarEmpleado.setBackground(new Color(30, 144, 255));
				panel_modificarEmpleado.setLayout(null);
				
				JButton btnNewButton_3_1_1_2 = new JButton("Volver");
				btnNewButton_3_1_1_2.addMouseListener(new MouseAdapter() {
					
					public void mouseClicked(MouseEvent e) {
							textField_9.setText("");
							textField_10.setText("");
							textField_20.setText("");
							Tipo.setText("");
							tabbedPane.setSelectedIndex(1);
							frame.setBounds(0, 0, 1280, 720);
					}
					
				});
				btnNewButton_3_1_1_2.setForeground(Color.BLUE);
				btnNewButton_3_1_1_2.setFont(new Font("Tahoma", Font.BOLD, 11));
				btnNewButton_3_1_1_2.setBackground(new Color(135, 206, 235));
				btnNewButton_3_1_1_2.setBounds(22, 30, 89, 23);
				panel_modificarEmpleado.add(btnNewButton_3_1_1_2);
				
				JLabel lblModificarEmpleado = new JLabel("Modificar o Eliminar Empleado");
				lblModificarEmpleado.setForeground(Color.WHITE);
				lblModificarEmpleado.setBounds(136, 29, 200, 20);
				panel_modificarEmpleado.add(lblModificarEmpleado);
				
				JLabel t4_2 = new JLabel("Telefono ");
				t4_2.setForeground(Color.WHITE);
				t4_2.setBounds(42, 115, 180, 20);
				panel_modificarEmpleado.add(t4_2);
				
				JLabel lblSueldo2 = new JLabel("Sueldo");
				lblSueldo2.setForeground(Color.WHITE);
				lblSueldo2.setBounds(42, 164, 180, 20);
				panel_modificarEmpleado.add(lblSueldo2);
				
				JLabel lblTipoDeEmpleado2 = new JLabel("Tipo");
				lblTipoDeEmpleado2.setForeground(Color.WHITE);
				lblTipoDeEmpleado2.setBounds(42, 208, 65, 20);
				panel_modificarEmpleado.add(lblTipoDeEmpleado2);
			
				textField_9 = new JTextField();
				textField_9.setBounds(103, 74, 180, 20);
				panel_modificarEmpleado.add(textField_9);
				textField_9.addKeyListener(new KeyAdapter() {
					@Override
					public void keyTyped(KeyEvent e) {
						
						int key = e.getKeyChar();
					    boolean mayusculas = key >= 65 && key <= 90;
					    boolean minusculas = key >= 97 && key <= 122;
					    boolean espacio = key == 32;
					            
					     if (!(minusculas || mayusculas || espacio))
					    {
					        e.consume();
					    }
						
					}
				});
				
				textField_10 = new JTextField();
				textField_10.setBounds(103, 115, 180, 20);
				panel_modificarEmpleado.add(textField_10);
				textField_10.addKeyListener(new KeyAdapter() {
					@Override
					public void keyTyped(KeyEvent e) {
						int key = e.getKeyChar();
					    boolean numeros = key >= 48 && key <= 57;    
					    if (!numeros){
					        e.consume();
					    }
					    if (textField_10.getText().trim().length() == 10) {
					        e.consume();
					    } 
					}
				});
				
				
				textField_20 = new JTextField();
				textField_20.setBounds(103, 164, 180, 20);
				panel_modificarEmpleado.add(textField_20);
				textField_20.addKeyListener(new KeyAdapter() {
					@Override
					public void keyTyped(KeyEvent e) {
						int key = e.getKeyChar();
					    boolean numeros = key >= 48 && key <= 57;    
					    if (!numeros){
					        e.consume();
					    }
					}
				});
				
				
				JLabel t4_2_1 = new JLabel("Nombre");
				t4_2_1.setForeground(Color.WHITE);
				t4_2_1.setBounds(42, 74, 108, 20);
				panel_modificarEmpleado.add(t4_2_1);
				
				btnNewButton.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					if(e.getSource() == btnNewButton){
						tabbedPane.setSelectedIndex(2);
						frame.setBounds(0, 0, 500, 720);
					}
				}
			});
				JButton boton1_1_2 = new JButton("Modificar");
				boton1_1_2.setForeground(Color.BLUE);
				boton1_1_2.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int i = gimnasio.buscarEmpleado(textField_9.getText());
						if(i != -1) {
							String telefono,sueldo;
							String opcion;
							telefono = textField_10.getText();
							sueldo = textField_20.getText(); 
								try {
									JOptionPane.showMessageDialog(null, "Empleado modificado exitosamente");
									gimnasio.modificarSueldoEmpleado(gimnasio.getEmpleados()[i].getNombre(),  Double.parseDouble(sueldo));
									gimnasio.getEmpleados()[i].setTelefono(telefono);
									gimnasio.escribirEmpleados("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Empleados");
									textField_9.setText("");
									textField_10.setText("");
									textField_20.setText("");
								} catch (NumberFormatException e1) {
									JOptionPane.showMessageDialog(null, "Error de Formato de Numeros");
								} catch (IOException e1) {
									JOptionPane.showMessageDialog(null, "Error de Ficheros");
								} catch (ENoEncontrado e1) {
									JOptionPane.showMessageDialog(null, e1.getMessage());
								}
						} else {
							JOptionPane.showMessageDialog(null, "No se logro modificar");
						}
					}
				});
				boton1_1_2.setBounds(103, 255, 80, 20);
				panel_modificarEmpleado.add(boton1_1_2);
				
				JButton boton1_1_2_1_1 = new JButton("Buscar");
				boton1_1_2_1_1.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int i = gimnasio.buscarEmpleado(textField_9.getText());
						if(i != -1) {
							if (gimnasio.getEmpleados()[i] instanceof Entrenador) {
								Tipo.setText("Entrenador");
							} else {
								Tipo.setText("Recepcionista");
							}
							textField_10.setText(gimnasio.getEmpleados()[i].getTelefono());
							textField_20.setText(String.valueOf(gimnasio.getEmpleados()[i].getSueldo()));
							JOptionPane.showMessageDialog(null, "Se encontro el empleado");
						} else {
							JOptionPane.showMessageDialog(null, "El empleado no existe o no está activo");
						}
					}
				});
				boton1_1_2_1_1.setForeground(Color.BLUE);
				boton1_1_2_1_1.setBounds(293, 74, 80, 20);
				panel_modificarEmpleado.add(boton1_1_2_1_1);
				
				JButton boton1_1_2_1 = new JButton("Eliminar");
				boton1_1_2_1.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
							int i = gimnasio.buscarEmpleado(textField_9.getText());
							try {
									gimnasio.getEmpleados()[i].setActivo(false);
									gimnasio.escribirEmpleados("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Empleados");
									JOptionPane.showMessageDialog(null, "Empleado eliminado correctamente, verificar Rutinas");
									textField_9.setText("");
									textField_10.setText("");
									textField_20.setText("");
							} catch (IOException e1) {
								JOptionPane.showMessageDialog(null, "Error de Ficheros");
							}
							
					}
				});
				boton1_1_2_1.setForeground(Color.BLUE);
				boton1_1_2_1.setBounds(203, 255, 80, 20);
				panel_modificarEmpleado.add(boton1_1_2_1);
				
				JButton boton1_1_2_1_2 = new JButton("Activar");
				boton1_1_2_1_2.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent arg0) {
						int i = gimnasio.buscarEmpleado(textField_9.getText());
						try {
							textField_9.setText("");
							textField_10.setText("");
							textField_20.setText("");
							gimnasio.getEmpleados()[i].setActivo(true);
							gimnasio.escribirEmpleados("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Empleados");
							JOptionPane.showMessageDialog(null, "Empleado activado correctamente");
						} catch (IOException e) {
							// TODO Auto-generated catch block
							JOptionPane.showMessageDialog(null, "Error de Ficheros");
						}
					}
				});
				boton1_1_2_1_2.setForeground(Color.BLUE);
				boton1_1_2_1_2.setBounds(149, 286, 80, 20);
				panel_modificarEmpleado.add(boton1_1_2_1_2);
				
				Tipo = new JLabel("");
				Tipo.setForeground(Color.WHITE);
				Tipo.setBounds(103, 210, 137, 20);
				panel_modificarEmpleado.add(Tipo);
				
				// Modificar Cliente
				
				JPanel panel_modificarCliente = new JPanel();
				tabbedPane.addTab("modCliente", null, panel_modificarCliente, null);
				panel_modificarCliente.setBackground(new Color(30, 144, 255));
				panel_modificarCliente.setLayout(null);
				
				JButton btnNewButton_3_1_1_2_1 = new JButton("Volver");
				btnNewButton_3_1_1_2_1.setForeground(Color.BLUE);
				btnNewButton_3_1_1_2_1.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						textField_21.setText("");
						textField_22.setText("");
						textField_23.setText("");
						tabbedPane.setSelectedIndex(1);
						frame.setBounds(0, 0, 1280, 720);
					}
				});
				btnNewButton_3_1_1_2_1.setFont(new Font("Tahoma", Font.BOLD, 11));
				btnNewButton_3_1_1_2_1.setBackground(new Color(135, 206, 235));
				btnNewButton_3_1_1_2_1.setBounds(22, 30, 89, 23);
				panel_modificarCliente.add(btnNewButton_3_1_1_2_1);
				
				JLabel lblModificarCliente = new JLabel("Modificar o Eliminar Cliente");
				lblModificarCliente.setForeground(Color.WHITE);
				lblModificarCliente.setBounds(136, 29, 200, 20);
				panel_modificarCliente.add(lblModificarCliente);
				
				JLabel t4_3 = new JLabel("Telefono ");
				t4_3.setForeground(Color.WHITE);
				t4_3.setBounds(42, 115, 180, 20);
				panel_modificarCliente.add(t4_3);
				
				JLabel lblDireccion = new JLabel("Direccion");
				lblDireccion.setForeground(Color.WHITE);
				lblDireccion.setBounds(42, 164, 180, 20);
				panel_modificarCliente.add(lblDireccion);
				
				JLabel lblTipoDeMembresia = new JLabel("Membresia");
				lblTipoDeMembresia.setFont(new Font("Lucida Grande", Font.PLAIN, 13));
				lblTipoDeMembresia.setForeground(Color.WHITE);
				lblTipoDeMembresia.setBounds(42, 207, 180, 20);
				panel_modificarCliente.add(lblTipoDeMembresia);
				
				JComboBox escogerTipoDeMembresia = new JComboBox();
				escogerTipoDeMembresia.setModel(new DefaultComboBoxModel(new String[] {"Estandar", "Plus"}));
				escogerTipoDeMembresia.setBounds(116, 207, 180, 22);
				panel_modificarCliente.add(escogerTipoDeMembresia);
				
				JLabel t4_2_2 = new JLabel("Cedula");
				t4_2_2.setForeground(Color.WHITE);
				t4_2_2.setBounds(42, 74, 108, 20);
				panel_modificarCliente.add(t4_2_2);
				
				textField_21 = new JTextField();
				textField_21.setBounds(116, 74, 180, 20);
				panel_modificarCliente.add(textField_21);
				textField_21.addKeyListener(new KeyAdapter() {
					@Override
					public void keyTyped(KeyEvent e) {
						int key = e.getKeyChar();
					    boolean numeros = key >= 48 && key <= 57;    
					    if (!numeros){
					        e.consume();
					    }
					    if (textField_21.getText().trim().length() == 10) {
					        e.consume();
					    } 
					}
				});
				
				
				textField_22 = new JTextField();
				textField_22.setBounds(115, 115, 181, 20);
				panel_modificarCliente.add(textField_22);
				textField_22.addKeyListener(new KeyAdapter() {
					@Override
					public void keyTyped(KeyEvent e) {
						int key = e.getKeyChar();
					    boolean numeros = key >= 48 && key <= 57;    
					    if (!numeros){
					        e.consume();
					    }
					    if (textField_22.getText().trim().length() == 10) {
					        e.consume();
					    } 
					}
				});
				
				
				textField_23 = new JTextField();
				textField_23.setBounds(115, 164, 181, 20);
				panel_modificarCliente.add(textField_23);
				
				
				JButton boton1_1_2_2 = new JButton("Modificar");
				boton1_1_2_2.setForeground(Color.BLUE);
				boton1_1_2_2.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int i = gimnasio.buscarCliente(textField_21.getText());
						if(i != -1) {
							String telefono,direccion, opcion;
							opcion = escogerTipoDeMembresia.getSelectedItem().toString();
							telefono = textField_22.getText();
							direccion = textField_23.getText();
							if(opcion.equals("Estandar")) {
								try {
									gimnasio.modificarMembresiaCliente(textField_21.getText(), gimnasio.getMembresias()[0]);
									gimnasio.getClientes()[i].setTelefono(telefono);
									gimnasio.getClientes()[i].setDireccion(direccion);
									gimnasio.escribirClientes("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Clientes");
									JOptionPane.showMessageDialog(null, "Cliente modificado exitosamente");
									textField_21.setText("");
									textField_22.setText("");
									textField_23.setText("");
								} catch (NumberFormatException e1) {
									// TODO Auto-generated catch block
									JOptionPane.showMessageDialog(null, "Error de Formato de Numero");
								} catch (IOException e1) {
									JOptionPane.showMessageDialog(null, "Error de Ficheros");
								} catch (ENoEncontrado e1) {
									// TODO Auto-generated catch block
									JOptionPane.showMessageDialog(null, e1.getMessage());
								}
							}else if(opcion.equals("Plus")){
								try {
									gimnasio.modificarMembresiaCliente(textField_21.getText(), gimnasio.getMembresias()[1]);
									gimnasio.getClientes()[i].setTelefono(telefono);
									gimnasio.getClientes()[i].setDireccion(direccion);
									gimnasio.escribirClientes("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Clientes");
									JOptionPane.showMessageDialog(null, "Cliente modificado exitosamente");
									textField_21.setText("");
									textField_22.setText("");
									textField_23.setText("");
								} catch (NumberFormatException e1) {
									// TODO Auto-generated catch block
									JOptionPane.showMessageDialog(null, "Error de Formato de Numero");
								} catch (IOException e1) {
									JOptionPane.showMessageDialog(null, "Error de Ficheros");
								} catch (ENoEncontrado e1) {
									// TODO Auto-generated catch block
									JOptionPane.showMessageDialog(null, e1.getMessage());
								}
							}
						}else {
							JOptionPane.showMessageDialog(null, "No se logro modificar");
						}
					}
				});
				boton1_1_2_2.setBounds(103, 255, 80, 20);
				panel_modificarCliente.add(boton1_1_2_2);
				
				JButton boton1_1_2_1_1_1 = new JButton("Buscar");
				boton1_1_2_1_1_1.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						int i = gimnasio.buscarCliente(textField_21.getText());
						if(i != -1) {
							textField_22.setText(gimnasio.getClientes()[i].getTelefono());
							textField_23.setText(gimnasio.getClientes()[i].getDireccion());
							JOptionPane.showMessageDialog(null, "Usuario Encontrado");
						}else {
							JOptionPane.showMessageDialog(null, "No se encontro el usuario");
						}
					}
				});
				boton1_1_2_1_1_1.setForeground(Color.BLUE);
				boton1_1_2_1_1_1.setBounds(303, 75, 80, 20);
				panel_modificarCliente.add(boton1_1_2_1_1_1);tabbedPane.addTab("modificarCliente", null, panel_modificarCliente, null);
				panel_modificarCliente.setBackground(new Color(30, 144, 255));
				tabbedPane.addTab("modificarCliente", null, panel_modificarCliente, null);
				panel_modificarCliente.setLayout(null);
				
				JButton boton1_1_2_2_2 = new JButton("Eliminar");
				boton1_1_2_2_2.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						int i = gimnasio.buscarCliente(textField_21.getText());
						try {
							textField_21.setText("");
							textField_22.setText("");
							textField_23.setText("");
							gimnasio.getClientes()[i].setActivo(false);
							JOptionPane.showMessageDialog(null, "El cliente se elimino correctamente");
							gimnasio.escribirClientes("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Clientes");
						} catch (IOException e1) {
							JOptionPane.showMessageDialog(null, "Error de Ficheros");
						}
					}
				});
				boton1_1_2_2_2.setForeground(Color.BLUE);
				boton1_1_2_2_2.setBounds(204, 255, 80, 20);
				panel_modificarCliente.add(boton1_1_2_2_2);
				
				JButton boton1_1_2_2_2_1 = new JButton("Activar");
				boton1_1_2_2_2_1.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						int i = gimnasio.buscarCliente(textField_21.getText());
						try {
							textField_21.setText("");
							textField_22.setText("");
							textField_23.setText("");
							JOptionPane.showMessageDialog(null, "Cliente activado correctamente");
							gimnasio.getClientes()[i].setActivo(true);
							gimnasio.escribirClientes("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Clientes");
						} catch (IOException e1) {
							// TODO Auto-generated catch block
							JOptionPane.showMessageDialog(null, "Error de Ficheros");
						}
					}
				});
				boton1_1_2_2_2_1.setForeground(Color.BLUE);
				boton1_1_2_2_2_1.setBounds(148, 287, 80, 20);
				panel_modificarCliente.add(boton1_1_2_2_2_1);
				
				// Informacion
				
				JPanel panelInfo = new JPanel();
				tabbedPane.addTab("Informacion", null, panelInfo, null);
				panelInfo.setBackground(new Color(30, 144, 255));
				panelInfo.setLayout(null);
				
				JLabel lblNewLabel_5 = new JLabel("CLIENTES");
				lblNewLabel_5.setBounds(63, 50, 89, 16);
				lblNewLabel_5.setFont(new Font("Lucida Grande", Font.PLAIN, 18));
				lblNewLabel_5.setForeground(Color.WHITE);
				panelInfo.add(lblNewLabel_5);
				
				JLabel lblNewLabel_5_1 = new JLabel("VENTAS");
				lblNewLabel_5_1.setBounds(830, 50, 89, 16);
				lblNewLabel_5_1.setForeground(Color.WHITE);
				lblNewLabel_5_1.setFont(new Font("Lucida Grande", Font.PLAIN, 18));
				panelInfo.add(lblNewLabel_5_1);
				
				JLabel lblNewLabel_5_1_1 = new JLabel("PRODUCTOS");
				lblNewLabel_5_1_1.setBounds(440, 50, 127, 16);
				lblNewLabel_5_1_1.setForeground(Color.WHITE);
				lblNewLabel_5_1_1.setFont(new Font("Lucida Grande", Font.PLAIN, 18));
				panelInfo.add(lblNewLabel_5_1_1);
				
				JLabel lblNewLabel_5_2 = new JLabel("EMPLEADOS");
				lblNewLabel_5_2.setBounds(63, 324, 120, 16);
				lblNewLabel_5_2.setForeground(Color.WHITE);
				lblNewLabel_5_2.setFont(new Font("Lucida Grande", Font.PLAIN, 18));
				panelInfo.add(lblNewLabel_5_2);
				
				JLabel lblNewLabel_5_1_1_1 = new JLabel("RUTINAS");
				lblNewLabel_5_1_1_1.setBounds(440, 324, 127, 16);
				lblNewLabel_5_1_1_1.setForeground(Color.WHITE);
				lblNewLabel_5_1_1_1.setFont(new Font("Lucida Grande", Font.PLAIN, 18));
				panelInfo.add(lblNewLabel_5_1_1_1);
				
				JScrollPane scrollPane_Clientes = new JScrollPane();
				scrollPane_Clientes.setBounds(63, 78, 350, 221);
				panelInfo.add(scrollPane_Clientes);
				
				tablaClientes = new JTable();
				scrollPane_Clientes.setViewportView(tablaClientes);
				tablaClientes.setModel(new DefaultTableModel(
						new Object[][] {	
						},
						new String[] {
								"CEDULA", "NOMBRE", "MEMBRESIA", "ACTIVO"
						}
				));
				
				JButton bCliente = new JButton("Mostrar");
				bCliente.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						DefaultTableModel model = (DefaultTableModel) tablaClientes.getModel();
						model.setRowCount(0);
						for (int i = 0; i < gimnasio.getClientes().length; i++) {
							Object[] fila = {gimnasio.getClientes()[i].getCedula(), gimnasio.getClientes()[i].getNombre(), 
									gimnasio.getClientes()[i].getMembresia().getNombre(), gimnasio.getClientes()[i].isActivo()};
							model.addRow(fila);
						}
						tablaClientes.setModel(model);
					}
				});
				bCliente.setForeground(Color.BLUE);
				bCliente.setBounds(296, 47, 117, 29);
				panelInfo.add(bCliente);
				
				JScrollPane scrollPane_Productos = new JScrollPane();
				scrollPane_Productos.setBounds(440, 78, 350, 221);
				panelInfo.add(scrollPane_Productos);
				
				tablaProductos = new JTable();
				scrollPane_Productos.setViewportView(tablaProductos);
				tablaProductos.setModel(new DefaultTableModel(
						new Object[][] {	
						},
						new String[] {
								"NOMBRE", "PRECIO", "CANTIDAD", "ACTIVO"
						}
				));
				
				JButton bProductos = new JButton("Mostrar");
				bProductos.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						DefaultTableModel model = (DefaultTableModel) tablaProductos.getModel();
						model.setRowCount(0);
						for (int i = 0; i < gimnasio.getProductos().length; i++) {
							Object[] fila = {gimnasio.getProductos()[i].getNombre(), String.valueOf(gimnasio.getProductos()[i].getPrecio())
									, String.valueOf(gimnasio.getProductos()[i].getCantidad()), gimnasio.getProductos()[i].isActivo()};
							model.addRow(fila);
						}
						tablaProductos.setModel(model);
					}
				});
				bProductos.setForeground(Color.BLUE);
				bProductos.setBounds(673, 47, 117, 29);
				panelInfo.add(bProductos);
				
				JScrollPane scrollPane_Empleados = new JScrollPane();
				scrollPane_Empleados.setBounds(63, 352, 350, 221);
				panelInfo.add(scrollPane_Empleados);
				
				tablaEmpleados = new JTable();
				scrollPane_Empleados.setViewportView(tablaEmpleados);
				tablaEmpleados.setModel(new DefaultTableModel(
						new Object[][] {	
						},
						new String[] {
								"CEDULA", "NOMBRE", "TIPO", "ACTIVO"
						}
				));
				JButton bEmpleado = new JButton("Mostrar");
				bEmpleado.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						DefaultTableModel model = (DefaultTableModel) tablaEmpleados.getModel();
						model.setRowCount(0);
						for (int i = 0; i < gimnasio.getEmpleados().length; i++) {
							if (gimnasio.getEmpleados()[i] instanceof Entrenador) {
								Object[] fila = {gimnasio.getEmpleados()[i].getCedula(), gimnasio.getEmpleados()[i].getNombre(),
										"Entrenador", gimnasio.getEmpleados()[i].isActivo()};
								model.addRow(fila);
							} else {
								Object[] fila1 = {gimnasio.getEmpleados()[i].getCedula(), gimnasio.getEmpleados()[i].getNombre(),
								"Recepcionista", gimnasio.getEmpleados()[i].isActivo()};
								model.addRow(fila1);
							}
						}
						tablaEmpleados.setModel(model);
					}
				});
				bEmpleado.setForeground(Color.BLUE);
				bEmpleado.setBounds(296, 321, 117, 29);
				panelInfo.add(bEmpleado);
				
				JScrollPane scrollPane_Rutinas = new JScrollPane();
				scrollPane_Rutinas.setBounds(440, 352, 350, 221);
				panelInfo.add(scrollPane_Rutinas);
				
				tablaRutinas = new JTable();
				scrollPane_Rutinas.setViewportView(tablaRutinas);
				tablaRutinas.setModel(new DefaultTableModel(
						new Object[][] {	
						},
						new String[] {
								"NOMBRE", "ENT", "DIA", "CUPO", "ACTIVO"
						}
				));
				JButton bRutinas = new JButton("Mostrar");
				bRutinas.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						DefaultTableModel model = (DefaultTableModel) tablaRutinas.getModel();
						model.setRowCount(0);
						for (int i = 0; i < gimnasio.getRutinas().length; i++) {
							Object[] fila = {gimnasio.getRutinas()[i].getNombre(), gimnasio.getRutinas()[i].getEntrenador().getNombre(),
									gimnasio.getRutinas()[i].retornoDia(gimnasio.getRutinas()[i].getFecha()),
									 String.valueOf(gimnasio.getRutinas()[i].getCupo()), gimnasio.getRutinas()[i].isActivo()};
							model.addRow(fila);
						}
						tablaRutinas.setModel(model);
					}
				});
				bRutinas.setForeground(Color.BLUE);
				bRutinas.setBounds(673, 321, 117, 29);
				panelInfo.add(bRutinas);
				
				JScrollPane scrollPane_Ventas = new JScrollPane();
				scrollPane_Ventas.setBounds(830, 78, 350, 221);
				panelInfo.add(scrollPane_Ventas);
				
				tablaVentas = new JTable();
				scrollPane_Ventas.setViewportView(tablaVentas);
				tablaVentas.setModel(new DefaultTableModel(
						new Object[][] {	
						},
						new String[] {
								"CLIENTE", "PRODUCTO", "CANTIDAD", "FECHA"
						}
				));
				JButton bVentas = new JButton("Productos");
				bVentas.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						DefaultTableModel model = (DefaultTableModel) tablaVentas.getModel();
						model.setRowCount(0);
						for (int i = 0; i < gimnasio.getVentas().length; i++) {
							if (gimnasio.getVentas()[i].getProductos() != null) {
								Object[] fila = {gimnasio.getVentas()[i].getCliente().getCedula(), 
										gimnasio.getVentas()[i].getProductos().getNombre(), gimnasio.getVentas()[i].getCantidad(),
										gimnasio.getVentas()[i].getFechaCompra()};
								model.addRow(fila);
							}
						}
						tablaVentas.setModel(model);
					}
				});
				JButton btnMem = new JButton("Membresias");
				btnMem.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						DefaultTableModel model = (DefaultTableModel) tablaVentas.getModel();
						model.setRowCount(0);
						for (int i = 0; i < gimnasio.getVentas().length; i++) {
							if (gimnasio.getVentas()[i].getMembresia() != null) {
								Object[] fila = {gimnasio.getVentas()[i].getCliente().getCedula(), 
										gimnasio.getVentas()[i].getMembresia().getNombre(), "1",
										gimnasio.getVentas()[i].getFechaCompra()};
								model.addRow(fila);
							}
						}
						tablaVentas.setModel(model);
					}
				});
				btnMem.setForeground(Color.BLUE);
				btnMem.setBounds(944, 47, 117, 29);
				panelInfo.add(btnMem);
				
				bVentas.setForeground(Color.BLUE);
				bVentas.setBounds(1063, 47, 117, 29);
				panelInfo.add(bVentas);
				
				JPanel panel_5 = new JPanel();
				panel_5.setBounds(802, 79, 5, 494);
				panelInfo.add(panel_5);
				
				JPanel panel_5_1 = new JPanel();
				panel_5_1.setBounds(423, 79, 5, 494);
				panelInfo.add(panel_5_1);
				
				JLabel lblNewLabel_5_1_2 = new JLabel("MEMBRESIA");
				lblNewLabel_5_1_2.setForeground(Color.WHITE);
				lblNewLabel_5_1_2.setFont(new Font("Lucida Grande", Font.PLAIN, 18));
				lblNewLabel_5_1_2.setBounds(832, 327, 106, 16);
				panelInfo.add(lblNewLabel_5_1_2);
				
				JButton btnVolver = new JButton("Volver");
				btnVolver.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						DefaultTableModel model = (DefaultTableModel) tablaClientes.getModel();
						model.setRowCount(0);
						DefaultTableModel model1 = (DefaultTableModel) tablaProductos.getModel();
						model1.setRowCount(0);
						DefaultTableModel model2 = (DefaultTableModel) tablaVentas.getModel();
						model2.setRowCount(0);
						DefaultTableModel model3 = (DefaultTableModel) tablaRutinas.getModel();
						model3.setRowCount(0);
						DefaultTableModel model4 = (DefaultTableModel) tablaEmpleados.getModel();
						model4.setRowCount(0);
						DefaultTableModel model5 = (DefaultTableModel) tableMembresia.getModel();
						model5.setRowCount(0);
						textField_32.setText("");
						textField_31.setText("");
						textField_30.setText("");
						textField_29.setText("");
						tabbedPane.setSelectedIndex(1);
						frame.setBounds(0, 0, 1280, 720);
					}
				});
				btnVolver.setForeground(Color.BLUE);
				btnVolver.setBounds(6, 6, 117, 29);
				panelInfo.add(btnVolver);
				
				JScrollPane scrollPane_Membresia = new JScrollPane();
				scrollPane_Membresia.setBounds(832, 357, 347, 64);
				panelInfo.add(scrollPane_Membresia);
				
				tableMembresia = new JTable();
				scrollPane_Membresia.setViewportView(tableMembresia);
				tableMembresia.setModel(new DefaultTableModel(
						new Object[][] {
						},
						new String[] {
								"NOMBRE", "PRECIO", "CANTRE", "CANTPRO"
						}
				));
				JButton bMembresia = new JButton("Mostrar");
				bMembresia.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent arg0) {
						DefaultTableModel model = (DefaultTableModel) tableMembresia.getModel();
						model.setRowCount(0);
						
						for (int i = 0; i < gimnasio.getMembresias().length; i++) {
							if (gimnasio.getMembresias()[i] instanceof MembresiaPlus) {
								Object[] fila = {gimnasio.getMembresias()[i].getNombre(), gimnasio.getMembresias()[i].getPrecio(),
										gimnasio.getMembresias()[i].getCantReservas(), ((MembresiaPlus) gimnasio.getMembresias()[i]).getCantServicios()};
								model.addRow(fila);
							} else {
								Object[] fila = {gimnasio.getMembresias()[i].getNombre(), gimnasio.getMembresias()[i].getPrecio(),
										gimnasio.getMembresias()[i].getCantReservas(), "0"};
								model.addRow(fila);
							}
						}		
						tableMembresia.setModel(model);
					}
				});
				bMembresia.setForeground(Color.BLUE);
				bMembresia.setBounds(1063, 321, 117, 29);
				panelInfo.add(bMembresia);
				
				JLabel lblNewLabel_6 = new JLabel("Nombre");
				lblNewLabel_6.setForeground(Color.WHITE);
				lblNewLabel_6.setBounds(833, 433, 61, 16);
				panelInfo.add(lblNewLabel_6);
				
				JLabel lblNewLabel_6_1 = new JLabel("Precio");
				lblNewLabel_6_1.setForeground(Color.WHITE);
				lblNewLabel_6_1.setBounds(831, 460, 61, 16);
				panelInfo.add(lblNewLabel_6_1);
				
				JLabel lblNewLabel_6_2 = new JLabel("Reservas");
				lblNewLabel_6_2.setForeground(Color.WHITE);
				lblNewLabel_6_2.setBounds(830, 488, 61, 16);
				panelInfo.add(lblNewLabel_6_2);
				
				JLabel lblNewLabel_6_3 = new JLabel("Productos");
				lblNewLabel_6_3.setForeground(Color.WHITE);
				lblNewLabel_6_3.setBounds(830, 517, 74, 16);
				panelInfo.add(lblNewLabel_6_3);
				
				textField_29 = new JTextField();
				textField_29.setBounds(902, 455, 195, 26);
				panelInfo.add(textField_29);
				textField_29.setColumns(10);
				textField_29.addKeyListener(new KeyAdapter() {
					@Override
					public void keyTyped(KeyEvent e) {
						int key = e.getKeyChar();
					    boolean numeros = key >= 48 && key <= 57;    
					    if (!numeros){
					        e.consume();
					    }
					}
				});
				
				textField_30 = new JTextField();
				textField_30.setColumns(10);
				textField_30.setBounds(902, 484, 195, 26);
				panelInfo.add(textField_30);
				textField_30.addKeyListener(new KeyAdapter() {
					@Override
					public void keyTyped(KeyEvent e) {
						int key = e.getKeyChar();
					    boolean numeros = key >= 48 && key <= 57;    
					    if (!numeros){
					        e.consume();
					    }
					}
				});
				
				
				textField_31 = new JTextField();
				textField_31.setColumns(10);
				textField_31.setBounds(903, 514, 195, 26);
				panelInfo.add(textField_31);
				textField_31.addKeyListener(new KeyAdapter() {
					@Override
					public void keyTyped(KeyEvent e) {
						int key = e.getKeyChar();
					    boolean numeros = key >= 48 && key <= 57;    
					    if (!numeros){
					        e.consume();
					    }
					}
				});
				
				textField_32 = new JTextField();
				textField_32.setColumns(10);
				textField_32.setBounds(902, 428, 195, 26);
				panelInfo.add(textField_32);
				
				JButton btnModificarMembresia = new JButton("Modificar Membresia");
				btnModificarMembresia.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						int i = gimnasio.buscarMembresia(textField_32.getText());
						if (i != -1) {
							if (gimnasio.getMembresias()[i] instanceof MembresiaPlus) {
								gimnasio.getMembresias()[i].setPrecio(Double.parseDouble(textField_29.getText()));
								gimnasio.getMembresias()[i].setCantReservas(Integer.parseInt(textField_30.getText()));
								((MembresiaPlus) gimnasio.getMembresias()[i]).setCantServicios(Integer.parseInt(textField_31.getText()));
								try {
									gimnasio.escribirMembresias("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Membresias");
								} catch (IOException e1) {
									// TODO Auto-generated catch block
									e1.getLocalizedMessage();
								}
							} else {
								gimnasio.getMembresias()[i].setPrecio(Double.parseDouble(textField_29.getText()));
								gimnasio.getMembresias()[i].setCantReservas(Integer.parseInt(textField_30.getText()));
								try {
									gimnasio.escribirMembresias("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Membresias");
								} catch (IOException e1) {
									// TODO Auto-generated catch block
									JOptionPane.showMessageDialog(null, "Error de Ficheros");
								}
							}
							textField_32.setText("");
							textField_31.setText("");
							textField_30.setText("");
							textField_29.setText("");
							JOptionPane.showMessageDialog(null, "Se Modificó la membresia");
						} else {
							JOptionPane.showMessageDialog(null, "No se Modificó la membresia");
						}
					}
				});
				btnModificarMembresia.setForeground(Color.BLUE);
				btnModificarMembresia.setBounds(913, 544, 160, 29);
				panelInfo.add(btnModificarMembresia);
				
				JButton btnBuscar = new JButton("Buscar");
				btnBuscar.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent arg0) {
						int i = gimnasio.buscarMembresia(textField_32.getText());
						if (i != -1) {
							if (gimnasio.getMembresias()[i] instanceof MembresiaPlus) {
								textField_29.setText(String.valueOf(gimnasio.getMembresias()[i].getPrecio()));
								textField_31.setText(String.valueOf(((MembresiaPlus) gimnasio.getMembresias()[i]).getCantServicios()));
								textField_30.setText(String.valueOf(gimnasio.getMembresias()[i].getCantReservas()));
							} else {
								textField_29.setText(String.valueOf(gimnasio.getMembresias()[i].getPrecio()));
								textField_31.setText("0");
								textField_30.setText(String.valueOf(gimnasio.getMembresias()[i].getCantReservas()));
							}
							JOptionPane.showMessageDialog(null, "Se encontro la membresia");
						} else {
							JOptionPane.showMessageDialog(null, "No se encontro la membresia");
						}
					}
				});
				btnBuscar.setForeground(Color.BLUE);
				btnBuscar.setBounds(1109, 428, 71, 29);
				panelInfo.add(btnBuscar);
				
				// Modificar Rutinas
				
				JPanel panel_modificarRutinas = new JPanel();
				tabbedPane.addTab("modRutinas", null, panel_modificarRutinas, null);
				panel_modificarRutinas.setBackground(new Color(30, 144, 255));
				panel_modificarRutinas.setLayout(null);
				
				JButton btnNewButton_3_1_1_2_1_1 = new JButton("Volver");
				btnNewButton_3_1_1_2_1_1.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent arg0) {
						textField_24.setText("");
						textField_27.setText("");
						EntrenadorRutinas2.removeAllItems();
						dia_1.setText("");
						tabbedPane.setSelectedIndex(1);
						frame.setBounds(0, 0, 1280, 720);
					}
				});
				btnNewButton_3_1_1_2_1_1.setForeground(Color.BLUE);
				btnNewButton_3_1_1_2_1_1.setFont(new Font("Tahoma", Font.BOLD, 11));
				btnNewButton_3_1_1_2_1_1.setBackground(new Color(135, 206, 235));
				btnNewButton_3_1_1_2_1_1.setBounds(20, 18, 89, 23);
				panel_modificarRutinas.add(btnNewButton_3_1_1_2_1_1);
				
				JLabel lblModificarOEliminar = new JLabel("Modificar o Eliminar Rutina");
				lblModificarOEliminar.setForeground(Color.WHITE);
				lblModificarOEliminar.setBounds(143, 19, 200, 20);
				panel_modificarRutinas.add(lblModificarOEliminar);
				
				JLabel t4_2_2_1 = new JLabel("Rutina");
				t4_2_2_1.setForeground(Color.WHITE);
				t4_2_2_1.setBounds(38, 70, 108, 20);
				panel_modificarRutinas.add(t4_2_2_1);
				
				textField_24 = new JTextField();
				textField_24.setBounds(118, 70, 180, 20);
				panel_modificarRutinas.add(textField_24);
				
				JButton boton1_1_2_1_1_1_1 = new JButton("Buscar");
				boton1_1_2_1_1_1_1.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int i = gimnasio.buscarRutina(textField_24.getText());
						if(i != -1) {
							dia_1_1.setText(gimnasio.getRutinas()[i].getEntrenador().getNombre());
							dia_1.setText(String.valueOf(gimnasio.getRutinas()[i].retornoDia(gimnasio.getRutinas()[i].getFecha())));
							textField_27.setText(String.valueOf(gimnasio.getRutinas()[i].getCupo()));
							JOptionPane.showMessageDialog(null, "Se encontro la rutina");
						}else {
							JOptionPane.showMessageDialog(null, "La rutina no existe");
						}
					}
				});
				boton1_1_2_1_1_1_1.setForeground(Color.BLUE);
				boton1_1_2_1_1_1_1.setBounds(307, 70, 80, 20);
				panel_modificarRutinas.add(boton1_1_2_1_1_1_1);
				
				textField_27 = new JTextField();
				textField_27.setBounds(118, 177, 180, 20);
				panel_modificarRutinas.add(textField_27);
				textField_27.addKeyListener(new KeyAdapter() {
					@Override
					public void keyTyped(KeyEvent e) {
						int key = e.getKeyChar();
					    boolean numeros = key >= 48 && key <= 57;    
					    if (!numeros){
					        e.consume();
					    }
					}
				});
				
				
				JLabel t4_2_2_1_1 = new JLabel("Cupo");
				t4_2_2_1_1.setForeground(Color.WHITE);
				t4_2_2_1_1.setBounds(38, 177, 108, 20);
				panel_modificarRutinas.add(t4_2_2_1_1);
				
				JLabel t4_2_2_1_2 = new JLabel("Dia");
				t4_2_2_1_2.setForeground(Color.WHITE);
				t4_2_2_1_2.setBounds(38, 141, 108, 20);
				panel_modificarRutinas.add(t4_2_2_1_2);
				
				JLabel t4_2_2_1_3 = new JLabel("Entrenador");
				t4_2_2_1_3.setForeground(Color.WHITE);
				t4_2_2_1_3.setBounds(38, 106, 108, 20);
				panel_modificarRutinas.add(t4_2_2_1_3);
				
				JButton boton1_1_2_2_1 = new JButton("Modificar");
				boton1_1_2_2_1.setForeground(Color.BLUE);
				boton1_1_2_2_1.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int i = gimnasio.buscarRutina(textField_24.getText());
						if(i != -1) {
							String cupo;
							String dia = FechasRutinas1.getSelectedItem().toString();
							int j = EntrenadorRutinas2.getSelectedIndex();
							cupo = textField_27.getText();
							try {
								gimnasio.getRutinas()[i].setCupo(Integer.parseInt(cupo));
								gimnasio.getRutinas()[i].setEntrenador(gimnasio.retornoEntrenadores()[j]);
								if (dia.equals("Monday"))
									gimnasio.getRutinas()[i].setFecha(gimnasio.agregarFechas(26, DayOfWeek.MONDAY));
								else if (dia.equals("Tuesday"))
									gimnasio.getRutinas()[i].setFecha(gimnasio.agregarFechas(26, DayOfWeek.TUESDAY));
								else if (dia.equals("Wednesday"))
									gimnasio.getRutinas()[i].setFecha(gimnasio.agregarFechas(26, DayOfWeek.WEDNESDAY));
								else if (dia.equals("Thursday"))
									gimnasio.getRutinas()[i].setFecha(gimnasio.agregarFechas(26, DayOfWeek.THURSDAY));
								else if (dia.equals("Friday"))
									gimnasio.getRutinas()[i].setFecha(gimnasio.agregarFechas(26, DayOfWeek.FRIDAY));
								else if (dia.equals("Saturday"))
									gimnasio.getRutinas()[i].setFecha(gimnasio.agregarFechas(26, DayOfWeek.SATURDAY));
								else if (dia.equals("Sunday"))
									gimnasio.getRutinas()[i].setFecha(gimnasio.agregarFechas(26, DayOfWeek.SUNDAY));
								JOptionPane.showMessageDialog(null, "Rutina modificada exitosamente");
								gimnasio.escribirRutinas("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Rutinas");
								textField_24.setText("");
								textField_27.setText("");
								dia_1.setText("");
							} catch (NumberFormatException e1) {
								// TODO Auto-generated catch block
								JOptionPane.showMessageDialog(null, "Error en Formato de Numeros");
							} catch (ENoEncontrado e1) {
								// TODO Auto-generated catch block
								JOptionPane.showMessageDialog(null, e1.getMessage());
							} catch (IOException e1) {
								JOptionPane.showMessageDialog(null, "Error de Ficheros");
							}
							
						}else {
							JOptionPane.showMessageDialog(null, "No se logro modificar");
						}
					}
				});
				boton1_1_2_2_1.setBounds(118, 216, 80, 20);
				panel_modificarRutinas.add(boton1_1_2_2_1);
				
				JButton boton1_1_2_2_1_1 = new JButton("Eliminar");
				boton1_1_2_2_1_1.setForeground(Color.BLUE);
				boton1_1_2_2_1_1.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int i = gimnasio.buscarRutina(textField_24.getText()); 
						if(i != -1) { 
							gimnasio.getRutinas()[i].setActivo(false);
							JOptionPane.showMessageDialog(null, "Rutina eliminada correctamente");
							textField_24.setText("");
							textField_27.setText("");
							dia_1.setText("");
							
						}else{
								JOptionPane.showMessageDialog(null, "No se pudo eliminar"); 
						}
					}
				});
				boton1_1_2_2_1_1.setBounds(218, 216, 80, 20);
				panel_modificarRutinas.add(boton1_1_2_2_1_1);
				
				EntrenadorRutinas2 = new JComboBox();
				EntrenadorRutinas2.setBounds(118, 102, 180, 27);
				panel_modificarRutinas.add(EntrenadorRutinas2);
				
				FechasRutinas1 = new JComboBox();
				FechasRutinas1.setBounds(118, 138, 180, 27);
				panel_modificarRutinas.add(FechasRutinas1);
				FechasRutinas1.setModel(new DefaultComboBoxModel(new String[] {"Monday", "Tuesday", "Wednesday", "Thursday"
						, "Friday", "Saturday", "Sunday"}));				
				
				dia_1 = new JLabel("");
				dia_1.setForeground(Color.WHITE);
				dia_1.setBounds(307, 141, 108, 20);
				panel_modificarRutinas.add(dia_1);
				
				JButton boton1_1_2_2_1_1_1 = new JButton("Activar");
				boton1_1_2_2_1_1_1.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						int i = gimnasio.buscarRutina(textField_24.getText());
						try {
							textField_24.setText("");
							textField_27.setText("");
							dia_1.setText("");
							JOptionPane.showMessageDialog(null, "Rutina activada correctamente");
							gimnasio.getRutinas()[i].setActivo(true);
							gimnasio.escribirRutinas("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Rutinas");
						} catch (IOException e1) {
							// TODO Auto-generated catch block
							JOptionPane.showMessageDialog(null, "Error de Ficheros");
						}
					}
				});
				boton1_1_2_2_1_1_1.setForeground(Color.BLUE);
				boton1_1_2_2_1_1_1.setBounds(161, 248, 80, 20);
				panel_modificarRutinas.add(boton1_1_2_2_1_1_1);
				
				dia_1_1 = new JLabel("");
				dia_1_1.setForeground(Color.WHITE);
				dia_1_1.setBounds(307, 108, 108, 20);
				panel_modificarRutinas.add(dia_1_1);
				
				// Modificar Productos
				
				JPanel panel_modificarProductos = new JPanel();
				panel_modificarProductos.setBackground(new Color(30, 144, 255));
				tabbedPane.addTab("modProductos", null, panel_modificarProductos, null);
				panel_modificarProductos.setLayout(null);
				
				JButton btnNewButton_3_1_1_2_1_1_1 = new JButton("Volver");
				btnNewButton_3_1_1_2_1_1_1.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent arg0) {
						textField_25.setText("");
						textField_26.setText("");
						textField_28.setText("");
						tabbedPane.setSelectedIndex(1);
						frame.setBounds(0, 0, 1280, 720);
					}
				});
				btnNewButton_3_1_1_2_1_1_1.setForeground(Color.BLUE);
				btnNewButton_3_1_1_2_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 11));
				btnNewButton_3_1_1_2_1_1_1.setBackground(new Color(135, 206, 235));
				btnNewButton_3_1_1_2_1_1_1.setBounds(21, 18, 89, 23);
				panel_modificarProductos.add(btnNewButton_3_1_1_2_1_1_1);
				
				JLabel lblModificarOEliminar_2 = new JLabel("Modificar o Eliminar Producto");
				lblModificarOEliminar_2.setForeground(Color.WHITE);
				lblModificarOEliminar_2.setBounds(145, 19, 200, 20);
				panel_modificarProductos.add(lblModificarOEliminar_2);
				
				JLabel t4_2_2_1_4 = new JLabel("Nombre");
				t4_2_2_1_4.setForeground(Color.WHITE);
				t4_2_2_1_4.setBounds(45, 77, 108, 20);
				panel_modificarProductos.add(t4_2_2_1_4);
				
				textField_25 = new JTextField();
				textField_25.setBounds(128, 77, 180, 20);
				panel_modificarProductos.add(textField_25);
				
				textField_26 = new JTextField();
				textField_26.setBounds(128, 113, 180, 20);
				panel_modificarProductos.add(textField_26);
				textField_26.addKeyListener(new KeyAdapter() {
					@Override
					public void keyTyped(KeyEvent e) {
						int key = e.getKeyChar();
					    boolean numeros = key >= 48 && key <= 57;    
					    if (!numeros){
					        e.consume();
					    }
					}
				});
				
				
				textField_28 = new JTextField();
				textField_28.setBounds(128, 152, 180, 20);
				panel_modificarProductos.add(textField_28);
				textField_28.addKeyListener(new KeyAdapter() {
					@Override
					public void keyTyped(KeyEvent e) {
						int key = e.getKeyChar();
					    boolean numeros = key >= 48 && key <= 57;    
					    if (!numeros){
					        e.consume();
					    }
					}
				});
				
				
				JButton boton1_1_2_1_1_1_1_1 = new JButton("Buscar");
				boton1_1_2_1_1_1_1_1.setForeground(Color.BLUE);
				boton1_1_2_1_1_1_1_1.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int i = gimnasio.buscarProductoNombre(textField_25.getText());
						if(i != -1) {
							textField_26.setText(String.valueOf(gimnasio.getProductos()[i].getPrecio()));
							textField_28.setText(String.valueOf(gimnasio.getProductos()[i].getCantidad()));
							JOptionPane.showMessageDialog(null, "Se encontro el producto");
						}else {
							JOptionPane.showMessageDialog(null, "El producto no existe");
						}
					}
				});
				boton1_1_2_1_1_1_1_1.setBounds(325, 77, 80, 20);
				panel_modificarProductos.add(boton1_1_2_1_1_1_1_1);
				
				JLabel t4_2_2_1_4_1 = new JLabel("Precio");
				t4_2_2_1_4_1.setForeground(Color.WHITE);
				t4_2_2_1_4_1.setBounds(45, 113, 108, 20);
				panel_modificarProductos.add(t4_2_2_1_4_1);
				
				JLabel t4_2_2_1_4_1_1 = new JLabel("Cantidad");
				t4_2_2_1_4_1_1.setForeground(Color.WHITE);
				t4_2_2_1_4_1_1.setBounds(45, 152, 108, 20);
				panel_modificarProductos.add(t4_2_2_1_4_1_1);
				
				JButton boton1_1_2_1_1_1_1_1_1 = new JButton("Modificar");
				boton1_1_2_1_1_1_1_1_1.setForeground(Color.BLUE);
				boton1_1_2_1_1_1_1_1_1.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int i = gimnasio.buscarProductoNombre(textField_25.getText());
						if(i!=-1) {
							try {
							String precio,cantidad;
							precio = textField_26.getText();
							cantidad = textField_28.getText();
							gimnasio.getProductos()[i].setPrecio(Double.parseDouble(precio));
							gimnasio.getProductos()[i].setCantidad(Integer.parseInt(cantidad));
							JOptionPane.showMessageDialog(null, "Producto modificado correctamente");
							gimnasio.escribirProductos("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Productos");
							textField_25.setText("");
							textField_26.setText("");
							textField_28.setText("");
							} catch (IOException e1) {
								// TODO Auto-generated catch block
								JOptionPane.showMessageDialog(null, "Error de Ficheros");
							}
						} else {
							JOptionPane.showMessageDialog(null, "No se pudo modificar el producto");
						}
					}
				});
				boton1_1_2_1_1_1_1_1_1.setBounds(138, 194, 80, 20);
				panel_modificarProductos.add(boton1_1_2_1_1_1_1_1_1);
				
				JButton boton1_1_2_1_1_1_1_1_2 = new JButton("Eliminar");
				boton1_1_2_1_1_1_1_1_2.setForeground(Color.BLUE);
				boton1_1_2_1_1_1_1_1_2.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int i = gimnasio.buscarProductoNombre(textField_25.getText()); 
						if(i != -1) { 					
							gimnasio.getProductos()[i].setActivo(false);
							JOptionPane.showMessageDialog(null, "Producto eliminado correctamente");
							textField_25.setText("");
							textField_26.setText("");
							textField_28.setText("");	
						}else{
							JOptionPane.showMessageDialog(null, "No se pudo eliminar"); 
						}
					}
				});
				boton1_1_2_1_1_1_1_1_2.setBounds(228, 194, 80, 20);
				panel_modificarProductos.add(boton1_1_2_1_1_1_1_1_2);
				
				JButton boton1_1_2_1_1_1_1_1_2_1 = new JButton("Activar");
				boton1_1_2_1_1_1_1_1_2_1.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						int i = gimnasio.buscarProductoNombre(textField_25.getText());
						try {
							textField_25.setText("");
							textField_26.setText("");
							textField_28.setText("");
							JOptionPane.showMessageDialog(null, "Producto activado correctamente"); 
							gimnasio.getProductos()[i].setActivo(true);
							gimnasio.escribirProductos("/Users/loperatomas410/Documents/Universidad/Semestre 3/Estructuras de Datos/Proyecto1/Productos");
						} catch (IOException e1) {
							// TODO Auto-generated catch block
							JOptionPane.showMessageDialog(null, "Error de Ficheros");
						}
					}
				});
				boton1_1_2_1_1_1_1_1_2_1.setForeground(Color.BLUE);
				boton1_1_2_1_1_1_1_1_2_1.setBounds(175, 223, 80, 20);
				panel_modificarProductos.add(boton1_1_2_1_1_1_1_1_2_1);
				
	}
}