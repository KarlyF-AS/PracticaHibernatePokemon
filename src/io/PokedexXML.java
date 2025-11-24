package io;

import model.Pokedex;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import java.io.File;
import java.util.List;

public class PokedexXML {

    public void crearPokedexXML(List<Pokedex> pokedexList, String filename) {
        try {
            // Crear wrapper para la lista
            PokedexListWrapper wrapper = new PokedexListWrapper();
            wrapper.setPokedex(pokedexList);

            JAXBContext context = JAXBContext.newInstance(PokedexListWrapper.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            marshaller.marshal(wrapper, new File(filename));
            System.out.println("XML de Pokedex creado: " + filename);

        } catch (Exception e) {
            System.out.println("Error al crear XML: " + e.getMessage());
        }
    }

    // Clase wrapper para la lista
    public static class PokedexListWrapper {
        private List<Pokedex> pokedex;

        public List<Pokedex> getPokedex() { return pokedex; }
        public void setPokedex(List<Pokedex> pokedex) { this.pokedex = pokedex; }
    }
}