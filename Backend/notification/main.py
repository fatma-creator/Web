import os
from contextlib import asynccontextmanager

import py_eureka_client.eureka_client as eureka_client
from fastapi import FastAPI

PORT = int(os.getenv("PORT", "8084"))
HOST = "localhost"
EUREKA = os.getenv("EUREKA_SERVER", "http://localhost:8761/eureka")


@asynccontextmanager
async def lifespan(app: FastAPI):
    await eureka_client.init_async(
        eureka_server=EUREKA,
        app_name="NOTIFICATION",
        instance_host=HOST,
        instance_port=PORT,
        health_check_url=f"http://{HOST}:{PORT}/health",
        status_page_url=f"http://{HOST}:{PORT}/info",
    )
    yield
    await eureka_client.stop_async()


app = FastAPI(title="Notification", lifespan=lifespan)


@app.get("/api/notifications/hello")
def hello():
    return {"message": "Hello from Notification", "port": PORT}


@app.get("/health")
def health():
    return {"status": "UP"}


@app.get("/info")
def info():
    return {"name": "notification", "version": "1.0.0"}


if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=PORT)
