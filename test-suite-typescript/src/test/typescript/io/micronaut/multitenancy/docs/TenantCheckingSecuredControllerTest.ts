import { HttpRequest, HttpStatus } from "java:io.micronaut.http";
import { HttpClient } from "java:io.micronaut.http.client";
import { Client } from "java:io.micronaut.http.client.annotation";
import { HttpClientResponseException } from "java:io.micronaut.http.client.exceptions";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";

@MicronautTest
export class TenantCheckingSecuredControllerTest {

    @Inject
    @Client("/")
    private client!: HttpClient;

    @Test
    async anotherTenantHasToAuthenticate(): Promise<void> {
        let status: HttpStatus | null = null;
        try {
            await this.client.exchange(HttpRequest.GET("/").header("X-Tenant", "sergio"));
        } catch (e) {
            if (!(e instanceof HttpClientResponseException)) {
                throw e;
            }
            status = e.getStatus();
        }
        Assertions.assertEquals(HttpStatus.UNAUTHORIZED, status);
    }

    @Test
    async theAllowedTenantIsLetIn(): Promise<void> {
        Assertions.assertEquals("Hello World",
            await this.client.retrieve(HttpRequest.GET("/").header("X-Tenant", "allowed")));
    }
}
