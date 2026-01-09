package com.umbrellaevent.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.http.urlconnection.UrlConnectionHttpClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

// @Configuration
// public class AwsS3Config {

//     @Bean
//     public S3Client s3Client() {
//         AwsBasicCredentials awsCredentials = AwsBasicCredentials.create("AKIA3K6KRZ4GJ75FONNW", "BnqwL7A5yGSjc1dejB55+OenTJn+ZV74eW7WbHWN");
//         return S3Client.builder()
//                 .region(Region.US_EAST_1)
//                 .credentialsProvider(StaticCredentialsProvider.create(awsCredentials))
//                 .httpClientBuilder(UrlConnectionHttpClient.builder())
//                 .build();
//     }
// }

@Configuration
public class AwsS3Config {

    @Value("${aws.access.key}")
    private String accessKey;

    @Value("${aws.secret.key}")
    private String secretKey;

    @Value("${aws.s3.region}")
    private String region;

    @Bean
    public S3Client s3Client() {

        AwsBasicCredentials awsCredentials =
                AwsBasicCredentials.create(accessKey, secretKey);

        return S3Client.builder()
                .region(Region.of(region))
                .credentialsProvider(StaticCredentialsProvider.create(awsCredentials))
                .httpClientBuilder(UrlConnectionHttpClient.builder())
                .build();
    }
}

