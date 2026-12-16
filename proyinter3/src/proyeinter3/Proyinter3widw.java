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

public class Proyinter3widw {
	
	
	String printStatsJug(Jugador jugador) {
		return 	jug.getNombre() + "\n" +
				"VIT: " + jug.getVida() + "\n" +
				"ATQ: " + jug.getAtq() + "\n" +
				"DEF: " + jug.getDef() + "\n";
	}
	
	String printStatsEne(Enemigo enemigo) {
		return 	ene.getNombre() + "\n" +
				"VIT: " + ene.getVida() + "\n" +
				"ATQ: " + ene.getAtq() + "\n" +
				"DEF: " + ene.getDef() + "\n";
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
		
		Component frame = null;
		//default title and icon
		String nombre = (String)JOptionPane.showInputDialog(frame,
		    "-Ah, ¿tú eres el famoso individuo que quiere limpiar la mazmorra? \n"
				+ "¿Cómo te llamas?",
		    "Proyecto intermodular 3",
		    JOptionPane.PLAIN_MESSAGE);
		
		JTextArea TXTAREAinfo = new JTextArea();
		TXTAREAinfo.setEditable(false);
		TXTAREAinfo.setForeground(Color.BLACK);
		TXTAREAinfo.setBackground(UIManager.getColor("MenuBar.borderColor"));
		TXTAREAinfo.setBounds(417, 572, 482, 185);
		frmProyectointermodular.getContentPane().add(TXTAREAinfo);
		
		JTextArea TXTAREAjugador = new JTextArea();
		TXTAREAjugador.setFont(new Font("Noto Sans", Font.PLAIN, 16));
		TXTAREAjugador.setEditable(false);
		TXTAREAjugador.setText(
				jug.getNombre() + "\n" +
				"VIT: " + jug.getVida() + "\n" +
				"ATQ: " + jug.getAtq() + "\n" +
				"DEF: " + jug.getDef() + "\n");
		TXTAREAjugador.setBounds(269, 442, 293, 94);
		frmProyectointermodular.getContentPane().add(TXTAREAjugador);
		
		JTextArea TXTAREAenemigo = new JTextArea();
		TXTAREAenemigo.setFont(new Font("Noto Sans", Font.PLAIN, 16));
		TXTAREAenemigo.setEditable(false);
		TXTAREAenemigo.setText(				
				ene.getNombre() + "\n" +
				"VIT: " + ene.getVida() + "\n" +
				"ATQ: " + ene.getAtq() + "\n" +
				"DEF: " + ene.getDef() + "\n");
		TXTAREAenemigo.setBounds(309, 82, 293, 94);
		frmProyectointermodular.getContentPane().add(TXTAREAenemigo);
		
		JButton BTNatacar = new JButton("ATACAR");
		BTNatacar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				TXTAREAjugador.setText(printStatsJug(jug));
				
			}
		});
		BTNatacar.setBounds(27, 609, 126, 48);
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
		LBLhud1.setBackground(Color.CYAN);
		LBLhud1.setForeground(Color.CYAN);
		LBLhud1.setBounds(309, 572, 90, 185);
		frmProyectointermodular.getContentPane().add(LBLhud1);
		
		JLabel LBLjugador = new JLabel("JUGADOR");
		LBLjugador.setForeground(Color.ORANGE);
		LBLjugador.setBounds(131, 442, 60, 17);
		frmProyectointermodular.getContentPane().add(LBLjugador);
		
		JLabel LBLenemigo = new JLabel("ENEMIGO");
		LBLenemigo.setForeground(Color.ORANGE);
		LBLenemigo.setBounds(730, 108, 60, 17);
		frmProyectointermodular.getContentPane().add(LBLenemigo);
	}
}
