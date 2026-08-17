# Gravity Lab — Kids Coding & Physics Platform

A learn-to-code platform for kids starting at **age 7**, built around the idea that
programming clicks faster when it's tied to something a kid can *see move on
screen* — and even faster when that movement teaches real physics and math along
the way.

---

## What's here right now

| File | What it is |
|---|---|
| `gravity-game.html` | Browser game — place mass bars, set weight, watch Newton's law of gravitation pull them together and merge. |
| `svg-character-lesson.html` | Browser lesson — a character built from SVG shapes, moved with jump / left / right buttons using real projectile-motion physics. |
| `racing-game.html` | Browser game — a top-down car with real acceleration, friction, and momentum. |
| `drawing-studio.html` | Browser tool — build a Disney-style cartoon character from shapes, with a live panel showing the SVG code your drawing produces. |
| `gravity_game.py` | The gravity game rewritten in real Python (terminal/ASCII graphics), same physics, same structure. |
| `GravityGame.java` | The gravity game rewritten in real Java (terminal/ASCII graphics), same physics, same structure. |
| `Containerfile` | Recipe for the Rocky Linux 9 + Podman dev container (Python, Java, Git). |
| `dev-environment-guide.md` | Parent-led, step-by-step setup of the Rocky9/Podman container. |
| `android-packaging-guide.md` | Two paths to get the browser games onto an Android phone: home-screen shortcut, or a real installable APK. |
| `step-by-step-guide.md` | The full kid/parent-facing lesson sequence tying everything above together. |
| `README.md` | This file. |

**To try the browser games right now:** double-click any `.html` file, or open it
in Chrome on Android. No installation needed for these.

**To try Python/Java:** follow `dev-environment-guide.md` first, then
`step-by-step-guide.md` Part 7.

---

## The bigger vision

- **Real languages, not toy blocks.** The same gravity game exists in HTML/JS,
  Python, and Java — same physics, same structure, different syntax — so kids see
  concepts transfer across languages.
- **Physics and math baked into the games**, not bolted on — gravity, velocity,
  friction, momentum, and coordinate systems, taught by tuning the same constants
  that drive the game.
- **Two content tracks based on what we've seen kids respond to:**
  - `racing-game.html` — physics-driven driving (friction, acceleration, momentum)
  - `drawing-studio.html` — shape-based cartoon/Disney-style character creation
- **A safe, disposable dev environment.** Rocky Linux 9 running in **Podman
  containers**, so a kid (or a curious parent) can install compilers and tools
  without any risk to the host machine.
- **A guided setup a parent can actually follow**, even with zero coding
  background — see `dev-environment-guide.md`.
- **SVG character lessons.** `svg-character-lesson.html` — draw a character in
  SVG, then move it by editing code: position, jump physics, and left/right
  movement bound to on-screen buttons.
- **Ships to both web and mobile.** `android-packaging-guide.md` covers getting
  any of the browser games running as a real app on Android, starting from the
  simplest possible path (Add to Home Screen) up to a real signed `.apk`.

## Status

- [x] Gravity game — HTML/JS, Python, and Java versions
- [x] SVG character lesson with jump / move-left / move-right
- [x] Rocky9 + Podman containerized dev environment guide
- [x] Android packaging guide (home-screen shortcut + real APK path)
- [x] Racing-game track (friction, speed, momentum)
- [x] Drawing / Disney-style character creation track
- [ ] Play Store publishing walkthrough (mentioned, not yet detailed)
- [ ] Native Android app (Kotlin/Java + Android Studio) for device features beyond what a website can reach
- [ ] Additional physics lessons (projectile motion, orbits, collisions) reusing the same STEP-by-STEP code pattern

## Design principles this project follows

1. **Every game is also a physics or math lesson.** The variables a kid edits
   (mass, gravity strength, friction, acceleration) are the same variables from
   the textbook.
2. **The code is always visible and commented.** Every file uses the same
   `STEP 1 → STEP N` comment pattern so a kid recognizes the structure whether
   they're reading HTML/JS, Python, or Java.
3. **Zero-friction first run.** The browser games never require an install.
   Anything that *does* need a dev environment (Python, Java) gets the
   Rocky9/Podman treatment so it's contained, reproducible, and safe to break.
