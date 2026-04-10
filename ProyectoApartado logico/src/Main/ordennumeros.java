package Main;

import java.util.Arrays;

public class ordennumeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] num = {250, 100, 23, 145, 122, 432, 107, 109, 265, 194, 1};
	        int maximo = num[0];
	        for (int n : num) {
	            if (n > maximo) {
	                maximo = n;
	            }
	        }
	        System.out.println("Puse dos formas de ordenarlos"+"\nLa primera fue una logica mas extensa donde tomo todos los numeros,\n luego agarro el número mas grande y con el for que vaya del menor al mayor de los numeros que puse \n \n FORMA UNO:");
	        System.out.println("Para la forma 2, investigando me aparecio lo que es 'sort', el cual siempre los ordena de menor a mayor o alfabeticamente si son palabras");
	        for (int i = 1; i <= maximo; i++) {
	            for (int num1 : num) {
	                if (num1 == i) {
	                	
	                    System.out.print(num1 + " ");
	}
		    }}

	System.out.println("\n FORMA 2: ");
	int[] numeros = {250, 100, 23, 145, 122, 432, 107, 109, 265, 194, 1};

    Arrays.sort(numeros);

    for (int n : numeros) {
        System.out.print(n+" ");
    }
	}
}
