package proyeinter3;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.UIManager;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import java.awt.Color;
import java.awt.Component;
import java.awt.Rectangle;
import javax.swing.JPanel;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;
import javax.swing.border.BevelBorder;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;
import javax.swing.JScrollPane;

public class Proyinter3widw {
																	//MÉTODOS DECLARADOS
	
	String printAccion(Jugador jug, Enemigo ene, int accion) {
		
		return switch(accion) {
		
		case 1: 
			this
		}
	}
	
	private JFrame frmProyectointermodular;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {										//MAIN.
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Proyinter3widw window = new Proyinter3widw();
					window.frmProyectointermodular.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
		Random azar = new Random();
		Jugador jug = new Jugador();
		Enemigo ene = new Enemigo();
		
		String nom;																//ATRIBUTOS DECLARADOS
	/**
	 * Create the application.
	 */
	public Proyinter3widw() {
		initialize();
	}

	
	
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmProyectointermodular = new JFrame();
		frmProyectointermodular.setTitle("ProyectoIntermodular3");
		frmProyectointermodular.setBackground(Color.BLUE);
		frmProyectointermodular.getContentPane().setBackground(UIManager.getColor("CheckBoxMenuItem.acceleratorForeground"));
		frmProyectointermodular.setBounds(100, 100, 904, 801);
		frmProyectointermodular.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmProyectointermodular.getContentPane().setLayout(null);
		
		JTextArea TXTAREAjugador = new JTextArea();
		TXTAREAjugador.setBounds(268, 421, 293, 118);
		TXTAREAjugador.setFont(new Font("Noto Sans", Font.PLAIN, 16));
		TXTAREAjugador.setEditable(false);
		frmProyectointermodular.getContentPane().add(TXTAREAjugador);
		
		JTextArea TXTAREAenemigo = new JTextArea();
		TXTAREAenemigo.setBounds(309, 82, 293, 94);
		TXTAREAenemigo.setFont(new Font("Noto Sans", Font.PLAIN, 16));
		TXTAREAenemigo.setEditable(false);
		frmProyectointermodular.getContentPane().add(TXTAREAenemigo);
		
		JScrollPane SCRLPANEinfo = new JScrollPane();
		SCRLPANEinfo.setBounds(417, 572, 475, 189);
		frmProyectointermodular.getContentPane().add(SCRLPANEinfo);
		
		JTextArea TXTAREAinfo = new JTextArea();
		SCRLPANEinfo.setViewportView(TXTAREAinfo);
		
		do {
			Component frame = null;
			//default title and icon
				nom = (String)JOptionPane.showInputDialog(frame,
			    "-Ah, ¿tú eres el famoso individuo que quiere limpiar la mazmorra? \n"
					+ "¿Cómo te llamas?",
			    "Proyecto intermodular 3",		    
			    JOptionPane.PLAIN_MESSAGE);
			
				if (!nom.matches("[A-Z][a-z]{0,6}")) {
					
					JOptionPane.showMessageDialog(frame,
						    "Introduce un nombre válido. (1a letra en mayúsula y máximo 7 letras.)",
						    "Error de escritura",
						    JOptionPane.ERROR_MESSAGE);				
				} else {
					Jugador jug = new Jugador(nom, 500, 500, azar.nextInt(50) + 51, azar.nextInt(50) + 1, 3, 0, 1, 30 );
					Enemigo ene = new Enemigo("Goblin", 500, azar.nextInt(50) + 51, azar.nextInt(50) + 1 );
					TXTAREAjugador.setText(jug.printStats());
					TXTAREAenemigo.setText(ene.printStats());
					TXTAREAinfo.setText(TXTAREAinfo.getText() + "HOLA");
				}
			} while (!nom.matches("[A-Z][a-z]{0,6}"));
		
		JButton BTNatacar = new JButton("ATACAR");
		BTNatacar.setBounds(27, 609, 126, 48);
		BTNatacar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				
			}
		});
		frmProyectointermodular.getContentPane().add(BTNatacar);
		
		JButton BTNdefenderse = new JButton("DEFENDERSE");
		BTNdefenderse.setBounds(27, 681, 126, 48);
		frmProyectointermodular.getContentPane().add(BTNdefenderse);
		
		JButton BTNpocion = new JButton("USAR POCION");
		BTNpocion.setBounds(165, 609, 126, 48);
		frmProyectointermodular.getContentPane().add(BTNpocion);
		
		JButton BTNaccion4 = new JButton("--");
		BTNaccion4.setBounds(165, 681, 126, 48);
		frmProyectointermodular.getContentPane().add(BTNaccion4);
		
		JLabel LBLhud1 = new JLabel("New label");
		LBLhud1.setBounds(309, 572, 90, 185);
		LBLhud1.setBackground(Color.CYAN);
		LBLhud1.setForeground(Color.CYAN);
		frmProyectointermodular.getContentPane().add(LBLhud1);
		
		JLabel LBLjugador = new JLabel("JUGADOR");
		LBLjugador.setBounds(131, 442, 60, 17);
		LBLjugador.setForeground(Color.ORANGE);
		frmProyectointermodular.getContentPane().add(LBLjugador);
		
		JLabel LBLenemigo = new JLabel("ENEMIGO");
		LBLenemigo.setBounds(730, 108, 60, 17);
		LBLenemigo.setForeground(Color.ORANGE);
		frmProyectointermodular.getContentPane().add(LBLenemigo);
			

	}
	

}
