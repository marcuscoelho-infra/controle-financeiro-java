package service;

import java.util.ArrayList;

import model.Despesa;
import model.Receita;
import model.Transacao;

public class ControleFinanceiro {

    public double calcularSaldo() {

    double saldo = 0;

    for (Transacao transacao : transacoes) {

        if (transacao instanceof Receita) {
            saldo += transacao.getValor();
        } else if (transacao instanceof Despesa) {
            saldo -= transacao.getValor();
        }

    }
    return saldo;
    }   

    private ArrayList<Transacao> transacoes;

    public ControleFinanceiro(){
        transacoes = new ArrayList<>();
    }

    public void adicionarTransacao(Transacao tansacao){
        transacoes.add(tansacao);
    }

    public void listarTransacaoes(){

        if (transacoes.isEmpty()){
            System.out.println("Nenhuma transação cadastrada.");
            return;
        }

        for (Transacao transacao : transacoes){
            System.out.println(transacao);
            System.out.println("----------------------------");
        }
    }
}
