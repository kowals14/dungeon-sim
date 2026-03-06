package io.github.kowals14.dungeonsim.backend.game.controller;

import io.github.kowals14.dungeonsim.backend.game.model.Room;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpResponse;

@RestController
@RequestMapping("/api")
public class GameController {
    @GetMapping("/room")
    public Room getRoom() {
        return new Room();
    }

}
