package com.example.cameladvicewithendpointdsl;

import org.apache.camel.builder.endpoint.EndpointRouteBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.s3.S3Client;

import static org.apache.camel.component.aws2.s3.AWS2S3Constants.KEY;
import static org.apache.camel.component.aws2.s3.AWS2S3Constants.OVERRIDE_BUCKET_NAME;
import static org.apache.camel.component.aws2.s3.AWS2S3Operations.getObject;

@Component
public class Route extends EndpointRouteBuilder {
    private final S3Client incomingS3Client;
    private final S3Client outgoingS3Client;

    public Route(@Qualifier("incomingS3Client") S3Client incomingS3Client, @Qualifier("outgoingS3Client") S3Client outgoingS3Client) {
        this.incomingS3Client = incomingS3Client;
        this.outgoingS3Client = outgoingS3Client;
    }

    @Override
    public void configure() {

        from(platformHttp("/trigger"))
                .routeId("main-route")
                .log("main-route triggered")
                .setHeader(OVERRIDE_BUCKET_NAME, constant("incoming"))
                .setHeader(KEY, constant("file.txt"))
                .to(aws2S3("dynamic-bucket")
                        .advanced()
                        .amazonS3Client(incomingS3Client))
                .setHeader(OVERRIDE_BUCKET_NAME, constant("outgoing"))
                .setHeader(KEY, constant("file.txt"))
                .to(aws2S3("dynamic-bucket")
                        .advanced()
                        .amazonS3Client(outgoingS3Client))
                .to(direct("notify")).id("to-notify")
                ;

        from(direct("notify"))
                .routeId("notify-route")
                .throwException(new RuntimeException("Here would be an external dependency"))
                ;
    }
}
