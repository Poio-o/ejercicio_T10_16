
import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        HashMap<String, String> paises = new HashMap<>();
        paises.put("España", "Madrid");
        paises.put("Portugal", "Lisboa");
        paises.put("Alemania", "Berlín");

        boolean fin = false;
        while (true) {
            String paisBuscar = System.console().readLine("Escribe el nombre de un país y te diré su capital: ");

            if (paisBuscar.equals("salir")) {
                fin = true;
            }

            if (!fin) {
                boolean encontrado = false;
                for (String pais : paises.keySet()) {
                    if (pais.equals(paisBuscar)) {
                        System.out.printf("La capital de %s es %s%n", pais, paises.get(pais));
                        encontrado = true;
                        break;
                    }
                }

                if (!encontrado) {
                    String capitalNueva = System.console()
                            .readLine("No conozco la respuesta ¿cuál es la capital de %s?: ", paisBuscar);
                    paises.put(paisBuscar, capitalNueva);
                    System.out.println("Gracias por enseñarme nuevas capitales");
                }
            }
        }

    }
}
