package com.almosafer.testcases;
import com.almosafer.activators.AsyncSearchApiActivator;
import com.almosafer.model.SearchRequest;
import io.restassured.response.Response;

import org.junit.jupiter.api.Test;

public class AsyncSearchTests extends AsyncSearchApiActivator {

    @Test
    public void verifyAsyncSearchResponse(){
        SearchRequest requestBody = buildSearchRequest("2025-09-25","2025-09-26","Dubai");
        Response response  = sendPostRequest(requestBody);
        assertThatStatusCodeEquals(response,200);
    }

}
