package com.prisma.player;
import android.content.*;import android.graphics.*;import android.graphics.drawable.*;import android.view.*;import android.widget.*;
public final class Design {
 public static final int BG=Color.rgb(5,16,29),PANEL=Color.rgb(14,30,48),CYAN=0xff08dee6,TEXT=0xfff1f6ff,MUTED=0xffa5b7cd;
 public static int dp(Context c,float n){return Math.round(n*c.getResources().getDisplayMetrics().density);}
 public static GradientDrawable glass(){GradientDrawable g=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xee18384b,0xee111b32,0xee191c35});g.setCornerRadius(24);g.setStroke(1,0xff294457);return g;}
 public static GradientDrawable bg(int color,int radius){GradientDrawable g=new GradientDrawable();g.setColor(color);g.setCornerRadius(radius);return g;}
 public static TextView text(Context c,String s,float sp,int color){TextView t=new TextView(c);t.setText(s);t.setTextSize(sp);t.setTextColor(color);t.setFontFeatureSettings("kern");return t;}
 public static void focus(View v){v.setFocusable(true);v.setOnFocusChangeListener((x,f)->{x.setScaleX(f?1.025f:1);x.setScaleY(f?1.025f:1);if(f){x.setElevation(dp(x.getContext(),8));if(x.getBackground() instanceof GradientDrawable)((GradientDrawable)x.getBackground()).setStroke(dp(x.getContext(),2),CYAN);}else{if(x.getBackground() instanceof GradientDrawable)((GradientDrawable)x.getBackground()).setStroke(dp(x.getContext(),1),0xff294457);}});}
 public static class Icon extends View{
  String name;int color;Paint p=new Paint(3);private final Path path=new Path();
  public Icon(Context c,String n,int col){super(c);name=n;color=col;setContentDescription(n);}
  public void set(String n){name=n;invalidate();}
  public void tint(int c){color=c;invalidate();}
  protected void onDraw(Canvas c){super.onDraw(c);c.save();float s=Math.min(getWidth(),getHeight())/28f;c.translate((getWidth()-24*s)/2,(getHeight()-24*s)/2);c.scale(s,s);p.setColor(color);p.setStrokeWidth(1.7f);p.setStyle(Paint.Style.STROKE);p.setStrokeCap(Paint.Cap.ROUND);p.setStrokeJoin(Paint.Join.ROUND);path.reset();
   switch(name){case "search":c.drawCircle(10,10,7,p);c.drawLine(15,15,21,21,p);break;
   case "settings":case "equalizer":for(int i=0;i<3;i++){float x=5+i*7;c.drawLine(x,3,x,21,p);c.drawCircle(x,7+i*4,2,p);}break;
   case "folder":path.moveTo(2,7);path.lineTo(9,7);path.lineTo(11,4);path.lineTo(21,4);path.lineTo(22,20);path.lineTo(2,20);path.close();c.drawPath(path,p);break;
   case "favorite":for(int i=0;i<10;i++){double a=Math.PI*i/5-Math.PI/2;float r=i%2==0?10:4.5f;float x=12+(float)Math.cos(a)*r,y=12+(float)Math.sin(a)*r;if(i==0)path.moveTo(x,y);else path.lineTo(x,y);}path.close();c.drawPath(path,p);break;
   case "music":c.drawLine(10,16,10,5,p);c.drawLine(10,5,20,3,p);c.drawLine(20,3,20,14,p);c.drawOval(3,14,10,20,p);c.drawOval(13,12,20,18,p);break;
   case "link":c.save();c.rotate(-40,12,12);c.drawRoundRect(2,8,14,16,4,4,p);c.drawRoundRect(10,8,22,16,4,4,p);c.drawLine(9,12,15,12,p);c.restore();break;
   case "pause":p.setStyle(Paint.Style.FILL);c.drawRoundRect(6,4,10,20,1,1,p);c.drawRoundRect(14,4,18,20,1,1,p);break;
   case "play":case "video":path.moveTo(6,3);path.lineTo(21,12);path.lineTo(6,21);path.close();c.drawPath(path,p);break;
   case "prev":case "next":c.save();if(name.equals("prev"))c.scale(-1,1,12,12);path.moveTo(4,4);path.lineTo(17,12);path.lineTo(4,20);path.close();p.setStyle(Paint.Style.FILL);c.drawPath(path,p);c.drawRect(18,4,21,20,p);c.restore();break;
   case "back":c.drawLine(15,4,7,12,p);c.drawLine(7,12,15,20,p);break;
   case "pip":c.drawRoundRect(2,4,22,20,2,2,p);p.setStyle(Paint.Style.FILL);c.drawRoundRect(12,11,20,18,1,1,p);break;
   case "full":for(int i=0;i<4;i++){c.save();c.rotate(i*90,12,12);path.reset();path.moveTo(3,9);path.lineTo(3,3);path.lineTo(9,3);c.drawPath(path,p);c.restore();}break;
   case "cast":c.drawLine(3,4,21,4,p);c.drawLine(21,4,21,19,p);c.drawLine(21,19,12,19,p);c.drawLine(3,4,3,10,p);c.drawArc(-5,11,11,27,270,90,false,p);c.drawArc(-2,14,8,24,270,90,false,p);c.drawCircle(3,19,1,p);break;
   case "more":p.setStyle(Paint.Style.FILL);for(int i=0;i<3;i++)c.drawCircle(12,5+i*7,1.5f,p);break;
   case "close":c.drawLine(5,5,19,19,p);c.drawLine(19,5,5,19,p);break;
   case "clock":c.drawCircle(12,12,9,p);c.drawLine(12,12,12,6,p);c.drawLine(12,12,16,14,p);break;
   case "subs":c.drawRoundRect(2,4,22,19,3,3,p);c.drawLine(6,9,18,9,p);c.drawLine(6,14,11,14,p);c.drawLine(14,14,18,14,p);break;
   case "headphones":c.drawArc(3,3,21,21,180,180,false,p);c.drawRoundRect(2,11,6,21,2,2,p);c.drawRoundRect(18,11,22,21,2,2,p);break;
   case "refresh":c.drawArc(4,4,20,20,30,300,false,p);c.drawLine(20,4,20,10,p);c.drawLine(20,10,14,10,p);break;
   case "shuffle":c.drawLine(3,5,20,19,p);c.drawLine(3,19,20,5,p);c.drawLine(16,4,21,4,p);c.drawLine(21,4,21,9,p);c.drawLine(16,20,21,20,p);c.drawLine(21,20,21,15,p);break;
   case "repeat":c.drawRoundRect(3,6,21,18,5,5,p);c.drawLine(15,3,20,6,p);c.drawLine(20,6,15,9,p);break;
   default:c.drawCircle(12,12,8,p);c.drawLine(12,7,12,17,p);c.drawLine(7,12,17,12,p);
   }c.restore();
  }
 }
 public static View button(Context c,String icon,String label,Runnable run){LinearLayout box=new LinearLayout(c);box.setGravity(Gravity.CENTER);box.setOrientation(LinearLayout.VERTICAL);box.setPadding(dp(c,8),dp(c,6),dp(c,8),dp(c,6));box.setBackground(glass());Icon i=new Icon(c,icon,CYAN);box.addView(i,new LinearLayout.LayoutParams(dp(c,26),dp(c,26)));if(label!=null){TextView t=text(c,label,11,TEXT);t.setGravity(Gravity.CENTER);box.addView(t);}box.setContentDescription(label==null?icon:label);box.setOnClickListener(v->run.run());focus(box);return box;}
}
