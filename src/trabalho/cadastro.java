package trabalho;
import trabalho.Pessoa;
import trabalho.ValidaCpf;
import trabalho.ValidaData;
import java.util.Scanner;

public class cadastro{

public static void main(String[] args) {
Scanner ler = new Scanner(System.in);

System.out.print("Quantas pessoas quer cadastrar?:");
int qtd = ler.nextInt();
Pessoa[] pessoas= new Pessoa[qtd];


for(int i=0;i<qtd;i++){

    System.out.print("Pessoa nº"+(i+1)+":\n");
    System.out.print("\n");

    String nome, sobreNome;

    while(true) {
        System.out.print("Nome:");
        nome = ler.next();

        System.out.print("Sobrenome:");
        sobreNome = ler.next();
        if(nome.isEmpty() || sobreNome.isEmpty()){
            System.out.print("Erro! Preencha os dois campos!.");
        }else{

        if(Pessoa.temNumero(nome, sobreNome)){
            System.out.println("Nome ou sobrenome inválido! Digite novamente.");
        }else{
           break;
        }
        }

    }
    int dia=0;
    int mes=0;
    int ano=0;
    while(true){
    System.out.print("Dia que nasceu:");
    dia = ler.nextInt();

    System.out.print("Mês:");
    mes = ler.nextInt();

    System.out.print("Ano:");
    ano = ler.nextInt();
if(ValidaData.isDataValida(dia,mes,ano)){
    break;}
else{
    System.out.print("Data inválida! Digite novamente.\n");
}
}
//limpando buffer
ler.nextLine();


//LEITURA E TRATAMENTO CPF
   int aux=1;
   long cpfLong=0;

while(aux!=0){
System.out.print("cpf:");
String CPF= ler.next();
String cpfLimpo = CPF.replace(".","").replace("-","")
        .replace("/", "").trim();

if(ValidaCpf.isCPF(cpfLimpo)){
    cpfLong = Long.parseLong(cpfLimpo);
     aux=0;}
else System.out.print("Erro! Digite um cpf válido\n");
    }

float peso;
while(true){
    System.out.print("Peso(Ex:59,5):");
    peso= ler.nextFloat();

    if(20>peso || peso>250){
        System.out.print("Erro! Digite um peso válido\n");
    }else{
        break;
    }
}
float altura;
while(true){
    System.out.print("Altura(Ex:1,75):");
    altura = ler.nextFloat();
    if(1.0>=altura || altura>=2.50){
        System.out.print("Erro! Digite um altura válida.\n");
    }else{
        break;
    }

}
    System.out.print("-------------------------\n");
    pessoas[i] = new Pessoa(nome, sobreNome, dia, mes, ano, cpfLong, peso, altura);
}


}
}

