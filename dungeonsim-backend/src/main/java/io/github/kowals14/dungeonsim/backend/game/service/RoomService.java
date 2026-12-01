package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.entity.Character;
import io.github.kowals14.dungeonsim.backend.game.entity.Dungeon;
import io.github.kowals14.dungeonsim.backend.game.entity.Room;
import io.github.kowals14.dungeonsim.backend.game.model.RoomPopulation;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterRepository;
import io.github.kowals14.dungeonsim.backend.game.enums.TileSurface;
import io.github.kowals14.dungeonsim.backend.game.enums.TileType;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RoomService {
    private final Random random = new Random();
    private final CharacterRepository characterRepository;

    public RoomService(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    public void generateRoom(Dungeon dungeon) {
        Room room = dungeon.getRoom();

        room.setRoomTier(dungeon.getRoomTiers()
                                .get(dungeon.getRoomIndex()));
        Vector2D<Integer> roomSize = room.getRoomTier()
                                         .getRoomSize(random);
        room.setWidth(roomSize.getX());
        room.setHeight(roomSize.getY());

        for (int i = 0; i < room.getWidth(); i++) {
            for (int j = 0; j < room.getHeight(); j++) {
                room.getTiles()
                    .add(
                            new Tile(TileType.EMPTY, TileSurface.NORMAL, i, j)
                    );
            }
        }
    }

    public void reconstructPopulation(Room room) {
        RoomPopulation roomPopulation = room.getRoomPopulation();

        List<UUID> characterIds = room.getTiles()
                                      .stream()
                                      .filter(tile -> tile.getType() == TileType.CHARACTER &&
                                                      tile.getActorId() != null)
                                      .map(Tile::getActorId)
                                      .collect(Collectors.toList());

        Map<UUID, Character> characterMap = characterRepository.findAllById(characterIds)
                                                               .stream()
                                                               .collect(Collectors.toMap(
                                                                       Character::getUuid,
                                                                       character -> character
                                                               ));

        for (Tile tile : room.getTiles()) {
            if (tile.getType() == TileType.CHARACTER && tile.getActorId() != null) {
                roomPopulation.addCharacter(
                        characterMap.get(tile.getActorId()),
                        new Vector2D<>(tile.getX(), tile.getY())
                );
            }
        }
    }

    public boolean validateActorPosition(Room room, UUID actorId, Vector2D<Integer> actorPosition) {
        return room.getRoomPopulation().getPosition(actorId).equals(actorPosition);
    }
}
