# API examples

Start the app first. Default server port: `8080`.

For JWT tasks:
```http
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{"username":"admin","password":"admin123"}
```
Copy the returned token and send:
```http
GET http://localhost:8080/api/admin/dashboard
Authorization: Bearer YOUR_TOKEN
```

For non-JWT REST tasks, create a record:
```http
POST http://localhost:8080/api/books
Content-Type: application/json

{"name":"Clean Code"}
```
Change `/api/books` to the resource path documented in the controller.
