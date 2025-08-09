package com.wiremock.stubs;
import com.github.tomakehurst.wiremock.client.WireMock;
import org.json.JSONArray;
import org.json.JSONObject;

import java.nio.file.Files;
import java.nio.file.Paths;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class userEndPointStub2xx {
    private static final String STUB_FILE = "src/test/resources/com/wiremock/user-endpoints_2xx.json";

    private static String getResponseBody(String queryStatus) throws Exception {
        String stubContent = new String(Files.readAllBytes(Paths.get(STUB_FILE)));
        JSONArray mappings = new JSONArray(stubContent);
        for (int i = 0; i < mappings.length(); i++) {
            JSONObject mapping = mappings.getJSONObject(i);
            String statusParam = mapping.getJSONObject("request")
                    .getJSONObject("queryParameters")
                    .getJSONObject("status")
                    .getString("equalTo");
            if (statusParam.equals(queryStatus)) {
                return mapping.getJSONObject("response").optString("body", "");
            }
        }
        return "";
    }

    public static void setup200Stub() throws Exception {
        String body = getResponseBody("200");
        WireMock.stubFor(get(urlPathMatching("/api/user/.*"))
                .withQueryParam("status", equalTo("200"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody(body)
                        .withTransformers("response-template")));
    }

    public static void setup201Stub() throws Exception {
        String body = getResponseBody("201");
        WireMock.stubFor(get(urlPathMatching("/api/user/.*"))
                .withQueryParam("status", equalTo("201"))
                .willReturn(aResponse()
                        .withStatus(201)
                        .withHeader("Content-Type", "application/json")
                        .withBody(body)
                        .withTransformers("response-template")));
    }

    public static void setup202Stub() throws Exception {
        String body = getResponseBody("202");
        WireMock.stubFor(get(urlPathMatching("/api/user/.*"))
                .withQueryParam("status", equalTo("202"))
                .willReturn(aResponse()
                        .withStatus(202)
                        .withHeader("Content-Type", "application/json")
                        .withBody(body)
                        .withTransformers("response-template")));
    }

    public static void setup204Stub() throws Exception {
        WireMock.stubFor(get(urlPathMatching("/api/user/.*"))
                .withQueryParam("status", equalTo("204"))
                .willReturn(aResponse()
                        .withStatus(204)));
    }
}
