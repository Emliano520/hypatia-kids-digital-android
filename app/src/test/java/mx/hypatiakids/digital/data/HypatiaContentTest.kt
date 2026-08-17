package mx.hypatiakids.digital.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HypatiaContentTest {
    @Test
    fun `mvp contains five unique sections`() {
        assertEquals(5, HypatiaContent.sections.size)
        assertEquals(5, HypatiaContent.sections.map { it.id }.toSet().size)
    }

    @Test
    fun `only dinosaur section launches the game`() {
        assertEquals(listOf("dinosaurios"), HypatiaContent.sections.filter { it.hasGame }.map { it.id })
    }

    @Test
    fun `game has three completable rounds`() {
        assertEquals(3, HypatiaContent.rounds.size)
        HypatiaContent.rounds.forEach { round ->
            assertTrue(round.correctPiece in round.pieces)
            assertTrue(round.fact.isNotBlank())
        }
    }
}
