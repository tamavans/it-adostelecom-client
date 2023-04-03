package es.gossan.it.adostelecom.client.api;

import java.io.IOException;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.reflect.TypeToken;
import com.squareup.okhttp.Call;
import com.squareup.okhttp.Interceptor;
import com.squareup.okhttp.Response;

import es.gossan.it.adostelecom.client.Configuration;
import es.gossan.it.adostelecom.client.model.CdrsJsonResponseDTO;
import es.gossan.it.rest.client.ApiCallback;
import es.gossan.it.rest.client.ApiClient;
import es.gossan.it.rest.client.ApiException;
import es.gossan.it.rest.client.ApiResponse;
import es.gossan.it.rest.client.Pair;
import es.gossan.it.rest.client.ProgressRequestBody;
import es.gossan.it.rest.client.ProgressResponseBody;

public class GeneralApi {

    private ApiClient apiClient;

    public GeneralApi() {
        this(Configuration.getDefaultApiClient());
    }

    public GeneralApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    private Call cdrsJsonGETCall(Date startDate, Date endDate, Integer empresaCode, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/cdrs.json";

        List<Pair> localVarQueryParams = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        localVarQueryParams.add(new Pair("start-date", sdf.format(startDate)));
        localVarQueryParams.add(new Pair("end-date", sdf.format(endDate)));

        if (empresaCode != null)
            localVarQueryParams.add(new Pair("empresa-code", String.valueOf(empresaCode)));

        List<Pair> localVarCollectionQueryParams = new ArrayList<>();

        Map<String, String> localVarHeaderParams = new HashMap<>();

        Map<String, Object> localVarFormParams = new HashMap<>();

        final String[] localVarAccepts = {

        };
        final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null)
            localVarHeaderParams.put("Accept", localVarAccept);

        final String[] localVarContentTypes = {

        };
        final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);
        localVarHeaderParams.put("Content-Type", localVarContentType);

        if (progressListener != null) {
            apiClient.getHttpClient().networkInterceptors().add(new Interceptor() {
                @Override
                public Response intercept(Interceptor.Chain chain) throws IOException {
                    Response originalResponse = chain.proceed(chain.request());
                    return originalResponse.newBuilder().body(new ProgressResponseBody(originalResponse.body(), progressListener)).build();
                }
            });
        }

        String[] localVarAuthNames = new String[] { "Bearer" };
        return apiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams,
                localVarFormParams, localVarAuthNames, progressRequestListener);
    }

    private Call cdrsJsonGETValidateBeforeCall(Date startDate, Date endDate, Integer empresaCode,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {

        return cdrsJsonGETCall(startDate, endDate, empresaCode, progressListener, progressRequestListener);
    }

    public CdrsJsonResponseDTO cdrsJsonGET(Date startDate, Date endDate, Integer empresaCode) throws ApiException {
        ApiResponse<CdrsJsonResponseDTO> resp = cdrsJsonGETWithHttpInfo(startDate, endDate, empresaCode);
        return resp.getData();
    }

    private ApiResponse<CdrsJsonResponseDTO> cdrsJsonGETWithHttpInfo(Date startDate, Date endDate, Integer empresaCode) throws ApiException {
        Call call = cdrsJsonGETValidateBeforeCall(startDate, endDate, empresaCode, null, null);
        Type localVarReturnType = new TypeToken<CdrsJsonResponseDTO>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    public Call cdrsJsonGETAsync(Date startDate, Date endDate, Integer empresaCode, final ApiCallback<CdrsJsonResponseDTO> callback)
            throws ApiException {

        ProgressResponseBody.ProgressListener progressListener = null;
        ProgressRequestBody.ProgressRequestListener progressRequestListener = null;

        if (callback != null) {
            progressListener = new ProgressResponseBody.ProgressListener() {
                @Override
                public void update(long bytesRead, long contentLength, boolean done) {
                    callback.onDownloadProgress(bytesRead, contentLength, done);
                }
            };

            progressRequestListener = new ProgressRequestBody.ProgressRequestListener() {
                @Override
                public void onRequestProgress(long bytesWritten, long contentLength, boolean done) {
                    callback.onUploadProgress(bytesWritten, contentLength, done);
                }
            };
        }

        Call call = cdrsJsonGETValidateBeforeCall(startDate, endDate, empresaCode, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<CdrsJsonResponseDTO>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }
}
