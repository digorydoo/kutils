package ch.digorydoo.kutils.box

import ch.digorydoo.kutils.vector.Vector3f
import kotlin.test.*

internal class BoxiTest {
    @Test
    fun shouldProperlyConstructFromFloats() {
        val b = Boxi(1.1f, 2.2f, 3.3f, 4.4f, 5.5f, 6.6f)
        assertEquals(1, b.x0)
        assertEquals(2, b.y0)
        assertEquals(3, b.z0)
        assertEquals(4, b.x1)
        assertEquals(5, b.y1)
        assertEquals(6, b.z1)
        assertEquals(3, b.xsize)
        assertEquals(3, b.ysize)
        assertEquals(3, b.zsize)
    }

    @Test
    fun shouldProperlyConstructFromAnotherBoxi() {
        val b1 = Boxi(4, 5, 6, 7, 8, 9)
        val b2 = Boxi(b1)
        assertEquals(b1.x0, b2.x0)
        assertEquals(b1.y0, b2.y0)
        assertEquals(b1.z0, b2.z0)
        assertEquals(b1.x1, b2.x1)
        assertEquals(b1.y1, b2.y1)
        assertEquals(b1.z1, b2.z1)
        assertEquals(b1.xsize, b2.xsize)
        assertEquals(b1.ysize, b2.ysize)
        assertEquals(b1.zsize, b2.zsize)
    }

    @Test
    fun shouldProperlyComputeCentre() {
        val b = Boxi(7, 3, 8, 2, 5, 9)
        val c = b.centre()
        assertEquals(4.5f, c.x)
        assertEquals(4.0f, c.y)
        assertEquals(8.5f, c.z)
    }

    @Test
    fun shouldCorrectlyCheckSameValues() {
        val b1 = Boxi(1, 2, 3, 4, 5, 6)
        val b2 = Boxi(3, 7, 5, 3, 2, 1)
        val b3 = Boxi(3, 7, 5, 3, 2, 1)
        assertTrue(b1.hasSameValues(b1))
        assertTrue(b2.hasSameValues(b2))
        assertTrue(b3.hasSameValues(b3))
        assertFalse(b1.hasSameValues(b2))
        assertFalse(b2.hasSameValues(b1))
        assertFalse(b1.hasSameValues(b3))
        assertFalse(b3.hasSameValues(b1))
        assertTrue(b2.hasSameValues(b3))
        assertTrue(b3.hasSameValues(b2))

        // Boxi does not implement operator equals:
        assertNotEquals(b2, b3)
        assertNotSame(b2, b3)
    }

    @Test
    fun shouldProperlyCheckContains() {
        val b = Boxi(3, 7, 2, 6, 9, 5)
        assertEquals(3, b.xsize)
        assertEquals(2, b.ysize)
        assertEquals(3, b.zsize)

        assertTrue(b.contains(Vector3f(3.0f, 7.0f, 2.0f)))

        assertTrue(b.contains(Vector3f(5.9f, 7.0f, 2.0f)))
        assertFalse(b.contains(Vector3f(6.0f, 7.0f, 2.0f)))
        assertFalse(b.contains(Vector3f(2.9f, 7.0f, 2.0f)))

        assertTrue(b.contains(Vector3f(3.0f, 8.9f, 2.0f)))
        assertFalse(b.contains(Vector3f(3.0f, 9.0f, 2.0f)))
        assertFalse(b.contains(Vector3f(3.0f, 6.9f, 2.0f)))

        assertTrue(b.contains(Vector3f(3.0f, 7.0f, 4.9f)))
        assertFalse(b.contains(Vector3f(3.0f, 7.0f, 5.0f)))
        assertFalse(b.contains(Vector3f(3.0f, 7.0f, 1.9f)))
    }

    @Test
    fun shouldProperlyComputeDistance() {
        assertEquals(0.0f, Boxi().distanceFrom(Vector3f(0.0f, 0.0f, 0.0f)))

        assertEquals(0.0f, Boxi(10, 20, 30, 40, 50, 60).distanceFrom(Vector3f(20.0f, 30.0f, 40.0f)))
        assertEquals(13.0f, Boxi(11, 12, 13, 19, 18, 17).distanceFrom(Vector3f(15, 15, 0)))
        assertEquals(12.0f, Boxi(11, 12, 13, 19, 18, 17).distanceFrom(Vector3f(15, 0, 15)))
        assertEquals(11.0f, Boxi(11, 12, 13, 19, 18, 17).distanceFrom(Vector3f(0, 15, 15)))

        assertEquals(3.74f, Boxi(1, 2, 3, 4, 5, 6).distanceFrom(Vector3f(0, 0, 0)), absoluteTolerance = 0.1f)
        assertEquals(3.74f, Boxi(1, 2, 3, 4, 5, 6).distanceFrom(Vector3f(0, 0, 9)), absoluteTolerance = 0.1f)
        assertEquals(3.74f, Boxi(1, 2, 3, 4, 5, 6).distanceFrom(Vector3f(0, 7, 0)), absoluteTolerance = 0.1f)
        assertEquals(3.74f, Boxi(1, 2, 3, 4, 5, 6).distanceFrom(Vector3f(0, 7, 9)), absoluteTolerance = 0.1f)
        assertEquals(3.74f, Boxi(1, 2, 3, 4, 5, 6).distanceFrom(Vector3f(5, 0, 0)), absoluteTolerance = 0.1f)
        assertEquals(3.74f, Boxi(1, 2, 3, 4, 5, 6).distanceFrom(Vector3f(5, 0, 9)), absoluteTolerance = 0.1f)
        assertEquals(3.74f, Boxi(1, 2, 3, 4, 5, 6).distanceFrom(Vector3f(5, 7, 0)), absoluteTolerance = 0.1f)
        assertEquals(3.74f, Boxi(1, 2, 3, 4, 5, 6).distanceFrom(Vector3f(5, 7, 9)), absoluteTolerance = 0.1f)
        assertEquals(46.01f, Boxi(1, 2, 3, 4, 5, 6).distanceFrom(Vector3f(50, 5, 5)), absoluteTolerance = 0.1f)
    }
}
