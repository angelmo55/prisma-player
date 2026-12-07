package com.prisma.player;
import android.content.Context;import android.graphics.*;import android.view.View;
/** Uses the precise selected Cinta P artwork from the approved identity sheet. */
public class LogoView extends View {
 private static Bitmap logo;private final Paint paint=new Paint(3);private final RectF bounds=new RectF();private final Path clip=new Path();
 public LogoView(Context c){super(c);setContentDescription("Prisma Player");if(logo==null)try(java.io.InputStream in=c.getAssets().open("brand-options.png")){BitmapRegionDecoder decoder=BitmapRegionDecoder.newInstance(in,false);logo=decoder.decodeRegion(new Rect(57,48,344,338),null);decoder.recycle();}catch(Exception ignored){}}
 protected void onDraw(Canvas c){if(logo==null)return;float s=Math.min(getWidth(),getHeight());bounds.set((getWidth()-s)/2,(getHeight()-s)/2,(getWidth()+s)/2,(getHeight()+s)/2);clip.reset();clip.addRoundRect(bounds,s*.22f,s*.22f,Path.Direction.CW);c.save();c.clipPath(clip);c.drawBitmap(logo,null,bounds,paint);c.restore();}
}
