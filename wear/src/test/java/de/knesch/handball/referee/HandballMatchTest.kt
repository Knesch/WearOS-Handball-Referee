package de.knesch.handball.referee

import de.knesch.handball.referee.service.HandballMatch
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class HandballMatchTest {

    private lateinit var match: HandballMatch

    @Before
    fun setUp() {
        match = HandballMatch()
    }

    @Test
    fun initial_scores_are_zero() {
        assertEquals(0, match.goalsHomeTeam)
        assertEquals(0, match.goalsGuestTeam)
    }

    @Test
    fun increaseGoalsHomeTeam_adds_one() {
        match.increaseGoalsHomeTeam()
        assertEquals(1, match.goalsHomeTeam)
    }

    @Test
    fun decreaseGoalsHomeTeam_subtracts_one_but_not_below_zero() {
        match.increaseGoalsHomeTeam()
        match.increaseGoalsHomeTeam()
        match.decreaseGoalsHomeTeam()
        assertEquals(1, match.goalsHomeTeam)

        match.decreaseGoalsHomeTeam()
        match.decreaseGoalsHomeTeam() // Should stay at 0
        assertEquals(0, match.goalsHomeTeam)
    }

    @Test
    fun increaseGoalsGuestTeam_adds_one() {
        match.increaseGoalsGuestTeam()
        assertEquals(1, match.goalsGuestTeam)
    }

    @Test
    fun decreaseGoalsGuestTeam_subtracts_one_but_not_below_zero() {
        match.increaseGoalsGuestTeam()
        match.decreaseGoalsGuestTeam()
        assertEquals(0, match.goalsGuestTeam)

        match.decreaseGoalsGuestTeam() // Should stay at 0
        assertEquals(0, match.goalsGuestTeam)
    }

    @Test
    fun reset_clears_scores_and_stopwatch() {
        match.increaseGoalsHomeTeam()
        match.increaseGoalsGuestTeam()
        match.stopWatch.start()

        match.reset()

        assertEquals(0, match.goalsHomeTeam)
        assertEquals(0, match.goalsGuestTeam)
        assertEquals(0L, match.stopWatch.getTimeElapsed())
    }

    @Test
    fun resetStopWatch_only_resets_time() {
        match.increaseGoalsHomeTeam()
        match.stopWatch.start()

        match.resetStopWatch()

        assertEquals(1, match.goalsHomeTeam)
        assertEquals(0L, match.stopWatch.getTimeElapsed())
    }

    @Test
    fun halftimeStopWatch_sets_time_to_30_minutes() {
        match.increaseGoalsHomeTeam()
        match.stopWatch.start()

        match.halftimeStopWatch()

        assertEquals(1, match.goalsHomeTeam)
        assertEquals(1800000L, match.stopWatch.getTimeElapsed())
    }

    @Test
    fun startHalftime_sets_state_to_half_time_and_locks_time() {
        val firstHalfDuration = 30 * 60 * 1000L
        match.startHalftime(firstHalfDuration)
        assertEquals(de.knesch.handball.referee.service.MatchState.HALF_TIME, match.matchState)
        assertEquals(firstHalfDuration, match.stopWatch.getTimeElapsed())
    }

    @Test
    fun startSecondHalf_with_0_to_30_resets_time() {
        val firstHalfDuration = 30 * 60 * 1000L
        match.startHalftime(firstHalfDuration)
        match.startSecondHalf("0_TO_30", firstHalfDuration)
        assertEquals(de.knesch.handball.referee.service.MatchState.SECOND_HALF, match.matchState)
        assertEquals(0L, match.stopWatch.getTimeElapsed())
    }

    @Test
    fun startSecondHalf_with_30_to_60_keeps_offset_time() {
        val firstHalfDuration = 30 * 60 * 1000L
        match.startHalftime(firstHalfDuration)
        match.startSecondHalf("30_TO_60", firstHalfDuration)
        assertEquals(de.knesch.handball.referee.service.MatchState.SECOND_HALF, match.matchState)
        assertEquals(firstHalfDuration, match.stopWatch.getTimeElapsed())
    }
}
