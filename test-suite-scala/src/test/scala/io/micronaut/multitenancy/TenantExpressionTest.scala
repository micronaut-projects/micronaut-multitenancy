package io.micronaut.multitenancy

import io.micronaut.http.{HttpRequest, HttpStatus}
import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.http.client.exceptions.HttpClientResponseException
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Assertions.{assertEquals, assertThrows}
import org.junit.jupiter.api.Test

@MicronautTest
class TenantExpressionTest:

  @Test
  def securedAnnotationCanSeeTheTenantId(@Client("/") httpClient: HttpClient): Unit =
    val client = httpClient.toBlocking

    // Sergio requires authentication as the tenant is not 'allowed'
    val sergio = HttpRequest.GET[Any]("/").header("X-Tenant", "sergio")
    val thrown = assertThrows(classOf[HttpClientResponseException], () => client.exchange(sergio))
    assertEquals(HttpStatus.UNAUTHORIZED, thrown.getStatus)

    // The tenant is 'allowed', so the expression evaluates to true and the request is allowed
    val tim = HttpRequest.GET[Any]("/").header("X-Tenant", "allowed")
    assertEquals("Hello World", client.retrieve(tim))
