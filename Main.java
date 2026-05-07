import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bienvenido la Calculadora de Areas Basica");
            System.out.println("Escoje la figura de la cual necesitas el area \nEn el caso que sea un Circulo ingresa 1 \nEn el caso que sea un Cuadrado ingresa 2 \nEn el caso que sea un Rectangulo ingresa 3 \nEn el caso que sea un Triangulo ingresa 4 ");
            int op = sc.nextInt();

            switch (op){
                case 1:

                    System.out.println("Ingresa el Radio del Circulo: ");
                    double radio = sc.nextDouble();

                    System.out.println("El area del Circulo es: " + AreaCirculo(radio));

                    break;

                case 2:

                    System.out.println("Ingresa la base del Rectangulo: ");
                    double baseR = sc.nextDouble();
                    System.out.println("Ingresa la altura del Rectangulo: ");
                    double alturaR = sc.nextDouble();


                    System.out.println("El area del Rectangulo es: " + AreaRectangulo(baseR, alturaR));

                    break;

                case 3:

                    System.out.println("Ingresa uno de los 4 lados del Cuadrado: ");
                    double lado = sc.nextDouble();

                    System.out.println("El area del Cuadrado es: " + AreaCuadrado(lado));

                    break;

                case 4:

                    System.out.println("Ingresa la base del Triangulo: ");
                    double baseT = sc.nextDouble();
                    System.out.println("Ingresa la altura del Triangulo: ");
                    double alturaT = sc.nextDouble();

                    System.out.println("El area del Triangulo es: " + AreaTriangulo(baseT, alturaT));

                    break;

                default:
                    System.out.println("El numero que ingresaste no entra en las opciones");
                    break;

            }

        sc.close();

    }
        public static double AreaCirculo(double radio){
            return (radio * radio ) * 3.1426 ;
        }

        public static double AreaRectangulo(double base, double altura){
            return base * altura ;
        }

        public static double AreaCuadrado(double lado){
            return lado * lado ;
        }

        public static double AreaTriangulo(double base, double altura){
        return (base * altura) / 2 ;
    }

}


