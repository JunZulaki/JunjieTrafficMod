import json, pathlib

en_path = pathlib.Path(r"f:\MCreatorWorkspace\JunjieTrafficMod\src\main\resources\assets\junjietrafficmod\lang\en_us.json")
zh_path = pathlib.Path(r"f:\MCreatorWorkspace\JunjieTrafficMod\src\main\resources\assets\junjietrafficmod\lang\zh_cn.json")

with en_path.open("r", encoding="utf-8") as f:
    en = json.load(f)
with zh_path.open("r", encoding="utf-8") as f:
    zh = json.load(f)

changed = 0
for key, val in en.items():
    if key.startswith("block.junjietrafficmod."):
        if zh.get(key) != val:
            zh[key] = val
            changed += 1

with zh_path.open("w", encoding="utf-8", newline="\n") as f:
    json.dump(zh, f, ensure_ascii=False, indent=2)
    f.write("\n")

print(f"Changed {changed} block entries.")

# quick verify
samples = [
    "block.junjietrafficmod.gantry_longstraight",
    "block.junjietrafficmod.gantr_ymwater",
    "block.junjietrafficmod.cesuahead",
    "block.junjietrafficmod.diaotounow",
    "block.junjietrafficmod.cesulength",
]
for k in samples:
    print(f"  {k} -> {zh.get(k)}")
