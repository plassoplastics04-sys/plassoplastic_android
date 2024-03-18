package com.ripenapp.plasso.FCM;

/**
 * Created by abc on 4/9/2018.
 */

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.util.Log;

import androidx.core.app.NotificationCompat;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.SplashActivity;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import java.util.Random;


public class MyFirebaseMessagingService extends FirebaseMessagingService {
    int badgeCount = 1;
    private static final String TAG = "MyFirebaseMsgService";


    @Override
    public void onNewToken(String s) {
        super.onNewToken(s);
        String refreshedToken = s;
        Log.d("DEVTOKEN", refreshedToken);
        Preferences.setStringPreference(MyFirebaseMessagingService.this, PrefEntity.DEVICE_TOKEN, s);
    }

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        // [START_EXCLUDE]
        // There are two types of messages data messages and notification messages. Data messages are handled
        // here in onMessageReceived whether the app is in the foreground or background. Data messages are the type
        // traditionally used with GCM. Notification messages are only received here in onMessageReceived when the app
        // is in the foreground. When the app is in the background an automatically generated notification is displayed.
        // When the user taps on the notification they are returned to the app. Messages containing both notification
        // and data payloads are treated as notification messages. The Firebase console always sends notification
        // messages. For more see: https://firebase.google.com/docs/cloud-messaging/concept-options
        // [END_EXCLUDE]


        //"Title","Message","NotyType",   "hotelStatus"
/*
        String title = "";
        if (remoteMessage.getNotification().getTitle() != null){
            title = remoteMessage.getNotification().getTitle();
        }

        String message = "";
        if (remoteMessage.getNotification().getBody() != null){
            message = remoteMessage.getNotification().getBody();
        }*/

        Log.e(TAG, "onMessageReceived: "+new Gson().toJson(remoteMessage) );
        if (remoteMessage.getData() != null) {
            Log.w("data", new Gson().toJson(remoteMessage.getNotification()
            ));
            String message = "";
            String title = "";
            int count=0;
            if (remoteMessage.getData().get("message") != null) {
                message = remoteMessage.getData().get("message").trim();
                title = remoteMessage.getData().get("title").trim();

            } else {
                title = remoteMessage.getNotification().getTitle();
                message = remoteMessage.getNotification().getBody();
            }


                sendNotification(title, message,count);



        }
        // Also if you intend on generating your own notifications as a result of a received FCM
        // message, here is where that should be initiated. See sendNotification method below.
    }
    // [END receive_message]

    /**
     * Create and show a simple notification containing the received GCM message.
     *
     * @param
     * @param message GCM message received.
     */
    private void sendNotification(String title, String message,int count) {

        Intent intent = null;
        /* if(Preferences.getPreference_boolean(getApplicationContext(), PrefEntity.ISBACKGROUND)) {*/
        intent = new Intent(getBaseContext(), SplashActivity.class);
       /* }else{

        }*/

        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        intent.putExtra("not","true");
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent,
                PendingIntent.FLAG_IMMUTABLE);
        int notifyID = 1;
        String channelId = "channel-0888888888";
        String channelName = "Janamarines";
        int importance = NotificationManager.IMPORTANCE_HIGH;


        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
            NotificationChannel mChannel = new NotificationChannel(
                    channelId, channelName, importance);
            mChannel.setShowBadge(true);
            notificationManager.createNotificationChannel(mChannel);
            notificationManager.areNotificationsEnabled();

        }

        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        NotificationCompat.Builder notificationBuilder = new NotificationCompat.Builder(this, channelId);
        notificationBuilder.setSmallIcon(R.mipmap.round_icon);
        notificationBuilder.setContentTitle(title);
        notificationBuilder.setStyle(new NotificationCompat.BigTextStyle().bigText(message));
        notificationBuilder.setContentText(message);
        notificationBuilder.setAutoCancel(true);
        notificationBuilder.setSound(defaultSoundUri);
        notificationBuilder.setChannelId(channelId);
        notificationBuilder.setContentIntent(pendingIntent);
        notificationBuilder.setBadgeIconType(NotificationCompat.BADGE_ICON_SMALL);
        notificationBuilder.setNumber(count);
        /*ShortcutBadger.applyCount(getApplicationContext(), count); //for 1.1.4+
        try {
            ShortcutBadger.applyCountOrThrow(getApplicationContext(),count);
        } catch (ShortcutBadgeException e) {
            e.printStackTrace();
        }*/


        try {
            notificationManager.notify(getRequestCode(), notificationBuilder.build());
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    private static int getRequestCode() {
        Random rnd = new Random();
        return 100 + rnd.nextInt(900000);
    }

}
