# WireMockDemo
WireMock API Stubbing & JSON Assertion Utilities
Overview
This project demonstrates:

WireMock-based HTTP stubbing for simulating API responses for various HTTP 2xx status codes.

Utility for deep JSON comparison that ignores field order while checking equality.

Reusable API client for sending HTTP requests in tests.

The setup is designed for automated testing, mock API development, and contract validation without relying on live backend services.

How It Works

1. WireMock Server Management
WireMockServerManager starts a local WireMock server on a given port and loads endpoint stubs from userEndPointStub2xx.

Port Configuration: Provided in the constructor.

Root Directory: Points to src/main/resources/stubs for WireMock internal files.

Endpoint Activation: Calls setup200Stub, setup201Stub, setup202Stub, and setup204Stub.

2. API Client
ApiClient uses Java's built-in HttpClient to:

Send GET requests

Retrieve and return the response body as a string

3. Endpoint Stubbing
userEndPointStub2xx:

Reads user-endpoints_2xx.json

Matches requests based on:

Path: /api/user/.*

Query parameter: status=<code>

Returns matching JSON body with HTTP status code and headers

Supported stubs:

200 OK – Simulates a successful response

201 Created – Simulates a user creation

202 Accepted – Simulates async processing

204 No Content – Empty body

JSON Assertions
JsonTestUtils provides:

Recursive JSON comparison that ignores the order of keys.

Array comparison ignoring element order.

Assertion failure messages that clearly indicate missing/extra keys or value mismatches.
