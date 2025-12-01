package co.com.flexiespumas.erp.vms3;

import co.com.flexiespumas.erp.exceptions.ForbiddenException;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectInputStream;
import com.amazonaws.util.IOUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collections;
import java.util.UUID;

@Service
public class S3Service {
    @Value("${cloud.aws.bucket.name}")
    private String BUCKET;
    @Value("${cloud.aws.region.static}")
    private String region;

    // private final static String BUCKET = "flexi-erp-docs";

    // @Autowired
    // private AmazonS3Client s3Client;
    // private AmazonS3 s3Client;

    public String putObject(MultipartFile multipartFile) {
        AmazonS3 s3Client = AmazonS3ClientBuilder.standard()
                .withRegion(region) // Ajusta la región si tu bucket está en otra
                .build();

        String extension = StringUtils.getFilenameExtension(multipartFile.getOriginalFilename());
        String key = String.format("%s.%s", UUID.randomUUID(), extension);

        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentType(multipartFile.getContentType());

        try {
            PutObjectRequest putObjectRequest = new PutObjectRequest(
                    BUCKET,
                    key,
                    multipartFile.getInputStream(),
                    objectMetadata);

            s3Client.putObject(putObjectRequest);

            return key;
        } catch (IOException e) {
            ErrorDetailResponse errors = new ErrorDetailResponse(
                    "A01",
                    "S3 Exception",
                    Collections.singletonList(e.getMessage()));
            throw new ForbiddenException(new ErrorResponse(errors));
        }
    }

    public Asset getObject(String key) {
        AmazonS3 s3Client = AmazonS3ClientBuilder.standard()
                .withRegion(region) // Cambia la región si tu bucket está en otra
                .build();
        S3Object s3Object = s3Client.getObject(BUCKET, key);
        ObjectMetadata metadata = s3Object.getObjectMetadata();
        Asset asset = new Asset();

        try {
            S3ObjectInputStream inputStream = s3Object.getObjectContent();
            byte[] bytes = IOUtils.toByteArray(inputStream);

            asset.setContent(bytes);
            asset.setContentType(metadata.getContentType());
        } catch (IOException e) {
            e.printStackTrace();
            ErrorDetailResponse errors = new ErrorDetailResponse("A01", "S3 Exception",
                    Collections.singletonList(e.getMessage()));
            throw new ForbiddenException(new ErrorResponse(errors));
        }
        return asset;
    }

    public void deleteObject(String key) {
        AmazonS3 s3Client = AmazonS3ClientBuilder.standard()
                .withRegion(region) // Cambia la región si tu bucket está en otra
                .build();
        s3Client.deleteObject(BUCKET, key);
    }

    public String getObjectUrl(String key) {
        return String.format("https://%s.s3.amazonaws.com/%s", BUCKET, key);
        // return String.format("https://%s.s3.flexiespumas.com.co/%s", BUCKET, key);
    }

}
