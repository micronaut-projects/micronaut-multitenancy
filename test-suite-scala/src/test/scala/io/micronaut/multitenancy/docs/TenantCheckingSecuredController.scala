package io.micronaut.multitenancy.docs

import io.micronaut.http.MediaType
import io.micronaut.http.annotation.{Controller, Get, Produces}
import io.micronaut.security.annotation.Secured

// tag::clazz[]
@Controller
class TenantCheckingSecuredController:

  @Get
  @Produces(Array(MediaType.TEXT_PLAIN))
  @Secured(Array("#{ tenantId == 'allowed' }")) // <1>
  def index(): String = "Hello World"
// end::clazz[]
