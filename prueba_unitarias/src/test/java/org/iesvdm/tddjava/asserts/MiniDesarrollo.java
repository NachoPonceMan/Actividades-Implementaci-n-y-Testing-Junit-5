package org.iesvdm.tddjava.asserts;

public class MiniDesarrollo {

    public MiniDesarrollo() {
    }

    // ============================================================
    // EJERCICIO 1: countDigitOccurrences
    // Cuenta cuántas veces aparece un dígito dentro de un número.
    // ============================================================
    public int countDigitOccurrences(int numero, int digito) {
        int contador = 0;
        if (numero == 0 && digito == 0) {
            return 1;
        }

        while (numero > 0) {
            int currentDigit = numero % 10;

            if (currentDigit == digito) {
                contador++;
            }

            numero /= 10;
        }

        return contador;
    }

    // ============================================================
    // EJERCICIO 2: firstIndexOf
    // Devuelve el primer índice donde aparece un valor en un array.
    // ============================================================
    public int firstIndexOf(int[] array, int valor) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == valor) {
                return i;
            }
        }
        return -1;
    }

    // ============================================================
    // EJERCICIO 3: lastIndexOf
    // Devuelve el último índice donde aparece un valor en un array.
    // ============================================================
    public int lastIndexOf(int[] array, int valor) {
        int indice = -1;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == valor) {
                indice = i;
            }
        }
        return indice;
    }

    // ============================================================
    // EJERCICIO 4: reverseCopy
    // Devuelve una copia invertida del array original.
    // ============================================================
    public int[] reverseCopy(int[] array) {
        int[] reverso = new int[array.length];

        for (int i = 0; i < array.length; i++) {
            reverso[i] = array[array.length - 1 - i];
        }

        return reverso;
    }

    // ============================================================
    // EJERCICIO 5: sumGreaterThan
    // Suma los valores del array que sean mayores que un máximo dado.
    // ============================================================
    public int sumGreaterThan(int[] array, int maximo) {
        int sum = 0;

        for (int n : array) {
            if (n > maximo) {
                sum += n;
            }
        }

        return sum;
    }

    // ============================================================
    // EJERCICIO 6: countEvenNumbers
    // Cuenta cuántos números pares hay en un array.
    // ============================================================
    int countEvenNumbers(int[] array) {
        int contador = 0;

        for (int n : array) {
            if (n % 2 == 0) {
                contador++;
            }
        }
        return contador;
    }

    // ============================================================
    // EJERCICIO 7: duplicateChars
    // Duplica cada carácter de una cadena.
    // ============================================================
    String duplicateChars(String recorrer) {
        String resultado = "";

        for (int i = 0; i < recorrer.length(); i++) {
            resultado = resultado + recorrer.charAt(i) + recorrer.charAt(i);
        }

        return resultado;
    }

    // ============================================================
    // EJERCICIO 8: removeChar
    // Elimina todas las apariciones de un carácter en una cadena.
    // ============================================================
    String removeChar(String recorrer, char letra) {
        String resultado = "";

        for (int i = 0; i < recorrer.length(); i++) {
            if (recorrer.charAt(i) != letra) {
                resultado = resultado + recorrer.charAt(i);
            }
        }

        return resultado;
    }

    // ============================================================
    // EJERCICIO 9: countWords
    // Cuenta cuántas palabras hay en una cadena separada por espacios.
    // ============================================================
    int countWords(String palabra) {
        int contador = 0;
        boolean valida = false;

        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) != ' ') {
                if (!valida) {
                    contador++;
                    valida = true;
                }
            } else {
                valida = false;
            }
        }
        return contador;
    }

    // ============================================================
    // EJERCICIO 10: isPalindrome
    // Comprueba si una cadena es un palíndromo.
    // ============================================================
    boolean isPalindrome(String palabra) {
        for (int i = 0; i < palabra.length() / 2; i++) {
            if (palabra.charAt(i) != palabra.charAt(palabra.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    // ============================================================
    // EJERCICIO 11: startsAndEndsWithSameChar
    // Devuelve true si la cadena empieza y termina con el mismo carácter.
    // ============================================================
    boolean startsAndEndsWithSameChar(String str) {
        if (str.isEmpty()) return false;
        return str.charAt(0) == str.charAt(str.length() - 1);
    }

    // ============================================================
    // EJERCICIO 12: splitInHalf
    // Divide una cadena en dos mitades. Si es impar, la segunda es mayor.
    // ============================================================
    String[] splitInHalf(String str) {
        int mid = str.length() / 2;
        return new String[]{
                str.substring(0, mid),
                str.substring(mid)
        };
    }

    // ============================================================
    // EJERCICIO 13: replaceDigit
    // Sustituye todas las apariciones de un dígito por otro.
    // ============================================================
    int replaceDigit(int number, int oldDigit, int newDigit) {
        String numStr = String.valueOf(number);
        StringBuilder sb = new StringBuilder();

        for (char c : numStr.toCharArray()) {
            if (c == (char) ('0' + oldDigit)) {
                sb.append(newDigit);
            } else {
                sb.append(c);
            }
        }
        return Integer.parseInt(sb.toString());
    }

    // ============================================================
    // EJERCICIO 14: mergeAlternating
    // Mezcla dos cadenas alternando sus caracteres.
    // ============================================================
    String mergeAlternating(String str1, String str2) {
        StringBuilder sb = new StringBuilder();
        int max = Math.max(str1.length(), str2.length());

        for (int i = 0; i < max; i++) {
            if (i < str1.length()) sb.append(str1.charAt(i));
            if (i < str2.length()) sb.append(str2.charAt(i));
        }
        return sb.toString();
    }

    // ============================================================
    // EJERCICIO 15: commonPrefixLength
    // Devuelve la longitud del prefijo común entre dos cadenas.
    // ============================================================
    int commonPrefixLength(String str1, String str2) {
        int len = Math.min(str1.length(), str2.length());
        int count = 0;

        for (int i = 0; i < len; i++) {
            if (str1.charAt(i) == str2.charAt(i)) count++;
            else break;
        }
        return count;
    }

    // ============================================================
    // EJERCICIO 16: maxInArray
    // Devuelve el valor máximo de un array. Lanza excepción si está vacío.
    // ============================================================
    int maxInArray(int[] array) {
        if (array.length == 0) throw new IllegalArgumentException("Array vacío");
        int max = array[0];
        for (int n : array) {
            if (n > max) max = n;
        }
        return max;
    }

    // ============================================================
    // EJERCICIO 17: minPosition
    // Devuelve la posición del mínimo valor del array.
    // ============================================================
    int minPosition(int[] array) {
        if (array.length == 0) return -1;
        int min = array[0];
        int pos = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
                pos = i;
            }
        }
        return pos;
    }

    // ============================================================
    // EJERCICIO 18: containsOnlyLetters
    // Devuelve true si la cadena contiene solo letras.
    // ============================================================
    boolean containsOnlyLetters(String str) {
        if (str.isEmpty()) return false;
        for (char c : str.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }

    // ============================================================
    // EJERCICIO 19: scalarProductOfArrays
    // Calcula el producto escalar entre dos arrays del mismo tamaño.
    // ============================================================
    int scalarProductOfArrays(int[] array1, int[] array2) {
        if (array1.length != array2.length)
            throw new IllegalArgumentException("Longitudes distintas");

        int sum = 0;
        for (int i = 0; i < array1.length; i++) {
            sum += array1[i] * array2[i];
        }
        return sum;
    }

    // ============================================================
    // EJERCICIO 20: countCharBlocks
    // Cuenta cuántos bloques consecutivos de un carácter existen.
    // ============================================================
    int countCharBlocks(String str, char c) {
        int blocks = 0;
        boolean inside = false;

        for (char ch : str.toCharArray()) {
            if (ch == c) {
                if (!inside) {
                    blocks++;
                    inside = true;
                }
            } else {
                inside = false;
            }
        }
        return blocks;
    }
}
