package com.example.ui

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class TurkishSpeechHelper(context: Context) : TextToSpeech.OnInitListener {
  private var tts: TextToSpeech? = TextToSpeech(context.applicationContext, this)
  private var isReady = false

  override fun onInit(status: Int) {
    if (status == TextToSpeech.SUCCESS) {
      val result = tts?.setLanguage(Locale("tr", "TR"))
      isReady =
        result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED
      if (!isReady) {
        tts?.language = Locale.getDefault()
        isReady = true
      }
      tts?.setSpeechRate(0.92f)
    }
  }

  fun speak(text: String) {
    if (isReady) {
      tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "yolrehber_tts")
    }
  }

  fun release() {
    tts?.stop()
    tts?.shutdown()
    tts = null
  }
}
