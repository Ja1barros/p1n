package trabalho;

import java.util.GregorianCalendar;
public class ValidaData {

    public static boolean isDataValida(int dia, int mes, int ano){
        if(dia<1 || dia>31 || mes<1 || mes>12 || ano<1900 || ano>2025 ){
            return false;
        }



        try{
            GregorianCalendar data = new GregorianCalendar(ano,mes-1,dia);
            data.setLenient(false);
            data.getTime();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
