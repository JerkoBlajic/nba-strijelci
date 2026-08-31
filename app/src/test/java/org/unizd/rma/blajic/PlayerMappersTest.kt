package org.unizd.rma.blajic

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.unizd.rma.blajic.data.mappers.toDomain
import org.unizd.rma.blajic.data.remote.dto.NbaPlayerDto

class PlayerMappersTest {

    private fun dto(
        position: String? = null,
        school: String? = null,
        hof: Boolean? = null
    ) = NbaPlayerDto(
        playerId = 1,
        name = "Test Player",
        position = position,
        debut = 2000,
        finalYear = 2010,
        height = 80,
        weight = 220.0,
        birthday = "January 1, 1980",
        school = school,
        hallOfFame = hof,
        active = null,
        games = 500,
        points = 20.0,
        rebounds = 5.0,
        assists = 4.0,
        fieldGoalPct = 45.0,
        threePointPct = null,
        freeThrowPct = 80.0,
        effectiveFgPct = null,
        playerEfficiencyRating = 18.0,
        winShares = 50.0
    )

    @Test
    fun cleansPythonStyleListValues() {
        val player = dto(position = "['Guard', 'Forward']", school = "['UNC']").toDomain()
        assertEquals("Guard, Forward", player.position)
        assertEquals("UNC", player.school)
    }

    @Test
    fun nullListValuesStayNull() {
        val player = dto(position = null, school = null).toDomain()
        assertNull(player.position)
        assertNull(player.school)
    }

    @Test
    fun missingBooleanDefaultsToFalse() {
        val player = dto(hof = null).toDomain()
        assertFalse(player.hallOfFame)
        assertFalse(player.active)
    }

    @Test
    fun copiesNumericFields() {
        val player = dto().toDomain()
        assertEquals(20.0, player.pointsPerGame!!, 0.0001)
        assertTrue(player.gamesPlayed == 500)
    }
}
