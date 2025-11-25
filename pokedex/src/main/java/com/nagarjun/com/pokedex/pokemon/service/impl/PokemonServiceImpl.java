package com.nagarjun.com.pokedex.pokemon.service.impl;

import com.nagarjun.com.pokedex.pokemon.model.Pokemon;
import com.nagarjun.com.pokedex.pokemon.service.PokemonService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PokemonServiceImpl implements PokemonService {

    private List<Pokemon> pokemons = new ArrayList<>();

    @Override
    public List<Pokemon> getAllPokemons() {
        return pokemons;
    }

    @Override
    public Pokemon getPokemonById(int id) {
        return pokemons.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    @Override
    public Pokemon createPokemon(Pokemon pokemon) {
        pokemons.add(pokemon);
        return pokemon;
    }

    @Override
    public Pokemon updatePokemon(int id, Pokemon pokemon) {
        Pokemon existing = getPokemonById(id);
        if (existing != null) {
            existing.setName(pokemon.getName());
            existing.setType(pokemon.getType());
        }
        return existing;
    }

    @Override
    public String deletePokemon(int id) {
        pokemons.removeIf(p -> p.getId() == id);
        return "Deleted";
    }
}
