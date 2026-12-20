package com.footballquiz.data

sealed interface LiveMatchResult {
    data object Unconfigured : LiveMatchResult
    data class Success(val fixtures: List<FixtureDto>) : LiveMatchResult
    data class Error(val message: String) : LiveMatchResult
}

data class FixtureDto(
    val fixtureId: String,
    val competition: String,
    val homeTeam: String,
    val awayTeam: String,
    val homeScore: Int?,
    val awayScore: Int?,
    val status: String
)

interface LiveMatchRepository {
    suspend fun fetchFixturesByDate(isoDate: String): LiveMatchResult
}

class PendingLiveMatchRepository : LiveMatchRepository {
    override suspend fun fetchFixturesByDate(isoDate: String): LiveMatchResult {
        // Connect Retrofit or Ktor client via your backend proxy before shipping live fixtures.
        return LiveMatchResult.Unconfigured
    }
}
