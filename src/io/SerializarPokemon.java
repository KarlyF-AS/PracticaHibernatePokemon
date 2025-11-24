package io;

import model.Pokemon;

import java.io.*;
import java.util.List;

public class SerializarPokemon {

    public static void serializarPokemon(List<Pokemon> pokemonList, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            // Serializar solo 2 pokémon como pide el ejercicio
            Pokemon[] dosPokemon = new Pokemon[2];
            if (pokemonList.size() >= 2) {
                dosPokemon[0] = pokemonList.get(0);
                dosPokemon[1] = pokemonList.get(1);
            }

            oos.writeObject(dosPokemon);
            System.out.println("2 Pokémon serializados en: " + filename);
        } catch (IOException e) {
            System.out.println("Error al serializar Pokémon: " + e.getMessage());
        }
    }

    public static Pokemon[] deserializarPokemon(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (Pokemon[]) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al deserializar Pokémon: " + e.getMessage());
            return new Pokemon[0];
        }
    }
}