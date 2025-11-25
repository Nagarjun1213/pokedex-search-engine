package com.nagarjun.com.pokedex.pokemon.service;

import com.nagarjun.com.pokedex.pokemon.model.Pokemon;
import java.util.List;

public interface PokemonService {
    List<Pokemon> getAllPokemons();
    Pokemon getPokemonById(int id);
    Pokemon createPokemon(Pokemon pokemon);
    Pokemon updatePokemon(int id, Pokemon pokemon);
    String deletePokemon(int id);
}
