# Local AI client testing (Minecraft 1.20.1 Forge)

This repository's GitHub Actions can build the mod and smoke-test a dedicated server, but those jobs do **not** render a real client or test client-side visuals/input. This optional local harness installs Blockpilot into an existing Minecraft 1.20.1 Forge instance so a compatible MCP-capable agent can control the real client and collect observations.

## Requirements
- Windows, Minecraft Java Edition 1.20.1
- Forge 47.2.x (the project uses Forge 1.20.1 / Java 17)
- An existing game instance with a separate instance folder
- Blockpilot Forge 1.20.1 jar (the setup script downloads the pinned CurseForge file)
- An MCP-capable local agent. Blockpilot does not include an AI model.

## Install
1. Close Minecraft.
2. Open PowerShell.
3. Run the script in this repository (change the path to your instance):
   ```powershell
   powershell -ExecutionPolicy Bypass -File .\tools\setup-blockpilot.ps1 -GameDir "D:\Games\Minecraft\Instances\Forge1201"
   ```
4. Start that Forge instance. Blockpilot generates its local launcher under `<GameDir>\blockpilot\blockpilot.cmd` after game startup.
5. Configure your local MCP client to use the generated launcher in stdio mode. Example configuration shape (replace the path with your actual game directory):
   ```json
   {
     "mcpServers": {
       "blockpilot": {
         "command": "D:\\Games\\Minecraft\\Instances\\Forge1201\\blockpilot\\blockpilot.cmd",
         "args": ["--mcp"]
       }
     }
   }
   ```
   Use the actual MCP client configuration location/schema for your agent. Keep this local endpoint private; Blockpilot is intended to listen on loopback and uses a token.
6. Start a single-player disposable test world. Run the agent's Blockpilot help/schema command first, then perform tests only in that disposable world.

## Suggested EclipseEchoes smoke scenario
- Confirm loaded mod list contains `eclipseechoes` and the expected build version.
- In a disposable world, use commands/agent interactions to spawn `eclipseechoes:shadow_walker` and `eclipseechoes:no_moon_lord`.
- Observe movement, player attacks, fire damage, boss phase transitions, summons, drops, screenshots and game logs.
- Record the output and attach `logs/latest.log` or any `crash-reports\*.txt` when a failure occurs.

Do not use player automation on multiplayer servers without explicit server-owner permission. The present repository does not yet include an MCP client connection from this ChatGPT conversation; this setup enables a **local MCP agent** to connect. A person must run the installer and launch the local game on their PC because this cloud coding session has no access to that desktop.
