package com.vdemelo.easytimer.sdk

import android.view.View
import android.widget.TextView
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class ViewExtensionsTest {

    private lateinit var view: View

    @Before
    fun setUp() {
        val context = RuntimeEnvironment.getApplication()
        view = TextView(context)
    }

    // --- visible() ---

    @Test
    fun `visible() sets visibility to VISIBLE`() {
        view.visibility = View.GONE
        view.visible()
        assertTrue(view.visibility == View.VISIBLE)
    }

    @Test
    fun `visible() is idempotent when already VISIBLE`() {
        view.visibility = View.VISIBLE
        view.visible()
        assertTrue(view.visibility == View.VISIBLE)
    }

    // --- invisible() ---

    @Test
    fun `invisible() sets visibility to INVISIBLE`() {
        view.visibility = View.VISIBLE
        view.invisible()
        assertTrue(view.visibility == View.INVISIBLE)
    }

    @Test
    fun `invisible() is idempotent when already INVISIBLE`() {
        view.visibility = View.INVISIBLE
        view.invisible()
        assertTrue(view.visibility == View.INVISIBLE)
    }

    // --- gone() ---

    @Test
    fun `gone() sets visibility to GONE`() {
        view.visibility = View.VISIBLE
        view.gone()
        assertTrue(view.visibility == View.GONE)
    }

    @Test
    fun `gone() is idempotent when already GONE`() {
        view.visibility = View.GONE
        view.gone()
        assertTrue(view.visibility == View.GONE)
    }

    // --- isVisible property ---

    @Test
    fun `isVisible returns true when view is VISIBLE`() {
        view.visibility = View.VISIBLE
        assertTrue(view.isVisible)
    }

    @Test
    fun `isVisible returns false when view is INVISIBLE`() {
        view.visibility = View.INVISIBLE
        assertFalse(view.isVisible)
    }

    @Test
    fun `isVisible returns false when view is GONE`() {
        view.visibility = View.GONE
        assertFalse(view.isVisible)
    }

    // --- isVisibleMethod() ---
    // NOTE: isVisibleMethod() is redundant with the isVisible property and should be removed.

    @Test
    fun `isVisibleMethod() returns true when view is VISIBLE`() {
        view.visibility = View.VISIBLE
        assertTrue(view.isVisibleMethod())
    }

    @Test
    fun `isVisibleMethod() returns false when view is INVISIBLE`() {
        view.visibility = View.INVISIBLE
        assertFalse(view.isVisibleMethod())
    }

    @Test
    fun `isVisibleMethod() returns false when view is GONE`() {
        view.visibility = View.GONE
        assertFalse(view.isVisibleMethod())
    }

    @Test
    fun `isVisibleMethod() and isVisible property always agree`() {
        listOf(View.VISIBLE, View.INVISIBLE, View.GONE).forEach { state ->
            view.visibility = state
            assertTrue(
                "isVisible and isVisibleMethod() disagree for state $state",
                view.isVisible == view.isVisibleMethod()
            )
        }
    }

    // --- isNotVisible() ---

    @Test
    fun `isNotVisible() returns false when view is VISIBLE`() {
        view.visibility = View.VISIBLE
        assertFalse(view.isNotVisible())
    }

    @Test
    fun `isNotVisible() returns true when view is INVISIBLE`() {
        view.visibility = View.INVISIBLE
        assertTrue(view.isNotVisible())
    }

    @Test
    fun `isNotVisible() returns true when view is GONE`() {
        view.visibility = View.GONE
        assertTrue(view.isNotVisible())
    }

    @Test
    fun `isNotVisible() is always the negation of isVisible`() {
        listOf(View.VISIBLE, View.INVISIBLE, View.GONE).forEach { state ->
            view.visibility = state
            assertTrue(
                "isNotVisible() should be the inverse of isVisible for state $state",
                view.isNotVisible() == !view.isVisible
            )
        }
    }

    // --- Visibility state transitions ---

    @Test
    fun `view transitions from VISIBLE to GONE to VISIBLE correctly`() {
        view.visible()
        assertTrue(view.isVisible)

        view.gone()
        assertFalse(view.isVisible)
        assertTrue(view.isNotVisible())

        view.visible()
        assertTrue(view.isVisible)
        assertFalse(view.isNotVisible())
    }

    @Test
    fun `view transitions from INVISIBLE to VISIBLE correctly`() {
        view.invisible()
        assertFalse(view.isVisible)
        assertTrue(view.isNotVisible())

        view.visible()
        assertTrue(view.isVisible)
        assertFalse(view.isNotVisible())
    }
}
