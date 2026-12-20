package ch.digorydoo.kutils.vector

import kotlin.test.*

internal class Vector2fSetTest {
    @Test
    fun `should create proper empty set`() {
        val set = Vector2fSet()
        assertEquals(0, set.size)
        assertTrue(set.isEmpty())
        assertEquals("{}", set.toString())
    }

    @Test
    fun `should add distinct vectors`() {
        val set = Vector2fSet()

        set.add(Vector2f(3.5f, 5.9f))
        assertEquals("{(3.5, 5.9)}", set.toString())

        set.add(Vector2f(5.9f, 3.5f))
        assertEquals("{(3.5, 5.9), (5.9, 3.5)}", set.toString())

        set.add(Vector2f(3.5f, 5.9f))
        assertEquals("{(3.5, 5.9), (5.9, 3.5)}", set.toString())

        set.add(Vector2f(5.9f, 3.5f))
        assertEquals("{(3.5, 5.9), (5.9, 3.5)}", set.toString())

        set.add(Vector2f(0.0f, 0.0f))
        assertEquals("{(3.5, 5.9), (5.9, 3.5), (0.0, 0.0)}", set.toString())
    }

    @Test
    fun `should iterate over distinct members`() {
        val arr = arrayOf(
            Vector2f(1.1f, 2.2f),
            Vector2f(3.3f, 4.2f),
            Vector2f(5.5f, 6.6f),
            Vector2f(3.3f, 4.2f),
        )
        val set = Vector2fSet()
        set.add(arr[0])
        set.add(arr[1])
        set.add(arr[2])
        set.add(arr[3])

        var count = 0

        set.forEach {
            val vec = arr[count++]
            assertTrue(vec.hasSameValues(it))
        }

        assertEquals(3, count) // because the fourth vec is not a distinct vec
    }

    @Test
    fun `should add new instances`() {
        val set = Vector2fSet()

        val vec = Vector2f(8.2f, 4.2f)
        set.add(vec)

        var count = 0

        set.forEach {
            assertNotSame(vec, it)
            assertTrue(vec.hasSameValues(it))
            assertTrue(it.hasSameValues(vec))
            count++
        }

        assertEquals(1, count)
    }

    @Test
    fun `should properly implement clear`() {
        val set = Vector2fSet()
        set.add(Vector2f(1.1f, 2.2f))
        set.add(Vector2f(3.3f, 4.2f))
        set.add(Vector2f(5.5f, 6.6f))
        assertEquals(3, set.size)
        assertFalse(set.isEmpty())
        assertEquals("{(1.1, 2.2), (3.3, 4.2), (5.5, 6.6)}", set.toString())

        set.clear()
        assertEquals(0, set.size)
        assertTrue(set.isEmpty())
        assertEquals("{}", set.toString())
    }

    @Test
    fun `should add all from FloatArray`() {
        val arr = floatArrayOf(
            1.1f, 2.2f,
            3.3f, 4.2f,
            5.5f, 6.6f,
            1.1f, 2.2f, // same!
            7.0f, 8.0f,
            5.5f, 6.6f, // same!
        )

        val set = Vector2fSet()
        set.addAll(arr)
        assertEquals(4, set.size)
        assertFalse(set.isEmpty())
        assertEquals("{(1.1, 2.2), (3.3, 4.2), (5.5, 6.6), (7.0, 8.0)}", set.toString())

        assertFails {
            // This should fail, because the number of floats is odd
            Vector2fSet().addAll(floatArrayOf(1.1f, 2.2f, 3.3f))
        }
    }

    @Test
    fun `should find all indices`() {
        val set = Vector2fSet().apply {
            add(Vector2f(1.1f, 5.0f))
            add(Vector2f(2.2f, 4.2f))
            add(Vector2f(3.3f, 3.9f))
        }

        val l0 = set.findIndices(floatArrayOf())
        assertTrue(l0.isEmpty())

        val l1 = set.findIndices(floatArrayOf(2.2f, 4.2f))
        assertEquals(1, l1.size)
        assertEquals(1, l1[0])

        val l2 = set.findIndices(floatArrayOf(3.3f, 3.9f, 1.1f, 5.0f))
        assertEquals(2, l2.size)
        assertEquals(2, l2[0])
        assertEquals(0, l2[1])

        val l3 = set.findIndices(floatArrayOf(3.3f, 3.9f, 2.2f, 4.2f, 3.3f, 3.9f, 1.1f, 5.0f))
        assertEquals(4, l3.size)
        assertEquals(2, l3[0])
        assertEquals(1, l3[1])
        assertEquals(2, l3[2])
        assertEquals(0, l3[3])

        assertFails {
            // This should fail, because there is no such member
            set.findIndices(floatArrayOf(42.0f, 99.0f))
        }

        assertFails {
            // This should fail, because the number of floats is odd
            set.findIndices(floatArrayOf(3.3f, 3.9f, 2.2f))
        }
    }

    @Test
    fun `should convert to MutableList`() {
        val set = Vector2fSet().apply {
            add(Vector2f(1.1f, 5.0f))
            add(Vector2f(2.2f, 4.2f))
            add(Vector2f(3.3f, 3.9f))
            add(Vector2f(1.1f, 5.0f))
        }
        val list = set.toMutableList()
        assertIs<MutableList<Vector2f>>(list)
        assertEquals(3, list.size)
        assertEquals("(1.1, 5.0), (2.2, 4.2), (3.3, 3.9)", list.joinToString(", "))
    }

    @Test
    fun `should convert to FloatArray`() {
        val set = Vector2fSet().apply {
            add(Vector2f(1.1f, 5.0f))
            add(Vector2f(2.2f, 4.2f))
            add(Vector2f(3.3f, 3.9f))
            add(Vector2f(1.1f, 5.0f))
        }
        val arr = set.toFloatArray()
        assertIs<FloatArray>(arr)
        assertEquals(6, arr.size)
        assertEquals("1.1, 5.0, 2.2, 4.2, 3.3, 3.9", arr.joinToString(", "))
    }
}
