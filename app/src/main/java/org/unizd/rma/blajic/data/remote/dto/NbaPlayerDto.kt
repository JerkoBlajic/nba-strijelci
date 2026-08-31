package org.unizd.rma.blajic.data.remote.dto

import com.google.gson.annotations.SerializedName

data class NbaPlayerDto(
    @SerializedName("Player_ID") val playerId: Int?,
    @SerializedName("Name") val name: String?,
    @SerializedName("Position") val position: String?,
    @SerializedName("Debut") val debut: Int?,
    @SerializedName("Final") val finalYear: Int?,
    @SerializedName("Height") val height: Int?,
    @SerializedName("Weight") val weight: Double?,
    @SerializedName("Birthday") val birthday: String?,
    @SerializedName("School") val school: String?,
    @SerializedName("HOF") val hallOfFame: Boolean?,
    @SerializedName("Active") val active: Boolean?,
    @SerializedName("G") val games: Int?,
    @SerializedName("PTS") val points: Double?,
    @SerializedName("TRB") val rebounds: Double?,
    @SerializedName("AST") val assists: Double?,
    @SerializedName("FG%") val fieldGoalPct: Double?,
    @SerializedName("FG3%") val threePointPct: Double?,
    @SerializedName("FT%") val freeThrowPct: Double?,
    @SerializedName("eFG%") val effectiveFgPct: Double?,
    @SerializedName("PER") val playerEfficiencyRating: Double?,
    @SerializedName("WS") val winShares: Double?
)
