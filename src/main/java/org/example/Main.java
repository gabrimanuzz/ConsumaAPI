import org.example.API;

import static java.lang.IO.println;
import static java.lang.IO.readln;

void main() {
    API api = API.getInstance();

    try {
        while (true) {
            println(api.getTypeById(Integer.parseInt(readln("Inserisci un id tipo: "))));
        }
    } catch (Exception e) {
        System.err.println(e.getMessage());
    }
}