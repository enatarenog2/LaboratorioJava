package laboratoriojava;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);
		 int opcion = 0;
		 //pantalla del menu
		 //ciclo do-while para que el programa no se cierre hasta que el usuario seleccione la opcion 11.
		 do {
			 System.out.println(">>>>>>>MENU<<<<<<<");
			 System.out.println("Elija una opcion: ");
			 System.out.println("1. Calculadora--------------------");
			 System.out.println("2. Validación de Contraseña-------");
			 System.out.println("3. Números Primos-----------------");
			 System.out.println("4. Suma de numeros pares----------");
			 System.out.println("5. Conversión de temperatura------");
			 System.out.println("6. Contador de vocales------------");
			 System.out.println("7. Calculo Factorial--------------");
			 System.out.println("8. Juego de adivinanza------------");
			 System.out.println("9. Paso por Referencia------------");
			 System.out.println("10. Tabla de multiplicar----------");
			 System.out.println("11. Salir---------------");
			 //Validar la entrada de la variable opcion con try-catch para que el programa no se rompa
			 try {
				 opcion = Integer.parseInt(sc.nextLine());
				 
				 // switch para que el usuario elija una opcion
				 
				 switch (opcion){
				 case 1: 
					calculadora();
					 break;
					 
				 case 2: 
					 validarContraseña();
					 break;
					 
				 case 3: 
					 numerosPrimos();
					 break;
					 
				 case 4: 
					sumaNumerosPares();
					 break;
					 
				 case 5: 
					 conversionTemperatura();
					 break;
				
				 case 6: 
					 contadorDeVocales();
					 break;
					 
				 case 7: 
					 calculoDeFactorial();
					 break;
					 
				 case 8: 
					 juegoAdivinanza();
					 break;
					 
				 case 9: 
					 pasoPorReferencia();
					 break;
					 
				 case 10: 
					 tablaDeMultiplicar();
					 break;
					 
				 case 11: 
					 System.out.println("Saliendo del programa..... ");
					 break;
				default:
					System.out.println("Opcion no valida");
					break;
				 }
				 
			 }catch (Exception e) {
	                System.out.println("Debe ingresar un número que sea valido.");
	            }
		 }while (opcion != 11);//le dice al programa que si el usuario no elige el 11 entonces el ciclo se sigue repitiendo
	

	}
//Metodos para cada ejercicio
// ////////////////////////////////////////////////////////////////////////////////	
//metodo 1 Calculadora
	public static void calculadora() {
		Scanner sc = new Scanner(System.in);
		//declarar las variables
		int num1;
		int num2;
		
		System.out.println("Ingrese el primer numero: ");
		 try {
			 num1 = Integer.parseInt(sc.nextLine());
			 }
		 catch (Exception e) {
			    System.out.println("Debe ingresar un número válido.");
			    return;
			}
		 
			System.out.println("Ingrese el segundo numero: ");
			 try {
				 num2 = Integer.parseInt(sc.nextLine());
				 }
			 catch (Exception e) {
				    System.out.println("Debe ingresar un número válido.");
				    return;//el return sirve para que la variable no se quede sin valor 
				}
		System.out.println("Seleccione que operacion desea realizar. ");
		System.out.println("1. Suma. ");
		System.out.println("2. Resta. ");
		System.out.println("3. Multiplicacion. ");
		System.out.println("4. Division. ");
		int opcionOperacion;
			 try {
				 opcionOperacion = Integer.parseInt(sc.nextLine());
				 }
			 catch (Exception e) {
				    System.out.println("Debe ingresar un número válido.");
				    return;}
		switch(opcionOperacion) {
		case 1: 
			System.out.println("Resultado: "+sumar(num1,num2));//se llama al metodo y se agregan las variables donde estan guardados los numeros que el usuario dio
			break;
		case 2: 
			System.out.println("Resultado: "+restar(num1,num2));
			break;
		case 3: 
			System.out.println("Resultado: "+multiplicar(num1,num2));
			break;
		case 4: 
			if (num2 == 0) {
		        System.out.println("No se puede dividir entre cero.");
		    } else {
		        System.out.println("Resultado: " + dividir(num1, num2));
		    }
		    break;
		default: 
			System.out.println("Opcion invalida. ");
			break;
			
		}
			 
	}
	// ///////////////////////////////////////////////////////////////////////////
	//metodo 2 Validar una contraseña
	public static void validarContraseña() {
		Scanner sc = new Scanner(System.in);
		int contraseñaCorrecta = 1234;
		int contraseñaUsuario = 0;
		do {
		System.out.println("Ingrese la contraseña correcta: ");
		try {
			 contraseñaUsuario = Integer.parseInt(sc.nextLine());
			 if(contraseñaUsuario != contraseñaCorrecta) {
				 System.out.println("Contraseña incorrecta, vuelva a intentar");
			 }
			 }
		 catch (Exception e) {
			    System.out.println("Debe ingresar caracteres validos");
			    }
		}while(contraseñaUsuario != contraseñaCorrecta);
		System.out.print("Acceso concedido");
	}
	// ////////////////////////////////////////////////////////////////////////////	
	//metodo 3 Numeros primos
	public static void numerosPrimos() {
		Scanner sc = new Scanner(System.in);
		int numPrimo=0;
		System.out.println("ingrese un numero: ");
		try {
			 numPrimo = Integer.parseInt(sc.nextLine());
			 }
		 catch (Exception e) {
			    System.out.println("Debe ingresar un número válido.");
			    return;
			}
	    boolean resultado = esPrimo(numPrimo);
		if(resultado) {
			System.out.println("El numero es primo");
		}else {
			System.out.println("El numero no es primo");
		}
		
	}
	// //////////////////////////////////////////////////////////////////////////
	//Metodo 4 suma de numeros pares
	public static void sumaNumerosPares() {
		Scanner sc = new Scanner(System.in);
		int numero=0 ;
		int suma = 0;
		System.out.println("Ingrese un numero: ");
		try {
			 numero = Integer.parseInt(sc.nextLine());
			 }
		 catch (Exception e) {
			    System.out.println("Debe ingresar un número válido.");
			}
		while(numero!=0) {
			
			if(numero%2==0) {//si el numero es par lo sumara si no es par no lo suma
				suma = suma+numero;
				
			}
			//pedir otro numero
			System.out.println("Ingrese otro numero (0 para terminar)");
			try {
				 numero = Integer.parseInt(sc.nextLine());
				 }
			 catch (Exception e) {
				    System.out.println("Debe ingresar un número válido.");
				    return;
				}
			
		}
	System.out.println("La suma de los numeros pares es: "+ suma);
	}
	// /////////////////////////////////////////////////////////////////////////
	//metodo 5 conversion de temperatura 
	public static void conversionTemperatura() {
		Scanner sc = new Scanner(System.in);
		double grados = 0.0;
		int seleccion = 0;
		System.out.println("Seleccione que conversion quiere hacer:");
		System.out.println("----------------------------------------");
		System.out.println("1. Celsius a Fahrenheit");
		System.out.println("2. Fahrenheit a Celsius");
		try {
			 seleccion = Integer.parseInt(sc.nextLine());
			 }
		 catch (Exception e) {
			    System.out.println("Debe ingresar un número válido.");
			    return;
			}
		System.out.println("Ingrese el numero de grados a convertir: ");
		try {
			 grados = Double.parseDouble(sc.nextLine());
			 }
		 catch (Exception e) {
			    System.out.println("Debe ingresar un número válido.");
			    return;
			}
		
		switch(seleccion) {
		case 1: 
			System.out.println("los grados Celsius a Fahrenheit son: "+celsiusAfahrenheit(grados) );
			break;
		case 2: 
			System.out.println("los grados  Fahrenheit a Celsius son: "+fahrenheitAcelsius(grados) );
			break;
		default :
			System.out.println("Opcion incorrecta...");
		}
		
		
	}
	// /////////////////////////////////////////////////////////////////////////
	//metodo 6	Contador de vocales
	public static void contadorDeVocales() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Ingrese un texto");
		String text = sc.nextLine();
		System.out.println("La cantidad de vocales del texto es: "+ contarvocales(text));
	
	}
	// ////////////////////////////////////////////////////////////////////////////////////
	//metodo 7	calculo de factorial
	public static void calculoDeFactorial() {
		Scanner sc = new Scanner(System.in);
		int numfact=0;
		System.out.println("Ingrese un numero: ");
		try {
			 numfact = Integer.parseInt(sc.nextLine());
			 }
		 catch (Exception e) {
			    System.out.println("Debe ingresar un número válido.");
			}
		System.out.println("El factorial del numero es: "+ factorial(numfact));
		
		
		
	}
	// //////////////////////////////////////////////////////////////////////////////////////////////////////////
	//metodo 8 juego de adivinanza
	public static void juegoAdivinanza() {
		Scanner sc = new Scanner(System.in);
	    int numeroAleatorio = (int)(Math.random() * 100) + 1;// operacion que genera un numero aleatorio
	    int intento = 0;

	    System.out.println("Ingrese un número entre 1 y 100");

	    do {
	        try {
	            intento = Integer.parseInt(sc.nextLine());
	        } catch (Exception e) {
	            System.out.println("Debe ingresar un número válido.");
	            continue; // vuelve a pedir número
	        }

	        if (intento > numeroAleatorio) {
	            System.out.println("El número es menor");
	        } 
	        else if (intento < numeroAleatorio) {
	            System.out.println("El número es mayor");
	        } 
	        else {
	            System.out.println("¡Correcto! Adivinaste el número");
	        }

	    } while (intento != numeroAleatorio);
		}
	// ////////////////////////////////////////////////////////////////////////////////////////////////
	//metodo 9 Paso por Referencia
	public static void pasoPorReferencia() {
		Scanner sc = new Scanner(System.in);
		Numeros n = new Numeros();
		System.out.println("Ingrese el primer numero: ");
		try {
	        n.a = Integer.parseInt(sc.nextLine());
	    } catch (Exception e) {
	        System.out.println("Debe ingresar un número válido.");
	        return;
	    }
		System.out.println("Ingrese el segundo numero: ");
		try {
	        n.b = Integer.parseInt(sc.nextLine());
	    } catch (Exception e) {
	        System.out.println("Debe ingresar un número válido.");
	        return;
	    }
	    System.out.println("Antes del intercambio:");
	    System.out.println("A = " + n.a);
	    System.out.println("B = " + n.b);

	    intercambiar(n);//llamar el metodo de intercambio

	    System.out.println("Después del intercambio:");
	    System.out.println("A = " + n.a);
	    System.out.println("B = " + n.b);
		
	}
	// ///////////////////////////////////////////////////////////////////////////////////////////////
	//Metodo 10 Tabla de Multiplicar
	public static void tablaDeMultiplicar() {
		Scanner sc = new Scanner(System.in);
		int numero = 0 ;
		System.out.println("Ingrese un numero: ");
		try {
            numero = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Debe ingresar un número válido.");
            return;
        }
		tablamultiplicar(numero);

	}
	// -----------------------------------------------------------------------------------------------
	// -----------------------------------------------------------------------------------------------
	//funciones de suma, resta, multiplicacion y division 
	public static int sumar(int a, int b){
		return a + b;
	}
	
	public static int restar(int a, int b){
		return a - b;
	}
	
	public static int multiplicar(int a, int b){
		return a * b;
	}
	public static int dividir(int a, int b){
		if(a==0) {
			System.out.println("NO se puede dividir dentro de 0. ");
			return 0;
		}
		else {
			return  a / b;
		}
	}
	// /////////////////////////////////////////////////////////////////////////////////////////////////
	//funcion para numero primo
	public static boolean esPrimo(int a){
		if(a<=1) {
			return false;
		}
		for(int i=2; i<a;i++) {
			if (a%i==0) {
				return false;
			}
			
		}
		
		return true;
	}
	// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//metodo para convertir de celsius a fahrenheit
	public static double celsiusAfahrenheit(double celsius) {
		return (celsius * 9 / 5) + 32;//formula para convertir de grados celsius a fahrenheit
	}
	// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//metodo para convertir de fahrenheit a celsius
	public static double fahrenheitAcelsius(double fahrenheit) {
		return (fahrenheit - 32) * 5 / 9; //formula para convertir de grados fahrenheit a celsius 
	}
	// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//metodo para contar las vocales de una cadena de texto
	public static int contarvocales(String texto) {
		int contador = 0;

	    texto = texto.toLowerCase(); // el .tolowersCase es para evitar problemas con mayúsculas

	    for (int i = 0; i < texto.length(); i++) {//length(); cuenta los caracteres que tiene el texto o cadena de texto

	        char letra = texto.charAt(i);// charAt(i) almacena la letra que esta en el espacio de la variable

	        if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
	            contador++;//operadores logicos que van revisando la cadena y al encontrar una vocal la suma a la variable contador
	        }
	    }

	    return contador;
	}
	// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	// metodo para calcular el factorial de un numero
	public static int factorial(int n) {
		int i;
		int resultado = n;
		if(n<0) {
			System.out.println("Numero invalido, intente otra vez con un numero entero. ");;
		}
		else if (n==0) {
			return 1;
		} 
		for (i=1;i<n;i++) {
			resultado = resultado * i;
		}
		return resultado;

	}
	// //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//clase para simular el paso por referencia en java
	static class Numeros{
		int a;
		int b;
	}
	// //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	// metodo para intercambiar numeros
	public static void intercambiar(Numeros n) {
	    int temp = n.a;
	    n.a = n.b;
	    n.b = temp;
	}
	// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	// metodo para tabla de multiplicar
	public static void tablamultiplicar(int num) {
		int resultadomultiplicacion = 0;
		int i;
		for(i=1;i<=10;i++){
			resultadomultiplicacion = num *i;
			System.out.println(num + "x" + i + "=" + resultadomultiplicacion);
		}
		
		
	}
}

