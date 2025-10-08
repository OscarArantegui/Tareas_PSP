//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Ejemplo_propiedadesRuntime {
            // Referencia al entorno de ejecución actual
            Runtime rd=Runtime.getRuntime();

            void mostrarInfo(){
                // r.availableProcessors() processadores disponibles
                System.out.println(this.rd.availableProcessors());
            }

            void mostraEntorno() {
                // r.totalMemory() cantidad memoria reservada para JVM
                System.out.println("Mem Total: " + this.rd.totalMemory());

                // r.freeMemory() indica memoria libre en la JVM
                System.out.println("Mem Libre: " + this.rd.freeMemory());


            }
            void NetejaFem () {
                this.rd.gc();
            }
                public static void main(String[] args) throws Exception {

                    Ejemplo_propiedadesRuntime rd=new Ejemplo_propiedadesRuntime();

                    rd.mostrarInfo();
                    System.out.println("\nEstado inicial..");

                    //Llenamos la memoria
                    rd.mostraEntorno();
                    for(int i=0;i<=10000;i++){
                        new Object();
                    }

                    System.out.println("\nEstado después de crear 10.000 objects");
                    rd.mostraEntorno();

                    // Llamamos al colector de basura
                    rd.NetejaFem();

                    System.out.println("\nEstado colector de basura");
                    rd.mostraEntorno();
                }
            }