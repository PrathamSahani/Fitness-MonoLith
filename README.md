# FitnessMonolith 🚀

## Fitness Tracking & Recommendation System

A secure Spring Boot backend for user authentication, activity tracking, and personalized fitness recommendations.

### Highlights ✨
- JWT-based authentication and role-based authorization
- REST APIs for users, activities, and recommendations
- JPA/Hibernate with PostgreSQL persistence
- Swagger/OpenAPI documentation
- Docker-ready for easy deployment

### Tech Stack 🧰
Java • Spring Boot • Spring Security • JPA/Hibernate • PostgreSQL • REST API • JWT • Swagger/OpenAPI • Docker

### Live Demo 🌐
- Render: https://fitness-mono-r1p3.onrender.com
- Docker Image: https://hub.docker.com/r/prathams0368/fitness-mono

> Free-tier cold starts may take up to 50 seconds on Render.

### Quick Start ⚙️
```bash
# Clone and run
cd fitness-monolith
./mvnw clean install
./mvnw spring-boot:run
```

Then open:
- Swagger UI: http://localhost:8080/swagger-ui.html
- API docs: http://localhost:8080/v3/api-docs

### Main Endpoints 🔐
- `POST /auth/register` - Register a user
- `POST /auth/login` - Login and receive JWT
- `GET /activities` - View activities
- `POST /activities` - Create an activity
- `POST /recommendations` - Get personalized recommendations

### Docker 🐳
```bash
docker build -t fitness-monolith:latest .
docker run -p 8080:8080 fitness-monolith:latest
```

### Project Status ✅
Built for secure backend fitness tracking with JWT auth, validated API flows, centralized exception handling, and containerized deployment.

### Resume Summary
FitnessMonolith -- Fitness Tracking & Recommendation System | 2025 - Present

- Built a secure fitness backend for user authentication, activity tracking, and personalized recommendations using REST APIs.
- Implemented JWT authentication and role-based access control with Spring Security.
- Designed User, Activity, and Recommendation entities with JPA/Hibernate and transactional service workflows.
- Added validation, centralized exception handling, and logging for reliable API behavior.
- Documented APIs with Swagger/OpenAPI and containerized the service with Docker.

- Verify secret key configuration

### Build Failures
```bash
# Clean Maven cache
mvnw clean

# Update dependencies
mvnw dependency:resolve

# Rebuild
mvnw clean package
```

## 📝 License

This project is provided as-is. Customize the license according to your needs.

## 👨‍💻 Contributing

1. Create a feature branch
2. Make your changes
3. Test thoroughly
4. Submit a pull request with detailed description

## 📞 Support

For issues or questions:
1. Check the troubleshooting section above
2. Review Spring Boot documentation
3. Check OpenAPI/Swagger documentation

## 🔗 Useful Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security Reference](https://spring.io/projects/spring-security)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [JWT.io](https://jwt.io) - Token inspection and debugging
- [OpenAPI Specification](https://spec.openapis.org/)

https://system-test.onvue.com/system_test?customer=pearson_vue&clientcode=MICROSOFT&candidate_id=322327501&registration_id=548078345&locale=en-US

https://examlaunchpad.pearsonvue.com/entry-point/launch-exam/MICROSOFT/OP?registrationToken=jPXkK6ekdADmZb%2By4ABQgVAq2MRl3YeWH8Emcm%2BEhY44IXygMIZYLdOkwrXBfIwwPXSSfxU5mE2gHA4A27JUVOGFTDKJcBevGncSO2R9PKmoNDPe6X6MdzyK7w3YttyUndUit3x5YE1XCYd7h8gVbA%3D%3D&locale=en-US


https://system-test.onvue.com/system_test?customer=pearson_vue&clientcode=MICROSOFT&candidate_id=322327501&registration_id=548078345&locale=en-US

https://examlaunchpad.pearsonvue.com/entry-point/launch-exam/MICROSOFT/OP?registrationToken=fTdC0EAw2y1sgvmD9Rdv%2F8ESrDIwcpQSZy0Xhahn4CtzWo1BEMjVwrKeNsv4qyRWBCeXIC0H5GLCrHVPkodjRwHomvysYJorEpTts4w%2B3R%2B7pAtAFBDklyZ272DkPPDLAJIRLscaW%2FKGzOp6MqDmWg%3D%3D&locale=en-US

- [PostgreSQL Documentation](https://www.postgresql.org/docs/)

---

**Spring Boot Version**: 4.1.0  
**Java Version**: 25
