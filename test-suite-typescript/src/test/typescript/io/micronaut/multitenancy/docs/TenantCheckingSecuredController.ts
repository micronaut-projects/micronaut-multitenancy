import { MediaType } from "java:io.micronaut.http";
import { Controller, Get, Produces } from "java:io.micronaut.http.annotation";
import { Secured } from "java:io.micronaut.security.annotation";

// tag::clazz[]
@Controller
export class TenantCheckingSecuredController {

    @Get
    @Produces(MediaType.TEXT_PLAIN)
    @Secured("#{ tenantId == 'allowed' }") // <1>
    index(): string {
        return "Hello World";
    }
}
// end::clazz[]
