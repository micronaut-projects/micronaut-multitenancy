import { MediaType } from "java:io.micronaut.http";
import { Controller, Get, Produces } from "java:io.micronaut.http.annotation";
import { Tenant } from "java:io.micronaut.multitenancy";
import { Secured } from "java:io.micronaut.security.annotation";
import { SecurityRule } from "java:io.micronaut.security.rules";
import { Serializable } from "java:java.io";

@Controller("/tenant")
export class TenantBindingController {

    @Secured(SecurityRule.IS_ANONYMOUS)
    @Produces(MediaType.TEXT_PLAIN)
    @Get
    echoTenant(tenant: Tenant): Serializable {
        return tenant.id();
    }
}
