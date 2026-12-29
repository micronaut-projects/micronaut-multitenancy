import { Property } from "java:io.micronaut.context.annotation";
import { StringUtils } from "java:io.micronaut.core.util";
import { HttpRequest, MediaType } from "java:io.micronaut.http";
import { HttpClient } from "java:io.micronaut.http.client";
import { Client } from "java:io.micronaut.http.client.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";

@Property({ name: "spec.name", value: "TenantBindingTest" })
@Property({ name: "micronaut.multitenancy.tenantresolver.httpheader.enabled", value: StringUtils.FALSE })
@Property({ name: "micronaut.multitenancy.tenantresolver.fixed.tenant-id", value: "expected" })
@Property({ name: "micronaut.multitenancy.tenantresolver.fixed.enabled", value: StringUtils.TRUE })
@MicronautTest
export class TenantBindingTest {

    @Inject
    @Client("/")
    private client!: HttpClient;

    @Test
    async tenantBinding(): Promise<void> {
        const tenant = await this.client.retrieve(HttpRequest.GET("/tenant").accept(MediaType.TEXT_PLAIN));
        Assertions.assertEquals("expected", tenant);
    }
}
