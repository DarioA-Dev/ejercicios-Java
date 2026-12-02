public class EjerciciosArrays3 {
    public static void main(String[] args) {
    /*
        1.-Contar números pares e impares
        Crear un array de 10 números y contar cuántos son pares y cuántos son impares.
        2.- Contar cuántos números positivos, negativos y ceros hay
        Crear un array de 8 números y contar cuántos son positivos, negativos y ceros.
        3.-Copiar un array en otro
        Crear un array de 5 elementos y copiar todos sus valores en otro array.
        4.-Desplazar los elementos una posición a la derecha
        Desplazar todos los elementos del array una posición a la derecha. El último elemento pasará a la primera posición.
        5.-Sumar dos arrays elemento a elemento
        Crear dos arrays de 5 elementos y guardar la suma de sus posiciones en un tercer array.
        6.-Comprobar si dos arrays son iguales
        Enunciado: Crear dos arrays y comprobar si tienen los mismos elementos en las mismas posiciones.
    */

        //Ejercicio 1
        int[]num = {1,2,3,4,5,6,7,8,9,10};
        double pairs = 0.0;

        for (int i = 0; i < 10; i++) {
            pairs = num[i] % 2;
            if (pairs == 0) {
                System.out.println(num[i] + " es par.");
            }
            else {
                System.out.println(num[i] + " no es par.");
            }
        }

        //Ejercicio 2
        int[]num2 = {1,0,-2,4,0,1,-3,0};
        int positives = 0;
        int negatives = 0;
        int zeros = 0;

        for (int i = 0; i < 8; i++) {
            if (num2[i] > 0) {
                positives++;
            }
            else if (num2[i] < 0) {
                negatives++;
            }
            else {
                zeros++;
            }
        }

        System.out.println("\n Hay " + positives + " positivos, " + negatives + " negativos y " + zeros + " ceros.");

        //Ejercicio 3
        int[]num3 = {1,2,3,4,5};
        int[]copy = new int[5];

        for (int i = 0; i < 5; i++) {
            copy[i] = num3[i];
            System.out.println(copy[i]);
        }

        //Ejercicio 4
        int[]num4 = {1,2,3,4,5};
        int last = num4[4];

        for (int i = 4; i > 0; i--) {
            num4[i] = num4[i - 1];
        }
        num4[0] = last;

        System.out.println("\n Array desplazado:");
        for (int i = 0; i < 5; i++) {
            System.out.print(num4[i] + " ");
        }
        System.out.println();

        //Ejercicio 5
        int[]array1 = {1,2,3,4,5};
        int[]array2 = {10,20,30,40,50};
        int[]sum = new int[5];

        System.out.println("\n Suma de los arrays:");
        for (int i = 0; i < 5; i++) {
            sum[i] = array1[i] + array2[i];
            System.out.print(sum[i] + " ");
        }
        System.out.println();

        //Ejercicio 6
        int[]first = {1,2,3,4,5};
        int[]second = {1,2,3,4,5};
        boolean equal = true;

        if (first.length != second.length) {
            equal = false;
        }
        else {
            for (int i = 0; i < first.length; i++) {
                if (first[i] != second[i]) {
                    equal = false;
                }
            }
        }

        if (equal) {
            System.out.println("\n Los arrays son iguales.");
        }
        else {
            System.out.println("\n Los arrays no son iguales.");
        }
    }
}
