package control;

import java.util.LinkedHashMap;
import java.util.Map;
import modelo.Administrativo;
import modelo.Docente;
import modelo.Estudiante;
import modelo.Persona;
import vista.Entrada;

public class Controlador {
    private static final String[] PREGUNTAS = {
        "¿La explicación del docente es clara?",
        "¿El docente tiene un buen manejo del tema?",
        "¿El docente es puntual?"
    };

    private Entrada objE;
    // Registros guardados en memoria: identificación -> ficha
    private Map<String, String> registros = new LinkedHashMap<>();

    public Controlador() {
        this.objE = new Entrada();
    }

    public void iniciar() {
        while (true) {
            int opc = objE.leerEntero("\n===== MENÚ ====="
                    + "\n1. Registrar administrativo"
                    + "\n2. Registrar estudiante"
                    + "\n3. Registrar docente"
                    + "\n4. Ver todos los registros"
                    + "\n5. Buscar por identificación"
                    + "\n6. Eliminar registro"
                    + "\n7. Salir"
                    + "\nSeleccione una opción: ");

            switch (opc) {
                case 1:
                    registrarAdministrativo();
                    break;
                case 2:
                    registrarEstudiante();
                    break;
                case 3:
                    registrarDocente();
                    break;
                case 4:
                    verRegistros();
                    break;
                case 5:
                    buscarRegistro();
                    break;
                case 6:
                    eliminarRegistro();
                    break;
                case 7:
                    objE.mostrar("Saliendo del programa...");
                    return;
                default:
                    objE.mostrar("Error: opción no existe...");
            }
        }
    }

    private void verRegistros() {
        if (registros.isEmpty()) {
            objE.mostrar("No hay registros.");
            return;
        }
        for (String ficha : registros.values()) {
            objE.mostrar("\n" + ficha);
        }
        objE.mostrar("\nTotal de registros: " + registros.size());
    }

    private void buscarRegistro() {
        String ficha = registros.get(objE.leerTexto("Identificación a buscar:"));
        objE.mostrar(ficha != null ? ficha : "No existe un registro con esa identificación.");
    }

    private void eliminarRegistro() {
        String id = objE.leerTexto("Identificación a eliminar:");
        if (!registros.containsKey(id)) {
            objE.mostrar("No existe un registro con esa identificación.");
        } else if (objE.validar("¿Seguro que desea eliminarlo? (SI/NO): ")) {
            registros.remove(id);
            objE.mostrar("Registro eliminado.");
        }
    }

    private void guardar(Persona objP, String tipo, String datos) {
        registros.put(objP.getId(), "Tipo: " + tipo + "\n" + datos);
        objE.mostrar("Datos: \n" + datos);
    }

    private void registrarAdministrativo() {
        Administrativo objA = new Administrativo();
        registrarDatosB(objA);
        objA.setCargo(objE.leerTexto("Cargo: "));
        objA.setSalario(objE.leerPesos("Salario: "));
        guardar(objA, "Administrativo", objA
                + "\nEdad: " + objA.edad()
                + "\nSalud: " + objA.salud()
                + "\nPensión: " + objA.pension()
                + "\nSubsidio de transporte: " + objA.SubTrans()
                + "\nSueldo: " + objA.sueldo());
    }

    private void registrarEstudiante() {
        Estudiante objEs = new Estudiante();
        registrarDatosB(objEs);
        objEs.setCod(objE.leerTexto("Código: "));

        double[] notas = new double[3];
        for (int i = 0; i < notas.length; i++) {
            notas[i] = objE.leerDecimal("Nota " + (i + 1) + ": ", 0, 5);
        }
        objEs.setNotas(notas);

        guardar(objEs, "Estudiante", objEs
                + "\nPromedio: " + String.format("%.2f", objEs.Promedio()));
    }

    private void registrarDocente() {
        Docente objD = new Docente();
        registrarDatosB(objD);
        objD.setEspec(objE.leerTexto("Áreas específicas: "));

        boolean[] respuestas = new boolean[PREGUNTAS.length];
        for (int i = 0; i < PREGUNTAS.length; i++) {
            respuestas[i] = objE.validar(PREGUNTAS[i] + " (SI/NO): ");
        }

        guardar(objD, "Docente", objD
                + "\nEvaluación docente: "
                + String.format("%.1f%%", objD.EvaluacionD(respuestas)));
    }

    private void registrarDatosB(Persona objP) {
        String id = objE.leerTexto("Identificación:");
        while (registros.containsKey(id)) {
            objE.mostrar("Error: esa identificación ya está registrada.");
            id = objE.leerTexto("Identificación:");
        }
        objP.setId(id);
        objP.setNom(objE.leerTexto("Nombre:"));
        objP.setTel(objE.leerTexto("Teléfono:"));
        objP.setEmail(objE.leerTexto("Email:"));
        objP.setfNac(objE.leerFecha("Fecha de Nacimiento (dd/mm/aaaa):"));
    }
}
