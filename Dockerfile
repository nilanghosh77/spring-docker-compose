FROM bitnami/java:latest
WORKDIR /TRANSACTION-SERVICE
COPY ./target/transaction-service.jar /TRANSACTION-SERVICE
EXPOSE 8181
CMD ["java", "-jar", "transaction-service.jar"]