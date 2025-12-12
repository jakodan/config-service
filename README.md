# About

Simple config store service
Example config object:

# Run locally

## Prerequisites

* JDK 25
* Maven

### MacOS / Linux

`./mvnw clean spring-boot:run`

### Windows

`mvnw clean spring-boot:run`

# cURL examples

### Create config

```shell
curl -X POST "http://localhost:8080/api/v1/config" \
  -H "Content-Type: application/json" \
  -d '{
        "memberName": "test",
        "maxConnections": 10,
        "status": "ACTIVE"
      }'
```

### Update config

```shell
curl -X PUT "http://localhost:8080/api/v1/config" \
  -H "Content-Type: application/json" \
  -d '{
        "memberName": "test",
        "maxConnections": 11,
        "status": "ACTIVE"
      }'
```

### Get all configs

```shell
curl -X GET "http://localhost:8080/api/v1/config" \
  -H "Accept: application/json"
```

# Run tests

`mvn test`
