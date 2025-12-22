import tempfile

import requests
from PIL import Image

url = "http://www.pythonchallenge.com/pc/def/oxygen.png"

with tempfile.TemporaryFile() as fp:
    fp.write(requests.get(url, timeout=10).content)
    with Image.open(fp) as img:
        w, h = img.size
        mid, bpp, offset, bstep = h // 2, 4, 5, 7
        start, end, step = mid * w * bpp + offset, (mid + 1) * w * bpp, bstep * bpp
        s = "".join(chr(img.tobytes()[i]) for i in range(start, end, step))
        start, end = s.index("[") + 1, s.index("]")
        print("".join(chr(int(sp)) for sp in s[start:end].split(", ")))
