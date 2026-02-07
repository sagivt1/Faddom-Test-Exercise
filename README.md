# AWS EC2 CPU Metric Monitor

### Overview
This project visualizes real-time CPU usage of AWS EC2 instances from AWS CloudWatch metrics.

---

## Tech Stack & Versions

### Backend (Spring Framework)
* **Language:** **Java 25**
* **Framework:** **Spring Boot 4.0.2**
* **AWS Integration:** AWS SDK for Java 2.x
* **Build Tool:** Maven 4.x
* **Key Libraries:** 
    * `Lombok` (Boilerplate reduction)

### Frontend (Angular)
* **Framework:** **Angular 21**
* **Visualization:** Chart.js 4.5 + ng2-charts 8.0
* **Runtime:** Node.js (npm 11.8.0)
* **Testing:** Vitest

### Infrastructure & DevOps
* **Containerization:** Docker & Docker Compose

---

## Prerequisites
### For docker
**Docker Desktop** (Optional, for containerized run)
  [Download Docker Desktop](https://www.docker.com/products/docker-desktop/)
  (Required if you want to run with one command.)

### **For Local**

To run this project locally without Docker, ensure you have the following installed:

1.  **Java JDK 25**
    * [Download JDK 25 (OpenJDK)](https://openjdk.org/install/)

2.  **Node.js & npm**
    * [Download Node.js](https://nodejs.org/en/download/) (Latest Current Version recommended)
    * *Required: Node.js v24+ / npm v11+*

3.  **AWS Configuration**
    * You need valid AWS credentials to access EC2 and CloudWatch.
    * [Guide: Setting up AWS Credentials](https://docs.aws.amazon.com/cli/latest/userguide/cli-configure-files.html)




## AWS Configuration (Required)

The application requires valid AWS credentials for EC2 and CloudWatch. You must configure this **before** running the app.

### Choose your Setup Method

**Option A:**
Create the standard AWS credentials file at `~/.aws/credentials` (Linux/Mac) or `C:\Users\You\.aws\credentials` (Windows).

```ini
[default]
aws_access_key_id = YOUR_ACCESS_KEY
aws_secret_access_key = YOUR_SECRET_KEY
```

**Option B:** To Run Docker The project includes a template for environment variables. Create a .env file in the root directory:

```bash
cp .env.example .env
```
Then open .env and paste your keys there.
```bash
AWS_ACCESS_KEY_ID=your_access_key
AWS_SECRET_ACCESS_KEY=your_secret_key
```

---

## Manual Start 

To run the services individually, follow these steps:

### 1. Start Backend (Spring Boot)
Ensure your AWS credentials are configured in `~/.aws/credentials` or set as environment variables.

```bash
cd backend
mvn test
mvn spring-boot:run
```

Server will start on http://localhost:8080

### 2. Start Frontend (Angular)
```bash
cd frontend
npm install
ng test
ng serve
```

UI will start on http://localhost:4200


## Quick Start (Docker)

For simplicity you can run the application using Docker Compose, which handles both backend and frontend builds.

### Run Docker-Compose
```bash
docker-compose up --build
```
**or detached from terminal**
```
docker-compose up --build -d
```
---

## Application Flow

The application is designed for a seamless developer experience, from initialization to visualization.

### 1. Infrastructure Initialization
Use Docker Compose command to start the services(Frontend + Backend) or start manually.

`docker-compose up --build -d`

![Terminal Command](./docs/images/docker-cli.png)

**How it works:** Using Docker makes setup easier by automatically configuring the connection between the services, creating a consistent environment across different machines.

### 2. Service Verification
Confirms that both the Spring Boot (Port 8080) and Angular (Port 4200) are healthy and communicating.

![Docker Desktop Status](./docs/images/docker-desktop.png)

### 3. Dashboard
Navigate to `http://localhost:4200`. The main interface provides a clean form to query your infrastructure.

* **Input:** Enter the Private IP of an EC2 instance.
* **Time Window:** Select your desired period.
* **Interval:** The time between two data points.
* **Result:** The system renders a real-time graph of CPU Usage.

![Dashboard](./docs/images/dashboard.png)

**How it works:** 
* The user enter input which is validated.
* If the input valid sent to the backend else error message is return to the user. 
* The backend receives the input and validated it again.
* Ec2 Service return the instanceId of the ip address(If using a static IP, you could find this manually via CLI: ```aws ec2 describe-instances --filters "Name=private-ip-address,Values=IpAdd"``` and hardcode the value).
* Sending instanceId to CloudWatch service to request CPU usage metrics.
* prepares the response and populate list of dataPoints containing the metrics.
* **note1:** The project implement Global CorsConfig to eliminates the need of cors Configuration for each controller. 
* **note2:** The AwsController include POST/test endpoint that return mock data.
For UI testing without actual AWS services charges.
 
### 4. Metric Visualization
The application fetches data from AWS CloudWatch and renders it as an interactive line chart.

![CPU Usage Graph](./docs/images/cpu-graph.png)

**How it works:** 
* When receiving response from the backend, creating a  line chart (using  Chart.js  + ng2-charts) by setting x and y axis and applying chart style.
* Presents an interactive chart to the user. 
---


