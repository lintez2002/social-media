# 📊 Spring Boot Application Monitoring with Prometheus & Grafana

A production-style monitoring solution built using **Spring Boot 3**, **Micrometer**, **Prometheus**, **Grafana**, and **Docker Compose**. This project demonstrates how to collect application metrics, expose them through Spring Boot Actuator, scrape them using Prometheus, and visualize them with Grafana dashboards.

---

## 🚀 Project Overview

This project showcases an end-to-end monitoring architecture for a Spring Boot application.

The application exposes operational metrics through **Spring Boot Actuator** and **Micrometer Prometheus Registry**. Prometheus periodically scrapes these metrics, while Grafana provides real-time visualization for application health and performance monitoring.

This setup closely resembles monitoring implementations used in modern cloud-native microservices.

---

## 🏗️ Architecture

```
                   +----------------------+
                   |      Browser         |
                   +----------+-----------+
                              |
                              v
                   +----------------------+
                   | Spring Boot          |
                   | Actuator             |
                   | Micrometer           |
                   +----+------------+----+
                        |            |
                        |            |
                        v            v
                 +-----------+   Metrics
                 |  MySQL    |      |
                 +-----------+      |
                                    v
                   +--------------------------------------+
                   | Docker Compose                       |
                   |                                      |
                   |  +--------------+                    |
                   |  | Prometheus   |                    |
                   |  +------+-------+                    |
                   |         |                            |
                   |         v                            |
                   |  +--------------+                    |
                   |  | Grafana      |                    |
                   |  +--------------+                    |
                   +--------------------------------------+
```

---

# ✨ Features

- Spring Boot 3.x application
- Spring Boot Actuator integration
- Micrometer Prometheus metrics exporter
- Prometheus metrics scraping
- Grafana dashboard visualization
- Docker Compose based monitoring stack
- Health endpoint monitoring
- JVM metrics monitoring
- Memory usage monitoring
- CPU utilization monitoring
- HTTP request metrics
- Custom application metrics support
- Logging configuration

---

# 🛠️ Technology Stack

| Technology | Version |
|------------|---------|
| Java | 17 |
| Spring Boot | 3.1.4 |
| Spring Data JPA | ✔ |
| MySQL | ✔ |
| Spring Boot Actuator | ✔ |
| Micrometer | ✔ |
| Prometheus | v2.35.0 |
| Grafana | v9.5.2 |
| Docker | ✔ |
| Docker Compose | ✔ |
| Maven | ✔ |

---

# 📁 Project Structure

```
socialMedia
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── controller
│   │   │   ├── service
│   │   │   ├── repository
│   │   │   ├── model
│   │   │   ├── config
│   │   │   └── monitoring
│   │   │        ├── docker-compose.yml
│   │   │        ├── prometheus
│   │   │        │      └── prometheus.yml
│   │   │        └── grafana
│   │   │              └── provisioning
│   │   └── resources
│   │         └── application.yml
│   └── test
│
├── pom.xml
└── README.md
```

---

# 📦 Dependencies

Major Spring Boot dependencies used:

- spring-boot-starter-web
- spring-boot-starter-data-jpa
- spring-boot-starter-actuator
- micrometer-registry-prometheus
- mysql-connector-j
- lombok

---

# ⚙️ Monitoring Configuration

## Spring Boot Actuator

The application exposes monitoring endpoints such as:

```
/actuator
/actuator/health
/actuator/info
/actuator/metrics
/actuator/prometheus
```

Example configuration:

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,prometheus,metrics,info

  endpoint:
    health:
      show-details: always
```

---

## Prometheus Configuration

Prometheus scrapes metrics from:

```
http://host.docker.internal:8081/actuator/prometheus
```

Scrape interval:

```
5 seconds
```

---

## Grafana

Default URL

```
http://localhost:3000
```

Default credentials

```
Username: admin
Password: admin
```

---

# 🐳 Running with Docker

Start Prometheus and Grafana

```bash
docker-compose up -d
```

Verify running containers

```bash
docker ps
```

Stop containers

```bash
docker-compose down
```

---

# ▶️ Running the Spring Boot Application

Clone repository

```bash
git clone https://github.com/your-username/your-repository.git
```

Navigate

```bash
cd your-repository
```

Run application

```bash
mvn spring-boot:run
```

Or

```bash
mvn clean install
java -jar target/socialMedia-0.0.1-SNAPSHOT.jar
```

---

# 📈 Metrics Available

The application exposes metrics including:

- JVM Memory Usage
- Heap Memory
- Non-Heap Memory
- CPU Utilization
- Thread Count
- Garbage Collection
- HTTP Request Count
- HTTP Response Time
- Active Connections
- Application Health
- System Information
- Process Metrics

---

# 🔍 Useful URLs

| Service | URL |
|----------|-----|
| Spring Boot | http://localhost:8081 |
| Actuator | http://localhost:8081/actuator |
| Prometheus Metrics | http://localhost:8081/actuator/prometheus |
| Prometheus UI | http://localhost:9090 |
| Grafana | http://localhost:3000 |

---

# 📚 Learning Outcomes

This project demonstrates:

- Application observability
- Production-ready monitoring
- Metrics collection using Micrometer
- Prometheus configuration
- Grafana dashboard visualization
- Docker container orchestration
- Spring Boot Actuator integration
- Performance monitoring best practices

---

# 🔮 Future Enhancements

- Custom Grafana dashboards
- AlertManager integration
- Email notifications
- Slack alerts
- Kubernetes deployment
- Loki log aggregation
- Distributed tracing with Jaeger
- OpenTelemetry integration
- Grafana dashboard provisioning
- Prometheus recording rules

---

# 👨‍💻 Author

**Teja Lingabothu**

Java Backend Developer | Spring Boot | Microservices | Application Security Enthusiast

---

## ⭐ If you found this project useful, consider giving it a Star.
