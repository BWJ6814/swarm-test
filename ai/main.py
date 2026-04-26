from fastapi import FastAPI
import os
import socket

app = FastAPI()

@app.get("/hello")
def hello():
    module_name = os.getenv("MODULE_NAME", "unknown")
    container_name = socket.gethostname()
    return {
        "message": "응답 성공",
        "module": module_name,
        "container": container_name
    }

@app.get("/health")
def health():
    return {"status": "ok"}