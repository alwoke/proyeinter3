package proyeinter3;

public class Jugador {

	int 			vida, vidaMax, atq, def, exp, nivel, expNecesaria, sigNivel, pociones;
	String 		nombre;
	
	Jugador() {
		this.nombre = null;
		this.vida = 0;
		this.vidaMax = 0;
		this.atq = 0;
		this.def = 0;
		this.pociones = 0;
		this.exp = 0;
		this.nivel = 0;
		this.expNecesaria = 0;
	}

	Jugador(String nombre, int vida, int vidaMax, int atq, int def,int pociones, int exp, int nivel, int expNecesaria) {
		this.nombre = nombre;
		this.vida = vida;
		this.vidaMax = vidaMax;
		this.atq = atq;
		this.def = def;
		this.pociones = pociones;
		this.exp = exp;
		this.nivel = nivel;
		this.expNecesaria = expNecesaria;
			
	}

	int getVida() {
		return vida;
	}

	void setVida(int vida) {
		this.vida = vida;
	}

	int getVidaMax() {
		return vidaMax;
	}

	void setVidaMax(int vidaMax) {
		this.vidaMax = vidaMax;
	}

	int getAtq() {
		return atq;
	}

	void setAtq(int atq) {
		this.atq = atq;
	}

	int getDef() {
		return def;
	}

	void setDef(int def) {
		this.def = def;
	}

	int getExp() {
		return exp;
	}

	void setExp(int exp) {
		this.exp = exp;
	}

	int getNivel() {
		return nivel;
	}

	void setNivel(int nivel) {
		this.nivel = nivel;
	}

	int getExpNecesaria() {
		return expNecesaria;
	}

	void setExpNecesaria(int expNecesaria) {
		this.expNecesaria = expNecesaria;
	}

	int getSigNivel() {
		return sigNivel;
	}

	void setSigNivel(int sigNivel) {
		this.sigNivel = sigNivel;
	}

	int getPociones() {
		return pociones;
	}

	void setPociones(int pociones) {
		this.pociones = pociones;
	}

	String getNombre() {
		return nombre;
	}

	void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	void usarPocion( ) {
		
		this.setVida( this.getVida() + 150 );
		this.setPociones( this.getPociones() -1 );
		
	}
	
	void defenderse() {
		
		System.out.println("¡" + this.getNombre() + " se defiende!");
		
		this.setPociones( this.getPociones() + 1);
		
		System.out.println("¡Has conseguido una poción!");
	}
	
	String printStats() {
		return 	this.getNombre() + "\n" +
				"VIT: " + this.getVida() + "\n" +
				"ATQ: " + this.getAtq() + "\n" +
				"DEF: " + this.getDef() + "\n" +
				"Pociones: " + this.getPociones();
	}
	
}
