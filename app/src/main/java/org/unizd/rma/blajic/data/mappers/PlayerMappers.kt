package org.unizd.rma.blajic.data.mappers

import org.unizd.rma.blajic.data.remote.dto.NbaPlayerDto
import org.unizd.rma.blajic.domain.model.NbaPlayer

fun NbaPlayerDto.toDomain(): NbaPlayer = NbaPlayer(
    id = playerId ?: 0,
    name = name.orEmpty(),
    position = cleanBracketList(position),
    debutYear = debut,
    finalYear = finalYear,
    heightInches = height,
    weightPounds = weight,
    birthday = birthday,
    school = cleanBracketList(school),
    hallOfFame = hallOfFame ?: false,
    active = active ?: false,
    gamesPlayed = games,
    pointsPerGame = points,
    reboundsPerGame = rebounds,
    assistsPerGame = assists,
    fieldGoalPercentage = fieldGoalPct,
    threePointPercentage = threePointPct,
    freeThrowPercentage = freeThrowPct,
    effectiveFieldGoalPercentage = effectiveFgPct,
    playerEfficiencyRating = playerEfficiencyRating,
    winShares = winShares
)

private fun cleanBracketList(raw: String?): String? {
    if (raw.isNullOrBlank()) return null
    val cleaned = raw
        .replace("[", "")
        .replace("]", "")
        .replace("'", "")
        .replace("\"", "")
        .trim()
    return cleaned.ifBlank { null }
}
