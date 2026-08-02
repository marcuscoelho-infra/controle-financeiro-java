package model;

import java.time.LocalDate;

public class Despesa extends Transacao{

    private String categoria;

    public Despesa(String descricao, double valor, LocalDate data, String categoria){
        super(descricao, valor, data);
        this.categoria = categoria;
    }

    public String getCategoria(){
        return categoria;
    }
    
    public void setCategoria(String categoria){
        this.categoria = categoria;
    }

    @Override
    public String toString() {
    return "=== DESPESA ===\n" +
           super.toString() +
           "\nCategoria: " + categoria;
    }
}
