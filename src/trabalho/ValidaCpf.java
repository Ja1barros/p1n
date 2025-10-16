package trabalho;

import java.util.InputMismatchException;

public class ValidaCpf {

  public static boolean isCPF(String CPF) {
      String auxCPF=CPF.replace(".","")
              .replace("-","").replace("/", "")
              .trim();

      if (auxCPF.equals("00000000000") ||
              auxCPF.equals("11111111111") ||
              auxCPF.equals("22222222222") || auxCPF.equals("33333333333") ||
              auxCPF.equals("44444444444") || auxCPF.equals("55555555555") ||
              auxCPF.equals("66666666666") || auxCPF.equals("77777777777") ||
              auxCPF.equals("88888888888") || auxCPF.equals("99999999999") ||
              (auxCPF.length()!=11) ){
          return false;
      }
try{
      int i,r;
      int soma = 0;
      int peso=10;
      char dig10,dig11;

    for (i = 0; i <9; i++) {
          soma += ((int)auxCPF.charAt(i)-48) * peso;
          peso-=1;
      }
      r = 11-(soma%11);
      if ((r== 11 || r== 10))
          dig10 = '0';
      else dig10 = (char)(r + 48);

      soma = 0;
      peso=11;
      for (i = 0; i <10; i++) {
          soma +=((int)auxCPF.charAt(i)-48) * peso;
      peso-=1;
      }
      r = 11 - (soma % 11);
      if (r == 11 || r == 10) {
          dig11 ='0';}
      else dig11 = (char)(r + 48);

      if(dig10==auxCPF.charAt(9) && dig11==auxCPF.charAt(10)){
          return true;
      }else return false;

  } catch(InputMismatchException erro){
    return false;
      }

}
public static String imprimeCPF(String auxCPF) {
      return (auxCPF.substring(0,3) +"." + auxCPF.substring(3,6) +
              "." + auxCPF.substring(6,9) + "-" + auxCPF.substring(9,11));
}
  }