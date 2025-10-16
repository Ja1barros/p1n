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
    System.out.print("Nome:");
    String nome = ler.next();

    System.out.print("Sobrenome:");
    String sobreNome=ler.next();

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
ler.nextLine();

int aux=1;
//LEITURA E TRATAMENTO CPF
   long cpfLong=0;

while(aux!=0){
System.out.print("cpf:");
String CPF= ler.next();
String cpfLimpo = CPF.replace(".","").replace("-","")
        .replace("/", "").trim();

if(ValidaCpf.isCPF(cpfLimpo)){
    //System.out.print(ValidaCpf.imprimeCPF(cpfLimpo));
    //System.out.print("\n");
    cpfLong = Long.parseLong(cpfLimpo);
     aux=0;}
else System.out.print("Erro! Digite um cpf válido\n");


    }

    System.out.print("Peso:");
    float peso= ler.nextFloat();

    System.out.print("Altura:");
    float altura= ler.nextFloat();
    System.out.print("-------------------------\n");

    pessoas[i] = new Pessoa(nome, sobreNome, dia, mes, ano, cpfLong, peso, altura);
}


}
}

