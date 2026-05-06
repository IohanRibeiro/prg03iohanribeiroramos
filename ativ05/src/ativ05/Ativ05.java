/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ativ05;

/**
 *
 * @author iohan
 */
public class Ativ05 {
    
    public class ContaBanco {

    // Atributos (+ público, # protegido, - privado)
    public int numConta;
    protected String tipo;       // Só aceita "cc" ou "cp"
    private String dono;
    private double saldo;
    private boolean status;      // false = fechada, true = aberta

    // ==================== CONSTRUTOR ====================

    /**
     * Construtor: status começa como false (fechada) e saldo como 0.
     */
    public ContaBanco(int numConta, String tipo, String dono) {
        this.numConta = numConta;
        this.saldo    = 0;
        this.status   = false;

        // Valida o tipo no construtor
        if (tipo.equals("cc") || tipo.equals("cp")) {
            this.tipo = tipo;
        } else {
            System.out.println("Tipo inválido! Use 'cc' ou 'cp'. Tipo definido como 'cc'.");
            this.tipo = "cc";
        }

        this.dono = dono;
    }

    // ==================== MÉTODOS PRINCIPAIS ====================

    /**
     * Abre a conta: muda status para true e concede presente.
     * cp = R$ 150,00 | cc = R$ 50,00
     */
    public void abrirConta() {
        if (status) {
            System.out.println("A conta de " + dono + " já está aberta!");
            return;
        }

        status = true;

        if (tipo.equals("cp")) {
            saldo += 150;
            System.out.println("Conta poupança de " + dono + " aberta! Presente de R$ 150,00 creditado.");
        } else {
            saldo += 50;
            System.out.println("Conta corrente de " + dono + " aberta! Presente de R$ 50,00 creditado.");
        }
    }

    /**
     * Fecha a conta: só fecha se o saldo for zero.
     */
    public void fecharConta() {
        if (!status) {
            System.out.println("A conta de " + dono + " já está fechada!");
            return;
        }

        if (saldo != 0) {
            System.out.println("Não é possível fechar a conta de " + dono +
                ". Saldo atual: R$ " + saldo + ". O saldo deve ser zero.");
            return;
        }

        status = false;
        System.out.println("Conta de " + dono + " fechada com sucesso!");
    }

    /**
     * Deposita um valor na conta.
     * Conta deve estar aberta (status = true).
     */
    public void depositar(double valor) {
        if (!status) {
            System.out.println("Não é possível depositar. A conta de " + dono + " está fechada!");
            return;
        }

        if (valor <= 0) {
            System.out.println("Valor de depósito inválido!");
            return;
        }

        saldo += valor;
        System.out.println("Depósito de R$ " + valor + " realizado. Saldo atual: R$ " + saldo);
    }

    /**
     * Saca um valor da conta.
     * Conta deve estar aberta e o valor não pode ser maior que o saldo.
     */
    public void sacar(double valor) {
        if (!status) {
            System.out.println("Não é possível sacar. A conta de " + dono + " está fechada!");
            return;
        }

        if (valor <= 0) {
            System.out.println("Valor de saque inválido!");
            return;
        }

        if (valor > saldo) {
            System.out.println("Saldo insuficiente! Saldo atual: R$ " + saldo +
                " | Valor solicitado: R$ " + valor);
            return;
        }

        saldo -= valor;
        System.out.println("Saque de R$ " + valor + " realizado. Saldo atual: R$ " + saldo);
    }


    public void pagarMensal() {
        if (!status) {
            System.out.println("A conta de " + dono + " está fechada. Mensalidade não cobrada.");
            return;
        }

        double taxa;
        if (tipo.equals("cc")) {
            taxa = 12;
        } else {
            taxa = 20;
        }

        saldo -= taxa;
        System.out.println("Mensalidade de R$ " + taxa + " cobrada de " + dono +
            ". Saldo atual: R$ " + saldo);
    }


    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public String getTipo() {
        return tipo;
    }

    /**
     * Setter do tipo: só aceita "cc" ou "cp".
     */
    public void setTipo(String tipo) {
        if (tipo.equals("cc") || tipo.equals("cp")) {
            this.tipo = tipo;
        } else {
            System.out.println("Tipo inválido! Use 'cc' para corrente ou 'cp' para poupança.");
        }
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }


    public static void main(String[] args) {

        System.out.println("===== TESTE CONTA POUPANÇA (Jubileu) =====");
        ContaBanco cp = new ContaBanco(1001, "cp", "Jubileu");
        System.out.println("Saldo inicial: R$ " + cp.getSaldo());
        System.out.println("Status: " + cp.isStatus());
        cp.sacar(10);           // Deve bloquear (conta fechada)
        cp.abrirConta();        // Abre e recebe R$ 150
        cp.depositar(100);      // Saldo: 250
        cp.sacar(30);           // Saldo: 220
        cp.pagarMensal();       // Desconta R$ 20 (cp). Saldo: 200
        System.out.println("Saldo final: R$ " + cp.getSaldo());

        System.out.println("\n===== TESTE CONTA CORRENTE (Creusa) =====");
        ContaBanco cc = new ContaBanco(1002, "cc", "Creusa");
        cc.abrirConta();        // Abre e recebe R$ 50
        cc.depositar(200);      // Saldo: 250
        cc.sacar(300);          // Deve bloquear (saldo insuficiente)
        cc.sacar(50);           // Saldo: 200
        cc.pagarMensal();       // Desconta R$ 12 (cc). Saldo: 188
        System.out.println("Saldo final: R$ " + cc.getSaldo());

        System.out.println("\n===== TESTE FECHAR CONTA =====");
        cc.fecharConta();       // Deve bloquear (tem saldo)
        cc.sacar(188);          // Zera o saldo
        cc.fecharConta();       // Agora fecha

        System.out.println("\n===== TESTE TIPO INVÁLIDO =====");
        ContaBanco invalido = new ContaBanco(1003, "xx", "Teste");
    }
}


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
