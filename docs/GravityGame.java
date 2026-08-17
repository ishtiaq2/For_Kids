import java.util.ArrayList;
import java.util.List;

/**
 * Gravity Lab — Java edition (terminal/ASCII graphics)
 *
 * Same physics as gravity-game.html and gravity_game.py, rewritten in real
 * Java. Runs perfectly inside the Rocky9 + Podman container — no graphics
 * window needed, it draws the bars using plain text.
 *
 * Compile and run:
 *     javac GravityGame.java
 *     java GravityGame
 */
public class GravityGame {

    // ----------------------------------------------------------------
    // STEP 1: THE GRAVITY CONSTANT — change me and recompile!
    // ----------------------------------------------------------------
    static double GRAVITY_CONSTANT = 4000;
    static final double FIELD_RADIUS_BASE = 3;
    static final double FIELD_RADIUS_PER_MASS = 0.15;
    static final double DAMPING = 0.995;

    static final int GRID_W = 60;
    static final int GRID_H = 20;
    static final int TICK_MS = 120;

    // ----------------------------------------------------------------
    // STEP 2: THE "BAR" BLUEPRINT
    // ----------------------------------------------------------------
    static class Bar {
        double x, y, vx = 0, vy = 0, mass;
        char symbol;

        Bar(double x, double y, double mass, char symbol) {
            this.x = x;
            this.y = y;
            this.mass = mass;
            this.symbol = symbol;
        }

        double fieldRadius() {
            return FIELD_RADIUS_BASE + mass * FIELD_RADIUS_PER_MASS;
        }
    }

    // ----------------------------------------------------------------
    // STEP 3: NEWTON'S LAW OF GRAVITATION
    //     F = G * (m1 * m2) / r^2
    // ----------------------------------------------------------------
    static double[] gravityForce(Bar a, Bar b) {
        double dx = b.x - a.x;
        double dy = b.y - a.y;
        double distSq = Math.max(dx * dx + dy * dy, 0.01);
        double dist = Math.sqrt(distSq);

        if (dist > (a.fieldRadius() + b.fieldRadius())) {
            return new double[]{0, 0, dist, 0}; // last value 0 = inactive
        }

        double force = (GRAVITY_CONSTANT * a.mass * b.mass) / distSq;
        double fx = (dx / dist) * force;
        double fy = (dy / dist) * force;
        return new double[]{fx, fy, dist, 1}; // last value 1 = active
    }

    static boolean isColliding(Bar a, Bar b) {
        double dx = b.x - a.x;
        double dy = b.y - a.y;
        return Math.sqrt(dx * dx + dy * dy) < 1.2;
    }

    // ----------------------------------------------------------------
    // STEP 4: THE PHYSICS LOOP
    // ----------------------------------------------------------------
    static void stepPhysics(List<Bar> bars) {
        int mergeI = -1, mergeJ = -1;

        for (int i = 0; i < bars.size() && mergeI == -1; i++) {
            for (int j = i + 1; j < bars.size(); j++) {
                Bar a = bars.get(i), b = bars.get(j);
                double[] f = gravityForce(a, b);
                if (f[3] == 1) {
                    a.vx += f[0] / a.mass;
                    a.vy += f[1] / a.mass;
                    b.vx -= f[0] / b.mass;
                    b.vy -= f[1] / b.mass;
                }
                if (isColliding(a, b)) {
                    mergeI = i;
                    mergeJ = j;
                }
            }
        }

        for (Bar bar : bars) {
            bar.vx *= DAMPING;
            bar.vy *= DAMPING;
            bar.x += bar.vx * 0.05;
            bar.y += bar.vy * 0.05;
            bar.x = Math.max(1, Math.min(GRID_W - 2, bar.x));
            bar.y = Math.max(1, Math.min(GRID_H - 2, bar.y));
        }

        // ------------------------------------------------------------
        // STEP 5: MERGE COLLIDING BARS
        // ------------------------------------------------------------
        if (mergeI != -1) {
            Bar a = bars.get(mergeI), b = bars.get(mergeJ);
            double totalMass = a.mass + b.mass;
            double cx = (a.x * a.mass + b.x * b.mass) / totalMass;
            double cy = (a.y * a.mass + b.y * b.mass) / totalMass;
            Bar merged = new Bar(cx, cy, Math.min(totalMass, 99), '@');
            bars.remove(bars.get(mergeJ));
            bars.remove(bars.get(mergeI));
            bars.add(merged);
            System.out.println("\n  *** Merge! New mass: " + Math.round(merged.mass) + " ***");
            sleep(600);
        }
    }

    // ----------------------------------------------------------------
    // STEP 6: DRAW THE STAGE (ASCII grid)
    // ----------------------------------------------------------------
    static void render(List<Bar> bars, int tick) {
        System.out.print("\033[H\033[2J"); // clear terminal (ANSI)
        System.out.flush();

        char[][] grid = new char[GRID_H][GRID_W];
        for (char[] row : grid) java.util.Arrays.fill(row, ' ');

        for (Bar bar : bars) {
            int gx = (int) bar.x, gy = (int) bar.y;
            if (gx >= 0 && gx < GRID_W && gy >= 0 && gy < GRID_H) {
                grid[gy][gx] = bar.symbol;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=".repeat(GRID_W + 2)).append("\n");
        for (char[] row : grid) {
            sb.append("|").append(new String(row)).append("|\n");
        }
        sb.append("=".repeat(GRID_W + 2)).append("\n");
        sb.append(String.format("tick %d   bars: %d   G = %.0f%n", tick, bars.size(), GRAVITY_CONSTANT));
        for (Bar bar : bars) {
            sb.append(String.format("  [%c] mass=%3.0f  pos=(%5.1f,%5.1f)  vel=(%5.2f,%5.2f)%n",
                    bar.symbol, bar.mass, bar.x, bar.y, bar.vx, bar.vy));
        }
        System.out.print(sb);
    }

    static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        // Starting bars — edit these to set up your own experiment!
        List<Bar> bars = new ArrayList<>();
        bars.add(new Bar(10, 10, 20, 'A'));
        bars.add(new Bar(45, 10, 35, 'B'));
        bars.add(new Bar(30, 4, 15, 'C'));

        int tick = 0;
        while (bars.size() > 1) {
            stepPhysics(bars);
            render(bars, tick);
            tick++;
            sleep(TICK_MS);
        }
        System.out.println("\nAll bars merged into one! Simulation complete.");
    }
}
