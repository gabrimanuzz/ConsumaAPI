

import org.example.API;
import org.example.Database;
import org.example.Pokemon;

import static java.lang.IO.println;
import static java.lang.IO.readln;

void main() {
    try {
        Database db = Database.getInstance();
        API api = API.getInstance();

        while (true) {
            String input = readln("Inserisci nome o ID del Pokémon (o 'esci'): ").trim();

            if (input.equalsIgnoreCase("esci")) {
                break;
            }
            if (input.isEmpty()) {
                continue;
            }

            Pokemon pokemon = db.getPokemon(input);

            if (pokemon != null) {
                println("trovato nel database:");
            } else {
                println("non presente nel db, cerco su api");
                pokemon = api.getPokemonByName(input);

                if (pokemon == null) {
                    println("nessun Pokémon trovato con: " + input);
                    continue;
                }

                db.insertPokemon(pokemon);
                println("salvato nel database:");
            }

            stampaPokemon(pokemon);
        }
    } catch (Exception e) {
        System.err.println(e.getMessage());
    }
}

private void stampaPokemon(Pokemon p) {
    String tipo1 = !p.types().isEmpty() ? p.types().get(0).type().name() : "nessuno";
    String tipo2 = p.types().size() > 1 ? p.types().get(1).type().name() : null;

    println("ID: " + p.id());
    println("Nome: " + p.name());
    println("Tipo 1: " + tipo1);
    if (tipo2 != null) {
        println("Tipo 2: " + tipo2);
    }
    println("------------------------");
}