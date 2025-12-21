import tempfile
import zipfile
from collections import OrderedDict

import requests

PHRASE = "Next nothing is "

url = "http://www.pythonchallenge.com/pc/def/channel.zip"

ans = ""
with tempfile.TemporaryFile() as fp:
    fp.write(requests.get(url, timeout=10).content)
    with zipfile.ZipFile(fp) as zip:
        nothing = "90052"
        for i in range(910):
            with zip.open(nothing + ".txt") as curr:
                s = curr.read().decode()
                if not s.startswith(PHRASE):
                    print(f"{nothing}: {s}")
                    break
                else:
                    ans += zip.getinfo(nothing + ".txt").comment.decode()
                    nothing = s[len(PHRASE) :]
print(ans)
print("".join(OrderedDict.fromkeys(ch for ch in ans if ch.isalpha())))
