import json
import sys
import zipfile

with zipfile.ZipFile(sys.argv[1]) as jar:
    info = json.loads(jar.read("fabric.mod.json"))
    errors = []
    if info.get("version") != "0.6.5":
        errors.append("Wrong embedded version: " + str(info.get("version")))
    if info.get("depends", {}).get("minecraft") != "1.21.1":
        errors.append("Wrong Minecraft target")
    for name in ("SmoothFont", "ShaderBridge", "Menu", "Ui", "MonoLayout", "MonoShape", "Settings$HandPose", "ModuleOptions", "ClickCounter", "HudPlacement", "ConfigStore", "Diagnostics", "mixin/MouseMixin", "mixin/HandMixin"):
        if "dev/lynui/" + name + ".class" not in jar.namelist():
            errors.append("Missing class: " + name)
    if b"dev/lynui/SmoothFont" not in jar.read("dev/lynui/Ui.class"):
        errors.append("UI does not reference the new font renderer")
    if b"dev/lynui/ShaderBridge" not in jar.read("dev/lynui/Menu.class"):
        errors.append("Menu does not reference the shader bridge")
    if b"dev/lynui/MonoLayout" not in jar.read("dev/lynui/Menu.class"):
        errors.append("Menu does not call the monochrome layout")
    checks = {"Menu": b"dev/lynui/ModuleOptions", "Binds": b"dev/lynui/ClickCounter", "mixin/HandMixin": b"physicalRight", "Profiles": b"dev/lynui/ConfigStore", "ChatHud": b"dev/lynui/HudPlacement"}
    for cls, marker in checks.items():
        path = "dev/lynui/" + cls + ".class"
        if path not in jar.namelist() or marker not in jar.read(path):
            errors.append("Missing functional fix: " + cls)
    if errors:
        sys.exit("BUILD REJECTED:\n" + "\n".join(errors))
    print("JAR content check passed: Lynui 0.6.5 / Minecraft 1.21.1")
