# Getting the Games onto an Android Phone

There are two paths here. **Start with Tier 1** — it takes two minutes and needs no
tools at all. **Tier 2** is the real, installable app (an actual `.apk`), for when
you're ready to make it feel like a proper app with its own icon and no browser
address bar.

---

## Tier 1 — "Add to Home Screen" (easiest, no tools, 2 minutes)

This works today, with the files exactly as they are, and is the right starting
point for a 7-year-old.

### Step 1: Get the HTML file onto the phone
Pick one:
- Email the `.html` file to yourself and open the attachment on the phone, **or**
- Upload it to Google Drive / Dropbox and open it from the app, **or**
- Host it (see Tier 2, Step 1 below) and just visit the link in Chrome

### Step 2: Open it in Chrome
Tap the file — it should open directly in the Chrome browser on the phone.

### Step 3: Add it to the home screen
Tap the **⋮** menu (top right of Chrome) → **Add to Home screen** → confirm the
name → **Add**.

### Step 4: Play
An icon now sits on the home screen next to real apps. Tapping it opens the game
full-screen, no address bar, just like an app. This is called a **home screen
shortcut / mini PWA** — it's not a "real" installed app in the Play Store sense, but
it looks and feels like one and requires zero build tooling.

**Limitation:** it still needs the HTML file to be reachable (either saved locally
and opened from Files, or hosted somewhere). It won't appear in the Play Store or
show up in "installed apps" settings.

---

## Tier 2 — A real, installable `.apk`

This wraps the website in a genuine Android app using a **Trusted Web Activity
(TWA)** — the same technology real companies use to publish their websites as Play
Store apps. It produces an actual `.apk` file that installs like any other app.

### Prerequisites (parent sets these up once)
- **Node.js** (v18+): https://nodejs.org
- **Java JDK** (17+): use the same one from the Rocky9/Podman container, or install
  locally — https://adoptium.net
- **Android SDK command-line tools**: easiest via Android Studio
  (https://developer.android.com/studio) — install it, open it once, and let it
  download the SDK. You don't need to use the Studio IDE itself for this.

### Step 1: Host the game somewhere with a real URL
A TWA needs your game to be served over `https://` — it can't wrap a local file
directly. Easiest free options:
- **GitHub Pages** (free, and teaches kids what "deploying" means):
  1. Create a GitHub repository and push your `.html` files to it
  2. In the repo's **Settings → Pages**, enable Pages from the `main` branch
  3. Your game is now live at `https://yourusername.github.io/reponame/gravity-game.html`
- **Netlify Drop** (https://app.netlify.com/drop) — drag the folder in, get a live
  URL instantly, no account required for a quick test

### Step 2: Install Bubblewrap
Bubblewrap is Google's official CLI for turning a website into a TWA:
```
npm install -g @bubblewrap/cli
```

### Step 3: Initialize the project
```
bubblewrap init --manifest https://yourusername.github.io/reponame/manifest.json
```
If you don't have a `manifest.json` yet, Bubblewrap can generate a starter one —
run `bubblewrap init` and point it at your hosted URL; it will prompt you through
app name, package name (e.g. `com.yourfamily.gravitylab`), icon, and theme color.

### Step 4: Build the APK
```
bubblewrap build
```
This produces an `app-release-signed.apk` in the project folder, along with a
signing key (**keep this key file safe** — you'll need the exact same one for any
future updates to the app).

### Step 5: Install it on the phone
Two ways:
- **USB cable + ADB** (part of the Android SDK):
  ```
  adb install app-release-signed.apk
  ```
- **Direct transfer**: copy the `.apk` to the phone (email, Drive, USB file
  transfer) and tap it in Files. You'll need to allow **"Install unknown apps"**
  for the app you used to open it — Android will prompt you the first time.

### Step 6: Play
The app now has its own icon, its own entry in Android's app list and app
settings, and opens with zero browser chrome — a real installed app.

---

## Which games are ready for this?

Any of the browser-based lessons in this project can go through either tier as-is:
`gravity-game.html`, `svg-character-lesson.html`, `racing-game.html`,
`drawing-studio.html`. The Python and Java console versions are **not** candidates
for this — they're terminal programs meant to run inside the dev container, not
inside a phone browser.

## What's next after this (not covered here)

- Publishing to the actual Google Play Store requires a $25 one-time developer
  account and a review process — a good "graduation" project once a kid has a game
  they're proud of, but unnecessary for just trying things out on your own phone.
- Turning the SVG/canvas games into a true native app (Kotlin/Java + Android
  Studio, or a cross-platform framework) is a bigger step up in complexity, useful
  once a kid wants access to native device features (camera, sensors, etc.) that a
  website can't easily reach.
