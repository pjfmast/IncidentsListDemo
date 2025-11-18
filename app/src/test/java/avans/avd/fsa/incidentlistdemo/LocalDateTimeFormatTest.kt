package avans.avd.fsa.incidentlistdemo

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.Month
import org.junit.Assert.assertEquals
import org.junit.Test

class LocalDateTimeFormatTest {
    @Test
    fun toDisplayString_formats_dd_MM_HH_mm() {
        // Given a specific LocalDateTime
        val ldt = LocalDateTime(
            year = 2025,
            month = Month.NOVEMBER,
            day = 18,
            hour = 5,
            minute = 7,
            second = 0,
            nanosecond = 0
        )

        // When formatting
        val formatted = ldt.toDisplayString()

        // Then the expected format is dd-MM HH:mm
        assertEquals("18-11 05:07", formatted)
    }
}
