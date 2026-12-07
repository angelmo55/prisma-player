package com.prisma.player;
import android.content.*;
public class MediaReceiver extends BroadcastReceiver {public void onReceive(Context c,Intent i){c.startService(new Intent(c,PlaybackService.class).setAction(i.getAction()));}}
