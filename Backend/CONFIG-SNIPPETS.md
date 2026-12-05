# Configurations à ajouter dans Candidat / Job / Candidature

## Atelier 2 – Eureka client
pom.xml :
```xml
<dependency>
  <groupId>org.springframework.cloud</groupId>
  <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
</dependency>
<!-- + dependencyManagement spring-cloud-dependencies 2025.0.0 (voir eureka/pom.xml) -->
```
application.properties (adapter name + port) :
```properties
spring.application.name=candidat
server.port=8081
eureka.client.service-url.defaultZone=http://localhost:8761/eureka
eureka.client.register-with-eureka=true
eureka.client.fetch-registry=true
eureka.instance.prefer-ip-address=true
```
Candidat=8081, Job=8082, Candidature=8085. Ajouter `@EnableDiscoveryClient` (facultatif).
2e instance : `-Dserver.port=8091`

## Atelier 3 – Actuator
pom.xml : `spring-boot-starter-actuator`
```properties
management.endpoints.web.exposure.include=health,info,metrics
management.endpoint.health.show-details=always
eureka.client.healthcheck.enabled=true
management.info.env.enabled=true
info.app.name=job
info.app.version=1.0.0
info.app.description=Microservice de gestion des offres
```

## Atelier 4 – Swagger par microservice
```xml
<dependency>
  <groupId>org.springdoc</groupId>
  <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
  <version>2.5.0</version>
</dependency>
```

## Atelier 5 – OpenFeign (dans Candidat)
pom.xml : `spring-cloud-starter-openfeign` ; `@EnableFeignClients` sur la classe principale.
Avec Eureka, on peut remplacer l'URL par le nom : `@FeignClient(name = "job")`.

## Atelier 6 – RabbitMQ (Job + Candidat)
pom.xml : `spring-boot-starter-amqp`
```properties
spring.rabbitmq.host=localhost
spring.rabbitmq.port=5672
spring.rabbitmq.username=guest
spring.rabbitmq.password=guest
```
Candidat : `RabbitMQConfig` (queue `jobQueue`) + `JobConsumer`. Job : `JobProducer` appelé dans `JobService.create()`.
