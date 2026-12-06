import zlib, struct, os

def png(path, w, h, rgb):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    row = b"\x00" + bytes(rgb + (255,)) * w
    raw = row * h
    def chunk(t, d):
        c = struct.pack(">I", len(d)) + t + d
        return c + struct.pack(">I", zlib.crc32(t + d) & 0xffffffff)
    data = b"\x89PNG\r\n\x1a\n"
    data += chunk(b"IHDR", struct.pack(">IIBBBBB", w, h, 8, 6, 0, 0, 0))
    data += chunk(b"IDAT", zlib.compress(raw))
    data += chunk(b"IEND", b"")
    open(path, "wb").write(data)

S = "assets/sprites/"
png(S + "items/ferrite.png", 32, 32, (138, 155, 176))
png(S + "items/ionite.png", 32, 32, (79, 214, 232))
for i in (1, 2, 3):
    png(S + f"blocks/environment/ore-ferrite{i}.png", 32, 32, (138, 155, 176))
png(S + "blocks/units/garrison.png", 96, 96, (90, 110, 140))
png(S + "units/rifler.png", 32, 32, (200, 200, 90))
png(S + "units/rifler-base.png", 32, 32, (120, 120, 60))
png(S + "units/rifler-leg.png", 32, 32, (150, 150, 70))
png(S + "units/rifler-gun.png", 16, 16, (60, 60, 60))
print("done")