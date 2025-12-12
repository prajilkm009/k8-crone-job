FROM eclipse-temurin:17-jdk
COPY target/k8-jobs.jar k8-jobs.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "k8-jobs.jar"]