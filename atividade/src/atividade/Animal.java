package atividade;

	public class Animal {
	    public String tipo;
	    public int energia;
	    public int saude;
	    public int felicidade;
	    public int higiene;

	    public Animal(String tipo) {
	        this.tipo = tipo;
	        this.energia = 100;
	        this.saude = 100;
	        this.felicidade = 100;
	        this.higiene = 100;
	    }

	    public void brincar() {
	        alterarAtributos(15, -10, 0, -5);
	        System.out.println(tipo + " brincou! Felicidade +15, Energia -10, Higiene -5");
	    }

	    public void dormir() {
	        alterarAtributos(0, 25, 0, 0);
	        System.out.println(tipo + " dormiu! Energia +25");
	    }

	    public void comer() {
	        alterarAtributos(0, 10, 10, -5);
	        System.out.println(tipo + " comeu! Saúde +10, Energia +10, Higiene -5");
	    }

	    public void tomarBanho() {
	        alterarAtributos(0, 0, 0, 25);
	        System.out.println(tipo + " tomou banho! Higiene +25");
	    }

	    public void irAoMedico() {
	        alterarAtributos(0, 30, -5, -5);
	        System.out.println(tipo + " foi ao médico! Saúde +30, Felicidade -5");
	    }

	    public void alterarAtributos(int felicidadeDelta, int energiaDelta, int saudeDelta, int higieneDelta) {
	        felicidade += felicidadeDelta;
	        energia += energiaDelta;
	        saude += saudeDelta;
	        higiene += higieneDelta;

	        validarLimites();
	        validarCondicoes();
	    }

	    public void validarLimites() {
	        energia = Math.min(Math.max(energia, 0), 100);
	        saude = Math.min(Math.max(saude, 0), 100);
	        felicidade = Math.min(Math.max(felicidade, 0), 100);
	        higiene = Math.min(Math.max(higiene, 0), 100);
	    }

	    public void validarCondicoes() {
	        if (felicidade == 0) {
	            saude -= 20;
	            System.out.println("⚠ Seu pet está triste! Saúde -20");
	        }
	        if (energia == 0) {
	            saude -= 10;
	            System.out.println("⚠ Seu pet está exausto! Saúde -10");
	        }
	        if (higiene == 0) {
	            saude -= 15;
	            System.out.println("⚠ Seu pet está sujo! Saúde -15");
	        }

	        if (saude <= 0) {
	            saude = 0;
	            System.out.println("💀 Seu " + tipo + " morreu...");
	        }
	    }

	    public void mostrarStatus() {
	        System.out.println("----- STATUS DO " + tipo.toUpperCase() + " -----");
	        System.out.println("Energia: " + energia);
	        System.out.println("Saúde: " + saude);
	        System.out.println("Felicidade: " + felicidade);
	        System.out.println("Higiene: " + higiene);
	        System.out.println("-----------------------------------\n");
	    }

	    public boolean estaVivo() {
	        return saude > 0;
	    }
	}


