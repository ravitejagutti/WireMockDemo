package com.wiremock.utils;


import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.wiremock.stubs.userEndPointStub2xx;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;

public class WireMockServerManager {
    private final WireMockServer wireMockServer;
    private final int port;

    public WireMockServerManager(int port) {
        this.port = port;
        this.wireMockServer = new WireMockServer(wireMockConfig()
                .port(port)
                .withRootDirectory("src/main/resources/stubs"));
    }

    public void start() throws Exception {
        wireMockServer.start();
        WireMock.configureFor("localhost", port);
        activateEndpoints();
    }

    public void stop() {
        if (wireMockServer.isRunning()) {
            wireMockServer.stop();
        }
    }

    private void activateEndpoints() throws Exception {
        userEndPointStub2xx.setup200Stub();
        userEndPointStub2xx.setup201Stub();
        userEndPointStub2xx.setup202Stub();
        userEndPointStub2xx.setup204Stub();
    }

    public int getPort() {
        return port;
    }
}