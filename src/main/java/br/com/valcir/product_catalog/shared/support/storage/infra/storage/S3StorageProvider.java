package br.com.valcir.product_catalog.shared.support.storage.infra.storage;

import br.com.valcir.product_catalog.shared.support.storage.core.port.out.StorageProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class S3StorageProvider implements StorageProvider {

    private final S3Presigner s3Presigner;
   // private final S3Client s3Client;

    @Value("${aws.s3.bucket}")
    private String awsBucket;

    @Value("${aws.s3.ttl}")
    private Duration ttl;

    @Override
    public boolean copyTo() {
        return false;
    }

    @Override
    public boolean moveTo() {
        return false;
    }

    @Override
    public boolean removeFrom() {
        return false;
    }

    @Override
    public String generateUrlUpload(String context, String key) {

        String keyStorage = "temp/"+context+"/"+key;

        PutObjectRequest putObj = PutObjectRequest.builder()
                .bucket(awsBucket)
                .key(keyStorage)
                .build();

        PutObjectPresignRequest presignRequest = PutObjectPresignRequest.builder()
                .signatureDuration(ttl)
                .putObjectRequest(putObj)
                .build();

        return s3Presigner
                .presignPutObject(presignRequest)
                .url()
                .toString();
    }

    public Duration getTTL() {
        return ttl;
    }

    @Override
    public String getPath() {
        return "";
    }
}
