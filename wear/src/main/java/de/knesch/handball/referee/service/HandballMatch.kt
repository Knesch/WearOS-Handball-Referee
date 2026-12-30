package de.knesch.handball.referee.service

enum class MatchState {
    FIRST_HALF,
    HALF_TIME,
    SECOND_HALF
}

class HandballMatch {

    var goalsHomeTeam = 0
        private set
    var goalsGuestTeam = 0
        private set

    var matchState = MatchState.FIRST_HALF
        private set

    val stopWatch = StopWatch()
    val breakStopWatch = StopWatch()

    fun increaseGoalsHomeTeam(): Int {
        goalsHomeTeam++
        return goalsHomeTeam
    }

    fun decreaseGoalsHomeTeam(): Int {
        if (goalsHomeTeam > 0) goalsHomeTeam--
        return goalsHomeTeam
    }

    fun increaseGoalsGuestTeam(): Int {
        goalsGuestTeam++
        return goalsGuestTeam
    }

    fun decreaseGoalsGuestTeam(): Int {
        if (goalsGuestTeam > 0) goalsGuestTeam--
        return goalsGuestTeam
    }

    fun reset() {
        goalsHomeTeam = 0
        goalsGuestTeam = 0
        matchState = MatchState.FIRST_HALF
        stopWatch.reset()
        breakStopWatch.reset()
    }

    fun resetStopWatch() {
        stopWatch.reset()
    }

    fun startFirstHalf() {
        matchState = MatchState.FIRST_HALF
        stopWatch.reset()
        breakStopWatch.reset()
    }

    fun startHalftime(firstHalfDurationMillis: Long) {
        matchState = MatchState.HALF_TIME
        stopWatch.stop()
        stopWatch.setElapsedMillis(firstHalfDurationMillis)
        breakStopWatch.reset()
        breakStopWatch.start()
    }

    fun startSecondHalf(displayMode: String, firstHalfDurationMillis: Long) {
        matchState = MatchState.SECOND_HALF
        breakStopWatch.stop()
        if (displayMode == "0_TO_30") {
            stopWatch.reset()
        } else {
            stopWatch.setElapsedMillis(firstHalfDurationMillis)
        }
        stopWatch.stop()
    }

    fun halftimeStopWatch() {
        stopWatch.setElapsedMillis(30 * 60 * 1000L)
    }
}
