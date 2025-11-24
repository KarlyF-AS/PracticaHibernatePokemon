package io;

import model.Adestrador;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import java.io.File;
import java.util.List;

public class AdestradorXML {

    public void crearAdestradorXML(List<Adestrador> adestradores, String filename) {
        try {
            // Crear wrapper para la lista
            AdestradorListWrapper wrapper = new AdestradorListWrapper();
            wrapper.setAdestradores(adestradores);

            JAXBContext context = JAXBContext.newInstance(AdestradorListWrapper.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            marshaller.marshal(wrapper, new File(filename));
            System.out.println("XML de Adestradores creado: " + filename);

        } catch (Exception e) {
            System.out.println("Error al crear XML: " + e.getMessage());
        }
    }

    // Clase wrapper para la lista
    public static class AdestradorListWrapper {
        private List<Adestrador> adestradores;

        public List<Adestrador> getAdestradores() { return adestradores; }
        public void setAdestradores(List<Adestrador> adestradores) { this.adestradores = adestradores; }
    }
}