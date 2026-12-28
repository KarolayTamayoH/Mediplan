package pe.mediplan.domain.schedule

import java.time.DateTimeException
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.util.Collections

class ManualScheduleEngine : ManualSchedulePreviewer {
    override fun preview(request: ManualScheduleRequest): SchedulePreview {
        val draft = request.draft
        val issues = validate(request)
        if (issues.isNotEmpty()) return SchedulePreview.Blocked(issues)

        val start = requireNotNull(draft.start)
        val zone = requireNotNull(draft.zone)
        val cadence = requireNotNull(draft.cadence)
        val doseCount = requireNotNull(draft.doseCount)

        return try {
            val offsets = zone.rules.getValidOffsets(start)
            if (offsets.size != 1) return invalidLocalTime(ScheduleField.START, offsets.size)
            val first = ZonedDateTime.ofStrict(start, offsets.single(), zone)
            if (first.toInstant().isBefore(request.referenceInstant)) {
                return blocked(ScheduleField.START, ScheduleIssueKind.START_IN_PAST)
            }

            when (cadence) {
                is ManualCadence.EveryHours -> ready(
                    List(doseCount) { index -> first.plusHours(index.toLong() * cadence.hours) }
                )
                is ManualCadence.AtLocalTimes -> localPreview(start, zone, cadence, doseCount)
            }
        } catch (_: DateTimeException) {
            blocked(ScheduleField.CADENCE, ScheduleIssueKind.DATE_OUT_OF_RANGE)
        }
    }

    private fun validate(request: ManualScheduleRequest): List<ScheduleIssue> {
        val draft = request.draft
        return buildList {
            fun issue(field: ScheduleField, kind: ScheduleIssueKind = ScheduleIssueKind.REQUIRED) {
                add(ScheduleIssue(field, kind))
            }

            if (draft.medication.isBlank()) issue(ScheduleField.MEDICATION)
            if (draft.unit.isBlank()) issue(ScheduleField.UNIT)
            if (draft.route.isBlank()) issue(ScheduleField.ROUTE)
            when {
                draft.amount == null -> issue(ScheduleField.AMOUNT)
                draft.amount.signum() <= 0 -> issue(ScheduleField.AMOUNT, ScheduleIssueKind.INVALID)
            }
            if (draft.start == null) issue(ScheduleField.START)
            if (draft.zone == null) issue(ScheduleField.ZONE)
            when {
                draft.doseCount == null -> issue(ScheduleField.DOSE_COUNT)
                draft.doseCount <= 0 -> issue(ScheduleField.DOSE_COUNT, ScheduleIssueKind.INVALID)
                draft.doseCount > MAX_MANUAL_DOSES ->
                    issue(ScheduleField.DOSE_COUNT, ScheduleIssueKind.LIMIT_EXCEEDED)
            }
            when (val cadence = draft.cadence) {
                null -> issue(ScheduleField.CADENCE)
                is ManualCadence.EveryHours -> {
                    if (cadence.hours <= 0) issue(ScheduleField.CADENCE, ScheduleIssueKind.INVALID)
                }
                is ManualCadence.AtLocalTimes -> when {
                    cadence.times.isEmpty() -> issue(ScheduleField.CADENCE, ScheduleIssueKind.INVALID)
                    cadence.times.toSet().size != cadence.times.size ->
                        issue(ScheduleField.CADENCE, ScheduleIssueKind.DUPLICATE_TIMES)
                    draft.start != null && draft.start.toLocalTime() !in cadence.times ->
                        issue(ScheduleField.START, ScheduleIssueKind.START_NOT_IN_TIMES)
                }
            }
            if (!request.confirmed) issue(ScheduleField.CONFIRMATION, ScheduleIssueKind.NOT_CONFIRMED)
        }
    }

    private fun localPreview(
        start: LocalDateTime,
        zone: ZoneId,
        cadence: ManualCadence.AtLocalTimes,
        doseCount: Int,
    ): SchedulePreview {
        val times = cadence.times.sorted()
        val doses = ArrayList<ZonedDateTime>(doseCount)
        var date = start.toLocalDate()
        while (true) {
            for (time in times) {
                val local = date.atTime(time)
                if (local < start) continue

                val offsets = zone.rules.getValidOffsets(local)
                if (offsets.size != 1) return invalidLocalTime(ScheduleField.CADENCE, offsets.size)
                doses.add(ZonedDateTime.ofStrict(local, offsets.single(), zone))
                if (doses.size == doseCount) return ready(doses)
            }
            date = date.plusDays(1)
        }
    }

    private fun ready(doses: List<ZonedDateTime>): SchedulePreview =
        SchedulePreview.Ready(Collections.unmodifiableList(doses))

    private fun invalidLocalTime(field: ScheduleField, offsetCount: Int): SchedulePreview =
        blocked(
            field,
            if (offsetCount == 0) ScheduleIssueKind.NONEXISTENT_LOCAL_TIME
            else ScheduleIssueKind.AMBIGUOUS_LOCAL_TIME,
        )

    private fun blocked(field: ScheduleField, kind: ScheduleIssueKind): SchedulePreview =
        SchedulePreview.Blocked(listOf(ScheduleIssue(field, kind)))
}
