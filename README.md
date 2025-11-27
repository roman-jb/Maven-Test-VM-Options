## This is a sample Project to test that IDEA hands over the VM options to the JVM.

#### Content:

1. `Main.java` requires `--add-opens=java.base/jdk.internal.loader=ALL-UNNAMED` only. The original draft for the Project. Currently not used for testing.
2. `NewMain.java` requires 4 `--add-opens` flags and is the main testing scenario. Each method requires a different flag.

Flags required by `NewMain.java`:

`--add-opens java.base/jdk.internal.loader=ALL-UNNAMED`

`--add-opens java.base/sun.nio.ch=ALL-UNNAMED`

`--add-opens java.base/sun.security.util=ALL-UNNAMED`

`--add-opens java.base/java.lang=ALL-UNNAMED`

At runtime the JVM Options are displayed in:
* Maven's console output via `maven-antrun-plugin`
* The app itself, if you run `exec:java`

#### Testing scenarios:
1. Supply the flags via IDEA's [Maven Runner](https://www.jetbrains.com/help/idea/maven-runner.html) (`VM Options`). Run a [Maven Run Configuration](https://www.jetbrains.com/help/idea/run-debug-configuration-maven.html) (i.e. `compile`, `exec:java`) with the "`Inherit from settings`" option ("`Java Options`" section) **enabled**. Run Maven Goals / Lifecycles directly from the [Maven Tool Window](https://www.jetbrains.com/help/idea/maven-projects-tool-window.html)
2. Remove the flags from the Maven Runner, **disable** the "`Inherit from settings`" option and supply the flags directly to the Maven Run Configuration. Execute the Maven Run Configuration.




