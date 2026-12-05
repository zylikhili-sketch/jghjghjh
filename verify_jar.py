import json
import sys
import zipfile

with zipfile.ZipFile(sys.argv[1]) as jar:
    info = json.loads(jar.read("fabric.mod.json"))
    errors = []
    if info.get("version") != "0.6.4":
        errors.append("Wrong embedded version: " + str(info.get("version")))
    if info.get("depends", {}).get("minecraft") != "1.21.1":
        errors.append("Wrong Minecraft target")
    for name in ("SmoothFont", "ShaderBridge", "Menu", "Ui", "MonoLayout", "MonoShape"):
        if "dev/lynui/" + name + ".class" not in jar.namelist():
            errors.append("Missing class: " + name)
    if b"dev/lynui/SmoothFont" not in jar.read("dev/lynui/Ui.class"):
        errors.append("UI does not reference the new font renderer")
    if b"dev/lynui/ShaderBridge" not in jar.read("dev/lynui/Menu.class"):
        errors.append("Menu does not reference the shader bridge")
    if b"dev/lynui/MonoLayout" not in jar.read("dev/lynui/Menu.class"):
        errors.append("Menu does not call the monochrome layout")
    if errors:
        sys.exit("BUILD REJECTED:\n" + "\n".join(errors))
    print("JAR content check passed: Lynui 0.6.4 / Minecraft 1.21.1")
