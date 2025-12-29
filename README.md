# Spring Boot Student Images S3 Bucket Application

A Spring Boot REST API application for managing student records with image uploads to AWS S3.

## Features

- ✅ CRUD operations for Student entities
- ✅ Image upload to AWS S3 bucket
- ✅ PostgreSQL database integration
- ✅ RESTful API endpoints
- ✅ Global exception handling
- ✅ Docker Compose support for database

## Tech Stack

- **Java 17**
- **Spring Boot 3.3.2**
- **PostgreSQL 16**
- **AWS SDK for Java 2.x** (S3)
- **Maven**
- **Docker & Docker Compose**

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker and Docker Compose (for database)
- AWS Account with S3 bucket and credentials

## Setup Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/lagrandecode/springboot-3bucket-AWS.git
cd springboot-3bucket-AWS
```

### 2. Configure AWS Credentials

Set the following environment variables:

```bash
export AWS_ACCESS_KEY_ID=your-access-key-id
export AWS_SECRET_ACCESS_KEY=your-secret-access-key
export AWS_REGION=us-east-2
```

Alternatively, you can configure AWS credentials using:
- AWS CLI: `aws configure`
- Credentials file: `~/.aws/credentials`
- IAM roles (if running on EC2)

### 3. Configure Application Properties

Update `src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5433/studentdb
spring.datasource.username=postgres
spring.datasource.password=postgres

# AWS S3 Configuration
app.s3.bucket=your-bucket-name
app.s3.region=us-east-2

# File Upload Limits
spring.servlet.multipart.max-file-size=20MB
spring.servlet.multipart.max-request-size=20MB
```

### 4. Start PostgreSQL Database

```bash
docker compose up -d db
```

This will start a PostgreSQL container on port 5433.

### 5. Run the Application

```bash
./mvnw spring-boot:run
```

Or using Maven:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Create Student
```http
POST /api/students
Content-Type: multipart/form-data

student: {"name": "John Doe"}
image: [file] (optional)
```

**Response:**
```json
{
  "id": "uuid",
  "name": "John Doe",
  "imageUrl": "https://bucket.s3.region.amazonaws.com/path/to/image.png"
}
```

### Get All Students
```http
GET /api/students
```

**Response:**
```json
[
  {
    "id": "uuid",
    "name": "John Doe",
    "imageUrl": "https://bucket.s3.region.amazonaws.com/path/to/image.png"
  }
]
```

### Get Student by ID
```http
GET /api/students/{id}
```

### Update Student
```http
PUT /api/students/{id}
Content-Type: multipart/form-data

student: {"name": "Jane Doe"}
image: [file] (optional)
```

### Delete Student
```http
DELETE /api/students/{id}
```

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/studentimages3bucket/
│   │       ├── Configs/          # AWS Configuration
│   │       ├── Controller/       # REST Controllers
│   │       ├── DTOs/            # Data Transfer Objects
│   │       ├── Entity/          # JPA Entities
│   │       ├── Exceptions/      # Exception Handlers
│   │       ├── Repository/      # JPA Repositories
│   │       ├── Service/         # Business Logic
│   │       └── Storage/         # File Storage Service (S3)
│   └── resources/
│       └── application.properties
└── test/
```

## Docker Compose

The `compose.yaml` file includes:
- PostgreSQL database service
- Application service (optional, for containerized deployment)

To start only the database:
```bash
docker compose up -d db
```

## Environment Variables

The application uses the following environment variables:

- `AWS_ACCESS_KEY_ID` - AWS access key
- `AWS_SECRET_ACCESS_KEY` - AWS secret key
- `AWS_REGION` - AWS region (default: us-east-2)
- `SPRING_DATASOURCE_URL` - Database connection URL
- `SPRING_DATASOURCE_USERNAME` - Database username
- `SPRING_DATASOURCE_PASSWORD` - Database password

## Security Notes

⚠️ **Important**: Never commit AWS credentials or sensitive information to the repository.

- AWS credentials should be set as environment variables
- Database passwords should be kept secure
- The `.gitignore` file excludes sensitive files

## Building the Application

```bash
./mvnw clean package
```

This will create a JAR file in the `target/` directory.

## Running Tests

```bash
./mvnw test
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

## License

This project is open source and available under the MIT License.

## Author

Created by [lagrandecode](https://github.com/lagrandecode)

## Support

For issues and questions, please open an issue on GitHub.

