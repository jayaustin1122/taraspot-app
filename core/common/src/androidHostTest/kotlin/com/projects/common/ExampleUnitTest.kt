package com.projects.common

import com.projects.common.util.JwtParser
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertFalse

class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun testJwtParser_withUserToken_isCorrect() {
        val token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6ImZiOTY1Mzg2LWQ4MGItNDc3YS1iZjBhLWRiMWM4NTdkY2VmMiIsImVtYWlsIjoiam9obkBleGFtcGxlLmNvbSIsInJvbGUiOiJ0b3VyaXN0IiwibWFuYWdlZExndUlkIjpudWxsLCJpbWFnZVVybCI6bnVsbCwicGhvbmVOdW1iZXIiOm51bGwsImJhbm5lZCI6ZmFsc2UsImJhblJlYXNvbiI6bnVsbCwiYmFuRW5kRGF0ZSI6bnVsbCwiaWF0IjoxNzgzMDY2MzkxLCJleHAiOjE3ODMwNjk5OTEsImF1ZCI6InRhcmFzcG90LWFwaSIsImlzcyI6InRhcmFzcG90In0.xKtzEwgS1Vm8PK0oeWTvDB53u5xxX0LKooeAMBc7WJg"
        val payload = JwtParser.parse(token)
        
        assertNotNull(payload)
        assertEquals("fb965386-d80b-477a-bf0a-db1c857dcef2", payload.id)
        assertEquals("john@example.com", payload.email)
        assertEquals("tourist", payload.role)
        assertFalse(payload.banned)
    }
}