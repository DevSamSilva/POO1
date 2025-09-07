package Empregado;

public class Empregado {
    private  String nome;
    private  String sobrenome;
    private float salarioMensal;

    public  String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public  String getSobrenome(){
        return sobrenome;
    }

    public void setSobrenome(String sobrenome){
        this.sobrenome = sobrenome;
    }

    public  float getSalarioMensal(){
        return  salarioMensal;
    }

    public void setSalarioMensal(float salarioMensal){
        if(salarioMensal < 0){
            this.salarioMensal = 0;
        } else {
            this.salarioMensal = salarioMensal;
        }
    }

    public Empregado(String nome, String sobrenome, float salarioMensal){
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.salarioMensal = salarioMensal;
    }

    public float forneceAumento(float aumento){
        return salarioMensal = salarioMensal + salarioMensal * aumento;
    }

    public  void mostrar(){
        System.out.println("Nome do empregado: " + nome);
        System.out.println("Sobrenome:" + sobrenome);
        System.out.println("Salario: " + salarioMensal);
        System.out.println("Salario com aumento: " + forneceAumento(0.1f));
    }


}
