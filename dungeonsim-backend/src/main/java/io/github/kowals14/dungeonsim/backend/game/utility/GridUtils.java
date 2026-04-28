package io.github.kowals14.dungeonsim.backend.game.utility;

import io.github.kowals14.dungeonsim.backend.game.entity.Room;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.shared.enums.TileType;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;

public class GridUtils {
    //Bresenham's Line Algorithm
    public boolean checkObstacles(
            Room room,
            Vector2D src,
            Vector2D dst
    ) {
        int x0 = src.getX()
                    .intValue(), y0 = src.getY()
                                         .intValue();
        int x1 = dst.getX()
                    .intValue(), y1 = dst.getY()
                                         .intValue();

        int dx = Math.abs(x1 - x0);
        int dy = Math.abs(y1 - y0);
        int sx = x0 < x1
                 ? 1
                 : -1;
        int sy = y0 < y1
                 ? 1
                 : -1;
        int err = dx - dy;

        while (true) {
            if (x0 == x1 && y0 == y1) break;

            Tile tile = room.getTile(new Vector2D<Integer>(x0, y0));
            if (tile.getType()
                    .equals(TileType.OBSTACLE)) return true;

            int e2 = 2 * err;
            if (e2 > -dy) {
                err -= dy;
                x0 += sx;
            }
            if (e2 < dx) {
                err += dx;
                y0 += sy;
            }
        }

        return false;
    }
}
