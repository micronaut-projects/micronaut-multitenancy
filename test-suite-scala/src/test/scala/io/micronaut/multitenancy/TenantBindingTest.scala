package io.micronaut.multitenancy

import io.micronaut.context.annotation.Property
import io.micronaut.core.util.StringUtils
import io.micronaut.http.{HttpRequest, MediaType}
import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

@Property(name = "micronaut.multitenancy.tenantresolver.httpheader.enabled", value = StringUtils.FALSE)
@Property(name = "micronaut.multitenancy.tenantresolver.fixed.tenant-id", value = "expected")
@Property(name = "micronaut.multitenancy.tenantresolver.fixed.enabled", value = StringUtils.TRUE)
@MicronautTest
class TenantBindingTest:

  @Test
  def tenantBinding(@Client("/") httpClient: HttpClient): Unit =
    val request = HttpRequest.GET[Any]("/tenant").accept(MediaType.TEXT_PLAIN)
    assertEquals("expected", httpClient.toBlocking.retrieve(request))
