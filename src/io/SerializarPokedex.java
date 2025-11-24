package io;

import model.Pokedex;

import java.io.*;
import java.util.List;

public class SerializarPokedex {

    public static void serializarPokedex(List<Pokedex> pokedexList, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            // Serializar solo las 2 primeras entradas
            Pokedex[] dosEntradas = new Pokedex[2];
            dosEntradas[0] = pokedexList.get(0);
            dosEntradas[1] = pokedexList.get(1);

            oos.writeObject(dosEntradas);
            System.out.println("2 entradas de Pokedex serializadas en: " + filename);
        } catch (IOException e) {
            System.out.println("Error al serializar: " + e.getMessage());
        }
    }

    public static Pokedex[] deserializarPokedex(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (Pokedex[]) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al deserializar: " + e.getMessage());
            return new Pokedex[0];
        }
    }
}