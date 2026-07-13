package com.example.cameladvicewithendpointdsl;

import com.adobe.testing.s3mock.testcontainers.S3MockContainer;
import org.apache.camel.CamelContext;
import org.apache.camel.builder.AdviceWith;
import org.apache.camel.spring.boot.CamelContextConfiguration;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration(proxyBeanMethods = false)
class TestcontainersConfiguration {
    private static final S3MockContainer s3MockContainer = new S3MockContainer("latest").withInitialBuckets("incoming,outgoing");

    static {
        s3MockContainer.start();

        System.setProperty("app.s3.outgoing-hub.endpoint", s3MockContainer.getHttpEndpoint());
        System.setProperty("app.s3.outgoing-hub.access-key", "local-outgoing-access-key");
        System.setProperty("app.s3.outgoing-hub.secret-key", "local-outgoing-secret-key");
        System.setProperty("app.s3.outgoing-hub.region", "us-east-1");
        System.setProperty("app.s3.incoming-hub.endpoint", s3MockContainer.getHttpEndpoint());
        System.setProperty("app.s3.incoming-hub.access-key", "local-incoming-access-key");
        System.setProperty("app.s3.incoming-hub.secret-key", "local-incoming-secret-key");
        System.setProperty("app.s3.incoming-hub.region", "us-east-1");
    }

    @Bean
    public CamelContextConfiguration localCamelContextConfiguration() {
        return new CamelContextConfiguration() {
            @Override
            public void beforeApplicationStart(CamelContext camelContext) {
                try {
                    AdviceWith.adviceWith(camelContext, "main-route", a -> a.weaveById("to-notify").replace().to("log:notification?showAll=true"));
                    // disabling logXml fixes the problem
                    // AdviceWith.adviceWith(camelContext, "main-route", false, a -> a.weaveById("to-notify").replace().to("log:notification?showAll=true"));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                camelContext.setStreamCaching(true);
            }

            @Override
            public void afterApplicationStart(CamelContext camelContext) {
            }
        };
    }
}
