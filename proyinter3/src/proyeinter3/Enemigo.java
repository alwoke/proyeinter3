package proyeinter3;

public class Enemigo {

	int 			vida, atq, def;
	String		nombre;
	
	Enemigo() {
		this.nombre = null;
		this.vida = 0;
		this.atq = 0;
		this.def = 0;
	}

	Enemigo(String nombre, int vida, int atq, int def ) {
		this.nombre = nombre;
		this.vida = vida;
		this.atq = atq;
		this.def = def;	
	}

	int getVida() {
		return vida;
	}

	void setVida(int vida) {
		this.vida = vida;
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

	String getNombre() {
		return nombre;
	}

	void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	String printStats() {
		return 	this.getNombre() + "\n" +
				"VIT: " + this.getVida() + "\n" +
				"ATQ: " + this.getAtq() + "\n" +
				"DEF: " + this.getDef() + "\n";
	}
	
}
