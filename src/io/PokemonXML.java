package io;

import model.Pokemon;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import java.io.File;
import java.util.List;

public class PokemonXML {

    public void crearPokemonXML(List<Pokemon> pokemonList, String filename) {
        try {
            // Crear wrapper para la lista
            PokemonListWrapper wrapper = new PokemonListWrapper();
            // Exportar solo 2 como pide el ejercicio
            if (pokemonList.size() >= 2) {
                wrapper.setPokemon(List.of(pokemonList.get(0), pokemonList.get(1)));
            } else {
                wrapper.setPokemon(pokemonList);
            }

            JAXBContext context = JAXBContext.newInstance(PokemonListWrapper.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            marshaller.marshal(wrapper, new File(filename));
            System.out.println("XML de Pokémon creado: " + filename);

        } catch (Exception e) {
            System.out.println("Error al crear XML de Pokémon: " + e.getMessage());
        }
    }

    // Clase wrapper para la lista
    public static class PokemonListWrapper {
        private List<Pokemon> pokemon;

        public List<Pokemon> getPokemon() { return pokemon; }
        public void setPokemon(List<Pokemon> pokemon) { this.pokemon = pokemon; }
    }
}