package com.company.tracking.service

import com.company.tracking.model.ContainerState
import com.company.tracking.model.SourceReport

/**
 * Aggregates multiple [SourceReport] instances into a single [ContainerState].
 *
 * The aggregation process resolves conflicts between reports coming from different sources
 * by applying the following rules:
 *
 * 1. Reports are ordered by descending confidence and, in case of a tie,
 *    by most recent `reportedAt`.
 * 2. Fields are merged in priority order, where the first non-null value wins.
 *    Once a field is set, it is not overwritten by lower-priority reports.
 * 3. If the input list is empty, no aggregation is possible and `null` is returned.
 *
 * This guarantees that higher-confidence and more recent data takes precedence,
 * while incomplete reports never override valid information.
 *
 * @param containerId Identifier of the container being aggregated
 * @param clientId Identifier of the client requesting the aggregation
 */
class ContainerAggregator(
    private val containerId: String,
    private val clientId: String
) {

    fun aggregate(reports: List<SourceReport>): ContainerState? {
        if (reports.isEmpty()) return null

        val mergedSourceReports = reports
            .sortedWith(
                compareByDescending<SourceReport> { it.confidence }
                    .thenByDescending { it.reportedAt }
            )
            .fold(SourceReport(), ::mergeSourceReport)

        return with(mergedSourceReports) {
            ContainerState(
                containerId = containerId,
                clientId = clientId,
                status = status,
                eta = eta,
                etd = etd
            )
        }
    }

    private fun mergeSourceReport(
        acc: SourceReport,
        next: SourceReport
    ): SourceReport =
        acc.copy(
            status = acc.status ?: next.status,
            eta = acc.eta ?: next.eta,
            etd = acc.etd ?: next.etd
        )
}
