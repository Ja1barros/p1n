package trabalho;

import java.util.GregorianCalendar;

public class Pessoa {

private String nome;
private String sobreNome;
private GregorianCalendar dataNasc;
private long numCpf;
private float peso;
private float altura;


//contador das qtd de pessoas criadas
private static int totalPessoa=0;

// Construtor incompleto
public Pessoa(String nome, String sobreNome, int dia, int mes, int ano){
    this.nome= nome;
    this.sobreNome= sobreNome;
    this.dataNasc= new GregorianCalendar(ano,mes-1, dia);
    totalPessoa+=1;
}

//construtor completo
public Pessoa(String nome, String sobreNome, int dia, int mes, int ano, long numCpf, float peso, float altura){
    this.nome= nome;
    this.sobreNome= sobreNome;
    this.dataNasc= new GregorianCalendar(ano,mes-1, dia);
    this.numCpf= numCpf;
    this.peso= peso;
    this.altura= altura;
    totalPessoa+=1;
}
//get e set
public String getNome(){
    return nome;}
public void setNome(String nome){this.nome=nome;}

public String getSobreNome(){
    return sobreNome;}
public void setSobreNome(String sobreNome){this.sobreNome=sobreNome;}

public GregorianCalendar getDataNasc(){
    return dataNasc; }
public void setDataNasc(int dia, int mes, int ano){
    this.dataNasc= new GregorianCalendar(ano, mes-1, dia);
}


public long getNumCpf(){
    return numCpf;}
public void setNumCpf(long numCpf){this.numCpf=numCpf;}

public float getPeso(){
    return peso;}
public void setPeso(float peso){this.peso=peso;}

public float getAltura(){
    return altura;}
public void setAltura(float altura){this.altura=altura;}


public static int totalPessoa(){

    return totalPessoa;
}


public static boolean temNumero(String nome, String sobreNome){
    String aux= nome+sobreNome;
    for(int i=0; i<=aux.length()-1;i++) {
        char letra = aux.charAt(i);
        if (Character.isDigit(letra)) {
           return true;
        }
    }
    return false;
}


}
