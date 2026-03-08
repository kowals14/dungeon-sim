package io.github.kowals14.dungeonsim.client;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import io.github.kowals14.dungeonsim.client.api.ApiClient;

public class GameApp
{
    public static void main(String[] args) throws Exception {

        ApiClient client = new ApiClient("http://127.0.0.1:8081");

        Screen screen = new DefaultTerminalFactory().createScreen();
        screen.startScreen();
        screen.doResizeIfNecessary();

        boolean running = true;

        int playerX = 5;
        int playerY = 5;

        String testMessage = "";
        TextGraphics tg = screen.newTextGraphics();

        while (running) {
            // Clear screen buffer
            screen.clear();

            // Read input
            KeyStroke key = screen.pollInput(); // non-blocking
            if (key != null) {
                switch (key.getKeyType()) {
                    case ArrowUp -> playerY--;
                    case ArrowDown -> playerY++;
                    case ArrowLeft -> playerX--;
                    case ArrowRight -> playerX++;
                    case Character -> {
                        if (key.equals(KeyStroke.fromString("p"))) {
                            testMessage = client.testGetRequest(1L);
                            tg.putString(playerX, playerY, testMessage);
                        }
                        else if (key.equals(KeyStroke.fromString("r"))) {
                            screen.refresh();
                        }
                    }
                    case Escape -> running = false;
                    default -> {}
                }
            }
        }

        screen.stopScreen();
    }
}
