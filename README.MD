
## Structure Folder
```
src/main/java/com/example/demo/
├── controller/       # Tempat REST Controller / Web Layer
├── service/          # Business logic
│   └── impl/         # (opsional) implementasi service
├── repository/       # Spring Data JPA repositories
├── entity/           # Model database (JPA @Entity)
├── dto/              # Data Transfer Object (opsional, buat request/response)
├── config/           # Konfigurasi Spring (security, beans, dll)
└── DemoApplication.java

```