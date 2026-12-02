public abstract class Apartamento extends Imovel {
    private int andar;
    private int numero;
    private double taxaCondominio;
    private boolean elevador;

   
    public int getAndar() { 
        return andar; 
    }

    public void setAndar(int andar) { 
        this.andar = andar; 
    }

    public int getNumero() { 
        return numero; 
    }

    public void setNumero(int numero) { 
        this.numero = numero; 
    }

    public double getTaxaCondominio() { 
        return taxaCondominio; 
    }

    public void setTaxaCondominio(double taxaCondominio) { 
        this.taxaCondominio = taxaCondominio; 
    }

    public boolean isElevador() { 
        return elevador; 
    }

    public void setElevador(boolean elevador) { 
        this.elevador = elevador; 
    }

    public String getTipoImovel() {
        return "Apartamento";
    }

    @Override
    public String toString() {
        return super.toString() + " | Andar: " + andar + " | Nº: " + numero + 
               " | Condomínio: R$" + taxaCondominio + " | Elevador: " + (elevador ? "Sim" : "Não");
    }
}