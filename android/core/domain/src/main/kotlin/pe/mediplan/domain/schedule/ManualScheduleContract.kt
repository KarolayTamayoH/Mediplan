package pe.mediplan.domain.schedule

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.util.Collections

const val MAX_MANUAL_DOSES = 100

sealed interface ManualCadence {
    data class EveryHours(val hours: Int) : ManualCadence
    class AtLocalTimes(times: List<LocalTime>) : ManualCadence {
        val times: List<LocalTime> = Collections.unmodifiableList(ArrayList(times))

        override fun equals(other: Any?): Boolean =
            other is AtLocalTimes && times == other.times

        override fun hashCode(): Int = times.hashCode()
    }
}

data class ManualScheduleDraft(
    val medication: String,
    val amount: BigDecimal?,
    val unit: String,
    val route: String,
    val presentation: String,
    val start: LocalDateTime?,
    val zone: ZoneId?,
    val cadence: ManualCadence?,
    val doseCount: Int?,
)

data class ManualScheduleRequest(
    val draft: ManualScheduleDraft,
    val confirmed: Boolean,
    val referenceInstant: Instant,
)

enum class ScheduleField {
    MEDICATION, AMOUNT, UNIT, ROUTE, START, ZONE, CADENCE, DOSE_COUNT, CONFIRMATION,
}

enum class ScheduleIssueKind {
    REQUIRED, INVALID, NOT_CONFIRMED, START_IN_PAST, LIMIT_EXCEEDED,
    DUPLICATE_TIMES, START_NOT_IN_TIMES, AMBIGUOUS_LOCAL_TIME, NONEXISTENT_LOCAL_TIME,
    DATE_OUT_OF_RANGE,
}

data class ScheduleIssue(val field: ScheduleField, val kind: ScheduleIssueKind)

sealed interface SchedulePreview {
    data class Ready(val doses: List<ZonedDateTime>) : SchedulePreview
    data class Blocked(val issues: List<ScheduleIssue>) : SchedulePreview
}

fun interface ManualSchedulePreviewer {
    fun preview(request: ManualScheduleRequest): SchedulePreview
}
