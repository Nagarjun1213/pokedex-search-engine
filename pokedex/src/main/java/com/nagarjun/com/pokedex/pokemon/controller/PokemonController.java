package com.nagarjun.com.pokedex.pokemon.controller;

import com.nagarjun.com.pokedex.pokemon.model.Pokemon;
import com.nagarjun.com.pokedex.pokemon.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    @Autowired
    private PokemonService pokemonService;

    @GetMapping
    public List<Pokemon> getAll() {
        return pokemonService.getAllPokemons();
    }

    @GetMapping("/{id}")
    public Pokemon getById(@PathVariable int id) {
        return pokemonService.getPokemonById(id);
    }

    @PostMapping
    public Pokemon create(@RequestBody Pokemon pokemon) {
        return pokemonService.createPokemon(pokemon);
    }

    @PutMapping("/{id}")
    public Pokemon update(@PathVariable int id, @RequestBody Pokemon pokemon) {
        return pokemonService.updatePokemon(id, pokemon);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return pokemonService.deletePokemon(id);
    }
}
