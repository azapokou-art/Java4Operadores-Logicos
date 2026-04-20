public class questao3 {

    public static void main(String[] args) {

        float salarioBruto = 2000;
        float adicionalNptuno = 500;
        float horasExtras = 100;
        float descontos = 200;
        float salarioLiquido = salarioBruto + adicionalNptuno + (horasExtras * 5) - descontos;


        System.out.println(salarioLiquido);

    }
}
