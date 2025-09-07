package Pessoa;

public class Pessoa {
    private  String nome;
    private  String cpf;
    private  float altura;
    private  float anoNasc;

    public  String getNome(){
        return  nome;
    }

    public  void setNome(String nome){
        this.nome = nome;
    }

    public  String getCpf(){
        return cpf;
    }

    public void setCpf(String cpf){
        this.cpf = cpf;
    }

    public float getAltura(){
        return altura;
    }

    public  void setAltura(float altura){
        this.altura = altura;
    }

    public float getAnoNasc(){
        return  anoNasc;
    }

    public void setAnoNasc(float anoNasc){
        this.anoNasc = anoNasc;
    }

    public Pessoa(String nome, String cpf, float altura, float anoNasc){
        this.nome = nome;
        this.cpf = cpf;
        this.altura = altura;
        this.anoNasc = anoNasc;
    }

    public float calculaIdade(float anoAtual){
        return anoAtual - anoNasc;
    }

    public void mostrar(){
        System.out.println("Nome do usuario:" + nome);
        System.out.println("Cpf do usuario:" + cpf);
        System.out.println("Ano de nascimento:" + anoNasc);
        System.out.println("Altura: " + altura);
        System.out.println("Idade do usuario: " + calculaIdade(2025));
    }
}
