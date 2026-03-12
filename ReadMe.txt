
1. config server 기동이 가장 먼저 되어야 한다.
> cd configserver
> ./gradlew bootrun

다만, cloud bus를 사용하게 된다면 config server 동작 전에 docker 이용해서 rabbitMQ 실행되야 함

2. Eureka server가 기동되야 함
> cd eureka
> ./gradlew bootjar
> java -jar xxxxxx.jar

3. api gateway가 기동되야 함
> cd api-gateway
> ./gradlew bootjar 
> java -jar xxxxxx.jar

4. 각 서비스객체가 기동(suer, product, order)
> cd user, product, order
> ./gradlew bootjar 
> java -jar xxxxxx.jar

pxs) 특이사항
order 기동 시 kafka(비동기)를 - zookeeper - docker로 실행

endpoint)
http://localhost:port/user-service/user/signin
http://localhost:port/product-service/product/create
http://localhost:port/order-service/order/create