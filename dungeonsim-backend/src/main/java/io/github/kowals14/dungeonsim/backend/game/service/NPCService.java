package io.github.kowals14.dungeonsim.backend.game.service;

import org.springframework.stereotype.Service;

@Service
public class NPCService {
    private final CharacterService characterService;

    public NPCService(CharacterService characterService) {
        this.characterService = characterService;
    }


}
