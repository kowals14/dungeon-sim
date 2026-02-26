package io.github.kowals14.dungeonsim.backend.game.controller;

import io.github.kowals14.dungeonsim.backend.game.service.TestService;
import io.github.kowals14.dungeonsim.shared.dto.TestDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpResponse;

@RestController
@RequestMapping("/api")
public class GameController {
    private final TestService testService;

    public GameController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/test")
    TestDTO getTest(@RequestParam("id") Long id) {
        return testService.getTest(id);
    }

}
