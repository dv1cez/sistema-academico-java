package vista;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;
import modelo.Fecha;

public class Entrada {
    private Scanner entrada;

    public Entrada() {
        this.entrada = new Scanner(System.in);
    }

    public String leerTexto(String msg) {
        while (true) {
            System.out.println(msg);
            String texto = entrada.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            mostrar("Error: el campo no puede estar vacío.");
        }
    }

    public int leerEntero(String msg) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(msg));
            } catch (NumberFormatException e) {
                mostrar("Error: ingrese un número entero.");
            }
        }
    }

    public double leerDecimal(String msg, double min, double max) {
        while (true) {
            try {
                double valor = Double.parseDouble(leerTexto(msg).replace(',', '.'));
                if (valor >= min && valor <= max) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // se muestra el mismo mensaje de abajo
            }
            mostrar("Error: ingrese un número entre " + min + " y " + max + ".");
        }
    }

    /** Lee un valor en pesos; acepta puntos de miles (2.000.000). */
    public double leerPesos(String msg) {
        while (true) {
            String texto = leerTexto(msg);
            if (texto.matches("\\d+|\\d{1,3}(\\.\\d{3})+")) {
                return Double.parseDouble(texto.replace(".", ""));
            }
            mostrar("Error: ingrese un valor en pesos, sin decimales.");
        }
    }

    public Fecha leerFecha(String msg) {
        while (true) {
            String[] partes = leerTexto(msg).split("/");
            try {
                if (partes.length == 3) {
                    int dd = Integer.parseInt(partes[0]);
                    int mm = Integer.parseInt(partes[1]);
                    int aa = Integer.parseInt(partes[2]);
                    LocalDate fecha = LocalDate.of(aa, mm, dd);
                    if (aa >= 1900 && !fecha.isAfter(LocalDate.now())) {
                        return new Fecha(dd, mm, aa);
                    }
                }
            } catch (NumberFormatException | DateTimeException e) {
                // se muestra el mismo mensaje de abajo
            }
            mostrar("Error: fecha no válida. Use dd/mm/aaaa.");
        }
    }

    public void mostrar(String msg) {
        System.out.println(msg);
    }

    public boolean validar(String msg) {
        String respuesta = leerTexto(msg).toLowerCase();
        return respuesta.equals("1") || respuesta.equals("si") || respuesta.equals("sí");
    }
}
