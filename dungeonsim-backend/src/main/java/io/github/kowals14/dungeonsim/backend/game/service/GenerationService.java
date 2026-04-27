package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.enums.DungeonTier;
import io.github.kowals14.dungeonsim.backend.game.model.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.shared.utility.Matrix;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class GenerationService {
    private final Random random = new Random();

    public List<Room> generateRooms(DungeonTier tier) {
        List<Room> roomList = new ArrayList<>();

        for (int i = 0; i < tier.getRandomRoomCount(random); i++) {
            roomList.add(new Room(tier.getRandomRoomTier(random), new Matrix<Tile>(4, 4)));
        }

        return roomList;
    }
}
