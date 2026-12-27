"""Import du tableau JVM (Micrometer) dans Grafana local."""
import base64
import json
import os
import urllib.request as http

url = "https://grafana.com/api/dashboards/4701/revisions/10/download"
with http.urlopen(url, timeout=30) as response:
    dashboard = json.loads(response.read().decode().replace("${DS_PROMETHEUS}", "prom"))
dashboard["id"] = None
dashboard["uid"] = "jvm4701"
password = os.environ.get("GRAFANA_PASSWORD", "admin")
token = base64.b64encode(("admin:" + password).encode()).decode()
request = http.Request(
    "http://localhost:3000/api/dashboards/db",
    data=json.dumps({"dashboard": dashboard, "overwrite": True}).encode(),
    headers={"Authorization": "Basic " + token, "Content-Type": "application/json"},
)
with http.urlopen(request, timeout=30) as response:
    print(json.load(response)["url"])
