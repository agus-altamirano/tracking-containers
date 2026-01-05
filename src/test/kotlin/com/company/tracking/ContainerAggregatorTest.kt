package com.company.tracking

import com.company.tracking.model.SourceReport
import com.company.tracking.service.ContainerAggregator
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.time.Instant


class ContainerAggregatorTest {

    companion object {
        val FAKE_DATE = Instant.MIN
        val GREATER_FAKE_DATE = Instant.MIN.plusSeconds(10)
        val CONTAINER_ID = "123"
        val CLIENT_ID = "ABC"
    }

    @Test
    fun `higher confidence wins`() {
        val reports = listOf(
            SourceReport("FE1", "IN_PORT", null, null, 50, FAKE_DATE, FAKE_DATE),
            SourceReport("FE2", "ON_VESSEL", null, null, 90, FAKE_DATE, FAKE_DATE)
        )

        val result = ContainerAggregator(CONTAINER_ID, CLIENT_ID).aggregate(reports)

        assertEquals("ON_VESSEL", result?.status)
    }

    @Test
    fun `same confidence, most recent report wins`() {
        val reports = listOf(
            SourceReport("FE1", "IN_PORT", null, null, 50, GREATER_FAKE_DATE, FAKE_DATE),
            SourceReport("FE2", "ON_VESSEL", null, null, 50, FAKE_DATE, FAKE_DATE)
        )

        val result = ContainerAggregator(CONTAINER_ID, CLIENT_ID).aggregate(reports)

        assertEquals("IN_PORT", result?.status)
    }

    @Test
    fun `different info in reports is all gathered`() {
        val reports = listOf(
            SourceReport("FE1", "IN_PORT", Instant.MIN, null, 50, FAKE_DATE, FAKE_DATE),
            SourceReport("FE2", "ON_VESSEL", null, Instant.MAX, 90, FAKE_DATE, FAKE_DATE)
        )

        val result = ContainerAggregator(CONTAINER_ID, CLIENT_ID).aggregate(reports)

        assertEquals("ON_VESSEL", result?.status)
        assertEquals(Instant.MIN, result?.eta)
        assertEquals(Instant.MAX, result?.etd)
    }
}