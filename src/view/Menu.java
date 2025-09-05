package view;

import java.awt.EventQueue;

import javax.swing.JFrame;


import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Menu {

	private JFrame frmMenu;
	private JLabel lblIngreseOpcion;
	private JButton btnMatriz1;
	private JButton btnMatriz2;
	private JButton btnMatriz3;
	private JButton botonMatrizPorUsiario;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Menu window = new Menu();
					window.frmMenu.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Menu() {
		generarFrame();
		generarLabel();
		generarBotones();
	}
	
	private void generarFrame() {
		frmMenu = new JFrame();
		frmMenu.setTitle("Menu");
		frmMenu.setBounds(100, 100, 578, 384);
		frmMenu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMenu.getContentPane().setLayout(null);
	}
	
	private void generarLabel() {
		lblIngreseOpcion = new JLabel("Ingrese una opcion");
		lblIngreseOpcion.setBounds(199, 70, 131, 20);
		frmMenu.getContentPane().add(lblIngreseOpcion);		
	}

	private void generarBotones() {
		btnMatriz1 = new JButton("Grila 4x3");
		btnMatriz1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmMenu.setVisible(false);
				String ruta = "src/matriz-4x3.json";
				VentanaPrincipal ventanaPrincipal = new VentanaPrincipal(ruta);
			}
		});
		btnMatriz1.setBounds(191, 153, 139, 23);
		frmMenu.getContentPane().add(btnMatriz1);
		
		btnMatriz2 = new JButton("Grilla 6x5");
		btnMatriz2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmMenu.setVisible(false);
				String ruta = "src/matriz-6x5.json";
				VentanaPrincipal ventanaPrincipal = new VentanaPrincipal(ruta);
			}
		});
		btnMatriz2.setBounds(191, 187, 139, 23);
		frmMenu.getContentPane().add(btnMatriz2);
		
		btnMatriz3 = new JButton("Grilla 8x9");
		btnMatriz3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmMenu.setVisible(false);
				String ruta = "src/matriz-8x9.json";
				VentanaPrincipal ventanaPrincipal = new VentanaPrincipal(ruta);
			}
		});
		btnMatriz3.setBounds(191, 221, 138, 23);
		frmMenu.getContentPane().add(btnMatriz3);		
		
		JButton btnGrilaAzar = new JButton("Grilla por Azar");
		btnGrilaAzar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmMenu.setVisible(false);
				VentanaPrincipal ventanaPrincipal = new VentanaPrincipal(null);
			}
		});
		btnGrilaAzar.setBounds(191, 255, 138, 23);
		frmMenu.getContentPane().add(btnGrilaAzar);
		
	}

	public void abir() {
		this.frmMenu.setVisible(true);
	}
}
