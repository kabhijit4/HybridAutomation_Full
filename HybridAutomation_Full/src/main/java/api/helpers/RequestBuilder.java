package api.helpers;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import managers.FileReaderManager;

public class RequestBuilder {
    public static RequestSpecification getRequestSpec() {
        String base = FileReaderManager.getInstance().getConfigReader().getApiBaseUrl();
        return new RequestSpecBuilder()
                .setBaseUri(base)
                .setContentType("application/json")
                .build();
    }
}
