## 🎢 Part 5: The Ultimate Physics Obstacle Course

Welcome back to the Rocky Linux 9 Coding Studio! Now that your child understands gravity, it is time for the ultimate challenge. We are going to build a **Physics Sandbox**—a single game where your child can test the most important basic laws of physics with the push of a button!

By playing with this SVG sandbox, kids will visually understand how the universe works, right from their secure Podman container.

---

### 🔬 The Physics & Math Explained for a 7-Year-Old

Before we code, let's look at the magical rules of the universe we are going to build into our game.

| The Physics Law | How it Works in Our Game | The Famous Equation |
| --- | --- | --- |
| **Newton's 1st Law (Inertia)** | If the spaceship is on slippery ice, it will slide forever until something stops it! | $$v = \text{constant}$$

 |
| **Newton's 2nd Law (Force & Mass)** | A heavy spaceship needs a huge rocket thruster (Force) to speed up (Accelerate). | $$F = m \cdot a$$

 |
| **Newton's 3rd Law (Action/Reaction)** | When the spaceship hits the trampoline (Action), the trampoline pushes it back up (Reaction)! | $$F_{A} = -F_{B}$$

 |
| **Conservation of Energy** | When the spaceship falls, its "height energy" (Potential) turns into "speed energy" (Kinetic). | $$PE + KE = \text{Total Energy}$$

 |

---

### 🌐 The Web Sandbox (HTML/CSS/JavaScript + SVG)

Parents, inside your secure Rocky 9 environment (`~/kids_game_studio/workspace`), create a new file named `sandbox.html` and paste this code. This combines all the laws into one interactive drawing!

```html
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ultimate Physics Sandbox</title>
    <style>
        body { background: #1e293b; color: white; text-align: center; font-family: 'Comic Sans MS', sans-serif; }
        svg { background: #0f172a; border: 4px solid #f59e0b; border-radius: 15px; margin-top: 10px; }
        .btn-panel { display: flex; justify-content: center; gap: 10px; margin-top: 20px; flex-wrap: wrap; }
        .btn { padding: 12px 20px; font-size: 16px; font-weight: bold; border: none; border-radius: 8px; cursor: pointer; color: white; }
        .btn-inertia { background: #0ea5e9; }
        .btn-force { background: #ef4444; }
        .btn-bounce { background: #8b5cf6; }
        .btn-reset { background: #64748b; }
    </style>
</head>
<body>
    <h1>🚀 The Physics Sandbox 🚀</h1>
    <p>Click the buttons to see the laws of the universe in action!</p>
    
    <svg id="canvas" width="800" height="400">
        <!-- The Ground / Ice / Trampoline -->
        <rect id="floor" x="0" y="350" width="800" height="50" fill="#334155" />
        <text id="floorLabel" x="400" y="380" fill="white" font-size="18" text-anchor="middle">Normal Ground</text>

        <!-- Our Disney-Style Spaceship Character (SVG) -->
        <g id="spaceship" transform="translate(50, 270)">
            <ellipse cx="40" cy="40" rx="40" ry="25" fill="#f43f5e" />
            <circle cx="40" cy="25" r="15" fill="#38bdf8" opacity="0.8" />
            <text id="shipLabel" x="40" y="45" fill="white" font-size="12" text-anchor="middle">Mass: 10</text>
        </g>
    </svg>

    <div class="btn-panel">
        <button class="btn btn-inertia" onclick="testInertia()">🧊 1st Law: Inertia (Ice)</button>
        <button class="btn btn-force" onclick="testForce()">🔥 2nd Law: F=ma (Thruster)</button>
        <button class="btn btn-bounce" onclick="testBounce()">💥 3rd Law: Action/Reaction</button>
        <button class="btn btn-reset" onclick="resetSim()">🔄 Reset Sandbox</button>
    </div>

    <script>
        let ship = { x: 50, y: 270, vx: 0, vy: 0, mass: 10 };
        let simulation;
        let activeLaw = "";

        function updateDOM() {
            // Keep spaceship on the screen
            if (ship.x > 750) ship.x = -50; 
            document.getElementById("spaceship").setAttribute("transform", `translate(${ship.x}, ${ship.y})`);
        }

        function resetSim() {
            clearInterval(simulation);
            ship.x = 50; ship.y = 270; ship.vx = 0; ship.vy = 0;
            document.getElementById("floor").setAttribute("fill", "#334155");
            document.getElementById("floorLabel").textContent = "Normal Ground";
            updateDOM();
        }

        function testInertia() {
            resetSim();
            activeLaw = "inertia";
            document.getElementById("floor").setAttribute("fill", "#bae6fd"); // Turn ground to ice
            document.getElementById("floorLabel").textContent = "Frictionless Ice!";
            ship.vx = 5; // Initial push
            
            simulation = setInterval(() => {
                // 1st Law: Velocity never changes because there is zero friction (force)!
                ship.x += ship.vx; 
                updateDOM();
            }, 30);
        }

        function testForce() {
            resetSim();
            activeLaw = "force";
            ship.vx = 0;
            let engineForce = 2.0; // The rocket push

            simulation = setInterval(() => {
                // 2nd Law: Acceleration = Force / Mass
                let acceleration = engineForce / ship.mass;
                ship.vx += acceleration; // Speed increases every frame!
                ship.x += ship.vx;
                updateDOM();
            }, 30);
        }

        function testBounce() {
            resetSim();
            activeLaw = "bounce";
            ship.y = 50; // Move ship to the sky
            ship.vy = 0;
            document.getElementById("floor").setAttribute("fill", "#8b5cf6"); // Trampoline
            document.getElementById("floorLabel").textContent = "Bouncy Trampoline!";

            let gravity = 1.5;

            simulation = setInterval(() => {
                // Gravity pulls down
                ship.vy += gravity; 
                ship.y += ship.vy;

                // 3rd Law: When hitting the floor, the floor pushes back with equal force!
                if (ship.y >= 270) {
                    ship.y = 270;
                    ship.vy = ship.vy * -0.9; // Reverse velocity (Reaction!) Energy is conserved minus a tiny bit of heat.
                }
                updateDOM();
            }, 30);
        }
    </script>
</body>
</html>

```

---

### 👨‍💻 How to Run This in Your Secure Environment

Since you already set up the Podman container on Rocky 9, running this is effortless!

1. Open your host terminal and ensure your container is running:
```bash
podman start studio_box

```


2. Save the `sandbox.html` code into your shared `~/kids_game_studio/workspace` folder.
3. Because the container maps port **8080** to the Python web server on port **8000**, simply open your host machine's web browser and go to:
`http://localhost:8080/sandbox.html`

Your child can now click the buttons to visually experience how Isaac Newton's rules control video games and the real world! They can even change the `ship.mass` variable in the code to see how a heavier spaceship reacts differently to the thrusters.
