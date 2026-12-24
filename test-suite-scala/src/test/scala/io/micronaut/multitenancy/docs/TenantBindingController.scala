package io.micronaut.multitenancy.docs

import io.micronaut.http.MediaType
import io.micronaut.http.annotation.{Controller, Get, Produces}
import io.micronaut.multitenancy.Tenant
import io.micronaut.security.annotation.Secured
import io.micronaut.security.rules.SecurityRule

import java.io.Serializable

@Controller("/tenant")
class TenantBindingController:

  @Secured(Array(SecurityRule.IS_ANONYMOUS))
  @Produces(Array(MediaType.TEXT_PLAIN))
  @Get
  def echoTenant(tenant: Tenant): Serializable = tenant.id
