```
pip install -r requirements.txt
python main.py                 # port 8084
PORT=8094 python main.py       # 2e instance
```
Test : GET http://localhost:8084/api/notifications/hello
Registre : GET http://localhost:8761/eureka/apps/NOTIFICATION
