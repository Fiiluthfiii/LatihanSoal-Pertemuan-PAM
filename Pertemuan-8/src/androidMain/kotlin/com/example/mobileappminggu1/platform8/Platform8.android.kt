package com.example.mobileappminggu1.platform8

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.provider.Settings
import android.provider.MediaStore

actual fun gedungTerdekat(): String = "Android ${Build.VERSION.RELEASE}"

actual class Penggetar(private val context: Any) {
    actual fun getar() {
        val androidContext = context as Context
        val vibrator = androidContext.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(200, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(200)
        }
    }
}

class TombolFoto(private val context: Context) {
    fun intentKamera(): Intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)

    fun bukaPengaturanAplikasi() {
        context.startActivity(
            Intent(
                Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.parse("package:${context.packageName}"),
            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
        )
    }
}
