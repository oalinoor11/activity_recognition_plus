package dk.cachet.activity_recognition_flutter;

import android.content.Intent;
import android.content.Context;
import android.app.Service;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.IBinder;
import android.os.Bundle;
import android.annotation.TargetApi;

public class ForegroundService extends Service {

    public ForegroundService() {
        super();
    }
    

    @Override
    public void onCreate() {
        super.onCreate();
        Bundle bundle = new Bundle();
        bundle.putString("title", "Foreground service");
        bundle.putString("text", "Foreground monitoring service");
        bundle.putString("importance", "1");
        bundle.putString("id", "197812504");
        startPluginForegroundService(bundle);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && intent.getExtras() != null) {
            startPluginForegroundService(intent.getExtras());
        }
        return START_STICKY;
    }

    @TargetApi(26)
    private void startPluginForegroundService(Bundle extras) {
        Context context = getApplicationContext();

        NotificationManager manager =
                (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        if (manager != null) {
            manager.deleteNotificationChannel("foreground.service.channel");
        }

        Integer importance;
        try {
            Object value = extras.get("importance");
            importance = Integer.parseInt(String.valueOf(value));
        } catch (Exception e) {
            importance = 1;
        }

        switch (importance) {
            case 2:
                importance = NotificationManager.IMPORTANCE_DEFAULT;
                break;
            case 3:
                importance = NotificationManager.IMPORTANCE_HIGH;
                break;
            default:
                importance = NotificationManager.IMPORTANCE_LOW;
                break;
        }

        NotificationChannel channel = new NotificationChannel(
                "foreground.service.channel",
                "Background Services",
                importance
        );
        channel.setDescription("Enables background processing.");

        NotificationManager notificationManager =
                getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(channel);
        }

        int icon = android.R.drawable.ic_dialog_info;

        Notification notification = new Notification.Builder(
                context,
                "foreground.service.channel"
        )
                .setContentTitle((CharSequence) extras.get("title"))
                .setContentText((CharSequence) extras.get("text"))
                .setOngoing(true)
                .setSmallIcon(icon)
                .build();

        Integer id;
        try {
            Object value = extras.get("id");
            id = Integer.parseInt(String.valueOf(value));
        } catch (Exception e) {
            id = 197812504;
        }

        startForeground(id != 0 ? id : 197812504, notification);
    }

    @Override
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
}
