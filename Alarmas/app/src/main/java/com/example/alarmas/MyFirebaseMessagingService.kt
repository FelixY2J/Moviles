package com.example.alarmas

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class MyFirebaseMessagingService : FirebaseMessagingService() {

    // Se ejecuta cuando llega una notificación con la app en primer plano o segundo plano
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        // Extraer título y cuerpo del mensaje de Firebase
        val titulo = remoteMessage.notification?.title ?: "Notificación de Firebase"
        val mensaje = remoteMessage.notification?.body ?: "Tienes un nuevo aviso"

        mostrarNotificacion(titulo, mensaje)
    }

    // Se ejecuta cuando Firebase asigna un nuevo token al dispositivo
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        // Aquí podrías enviar el token a tu propio servidor si fuera necesario
    }

    private fun mostrarNotificacion(titulo: String, mensaje: String) {
        val channelId = "FIREBASE_CHANNEL"
        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Crear canal para Android 8.0+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "Mensajes de Nube", NotificationManager.IMPORTANCE_HIGH)
            notificationManager.createNotificationChannel(channel)
        }

        // Al tocar la notificación, se abre la MainActivity
        val intent = Intent(this, MainActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        val pendingIntent = PendingIntent.getActivity(this, 0, intent,
            PendingIntent.FLAG_ONE_SHOT or PendingIntent.FLAG_IMMUTABLE)

        val notificationBuilder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(titulo)
            .setContentText(mensaje)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)

        notificationManager.notify(102, notificationBuilder.build())
    }
}