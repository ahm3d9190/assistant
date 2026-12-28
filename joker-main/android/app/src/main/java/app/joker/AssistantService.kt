package app.joker

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.service.voice.VoiceInteractionService
import android.service.voice.VoiceInteractionSession
import android.service.voice.VoiceInteractionSessionService

/**
 * Android Default Digital Assistant (`RoleManager.ROLE_ASSISTANT`).
 * Hold Power button or swipe up from screen corner in ANY app to summon JOKER immediately!
 */
class JOKERVoiceInteractionService : VoiceInteractionService() {
    override fun onReady() {
        super.onReady()
        L.i("JOKER", "Default Assistant service ready")
    }
}

class JOKERAssistSessionService : VoiceInteractionSessionService() {
    override fun onNewSession(args: Bundle?): VoiceInteractionSession = JOKERAssistSession(this)
}

class JOKERAssistSession(context: Context) : VoiceInteractionSession(context) {
    override fun onShow(args: Bundle?, showFlags: Int) {
        super.onShow(args, showFlags)
        val svc = AgentService.instance
        if (svc != null) {
            svc.startSession(listenNow = true)
        } else {
            context.startActivity(Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }
        hide()
    }
}
