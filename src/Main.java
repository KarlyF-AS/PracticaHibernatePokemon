import io.SerializarPokedex;
import io.SerializarPokemon;
import model.Adestrador;
import model.Pokedex;
import model.Pokemon;
import services.AdestradorServices;
import services.PokedexServices;
import services.PokemonService;
import io.AdestradorXML;
import io.PokedexXML;
import io.PokemonXML;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== SECUENCIA EJECUTADA CON OBXECTOS E MÉTODOS HIBERNATE ===");

        //      -- PARTE 1 --
        System.out.println("\n<----- PARTE 1: POKEDEX ----->");

        List<Pokedex> listaPokedex = new ArrayList<>();
        PokedexServices pokedexServices = new PokedexServices();

        System.out.println("1. Insertar 10 Pokemons na Pokedex");
        Pokedex pSaling = pokedexServices.crearPokedex("Slaking", new BigDecimal("500.12"), "Grande");
        Pokedex pButterfly = pokedexServices.crearPokedex("Butterfly", new BigDecimal("111.00"), "Bicho");
        Pokedex pEvee = pokedexServices.crearPokedex("Evee", new BigDecimal("1.00"), "Rata");
        Pokedex pEspeon = pokedexServices.crearPokedex("Espeon", new BigDecimal("111.12"), "Rata Rara");
        Pokedex pGlaceon = pokedexServices.crearPokedex("Glaceon", new BigDecimal("12345.10"), "Rata fria");
        Pokedex pVulpix = pokedexServices.crearPokedex("Vulpix", new BigDecimal("99.00"), "Rata fuego");
        Pokedex pNinetales = pokedexServices.crearPokedex("Ninetales", new BigDecimal("0.00"), "Perro fuego");
        Pokedex pArcanite = pokedexServices.crearPokedex("Arcanite", new BigDecimal("1.00"), "Eh perro gordo fuego");
        Pokedex pBlaziken = pokedexServices.crearPokedex("Blaziken", new BigDecimal("2.00"), "Pollo fuego");
        Pokedex pRapidash = pokedexServices.crearPokedex("Rapidash", new BigDecimal("12312312.00"), "Caballo fuego");

        System.out.println("\n2. Listar pokedex");
        listaPokedex = pokedexServices.listarPokedex();
        for (Pokedex pokedex : listaPokedex) {
            System.out.println(pokedex);
        }

        System.out.println("\n3. Modificar 2 pokedex");
        pokedexServices.actualizarPokedex(1L, "Slaking", new BigDecimal("500.12"), "Grande actualizado");
        pokedexServices.actualizarPokedex(2L, "Butterfly", new BigDecimal("5.02"), "Bicho actualizado");

        System.out.println("\n4. Listar pokedex modificada");
        List<Pokedex> listaPokedexActualizada = pokedexServices.listarPokedex();
        listaPokedexActualizada.forEach(System.out::println);

        //                       <--------------- PARTE 2 ------------->
        System.out.println("\n<----- PARTE 2: ADESTRADORES ----->");
        AdestradorServices adestradorServices = new AdestradorServices();
        List<Adestrador> listaAdestrador = new ArrayList<>();

        System.out.println("\n1. Insertar 2 Adestradores");
        Adestrador aGary = adestradorServices.crearAdestrador("Gary", LocalDate.of(1996, 5, 16));
        Adestrador aAsh = adestradorServices.crearAdestrador("Ash", LocalDate.of(1996, 1, 12));

        System.out.println("\n2. Listar Adestradores");
        listaAdestrador = adestradorServices.listarAdestradores();
        listaAdestrador.forEach(System.out::println);

        System.out.println("\n3. Modificar 2 Adestradores");
        adestradorServices.actualizarAdestrador(1L, "GarryActualizado", LocalDate.of(1994, 1, 24));
        adestradorServices.actualizarAdestrador(2L, "AshActualizado", LocalDate.of(1995, 9, 16));

        System.out.println("\n4. Listar Adestradores modificados");
        List<Adestrador> listaAdestradorActualizada = adestradorServices.listarAdestradores();
        listaAdestradorActualizada.forEach(System.out::println);

        // toXML pokemons y adestradores
        AdestradorXML adestradorXML = new AdestradorXML();
        PokedexXML pokedexXML = new PokedexXML();

        System.out.println("\n5. Creando ficheros XML de Adestradores y Pokedex");
        adestradorXML.crearAdestradorXML(listaAdestradorActualizada, "adestradores.xml");
        pokedexXML.crearPokedexXML(listaPokedexActualizada, "pokedex.xml");

        //                   <------- PARTE 3 -------->
        System.out.println("\n<----- PARTE 3: POKEMON ----->");

        PokemonService pokemonService = new PokemonService();

        System.out.println("\n1. Insertar 12 Pokemons 6 para cada adestrador");
        // Pokémon para Gary
        pokemonService.crearPokemon("Slaking", LocalDate.of(2020, 1, 1), pSaling, aGary);
        pokemonService.crearPokemon("Butterfly", LocalDate.of(2019, 2, 2), pButterfly, aGary);
        pokemonService.crearPokemon("Evee", LocalDate.of(2018, 3, 3), pEvee, aGary);
        pokemonService.crearPokemon("Espeon", LocalDate.of(2017, 4, 4), pEspeon, aGary);
        pokemonService.crearPokemon("Glaceon", LocalDate.of(2016, 5, 5), pGlaceon, aGary);
        pokemonService.crearPokemon("Vulpix", LocalDate.of(2015, 6, 6), pVulpix, aGary);

        // Pokémon para Ash
        pokemonService.crearPokemon("Ninetales", LocalDate.of(2020, 7, 7), pNinetales, aAsh);
        pokemonService.crearPokemon("Arcanite", LocalDate.of(2019, 8, 8), pArcanite, aAsh);
        pokemonService.crearPokemon("Blaziken", LocalDate.of(2018, 9, 9), pBlaziken, aAsh);
        pokemonService.crearPokemon("Rapidash", LocalDate.of(2017, 10, 10), pRapidash, aAsh);
        pokemonService.crearPokemon("Evee", LocalDate.of(2016, 11, 11), pEvee, aAsh);
        pokemonService.crearPokemon("Glaceon", LocalDate.of(2015, 12, 12), pGlaceon, aAsh);

        System.out.println("\n2. Listar Pokemons de la tabla Pokemon");
        List<Pokemon> todosPokemons = pokemonService.listarPokemons();
        todosPokemons.forEach(System.out::println);

        // NUEVO: SERIALIZACIÓN Y XML COMPLETOS
        System.out.println("\n3. Exportar dúas entradas da Pokedex serializadas");
        SerializarPokedex.serializarPokedex(listaPokedexActualizada, "pokedex_serializadas.dat");

        System.out.println("4. Exportar en XML dúas entradas de Adestrador");
        adestradorXML.crearAdestradorXML(listaAdestradorActualizada.subList(0, Math.min(2, listaAdestradorActualizada.size())), "adestradores_export.xml");

        System.out.println("5. Exportar dúas entradas de Pokémon serializadas");
        SerializarPokemon.serializarPokemon(todosPokemons, "pokemon_serializadas.dat");

        System.out.println("6. Exportar en XML dúas entradas de Pokémon");
        PokemonXML pokemonXML = new PokemonXML();
        pokemonXML.crearPokemonXML(todosPokemons.subList(0, Math.min(2, todosPokemons.size())), "pokemon_export.xml");

        System.out.println("\n7. Modificar 4 Pokemons");
        List<Pokemon> pokemons = pokemonService.listarPokemons();
        for (int i = 0; i < 4 && i < pokemons.size(); i++) {
            pokemonService.actualizaNombrePokemon(pokemons.get(i).getId(), pokemons.get(i).getNome() + "Modificado");
        }

        System.out.println("\n8. Mostrar Pokemons modificados");
        pokemonService.listarPokemons().forEach(System.out::println);

        System.out.println("\n9. Importar dúas Pokedex serializadas e restaurar datos");
        Pokedex[] pokedexImportadas = SerializarPokedex.deserializarPokedex("pokedex_serializadas.dat");
        for (Pokedex p : pokedexImportadas) {
            if (p != null) {
                pokedexServices.actualizarPokedex(p);
                System.out.println("Pokedex restaurada: " + p.getNome());
            }
        }

        System.out.println("10. Importar dúas Pokémon serializadas e restaurar datos");
        Pokemon[] pokemonImportados = SerializarPokemon.deserializarPokemon("pokemon_serializadas.dat");
        for (Pokemon pk : pokemonImportados) {
            if (pk != null) {
                pokemonService.actualizarPokemon(pk);
                System.out.println("Pokémon restaurado: " + pk.getNome());
            }
        }

        System.out.println("\n11. Lista-los datos das táboas");
        System.out.println("--- POKEDEX ---");
        pokedexServices.listarPokedex().forEach(System.out::println);

        System.out.println("--- ADESTRADORES ---");
        adestradorServices.listarAdestradores().forEach(System.out::println);

        System.out.println("--- POKEMONS ---");
        pokemonService.listarPokemons().forEach(System.out::println);

        System.out.println("\n12. Eliminar tódo-los datos das táboas");
        pokemonService.elimarTodosPokemons();
        adestradorServices.eliminarTodosAdestradores();
        pokedexServices.eliminarTodaPokedex();

        System.out.println("\n=== SECUENCIA COMPLETADA EXITOSAMENTE ===");
    }
}