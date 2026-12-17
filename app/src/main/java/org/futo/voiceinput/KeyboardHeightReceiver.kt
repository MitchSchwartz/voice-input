package org.futo.voiceinput

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import kotlinx.coroutines.runBlocking
import org.futo.voiceinput.settings.KEYBOARD_HEIGHT_PX
import org.futo.voiceinput.settings.setSetting

/** The keyboard sends its height just before switching to voice input. */
class KeyboardHeightReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val height = intent.getIntExtra("height_px", 0).coerceAtLeast(0)
        runBlocking { context.setSetting(KEYBOARD_HEIGHT_PX, height) }
    }
}
