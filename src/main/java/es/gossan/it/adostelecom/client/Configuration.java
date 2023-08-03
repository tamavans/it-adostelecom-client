package es.gossan.it.adostelecom.client;

import es.gossan.it.rest.client.ApiClient;
import es.gossan.it.rest.client.auth.ApiKeyAuth;
import es.gossan.it.rest.client.auth.ApiKeyAuthLocationEnum;

public class Configuration {

    private Configuration() {

    }

    /**
     * Get the default API client, which would be used when creating API instances without providing an API client.
     *
     * @return Default API client
     */
    public static ApiClient getDefaultApiClient() {
        ApiClient defaultApiClient = new ApiClient();
        defaultApiClient.getAuthentications().clear();
        defaultApiClient.getAuthentications().put("Bearer", new ApiKeyAuth(ApiKeyAuthLocationEnum.HEADER, "token"));
        defaultApiClient.setVerifyingSsl(false);
        defaultApiClient.setDebugging(true);
        return defaultApiClient;
    }
}
