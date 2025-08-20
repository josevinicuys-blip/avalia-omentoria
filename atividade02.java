public class atividade02 {
public static void main(String[] args){
    // temperatura fixa em celsuius para exemplo
    double celsius=30.0;
    //conversões
    double fahrenheit =(celsius * 9 / 5 ) + 32;
    double kelvin = celsius + 273.15;
    // saida formatada
    System.out.println("\npráticas\n");
    System.out.printf("Temperatura em celsius:%.1fºc\n", celsius);
    System.out.printf("Temperatura em fahrenheit:%.1fºF\n", fahrenheit);
    System.out.printf("Temperatura em kelvin:%.2f k\n",kelvin);
}
}

