# Gravity Lab — Step-by-Step Guide

This guide walks a kid (with a grown-up nearby to help) through running the game,
understanding how it works, and making small changes to the actual code. No
installation needed for this lesson — just a web browser.

**Who this is for:** ages 7+, with a parent or guardian helping for the first run.

---

## Part 1 — Run the Game

### Step 1: Find the file
Locate `gravity-game.html` on your computer (or phone).

### Step 2: Open it
🖱️ **On a computer:** double-click the file. It opens in your default browser
(Chrome, Edge, Firefox, Safari — any of them work).

📱 **On an Android phone:** tap the file in your Downloads/Files app, or open it as a
link in Chrome. No app install needed.

> 💡 If double-clicking opens a code editor instead of a browser, right-click the
> file → **Open with** → choose your browser.

### Step 3: You should see
A dark "space" screen titled **🪐 Gravity Lab**, with a row of numbered instructions
across the top and a control panel on the right.

---

## Part 2 — Play the Game

### Step 4: Add your first bar
Click the **➕ Add Bar** button, then click anywhere inside the black space area.
A glowing rectangle appears — that's your first "mass."

### Step 5: Add a second bar
Repeat Step 4 somewhere else on the screen, a little distance away from the first one.

### Step 6: Set their mass
Look at the **📦 Bars** panel on the right — each bar has its own slider. Drag it to
make a bar heavier (bigger, more orange) or lighter (smaller, more cyan).

### Step 7: Start the simulation
Click **▶ Start**. Watch the **Physics Console** panel — it shows the actual formula
being calculated, live, as the bars move:

```
F = G × (m1 × m2) / r²
```

### Step 8: Watch gravity work
- Each bar has a **dashed circle** around it — that's its *gravity field*.
- When two dashed circles touch, gravity switches on and the bars start pulling
  toward each other.
- The **heavier** bar pulls harder. The **closer** the bars are, the stronger the pull.

### Step 9: Watch them merge
When two bars finally touch, they combine into **one new, heavier bar** — with the
combined mass of both. A message appears confirming the merge.

### Step 10: Experiment
- Click **⏸ Pause** any time to freeze the action and look closely.
- Click **🔄 Reset** to clear everything and start over.
- Try dragging the **Gravity Power (G)** slider at the top of the right panel while
  the simulation is running — notice how the pull changes speed immediately.

---

## Part 3 — What's Actually Happening (the physics)

This game is based on **Newton's Law of Universal Gravitation**:

```
F = G × (m1 × m2) / r²
```

- **F** — the force pulling the two objects together
- **G** — the gravitational constant (how strong gravity is, overall)
- **m1, m2** — the mass of each object
- **r** — the distance between their centers

In real life, **G** is a tiny, fixed number, and gravity works across the entire
universe with no limit on distance — it's why the Earth orbits the Sun and the Moon
orbits the Earth. In this *game*, we exaggerate G and limit gravity's range (the
dashed "field" circle) so the effect is fast and visible on a small screen instead of
happening over millions of years. That's called a **simulation simplification** —
real scientists do this too, when they build models to make huge, slow phenomena
easier to study.

**Try this:** heavier objects (like planets) don't actually get pulled *faster* than
lighter ones by gravity — but you'll notice a light bar accelerates more visibly
toward a heavy one than the heavy one moves toward the light one. That's because
`acceleration = Force ÷ mass` — the same force affects a light object much more than
a heavy one. This is exactly why a feather and a bowling ball fall at the *same
speed* in a vacuum, but if you tied a feather and a bowling ball together with a
string in space, the feather would visibly drift toward the bowling ball, not the
other way around.

---

## Part 4 — Open the Code

This is where the real coding lesson starts. It's okay if this part is grown-up-led
the first time.

### Step 11: Open the file in a text editor
Right-click `gravity-game.html` → **Open with** → any code or text editor (Notepad,
TextEdit, VS Code, etc.).

### Step 12: Find the `<script>` section
Scroll down until you see a big comment block that says:

```js
/* ================================================================
   GRAVITY LAB — fully commented so a kid (with a grown-up) can
   open this file, read the steps below, and change the numbers.
   ================================================================ */
```

Everything below this is organized into **STEP 1 through STEP 6**, matching the
sections below.

### Step 13: Try your first edit — STEP 1
Find this line near the top of the script:

```js
let GRAVITY_CONSTANT = 2000;
```

Change `2000` to `500`, save the file, and reload it in your browser. Add two bars
and press Start — gravity should feel much weaker.

Now try `6000` instead. Reload again. Notice the difference?

### Step 14: Try a second edit
Find:

```js
const FIELD_RADIUS_BASE = 40;
```

Change it to `100`, save, reload. The dashed gravity-field circles get bigger, so
bars start attracting each other from farther away.

### Step 15: Understand the code sections
Here's what each labeled step in the code actually does:

| Code section | What it teaches |
|---|---|
| **STEP 1** | Constants — named values you can tune without touching the logic |
| **STEP 2** | Objects — how a "bar" is represented as data (position, mass, speed) |
| **STEP 3** | The gravity formula, written in real JavaScript |
| **STEP 4** | A game loop — code that repeats ~60 times per second |
| **STEP 5** | Conditional logic — "if these two bars are touching, merge them" |
| **STEP 6** | Rendering — turning data into shapes you can see on screen |

### Step 16: Break something on purpose
Try changing `DAMPING = 0.995` to `1` (no slowdown) or `0.9` (lots of slowdown).
Reload and see what happens. Breaking things on purpose, then fixing them, is one of
the fastest ways to learn how code actually works.

---

## Part 5 — Set Up the Full Coding Environment

The gravity game above needs nothing but a browser. The Python and Java exercises
below are **real** programming languages, so they need a proper environment — that's
what the Rocky Linux 9 + Podman container is for.

👉 **Full walkthrough:** `dev-environment-guide.md` (parent-led, ~20 minutes, one-time
setup). It covers installing Podman, building the container image from the included
`Containerfile`, and starting a session with a single command.

Quick version once it's set up:
```
podman run -it --rm -v ~/kid-coding-lab/workspace:/home/kidcoder/workspace:Z kid-coding-lab
```

---

## Part 6 — Build-a-Buddy: the SVG Character Lesson

**File:** `svg-character-lesson.html` — open it exactly like `gravity-game.html`
(double-click, or tap on Android).

### Step 17: Meet Buddy
Buddy is a character built from six basic SVG shapes: two circles (head + eyes),
a rounded rectangle (body), and more rectangles for arms and legs.

### Step 18: Move Buddy
Use the **◀** and **▶** buttons (or arrow keys on a computer) to walk, and
**⤒ Jump** (or spacebar) to jump. Watch the **Motion Console** panel — it prints
exactly what the code is doing each time you press a button.

### Step 19: Understand the jump
Jumping uses the exact same idea as the Gravity Lab: Buddy gets an upward push
(`JUMP_VELOCITY`), and a constant `GRAVITY` value pulls that velocity back down,
frame by frame, until Buddy lands. Open the code and look for **STEP E** to see it.

### Step 20: Redesign Buddy
Open the file in a text editor and find **STEP B** — the block of `<circle>`,
`<rect>`, and `<path>` tags that draw Buddy. Try:
- Changing a color (e.g. `fill="#7CE0D3"` → `fill="#FF6FA5"`)
- Changing the head size (`r="24"` on the head circle)
- Adding a new shape — a hat, a tail, extra arms, anything

Save, reload the browser, and see your redesigned character.

---

## Part 7 — The Same Game, Real Languages: Python & Java

**Files:** `gravity_game.py` and `GravityGame.java` — same gravity physics as the
browser game, rewritten in real Python and real Java. These run inside the
Rocky9/Podman container from Part 5 and draw the bars using text/ASCII graphics
in the terminal (no graphics window needed — see the "note on graphics" in
`dev-environment-guide.md` for why).

### Step 21: Run the Python version
Copy `gravity_game.py` into your `~/kid-coding-lab/workspace` folder, then inside
the container:
```
cd workspace
python3 gravity_game.py
```
Watch the letters `A`, `B`, and `C` drift toward each other and merge into `@`.

### Step 22: Run the Java version
Copy `GravityGame.java` into the same folder, then inside the container:
```
cd workspace
javac GravityGame.java
java GravityGame
```

### Step 23: Compare the three versions
Open `gravity-game.html`, `gravity_game.py`, and `GravityGame.java` side by side.
All three have the exact same **STEP 1 → STEP 6** structure and the exact same
`GRAVITY_CONSTANT` idea — because the physics doesn't change, only the language's
grammar does. This is one of the biggest lessons in programming: the *concepts*
transfer between languages even when the *syntax* looks completely different.

---

## Part 8 — Turbo Track: the Racing Game

**File:** `racing-game.html`

### Step 24: Drive
Hold **GAS** to accelerate, tap **◀**/**▶** to steer (only works while moving — just
like a real car), and **BRAKE** to stop. Try **DRIFT** while turning.

### Step 25: Watch the Physics Console
It shows live numbers for **acceleration**, **friction**, and **speed** as you
drive. Notice that letting go of GAS doesn't stop the car instantly — friction
slows it down gradually, exactly like a real vehicle rolling to a stop.

### Step 26: Tune the car's feel
Open the code and find **STEP 1**. Try:
- Raising `FRICTION` — the car stops much faster when you let go
- Raising `ACCELERATION` — much snappier take-off
- Raising `TURN_RATE` — sharper, twitchier steering

---

## Part 9 — Sketch Studio: Draw a Disney-Style Character

**File:** `drawing-studio.html`

### Step 27: Draw
Pick a shape (circle, oval, rectangle, triangle, star) and a color on the left,
then click the canvas to place it. Add several shapes to build a character —
circles for a head and ears, ovals for a body, triangles for a hat.

### Step 28: Pose it
Click and drag any shape to reposition it. Use **Bring to Front** if one shape is
hiding behind another, and **Delete Selected** to remove a shape you don't want.

### Step 29: Read the code
Look at the **Your SVG Code** panel on the right — it updates live as you draw.
Every shape placed on the canvas is really just one line of SVG code
(`<circle>`, `<rect>`, `<polygon>`, etc.). This is the same lesson as Build-a-Buddy,
but in reverse: instead of reading code that draws a character, you're drawing a
character and reading the code it produces.

### Step 30: Reuse your character
Copy the code from the panel and paste it into the `<svg>` section of
`svg-character-lesson.html` (or any other lesson's `<svg>` tag) to bring your own
drawn character into a game with movement and physics.

---

## Part 10 — Get It on an Android Phone

**File:** `android-packaging-guide.md`

Two paths, from easiest to most complete:
1. **Add to Home Screen** — two minutes, no tools, gives any of the HTML games a
   home-screen icon and full-screen play.
2. **Real installable APK** — using Google's Bubblewrap tool to wrap the hosted
   game as a Trusted Web Activity, producing an actual `.apk` you install like any
   app.

Full commands and prerequisites are in `android-packaging-guide.md`.

---

## Troubleshooting

| Problem | Fix |
|---|---|
| File opens as text instead of in a browser | Right-click → Open with → pick a browser |
| Bars don't move after pressing Start | Make sure you added at least 2 bars, and they're close enough for the dashed circles to touch |
| Nothing happens after editing the code | Make sure you **saved** the file, then **reload** the browser tab (not just switch back to it) |
| Slider doesn't seem to do anything | Sliders only affect the *selected* bar or the *current* simulation — try dragging it while the game is running |
