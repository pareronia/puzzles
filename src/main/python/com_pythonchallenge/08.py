import bz2

import requests

url = "http://www.pythonchallenge.com/pc/def/integrity.html"

sp = (
    requests.get(url, timeout=10)
    .content.decode("unicode_escape")
    .encode("iso_8859_1")
    .split(b"<!--")[1]
    .split(b"-->")[0]
    .split(b"'")
)
print(f"un: {bz2.decompress(sp[1]).decode()}")
print(f"pw: {bz2.decompress(sp[3]).decode()}")
