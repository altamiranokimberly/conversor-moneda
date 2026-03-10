import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 7) {

            System.out.println("********************");
            System.out.println("Sea bienvenido al conversor de monedas");
            System.out.println("1) Dólar -> Peso Argentino");
            System.out.println("2) Peso Argentino -> Dólar");
            System.out.println("3) Dólar -> Real Brasileño");
            System.out.println("4) Real Brasileño -> Dólar");
            System.out.println("5) Dólar -> Peso Colombiano");
            System.out.println("6) Peso Colombiano -> Dólar");
            System.out.println("7) Salir");
            System.out.println("Elija una opción válida");
            System.out.println("***********************");

            opcion = teclado.nextInt();

            if (opcion == 7) {
                System.out.println("Programa finalizado");
                break;
            }

            System.out.println("Ingrese el valor que desea convertir:");
            double cantidad = teclado.nextDouble();

            String monedaBase = "";
            String monedaDestino = "";

            switch (opcion) {

                case 1:
                    monedaBase = "USD";
                    monedaDestino = "ARS";
                    break;

                case 2:
                    monedaBase = "ARS";
                    monedaDestino = "USD";
                    break;

                case 3:
                    monedaBase = "USD";
                    monedaDestino = "BRL";
                    break;

                case 4:
                    monedaBase = "BRL";
                    monedaDestino = "USD";
                    break;

                case 5:
                    monedaBase = "USD";
                    monedaDestino = "COP";
                    break;

                case 6:
                    monedaBase = "COP";
                    monedaDestino = "USD";
                    break;
            }

            try {

                ConsultaConversion consulta = new ConsultaConversion();
                double tasa = consulta.obtenerTasa(monedaBase, monedaDestino);

                double resultado = cantidad * tasa;

                System.out.println("Resultado: El valor de "+cantidad+" ["+monedaBase +"] es de " + resultado + " [ " + monedaDestino+"]");

            } catch (Exception e) {
                System.out.println("Error en la conversión");
            }

        }
    }
}
