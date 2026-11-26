package com.example.webservicecontacts.network

import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException

class JsonPlaceholderApiTest {
    private val server = MockWebServer()
    private lateinit var api: JsonPlaceholderApi

    @Before fun setUp() {
        server.start()
        api = RetrofitInstance.createApi(server.url("/").toString())
    }

    @After fun tearDown() { server.shutdown() }

    @Test fun collectionMapsNestedUserRecord() = runBlocking {
        server.enqueue(MockResponse().setBody("[$userJson]"))
        val users = api.getUsers()
        assertEquals("/users", server.takeRequest().path)
        assertEquals(1, users.size)
        val user = users.single()
        assertEquals(3, user.id)
        assertEquals("Test Contact", user.name)
        assertEquals("testuser", user.username)
        assertEquals("test@example.com", user.email)
        assertEquals("123 Main St", user.address.street)
        assertEquals("Suite 2", user.address.suite)
        assertEquals("Toronto", user.address.city)
        assertEquals("A1A 1A1", user.address.zipcode)
        assertEquals("43.65", user.address.geo.lat)
        assertEquals("-79.38", user.address.geo.lng)
        assertEquals("555-0100 x123", user.phone)
        assertEquals("example.com", user.website)
        assertEquals("Example Ltd", user.company.name)
        assertEquals("Build useful things", user.company.catchPhrase)
        assertEquals("software services", user.company.bs)
    }

    @Test fun detailsRequestsSelectedId() = runBlocking {
        server.enqueue(MockResponse().setBody(userJson))
        assertEquals(3, api.getUser(3).id)
        assertEquals("/users/3", server.takeRequest().path)
    }

    @Test fun httpFailureIsReportedToCaller(): Unit = runBlocking {
        server.enqueue(MockResponse().setResponseCode(503))
        try {
            api.getUsers()
            fail("Expected HTTP failure")
        } catch (error: HttpException) {
            assertEquals(503, error.code())
        }
    }

    private val userJson = """
        {"id":3,"name":"Test Contact","username":"testuser","email":"test@example.com",
        "address":{"street":"123 Main St","suite":"Suite 2","city":"Toronto","zipcode":"A1A 1A1","geo":{"lat":"43.65","lng":"-79.38"}},
        "phone":"555-0100 x123","website":"example.com",
        "company":{"name":"Example Ltd","catchPhrase":"Build useful things","bs":"software services"}}
    """.trimIndent()
}
