import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int opcion = 0;

        while (opcion != 6) {
            System.out.println("1. Conversor de tipos (números y caracteres)");
            System.out.println("2. Calculadora geométrica y trigonométrica");
            System.out.println("3. Simulador de dados y estadísticas");
            System.out.println("4. Normalizador de unidades");
            System.out.println("5. Validador de cédulas simplificado");
            System.out.println("6. Extra");
            System.out.println("0. Salir");

            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    int opcion2 = -1;

                    while (opcion2 != 0) {
                        System.out.println("1. Ejercicio 1");
                        System.out.println("2. Ejercicio 2");
                        System.out.println("3. Ejercicio 3");
                        System.out.println("0. Salir");

                        opcion2 = sc.nextInt();
                        sc.nextLine();
                        switch (opcion2) {
                            case 1:
                                System.out.println("Ejercicio 1");
                                System.out.println("Ingrese un número entero");
                                int numEj1 = sc.nextInt();
                                double DoubleNumEj1 = (double) numEj1;
                                byte ByteNumEj1 = (byte) numEj1;
                                String StringNumEj1 = Integer.toString(numEj1);

                                System.out.println("Número ingresado: "+numEj1);
                                System.out.println("Número ingresado como DOUBLE es: " + DoubleNumEj1);
                                if (numEj1 < -128 || numEj1 > 127){
                                    System.out.println("El número ingresado está fuero del rango de números BYTE");
                                }else{
                                    System.out.println("Número ingresado como BYTE es: " + ByteNumEj1);
                                }
                                System.out.println("Número ingresado como STRING es: " + StringNumEj1);
                                break;
                            case 2:
                                System.out.println("Ejercicio 2");
                                System.out.println("Ingrese un número DOUBLE");
                                double numEj2 = sc.nextDouble();
                                int IntNumEj2 = (int) numEj2;
                                int IntNumEj2Redondeo = (int) Math.round(numEj2);
                                System.out.println("Número ingresado: "+numEj2);
                                System.out.println("Número ingresado como INT: "+IntNumEj2);
                                System.out.println("Número ingresado redondeado: "+IntNumEj2Redondeo);
                                break;
                            case 3:
                                System.out.println("Ejercicio 3");
                                System.out.println("Ingresa un caracter");
                                char charEj3 = sc.next().charAt(0);
                                int charEj3Unicode = (int) charEj3;
                                System.out.println("Caracter ingresado: "+charEj3);
                                System.out.println("Código unicode de caracter ingresado: "+charEj3Unicode);

                                System.out.println("Ingresa un código unicode (int)");
                                int numEj3 = sc.nextInt();
                                char char2Ej3 = (char)numEj3;
                                System.out.println("Código ingresado: "+numEj3);
                                System.out.println("Caracter correspondiente al código ingresado: "+char2Ej3);
                                break;
                            case 0:
                                System.out.println("Saliendo...");
                                break;
                            default:
                                System.out.println("Intenta de nuevo");
                        }
                    }
                    break;
                case 2:
                    int opcion3 = -1;

                    while (opcion3 != 0) {
                        System.out.println("1. Ejercicio 1");
                        System.out.println("2. Ejercicio 2");
                        System.out.println("0. Salir");

                        opcion3 = sc.nextInt();
                        sc.nextLine();
                        switch (opcion3) {
                            case 1:
                                System.out.println("Ejercicio 1");
                                System.out.println("Ingresar la base de un triángulo");
                                double base = sc.nextDouble();
                                System.out.println("Ingresar la altura de un triángulo");
                                double altura = sc.nextDouble();
                                double hipotenusa = Math.sqrt(Math.pow(base, 2) + Math.pow(altura, 2));

                                System.out.println("La base ingresada es: "+base);
                                System.out.println("La altura ingresada es: "+altura);
                                System.out.println("La hipotenusa da: "+hipotenusa);
                                break;
                            case 2:
                                System.out.println("Ejercicio 2");
                                System.out.println("Ingrese el radio de un círculo");
                                double radio = sc.nextDouble();
                                if (radio > 0){
                                    double circunferencia = (2 * Math.PI * radio);
                                    double area = Math.PI * Math.pow(radio,2);
                                    System.out.println("Radio ingreado: "+radio);
                                    System.out.println("Circunferencia: "+circunferencia);
                                    System.out.println("Área: "+area);
                                }else{
                                    System.out.println("El radio ingresado debe ser mayor a 0. Intente nuevamente.");
                                }
                                break;
                            case 0:
                                System.out.println("Saliendo...");
                                break;
                            default:
                                System.out.println("Intenta de nuevo");
                        }
                    }
                    break;
                case 3:
                    int N = 0;
                    try {
                        System.out.println("Ingrese la cantidad de lanzamientos (entre 10 y 1000)");
                        N = sc.nextInt();
                        if (N < 10 || N > 1000){
                            System.out.println("El número ingresado debe ser mayor o igual a 10 y menor o igual a 1000");
                            break;
                        }
                    }catch(NumberFormatException e){
                        System.out.println("Debe ingresar un número entero");
                        break;
                    }
                    int[] frecuencia = new int[13];
                    for(int i = 0; i < N; i++){
                        int dado1 = (int)(Math.random() * 6) + 1;
                        int dado2 = (int)(Math.random() * 6) + 1;
                        int suma = dado1 + dado2;
                        frecuencia[suma]++;
                    }
                    System.out.println("Frecuencia de cada suma");
                    for(int i = 2; i <= 12; i++){
                        System.out.println("Suma: " + i + ": " + frecuencia[i]);
                    }
                    break;
                case 4:
                    int opcion4 = -1;

                    while (opcion4 != 0) {
                        System.out.println("1. Ejercicio 1");
                        System.out.println("2. Ejercicio 2");
                        System.out.println("0. Salir");

                        opcion4 = sc.nextInt();
                        sc.nextLine();
                        switch (opcion4) {
                            case 1:
                                System.out.println("Ejercicio 1");
                                System.out.println("Ingresar una temperatura en °C");
                                double temperatura = sc.nextDouble();
                                double temperaturaF = (temperatura * 9/5) + 32;
                                double temperaturaK = temperatura + 273.15;

                                System.out.println("La temperatura ingresada en °C es: "+temperatura);
                                System.out.println("La temperatura ingresada en °F es: "+temperaturaF);
                                System.out.println("La temperatura ingresada en °K es: "+temperaturaK);
                                break;
                            case 2:
                                System.out.println("Ejercicio 2");
                                System.out.println("Ingrese un precio (sin IVA)");
                                double precio = sc.nextDouble();
                                System.out.println("Ingrese un porcentaje de IVA");
                                double IVA = sc.nextDouble();

                                System.out.println("El precio ingresado sin IVA es: "+precio);
                                System.out.println("El precio ingresado + IVA es: "+(precio+(precio*IVA)/100));
                                break;
                            case 0:
                                System.out.println("Saliendo...");
                                break;
                            default:
                                System.out.println("Intenta de nuevo");
                        }
                    }
                    break;
                case 5:
                    System.out.println("Ejercicio 5");
                    System.out.println("Ingrese su cédula (sin puntos ni guiones)");
                    String cedula = sc.nextLine();

                    if(cedula.length() < 8 || cedula.length() > 8){
                        System.out.println("La cédula ingresada debe tener 8 dígitos.");
                        break;
                    }

                    boolean esNumerica = true;
                    for(int i = 0; i < 7; i++){
                        if(!Character.isDigit(cedula.charAt(i))){
                            esNumerica = false;
                            break;
                        }
                    }
                    if(!esNumerica){
                        System.out.println("La cédula ingresada debe contener solo números");
                        break;
                    }
                    double suma = 0;
                    int min = 9;
                    int max = 0;
                    int par = 0;
                    int impar = 0;

                    for(int i = 0; i < cedula.length(); i++){
                        double digito = Character.getNumericValue(cedula.charAt(i));
                        suma += digito;
                    }
                    System.out.println("La suma de todos los dígitos es: "+suma);

                    System.out.println("El promedio de todos los dígitos es: " +(suma / cedula.length()));

                    for(int i = 0; i < cedula.length(); i++){
                        int digito = Character.getNumericValue(cedula.charAt(i));
                        if(digito < min){
                            min = digito;
                        }
                    }
                    System.out.println("El dígito menor es: "+min);

                    for(int i = 0; i < cedula.length(); i++){
                        int digito = Character.getNumericValue(cedula.charAt(i));
                        if(digito > max){
                            max = digito;
                        }
                    }
                    System.out.println("El dígito mayor es: "+max);

                    for(int i = 0; i < cedula.length(); i++){
                        int digito = Character.getNumericValue(cedula.charAt(i));
                        if(digito % 2 == 0){
                            par++;
                        }
                    }
                    System.out.println("La cédula ingresada tiene " + par + " números pares.");

                    for(int i = 0; i < cedula.length(); i++){
                        int digito = Character.getNumericValue(cedula.charAt(i));
                        if(digito % 2 != 0){
                            impar++;
                        }
                    }
                    System.out.println("La cédula ingresada tiene " + impar + " números impares.");
                    break;
                case 6:
                    System.out.println("Ingrese un texto");
                    String texto = sc.nextLine();
                    if(texto.length()>20){
                        String recortado = texto.substring(0,20) + "...";
                        System.out.println(recortado);
                    }
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Intenta de nuevo");
            }
        }
    }
}

