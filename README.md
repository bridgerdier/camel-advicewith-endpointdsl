# Example for Camel AdviceWith problem

This project contains a route that uses `aws2S3` endpoints with two different `S3Client` implementations using Endpoint DSL for type-safety.

When running the [Test main()](src/test/java/com/example/cameladvicewithendpointdsl/TestCamelAdvicewithEndpointdslApplication.java#L7), starting Camel fails:
```
2026-07-13T13:34:00.853+02:00  WARN 669556 --- [camel-advicewith-endpointdsl] [           main] ConfigServletWebServerApplicationContext : Exception encountered during context initialization - cancelling refresh attempt: org.apache.camel.FailedToCreateRouteException: Failed to create route: main-route at: >>> to[aws2-s3://dynamic-bucket?hash=20810451] <<< in route: Route(main-route)[From[platform-http:///trigger] -> [Log[mai... because: Failed to resolve endpoint: aws2-s3://dynamic-bucket?hash=20810451 due to: useDefaultCredentialsProvider is set to false, useProfileCredentialsProvider is set to false, useSessionCredentials is set to false, AmazonS3Client or accessKey and secretKey must be specified
2026-07-13T13:34:00.854+02:00  INFO 669556 --- [camel-advicewith-endpointdsl] [           main] o.s.boot.tomcat.GracefulShutdown         : Commencing graceful shutdown. Waiting for active requests to complete
2026-07-13T13:34:00.856+02:00  INFO 669556 --- [camel-advicewith-endpointdsl] [tomcat-shutdown] o.s.boot.tomcat.GracefulShutdown         : Graceful shutdown complete
2026-07-13T13:34:00.866+02:00  INFO 669556 --- [camel-advicewith-endpointdsl] [           main] .s.b.a.l.ConditionEvaluationReportLogger :

Error starting ApplicationContext. To display the condition evaluation report re-run your application with 'debug' enabled.
2026-07-13T13:34:00.873+02:00 ERROR 669556 --- [camel-advicewith-endpointdsl] [           main] o.s.boot.SpringApplication               : Application run failed

org.apache.camel.FailedToCreateRouteException: Failed to create route: main-route at: >>> to[aws2-s3://dynamic-bucket?hash=20810451] <<< in route: Route(main-route)[From[platform-http:///trigger] -> [Log[mai... because: Failed to resolve endpoint: aws2-s3://dynamic-bucket?hash=20810451 due to: useDefaultCredentialsProvider is set to false, useProfileCredentialsProvider is set to false, useSessionCredentials is set to false, AmazonS3Client or accessKey and secretKey must be specified
	at org.apache.camel.reifier.RouteReifier.doCreateRoute(RouteReifier.java:248) ~[camel-core-reifier-4.21.0.jar:4.21.0]
	at org.apache.camel.reifier.RouteReifier.createRoute(RouteReifier.java:89) ~[camel-core-reifier-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.DefaultModelReifierFactory.createRoute(DefaultModelReifierFactory.java:49) ~[camel-core-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.DefaultCamelContext.lambda$doStartRouteDefinitions$2(DefaultCamelContext.java:780) ~[camel-core-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.util.concurrent.ContextValueFactory.lambda$where$0(ContextValueFactory.java:116) ~[camel-util-4.21.0.jar:4.21.0]
	at org.apache.camel.util.concurrent.ContextValueFactory.where(ContextValueFactory.java:95) ~[camel-util-4.21.0.jar:4.21.0]
	at org.apache.camel.util.concurrent.ContextValueFactory.where(ContextValueFactory.java:115) ~[camel-util-4.21.0.jar:4.21.0]
	at org.apache.camel.util.concurrent.ContextValue.where(ContextValue.java:186) ~[camel-util-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.engine.DefaultCamelContextExtension.createRoute(DefaultCamelContextExtension.java:436) ~[camel-base-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.DefaultCamelContext.doStartRouteDefinitions(DefaultCamelContext.java:778) ~[camel-core-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.DefaultCamelContext.lambda$startRouteDefinitions$0(DefaultCamelContext.java:641) ~[camel-core-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.engine.AbstractCamelContext.lambda$startingRoutes$0(AbstractCamelContext.java:1165) ~[camel-base-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.util.concurrent.ContextValueFactory.where(ContextValueFactory.java:95) ~[camel-util-4.21.0.jar:4.21.0]
	at org.apache.camel.util.concurrent.ContextValue.where(ContextValue.java:174) ~[camel-util-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.engine.AbstractCamelContext.startingRoutes(AbstractCamelContext.java:1163) ~[camel-base-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.DefaultCamelContext.startRouteDefinitions(DefaultCamelContext.java:640) ~[camel-core-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.DefaultCamelContext.startRouteDefinitions(DefaultCamelContext.java:622) ~[camel-core-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.engine.AbstractCamelContext.doInit(AbstractCamelContext.java:2717) ~[camel-base-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.support.service.BaseService.init(BaseService.java:94) ~[camel-api-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.engine.AbstractCamelContext.init(AbstractCamelContext.java:2328) ~[camel-base-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.support.service.BaseService.start(BaseService.java:124) ~[camel-api-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.engine.AbstractCamelContext.start(AbstractCamelContext.java:2347) ~[camel-base-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.DefaultCamelContext.start(DefaultCamelContext.java:214) ~[camel-core-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.spring.SpringCamelContext.start(SpringCamelContext.java:119) ~[camel-spring-4.21.0.jar:4.21.0]
	at org.apache.camel.spring.SpringCamelContext.onApplicationEvent(SpringCamelContext.java:151) ~[camel-spring-4.21.0.jar:4.21.0]
	at org.springframework.context.event.SimpleApplicationEventMulticaster.doInvokeListener(SimpleApplicationEventMulticaster.java:180) ~[spring-context-7.0.8.jar:7.0.8]
	at org.springframework.context.event.SimpleApplicationEventMulticaster.invokeListener(SimpleApplicationEventMulticaster.java:173) ~[spring-context-7.0.8.jar:7.0.8]
	at org.springframework.context.event.SimpleApplicationEventMulticaster.multicastEvent(SimpleApplicationEventMulticaster.java:151) ~[spring-context-7.0.8.jar:7.0.8]
	at org.springframework.context.support.AbstractApplicationContext.publishEvent(AbstractApplicationContext.java:448) ~[spring-context-7.0.8.jar:7.0.8]
	at org.springframework.context.support.AbstractApplicationContext.publishEvent(AbstractApplicationContext.java:381) ~[spring-context-7.0.8.jar:7.0.8]
	at org.springframework.context.support.AbstractApplicationContext.finishRefresh(AbstractApplicationContext.java:1016) ~[spring-context-7.0.8.jar:7.0.8]
	at org.springframework.context.support.AbstractApplicationContext.refresh(AbstractApplicationContext.java:624) ~[spring-context-7.0.8.jar:7.0.8]
	at org.springframework.boot.web.server.servlet.context.ServletWebServerApplicationContext.refresh(ServletWebServerApplicationContext.java:143) ~[spring-boot-web-server-4.1.0.jar:4.1.0]
	at org.springframework.boot.SpringApplication.refresh(SpringApplication.java:756) ~[spring-boot-4.1.0.jar:4.1.0]
	at org.springframework.boot.SpringApplication.refreshContext(SpringApplication.java:445) ~[spring-boot-4.1.0.jar:4.1.0]
	at org.springframework.boot.SpringApplication.run(SpringApplication.java:321) ~[spring-boot-4.1.0.jar:4.1.0]
	at org.springframework.boot.SpringApplication.run(SpringApplication.java:1365) ~[spring-boot-4.1.0.jar:4.1.0]
	at org.springframework.boot.SpringApplication.run(SpringApplication.java:1354) ~[spring-boot-4.1.0.jar:4.1.0]
	at com.example.cameladvicewithendpointdsl.CamelAdvicewithEndpointdslApplication.main(CamelAdvicewithEndpointdslApplication.java:12) ~[classes/:na]
	at org.springframework.util.function.ThrowingConsumer.accept(ThrowingConsumer.java:60) ~[spring-core-7.0.8.jar:7.0.8]
	at org.springframework.util.function.ThrowingConsumer.accept(ThrowingConsumer.java:49) ~[spring-core-7.0.8.jar:7.0.8]
	at org.springframework.boot.SpringApplication$Augmented.lambda$run$2(SpringApplication.java:1541) ~[spring-boot-4.1.0.jar:4.1.0]
	at org.springframework.boot.SpringApplication.lambda$withHook$0(SpringApplication.java:1447) ~[spring-boot-4.1.0.jar:4.1.0]
	at org.springframework.util.function.ThrowingSupplier.get(ThrowingSupplier.java:58) ~[spring-core-7.0.8.jar:7.0.8]
	at org.springframework.util.function.ThrowingSupplier.get(ThrowingSupplier.java:46) ~[spring-core-7.0.8.jar:7.0.8]
	at org.springframework.boot.SpringApplication.withHook(SpringApplication.java:1465) ~[spring-boot-4.1.0.jar:4.1.0]
	at org.springframework.boot.SpringApplication.withHook(SpringApplication.java:1446) ~[spring-boot-4.1.0.jar:4.1.0]
	at org.springframework.boot.SpringApplication$Augmented.run(SpringApplication.java:1541) ~[spring-boot-4.1.0.jar:4.1.0]
	at com.example.cameladvicewithendpointdsl.TestCamelAdvicewithEndpointdslApplication.main(TestCamelAdvicewithEndpointdslApplication.java:11) ~[test-classes/:na]
Caused by: org.apache.camel.ResolveEndpointFailedException: Failed to resolve endpoint: aws2-s3://dynamic-bucket?hash=20810451 due to: useDefaultCredentialsProvider is set to false, useProfileCredentialsProvider is set to false, useSessionCredentials is set to false, AmazonS3Client or accessKey and secretKey must be specified
	at org.apache.camel.impl.engine.AbstractCamelContext.doGetEndpoint(AbstractCamelContext.java:891) ~[camel-base-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.engine.AbstractCamelContext.getEndpoint(AbstractCamelContext.java:778) ~[camel-base-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.support.CamelContextHelper.resolveEndpoint(CamelContextHelper.java:156) ~[camel-support-4.21.0.jar:4.21.0]
	at org.apache.camel.reifier.SendReifier.resolveEndpoint(SendReifier.java:59) ~[camel-core-reifier-4.21.0.jar:4.21.0]
	at org.apache.camel.reifier.SendReifier.createProcessor(SendReifier.java:48) ~[camel-core-reifier-4.21.0.jar:4.21.0]
	at org.apache.camel.reifier.ProcessorReifier.lambda$makeProcessor$0(ProcessorReifier.java:865) ~[camel-core-reifier-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.engine.DefaultCamelContextExtension.lambda$createProcessor$0(DefaultCamelContextExtension.java:471) ~[camel-base-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.util.concurrent.ContextValueFactory.where(ContextValueFactory.java:95) ~[camel-util-4.21.0.jar:4.21.0]
	at org.apache.camel.util.concurrent.ContextValue.where(ContextValue.java:174) ~[camel-util-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.engine.DefaultCamelContextExtension.createProcessor(DefaultCamelContextExtension.java:469) ~[camel-base-engine-4.21.0.jar:4.21.0]
	at org.apache.camel.reifier.ProcessorReifier.makeProcessor(ProcessorReifier.java:851) ~[camel-core-reifier-4.21.0.jar:4.21.0]
	at org.apache.camel.reifier.ProcessorReifier.addRoutes(ProcessorReifier.java:624) ~[camel-core-reifier-4.21.0.jar:4.21.0]
	at org.apache.camel.reifier.RouteReifier.doCreateRoute(RouteReifier.java:240) ~[camel-core-reifier-4.21.0.jar:4.21.0]
	... 48 common frames omitted
Caused by: java.lang.IllegalArgumentException: useDefaultCredentialsProvider is set to false, useProfileCredentialsProvider is set to false, useSessionCredentials is set to false, AmazonS3Client or accessKey and secretKey must be specified
	at org.apache.camel.component.aws2.s3.AWS2S3Component.createEndpoint(AWS2S3Component.java:60) ~[camel-aws2-s3-4.21.0.jar:4.21.0]
	at org.apache.camel.support.DefaultComponent.createEndpoint(DefaultComponent.java:171) ~[camel-support-4.21.0.jar:4.21.0]
	at org.apache.camel.impl.engine.AbstractCamelContext.doGetEndpoint(AbstractCamelContext.java:857) ~[camel-base-engine-4.21.0.jar:4.21.0]
	... 60 common frames omitted


Process finished with exit code 1
```

When a `logXml=false` parameter gets added to the `adviceWith` call in [TestcontainersConfiguration](src/test/java/com/example/cameladvicewithendpointdsl/TestcontainersConfiguration.java#L33), the CamelContext starts without issues.

The cause seems to be that the ModelToXmlDumper forces the `EndpointBuilder` to mutate into a URI String of the form "aws2-s3://dynamic-bucket?hash=20810451" which cannot be properly resolved later, resulting in a fallback to the default `S3Client`.
