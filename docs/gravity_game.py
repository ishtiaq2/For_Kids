"""
Gravity Lab — Python edition (terminal/ASCII graphics)

Same physics as gravity-game.html, rewritten in real Python. This runs
perfectly inside the Rocky9 + Podman container (see dev-environment-guide.md) —
no graphics window needed, it draws the bars using plain text.

Run it with:
    python3 gravity_game.py
"""

import os
import time
import math

# ----------------------------------------------------------------
# STEP 1: THE GRAVITY CONSTANT — change me and rerun the file!
# ----------------------------------------------------------------
GRAVITY_CONSTANT = 4000
FIELD_RADIUS_BASE = 3
FIELD_RADIUS_PER_MASS = 0.15
DAMPING = 0.995

GRID_W = 60   # width of the ASCII stage, in characters
GRID_H = 20   # height of the ASCII stage, in characters
TICK_SECONDS = 0.12


# ----------------------------------------------------------------
# STEP 2: THE "BAR" BLUEPRINT
# A plain Python class describing one mass. Nothing here is
# special — just a container for numbers that change over time.
# ----------------------------------------------------------------
class Bar:
    def __init__(self, x, y, mass, symbol):
        self.x = x
        self.y = y
        self.vx = 0.0
        self.vy = 0.0
        self.mass = mass
        self.symbol = symbol   # the character used to draw it

    def field_radius(self):
        return FIELD_RADIUS_BASE + self.mass * FIELD_RADIUS_PER_MASS


# ----------------------------------------------------------------
# STEP 3: NEWTON'S LAW OF GRAVITATION
#     F = G * (m1 * m2) / r^2
# ----------------------------------------------------------------
def gravity_force(a, b):
    dx = b.x - a.x
    dy = b.y - a.y
    dist_sq = max(dx * dx + dy * dy, 0.01)
    dist = math.sqrt(dist_sq)

    if dist > (a.field_radius() + b.field_radius()):
        return 0.0, 0.0, dist, False

    force = (GRAVITY_CONSTANT * a.mass * b.mass) / dist_sq
    fx = (dx / dist) * force
    fy = (dy / dist) * force
    return fx, fy, dist, True


def is_colliding(a, b):
    dx = b.x - a.x
    dy = b.y - a.y
    dist = math.sqrt(dx * dx + dy * dy)
    return dist < 1.2


# ----------------------------------------------------------------
# STEP 4: THE PHYSICS LOOP
# ----------------------------------------------------------------
def step_physics(bars):
    merges = []

    for i in range(len(bars)):
        for j in range(i + 1, len(bars)):
            a, b = bars[i], bars[j]
            fx, fy, dist, active = gravity_force(a, b)
            if active:
                # a = F / m  (Newton's 2nd law)
                a.vx += fx / a.mass
                a.vy += fy / a.mass
                b.vx -= fx / b.mass
                b.vy -= fy / b.mass
            if is_colliding(a, b):
                merges.append((i, j))

    for bar in bars:
        bar.vx *= DAMPING
        bar.vy *= DAMPING
        bar.x += bar.vx * 0.05
        bar.y += bar.vy * 0.05
        bar.x = max(1, min(GRID_W - 2, bar.x))
        bar.y = max(1, min(GRID_H - 2, bar.y))

    # ----------------------------------------------------------------
    # STEP 5: MERGE COLLIDING BARS
    # ----------------------------------------------------------------
    if merges:
        i, j = merges[0]
        a, b = bars[i], bars[j]
        total_mass = a.mass + b.mass
        cx = (a.x * a.mass + b.x * b.mass) / total_mass
        cy = (a.y * a.mass + b.y * b.mass) / total_mass
        merged = Bar(cx, cy, min(total_mass, 99), "@")
        bars[:] = [bar for k, bar in enumerate(bars) if k not in (i, j)]
        bars.append(merged)
        print(f"\n  *** Merge! New mass: {round(merged.mass)} ***")
        time.sleep(0.6)


# ----------------------------------------------------------------
# STEP 6: DRAW THE STAGE (ASCII grid)
# ----------------------------------------------------------------
def render(bars, tick):
    os.system("cls" if os.name == "nt" else "clear")
    grid = [[" " for _ in range(GRID_W)] for _ in range(GRID_H)]

    for bar in bars:
        gx, gy = int(bar.x), int(bar.y)
        if 0 <= gx < GRID_W and 0 <= gy < GRID_H:
            grid[gy][gx] = bar.symbol

    print("=" * (GRID_W + 2))
    for row in grid:
        print("|" + "".join(row) + "|")
    print("=" * (GRID_W + 2))
    print(f"tick {tick}   bars: {len(bars)}   G = {GRAVITY_CONSTANT}")
    for bar in bars:
        print(f"  [{bar.symbol}] mass={round(bar.mass):3d}  "
              f"pos=({bar.x:5.1f},{bar.y:5.1f})  "
              f"vel=({bar.vx:5.2f},{bar.vy:5.2f})")


def main():
    # Starting bars — edit these to set up your own experiment!
    bars = [
        Bar(x=10, y=10, mass=20, symbol="A"),
        Bar(x=45, y=10, mass=35, symbol="B"),
        Bar(x=30, y=4, mass=15, symbol="C"),
    ]

    tick = 0
    try:
        while True:
            step_physics(bars)
            render(bars, tick)
            tick += 1
            time.sleep(TICK_SECONDS)
            if len(bars) == 1:
                print("\nAll bars merged into one! Simulation complete.")
                break
    except KeyboardInterrupt:
        print("\nStopped.")


if __name__ == "__main__":
    main()
