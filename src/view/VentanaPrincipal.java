package view;

import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import controller.Controller;

import java.awt.GridLayout;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;

public class VentanaPrincipal {

	private JFrame frm;
	private JPanel panelMatriz;
	private JButton btnBuscarCamino;
	private JButton [][] botones;
	private Controller controller;
	private JButton btnMenu;
	private JTable table;
	private JScrollPane scrollPane;
	private DefaultTableModel modeloTabla;
	private JLabel lblSolver;
	private JLabel lblSolverConPoda;
	private int filas;
	private int columnas;

	/**
	 * Create the application.
	 * @param ruta 
	 * @param mat 
	 */
	public VentanaPrincipal(String ruta) {
		initialize(ruta);
		generarFrame();
		generarJPanel();
		generarMatriz();
		generarTabla();
		generarBotones();
		genrarLabels();
	}

	private void genrarLabels() {		
		lblSolver = new JLabel("Solver");
		lblSolver.setBounds(77, 354, 38, 14);
		frm.getContentPane().add(lblSolver);
		
		lblSolverConPoda = new JLabel("Solver con Poda");
		lblSolverConPoda.setBounds(17, 381, 98, 14);
		frm.getContentPane().add(lblSolverConPoda);		
	}

	private void generarTabla() {
		String[] columnas = { "Tamaño Grilla", "Tiempo Ejecucion", "Cant Caminos Explorados" };
		modeloTabla = new DefaultTableModel(columnas, 0);
		table = new JTable(modeloTabla);
		table.setRowHeight(25);
		scrollPane = new JScrollPane(table);
		scrollPane.setBounds(125, 332, 525, 73); 
		frm.getContentPane().add(scrollPane);			
	}

	private void generarMatriz() {
		for(int f = 0; f < this.filas; f++) {
			for(int c = 0; c < this.columnas; c++) {
				JButton boton = new JButton();
				boton.setBackground(Color.WHITE);
				boton.setText(controller.getValorCasillero(f,c));
				botones[f][c] = boton;
				panelMatriz.add(boton);
			}
		}
	}

	private void generarBotones() {
		btnBuscarCamino = new JButton("Buscar Camino");
		btnBuscarCamino.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(!controller.generarSolucion())
					JOptionPane.showMessageDialog(btnBuscarCamino, "No existen caminos validos");
				else {
					int[] filas = controller.obtenerFilasCamino();
					int[] columnas = controller.obtenerColumnasCamino();
					dibujarCamino(filas, columnas);
					motrarDatos();
				}
			}
		});
		btnBuscarCamino.setBounds(10, 48, 123, 23);
		frm.getContentPane().add(btnBuscarCamino);
		{
			btnMenu = new JButton("Menu");
			btnMenu.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					frm.setVisible(false);
					Menu menu = new Menu();
					menu.abir();
				}
			});
			btnMenu.setBounds(10, 82, 123, 23);
			frm.getContentPane().add(btnMenu);
		}
	}

	private void generarJPanel() {
		panelMatriz = new JPanel();
		panelMatriz.setBounds(136, 11, 541, 296); 
		frm.getContentPane().add(panelMatriz);
		panelMatriz.setLayout(new GridLayout(this.filas, this.columnas));	
	}

	private void generarFrame() {
		frm = new JFrame();
		frm.setTitle("Ventana Principal");
		frm.setBounds(100, 100, 703, 497); 
		frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frm.getContentPane().setLayout(null);	
		this.frm.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 * @param col 
	 * @param fila 
	 */
	private void initialize(String path) {
		this.controller = new Controller(path);
		this.filas = controller.getFilas();
		this.columnas = controller.getColumnas();
		this.botones = new JButton [this.filas][this.columnas];
	}

	protected void dibujarCamino(int[] filas, int[] columnas) {
		for(int i = 0; i < filas.length; i++) {
			this.botones[filas[i]][columnas[i]].setBackground(Color.YELLOW);
		}
	} 
	
	protected void motrarDatos() {
		String tamGrilla = Integer.toString(this.filas) + "x" + Integer.toString(this.columnas);
		String tiempoSolver = controller.getTiempoSolver();
		String tiempoSolverPoda = controller.getTiempoSolverConPoda();
		String cantCaminosSolver = controller.getCantCaminosSolver();
		String cantCaminosSolverConPoda = controller.getCantCaminosSolverConPoda();
		Object[] rowSolver = {tamGrilla, tiempoSolver, cantCaminosSolver};
		Object[] rowSolverConPoda = {tamGrilla, tiempoSolverPoda, cantCaminosSolverConPoda};
		this.modeloTabla.addRow(rowSolver);
		this.modeloTabla.addRow(rowSolverConPoda);
	}
}
