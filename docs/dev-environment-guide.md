# Setting Up the Coding Environment (Rocky Linux 9 + Podman)

**Audience:** this part is for the parent or guardian. It's a one-time, ~20-minute
setup. Once it's done, your child starts coding sessions with a single command.

## Why a container at all?

When kids install real compilers and tools directly on the family computer, two
things tend to go wrong: something eventually breaks the host system, or a
half-finished install leaves junk behind. A **container** is a sealed, disposable
mini-computer that lives inside your real one. Your child can install anything,
delete anything, or completely wreck it — and it never touches your actual files,
settings, or other software. If it ever gets messy, you delete it and rebuild a
clean one in under a minute.

We use **Rocky Linux 9** as the operating system inside the container (a free,
stable, widely-used Linux distribution) and **Podman** as the tool that creates and
runs the container. Podman is used instead of the more famous Docker for one
specific reason relevant here: Podman can run **rootless** — meaning even inside the
container, nothing runs with full administrator power over your machine. That's a
meaningfully safer default when a 7-year-old is the one typing commands.

---

## Part 1 — Install Podman on your computer

Pick your operating system:

### Windows
1. Install **Podman Desktop**: https://podman-desktop.io/downloads
2. Run the installer. When prompted, let it install **WSL2** (Windows Subsystem for
   Linux) if it's not already present — Podman needs this on Windows.
3. Open Podman Desktop once after install and let it finish its initial setup
   (it will create a small internal Linux machine automatically).

### macOS
1. Install **Podman Desktop**: https://podman-desktop.io/downloads
   (or via Homebrew: `brew install podman`)
2. Open a terminal and run:
   ```
   podman machine init
   podman machine start
   ```
   This creates the lightweight virtual machine Podman needs on macOS.

### Linux (Fedora, Ubuntu, etc.)
Podman usually installs directly, no virtual machine needed:
```
sudo dnf install podman        # Fedora/Rocky/RHEL
sudo apt install podman        # Ubuntu/Debian
```

### Confirm it worked
In a terminal (or Podman Desktop's terminal), run:
```
podman --version
```
You should see a version number. If you see "command not found," restart your
terminal/computer and try again before moving on.

---

## Part 2 — Create a project folder on the host

This is the **only** folder that's shared between your real computer and the
container. Everything your child writes gets saved here permanently — everything
*outside* this folder inside the container disappears when the container is removed.

Create a folder anywhere convenient, for example:
```
mkdir -p ~/kid-coding-lab/workspace
cd ~/kid-coding-lab
```

---

## Part 3 — Get the Containerfile

Save the `Containerfile` (included alongside this guide) into `~/kid-coding-lab/`.
It's a short recipe that tells Podman exactly what to install: Python, Java, Git,
and a few basic tools — nothing extra, nothing that phones home, nothing bloated.

---

## Part 4 — Build the image (do this once)

From inside `~/kid-coding-lab/`, run:
```
podman build -t kid-coding-lab -f Containerfile .
```
This downloads Rocky Linux 9 and installs the tools. It takes a few minutes the
first time and is instant every time after, unless you change the Containerfile.

---

## Part 5 — Start a coding session

Every time your child wants to code, run this **one command**:
```
podman run -it --rm -v ~/kid-coding-lab/workspace:/home/kidcoder/workspace:Z kid-coding-lab
```

What this does, piece by piece:
- `-it` — opens an interactive terminal you can type into
- `--rm` — automatically cleans up the container when it exits (the workspace
  folder is untouched — only the disposable container itself is removed)
- `-v ~/kid-coding-lab/workspace:/home/kidcoder/workspace:Z` — connects your real
  `workspace` folder to the one inside the container, so files saved by either
  side show up on both
- `kid-coding-lab` — the image we built in Part 4

You'll land at a Linux prompt inside the container, ready to run `python3`, `java`,
`javac`, or `git`.

### Make it a one-click shortcut (optional but recommended)
**macOS/Linux** — add this to your shell profile (`~/.bashrc` or `~/.zshrc`):
```
alias kidcode='podman run -it --rm -v ~/kid-coding-lab/workspace:/home/kidcoder/workspace:Z kid-coding-lab'
```
Then your child just types `kidcode` to start a session.

**Windows (Podman Desktop)** — create a `.bat` file on the Desktop:
```
podman run -it --rm -v %USERPROFILE%\kid-coding-lab\workspace:/home/kidcoder/workspace:Z kid-coding-lab
```
Double-clicking it opens the session directly.

---

## Part 6 — Try it

Inside the container:
```
python3 --version
javac --version
```
Both should print version numbers. Then:
```
cd workspace
echo 'print("Hello from inside the container!")' > hello.py
python3 hello.py
```
You should see the message print. Check your real `workspace` folder on the host —
`hello.py` is there too.

---

## A note on graphics

The Python and Java versions of the gravity game (see `gravity_game.py` and
`GravityGame.java`) intentionally draw their output using **text/ASCII graphics**
directly in the terminal, rather than opening a graphical window. This is a
deliberate choice, not a limitation being hidden from you: getting a graphical
window to display *from inside a container* requires forwarding a display
connection out to the host (X11 forwarding), which involves extra, OS-specific setup
(XQuartz on macOS, VcXsrv on Windows) that adds real friction for a first coding
session. ASCII/terminal graphics are a genuine, long-standing way to learn
programming fundamentals, and they work identically on every operating system with
zero extra setup.

The **visual, browser-based games** (`gravity-game.html`, `racing-game.html`,
`svg-character-lesson.html`, `drawing-studio.html`) don't have this limitation —
they run directly in a normal browser on the host, outside the container, exactly
as before. The container is specifically for the "real language" programming
exercises (Python/Java), not for the browser games.

---

## Troubleshooting

| Problem | Fix |
|---|---|
| `podman: command not found` | Restart your terminal after installing; on Windows/macOS make sure Podman Desktop finished its setup wizard |
| Build fails downloading packages | Check your internet connection; corporate/school networks sometimes block package registries |
| Files saved by the child don't appear on the host | Double-check the `-v` path matches your actual `workspace` folder location |
| `permission denied` on Linux | Try `podman run` without `sudo` — Podman is designed to work rootless; if issues persist, run `podman system migrate` |
| Windows: WSL2 errors | Run `wsl --update` in PowerShell (as Administrator), then restart |
