package com.prisma.player;
import android.net.Uri;
import org.json.JSONObject;
public class MediaEntry {
 public String uri,title,mime,artist="",album="",folder=""; public long duration,size,date; public boolean audio;
 public MediaEntry(String u,String t,boolean a){uri=u;title=t;audio=a;mime=a?"audio/mpeg":"video/mp4";}
 public JSONObject json(){JSONObject j=new JSONObject();try{j.put("uri",uri).put("title",title).put("audio",audio).put("mime",mime).put("artist",artist).put("album",album).put("folder",folder).put("duration",duration).put("size",size).put("date",date);}catch(Exception ignored){}return j;}
 public static MediaEntry from(JSONObject j){MediaEntry m=new MediaEntry(j.optString("uri"),j.optString("title"),j.optBoolean("audio"));m.mime=j.optString("mime",m.mime);m.artist=j.optString("artist");m.album=j.optString("album");m.folder=j.optString("folder");m.duration=j.optLong("duration");m.size=j.optLong("size");m.date=j.optLong("date");return m;}
 public static String time(long ms){long s=Math.max(0,ms)/1000;return s>=3600?String.format(java.util.Locale.ROOT,"%d:%02d:%02d",s/3600,(s%3600)/60,s%60):String.format(java.util.Locale.ROOT,"%d:%02d",s/60,s%60);}
}
