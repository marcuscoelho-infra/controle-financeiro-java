package model;

import java.time.LocalDate;

public class Receita extends Transacao{

    public  Receita(String descricao, double valor, LocalDate data){
        super(descricao, valor, data);
    }

    @Override
    public String toString() {
    return "\n=== RECEITA ===\n" + super.toString();
    }
}
