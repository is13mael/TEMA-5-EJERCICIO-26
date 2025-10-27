public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.print("Introduzca un número entero: ");
            int numEntero = Integer.parseInt(System.console().readLine());
            System.out.print("Introduzca un dígito: ");
            int numDig = Integer.parseInt(System.console().readLine());

            String numero2 = String.valueOf(Math.abs(numEntero));
            String patron = String.valueOf(numDig);

            boolean encontrado = false;
            String posiciones = "";

            for (int i = 0; i <= numero2.length() - patron.length(); i++) {
                String sub = numero2.substring(i, i + patron.length());
                if (sub.equals(patron)) {
                    posiciones += (i + 1) + " ";
                    encontrado = true;
                }
            }

            if (encontrado) {
                System.out.println("Contando de izquierda a derecha, el " + patron +
                        " aparece dentro de " + numEntero +
                        " en las siguientes posiciones: " + posiciones + ".");
            } else {
                System.out.println("Contando de izquierda a derecha, el " + patron +
                        " no aparece dentro de " + numEntero + ".");
            }
        } catch (NumberFormatException e) {
            System.out.println("Número erroneo");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un erroneo inesperado");
        }
    }
}