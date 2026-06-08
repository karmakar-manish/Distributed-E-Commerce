mvnw.cmd spring-boot:run

for accessing database h2 -> localhost:3000/h2-console


Installing RabbitMQ: 

docker run -d --hostname rabbit-host --name rabbitmq \
-p 5672:5672 \
-p 15672:15672 \
rabbitmq:3-management

