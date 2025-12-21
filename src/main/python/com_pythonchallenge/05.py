import pickle

import requests

url = "http://www.pythonchallenge.com/pc/def/banner.p"

o = pickle.loads(requests.get(url, timeout=10).content)
for e in o:
    print("".join(ch * amt for ch, amt in e))
