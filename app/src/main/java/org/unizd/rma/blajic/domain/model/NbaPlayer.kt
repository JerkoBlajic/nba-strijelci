package org.unizd.rma.blajic.domain.model

data class NbaPlayer(
    val id: Int,
    val name: String,
    val position: String?,
    val debutYear: Int?,
    val finalYear: Int?,
    val heightInches: Int?,
    val weightPounds: Double?,
    val birthday: String?,
    val school: String?,
    val hallOfFame: Boolean,
    val active: Boolean,
    val gamesPlayed: Int?,
    val pointsPerGame: Double?,
    val reboundsPerGame: Double?,
    val assistsPerGame: Double?,
    val fieldGoalPercentage: Double?,
    val threePointPercentage: Double?,
    val freeThrowPercentage: Double?,
    val effectiveFieldGoalPercentage: Double?,
    val playerEfficiencyRating: Double?,
    val winShares: Double?
)
