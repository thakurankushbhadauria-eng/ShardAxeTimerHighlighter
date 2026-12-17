SHARD AXE TIMER HIGHLIGHTER
Minecraft Java 1.21.11 | Fabric | Client-side

WHAT IT DOES
- Checks Netherite Axe tooltips for the exact item title "Shard Sell Axe".
- Finds the "Self Destruct: 23h 10m" lore line.
- Recolours that timer line based on the remaining time:
    23h or more : GREEN
    20h to <23h : DARK GREEN
    15h to <20h : AQUA / CYAN
    10h to <15h : YELLOW
     5h to <10h : GOLD / ORANGE
     0h to < 5h : RED
- It only changes the tooltip on your client. It does not send packets or change server data.

IMPORTANT
This ZIP contains the mod SOURCE PROJECT, not a ready-to-install .jar.
A compiled .jar could not be produced in this environment because Gradle dependencies
could not be downloaded here. The project is set up for Java 21, Minecraft 1.21.11,
Fabric Loader 0.18.4, Fabric API 0.141.7+1.21.11 and Fabric Loom 1.14.

BUILD ON WINDOWS
1. Install JDK 21.
2. Install Gradle 8.14+ and make sure "gradle" works in Command Prompt.
3. Extract this ZIP.
4. Open Command Prompt in the extracted folder.
5. Run: gradle build
6. When it succeeds, the mod JAR will be in:
   build\libs\shard-axe-timer-highlighter-1.0.0.jar

INSTALL
1. Make sure your Minecraft 1.21.11 profile uses Fabric.
2. Install Fabric API 0.141.7+1.21.11 in the mods folder too.
3. Put the generated shard-axe-timer-highlighter-1.0.0.jar in:
   %appdata%\.minecraft\mods
4. Launch Minecraft with the Fabric 1.21.11 profile.

MATCHING NOTE
The code matches the exact tooltip title "Shard Sell Axe" and a Netherite Axe item,
based on the screenshot supplied. If DonutSMP changes the displayed title or item type,
the matching rule may need an update.
