package pe.mediplan.domain.schedule

import java.math.BigDecimal
import java.time.Duration
import java.time.Instant
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class ManualScheduleEngineTest {
    private val engine = ManualScheduleEngine()
    private val lima = ZoneId.of("America/Lima")
    private val newYork = ZoneId.of("America/New_York")
    private val draft = ManualScheduleDraft(
        medication = "Medicamento ficticio A",
        amount = BigDecimal.ONE,
        unit = "unidad",
        route = "vía de prueba",
        presentation = "",
        start = LocalDateTime.parse("2026-12-29T08:00"),
        zone = lima,
        cadence = ManualCadence.EveryHours(8),
        doseCount = 3,
    )

    @Test
    fun exactIntervalsCrossMidnightAndAreDeterministic() {
        val request = request(draft)
        val result = assertIs<SchedulePreview.Ready>(engine.preview(request))
        assertEquals(
            listOf("2026-12-29T08:00", "2026-12-29T16:00", "2026-12-30T00:00"),
            result.doses.map { it.toLocalDateTime().toString() },
        )
        assertTrue(result.doses.all { it.zone == lima })
        assertEquals(result, engine.preview(request))
    }

    @Test
    fun localTimesAreOrderedAndStartAtConfirmedHour() {
        val start = LocalDateTime.parse("2026-12-29T20:00")
        val result = assertIs<SchedulePreview.Ready>(
            engine.preview(request(draft.copy(start = start, cadence = localTimes("20:00", "08:00")))),
        )
        assertEquals(
            listOf("2026-12-29T20:00", "2026-12-30T08:00", "2026-12-30T20:00"),
            result.doses.map { it.toLocalDateTime().toString() },
        )
    }

    @Test
    fun changingTheOriginalHoursCannotChangeAVerifiedPreview() {
        val times = mutableListOf(LocalTime.of(8, 0), LocalTime.of(20, 0))
        val cadence = ManualCadence.AtLocalTimes(times)
        val request = request(draft.copy(cadence = cadence, doseCount = 2))
        times[1] = LocalTime.of(22, 0)

        val result = assertIs<SchedulePreview.Ready>(engine.preview(request))
        assertEquals(listOf(LocalTime.of(8, 0), LocalTime.of(20, 0)), result.doses.map { it.toLocalTime() })
    }

    @Test
    fun elapsedIntervalsRemainExactAcrossClockChanges() {
        val result = assertIs<SchedulePreview.Ready>(engine.preview(
            request(draft.copy(
                zone = newYork,
                start = LocalDateTime.parse("2026-03-08T01:30"),
                cadence = ManualCadence.EveryHours(1),
            )),
        ))
        assertEquals(listOf("01:30", "03:30", "04:30"), result.doses.map { it.toLocalTime().toString() })
        assertTrue(result.doses.zipWithNext().all { (first, next) ->
            Duration.between(first.toInstant(), next.toInstant()) == Duration.ofHours(1)
        })
    }

    @Test
    fun ambiguousAndNonexistentCivilTimesBlockTheWholePreview() {
        val nonexistent = draft.copy(
            zone = newYork,
            start = LocalDateTime.parse("2026-03-08T01:30"),
            cadence = localTimes("01:30", "02:30"),
        )
        assertBlocked(nonexistent, ScheduleField.CADENCE, ScheduleIssueKind.NONEXISTENT_LOCAL_TIME)

        val ambiguous = draft.copy(
            zone = newYork,
            start = LocalDateTime.parse("2026-11-01T01:30"),
        )
        assertBlocked(ambiguous, ScheduleField.START, ScheduleIssueKind.AMBIGUOUS_LOCAL_TIME)
    }

    @Test
    fun duplicateLocalTimesAndMissingStartHourBlock() {
        assertBlocked(
            draft.copy(cadence = localTimes("08:00", "20:00", "20:00"), doseCount = 1),
            ScheduleField.CADENCE, ScheduleIssueKind.DUPLICATE_TIMES,
        )
        assertBlocked(
            draft.copy(cadence = localTimes("20:00")),
            ScheduleField.START, ScheduleIssueKind.START_NOT_IN_TIMES,
        )
    }

    @Test
    fun incompleteOrUnconfirmedInputsAreBlocked() {
        val invalid = draft.copy(medication = " ", amount = BigDecimal.ZERO, cadence = null)
        val result = assertIs<SchedulePreview.Blocked>(engine.preview(request(invalid).copy(confirmed = false)))
        assertEquals(
            setOf(
                ScheduleIssue(ScheduleField.MEDICATION, ScheduleIssueKind.REQUIRED),
                ScheduleIssue(ScheduleField.AMOUNT, ScheduleIssueKind.INVALID),
                ScheduleIssue(ScheduleField.CADENCE, ScheduleIssueKind.REQUIRED),
                ScheduleIssue(ScheduleField.CONFIRMATION, ScheduleIssueKind.NOT_CONFIRMED),
            ),
            result.issues.toSet(),
        )
    }

    @Test
    fun referenceIncludesEqualityAndBlocksEarlierStarts() {
        val request = request(draft)
        assertIs<SchedulePreview.Ready>(engine.preview(request))
        val result = assertIs<SchedulePreview.Blocked>(
            engine.preview(request.copy(referenceInstant = request.referenceInstant.plusNanos(1))),
        )
        assertEquals(listOf(ScheduleIssue(ScheduleField.START, ScheduleIssueKind.START_IN_PAST)), result.issues)
    }

    @Test
    fun doseLimitAndUnrepresentableDatesBlock() {
        val result = assertIs<SchedulePreview.Ready>(engine.preview(request(draft.copy(doseCount = MAX_MANUAL_DOSES))))
        assertEquals(MAX_MANUAL_DOSES, result.doses.size)
        assertBlocked(
            draft.copy(doseCount = MAX_MANUAL_DOSES + 1),
            ScheduleField.DOSE_COUNT, ScheduleIssueKind.LIMIT_EXCEEDED,
        )
        assertBlocked(
            draft.copy(start = LocalDateTime.MAX, zone = ZoneId.of("UTC"), doseCount = 2),
            ScheduleField.CADENCE, ScheduleIssueKind.DATE_OUT_OF_RANGE,
        )
    }

    private fun request(input: ManualScheduleDraft): ManualScheduleRequest =
        ManualScheduleRequest(input, true, requireNotNull(input.start).atZone(input.zone).toInstant())

    private fun assertBlocked(input: ManualScheduleDraft, field: ScheduleField, kind: ScheduleIssueKind) {
        val result = assertIs<SchedulePreview.Blocked>(engine.preview(request(input)))
        assertEquals(listOf(ScheduleIssue(field, kind)), result.issues)
    }

    private fun localTimes(vararg values: String): ManualCadence.AtLocalTimes =
        ManualCadence.AtLocalTimes(values.map(LocalTime::parse))
}
