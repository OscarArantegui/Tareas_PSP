

import java.io.File;
import java.io.IOException;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ProyectoEntregableOscar {
    public static void main(String[] args) {
        String os = System.getProperty("os.name").toLowerCase();

        if(os.contains("linux")){//Ejecuta el comando en linux
            String comando = "ip";
            System.out.println("Comando a ejecutar: " + comando);

            try {
                ProcessBuilder pBuilder = new ProcessBuilder(new String[]{comando});
                Process p;

                File outputFile = new File("resultado_proceso-linux.txt");
                pBuilder.redirectOutput(outputFile);
                p = pBuilder.start();
                System.out.println("Salida redirigida a: " + outputFile.getAbsolutePath());

                int codigoRetorno = p.waitFor();
                System.out.println("\nFin de la ejecución del proceso hijo.");
                System.out.println("Codigo de la ejecución: " + codigoRetorno);
                if (codigoRetorno == 0) {
                    System.out.println("La ejecución fue correcta (Código 0).");
                } else {
                    System.err.println("La ejecución falló. Código de error: " + codigoRetorno);
                }
            } catch (IOException e) {
                System.err.println("IOException");
                e.printStackTrace();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }else{ //Ejecuta el comando en windows
            String comando = "ipconfig";
            System.out.println("Comando a ejecutar: " + comando);

            try {
                ProcessBuilder pBuilder = new ProcessBuilder(new String[]{comando});
                Process p;

                File outputFile = new File("resultado_proceso-windows.txt");
                pBuilder.redirectOutput(outputFile);
                p = pBuilder.start();
                System.out.println("Salida redirigida a: " + outputFile.getAbsolutePath());

                int codigoRetorno = p.waitFor();
                System.out.println("\nFin de la ejecución del proceso hijo.");
                System.out.println("Codigo de la ejecución: " + codigoRetorno);
                if (codigoRetorno == 0) {
                    System.out.println("La ejecución fue correcta (Código 0).");
                } else {
                    System.err.println("La ejecución falló. Código de error: " + codigoRetorno);
                }
            } catch (IOException e) {
                System.err.println("IOException");
                e.printStackTrace();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}