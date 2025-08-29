package br.com.etehas.models;

public class Conta
{
    private double saldo;
    private String tipo;


    public  Conta(double valorInicial)
    {
      this.saldo = valorInicial;
      this.tipo = "Corrente";
    }


    public Conta(double valorInicial,String tipo)
    {
        this.saldo = valorInicial;
        this.tipo = tipo;
    }


    public boolean depositar (double valor)
    {
        if(valor >=1000 && tipo.equalsIgnoreCase("Corrente")){
            System.out.println("Deposito não permitido por segurança");
            return false;
        }
        this.saldo += valor;

      return true;
    }


    public  boolean sacar (double valor)
    {
   if(valor <= saldo)
   {
       this.saldo -= valor;
       return true;
     }
     return false;
    }


    public boolean transferir(double valor,Conta contaDestino)
    {
        if ( contaDestino.tipo.equals("Corrente"))
     {
         return true;
     }
     else if ( contaDestino.tipo.equals("Popança"))
     {
         return false;
     }
     if (this.saldo  < 0)
     {
         return false;
     }
       return false;
    }


    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }


    public String getTipo()
    {
        return tipo;
    }


    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}

