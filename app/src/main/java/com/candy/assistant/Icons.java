package com.candy.assistant;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CandyDesign.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020/R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/candy/assistant/Icons;", "", "<init>", "()V", "HOME", "", "CHAT", "MIC", "STOP", "THEMES", "SETTINGS", "BACK", "KEY", "SEND", "CHECK", "ACCESS", "WAVE", "HEART", "SPARK", "MUSIC", "BOOK", "PEN", "CLOUD", "CAL", "CHEVRON", "CAMERA", "FLIP", "PROFILE", "CHAT_WORKSPACE", "PIN", "PLUS", "EYE", "EYE_OFF", "path", "Landroid/graphics/Path;", "rect", "Landroid/graphics/RectF;", "draw", "", "c", "Landroid/graphics/Canvas;", "type", "cx", "", "cy", "size", "p", "Landroid/graphics/Paint;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class Icons {
    public static final int ACCESS = 10;
    public static final int BACK = 6;
    public static final int BOOK = 15;
    public static final int CAL = 18;
    public static final int CAMERA = 20;
    public static final int CHAT = 1;
    public static final int CHAT_WORKSPACE = 23;
    public static final int CHECK = 9;
    public static final int CHEVRON = 19;
    public static final int CLOUD = 17;
    public static final int EYE = 26;
    public static final int EYE_OFF = 27;
    public static final int FLIP = 21;
    public static final int HEART = 12;
    public static final int HOME = 0;
    public static final int KEY = 7;
    public static final int MIC = 2;
    public static final int MUSIC = 14;
    public static final int PEN = 16;
    public static final int PIN = 24;
    public static final int PLUS = 25;
    public static final int PROFILE = 22;
    public static final int SEND = 8;
    public static final int SETTINGS = 5;
    public static final int SPARK = 13;
    public static final int STOP = 3;
    public static final int THEMES = 4;
    public static final int WAVE = 11;
    public static final Icons INSTANCE = new Icons();
    private static final Path path = new Path();
    private static final RectF rect = new RectF();

    private Icons() {
    }

    public final void draw(Canvas c, int type, float cx, float cy, float size, Paint p) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(p, "p");
        c.save();
        c.translate(cx - (size / 2.0f), cy - (size / 2.0f));
        float s = size / 24.0f;
        c.scale(s, s);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(1.9f);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setStrokeJoin(Paint.Join.ROUND);
        path.reset();
        switch (type) {
            case 0:
                path.moveTo(3.0f, 11.0f);
                path.lineTo(12.0f, 3.0f);
                path.lineTo(21.0f, 11.0f);
                c.drawPath(path, p);
                path.reset();
                path.moveTo(5.0f, 9.5f);
                path.lineTo(5.0f, 20.0f);
                path.lineTo(19.0f, 20.0f);
                path.lineTo(19.0f, 9.5f);
                c.drawPath(path, p);
                c.drawLine(10.0f, 20.0f, 10.0f, 14.0f, p);
                c.drawLine(14.0f, 20.0f, 14.0f, 14.0f, p);
                c.drawLine(10.0f, 14.0f, 14.0f, 14.0f, p);
                break;
            case 1:
                rect.set(3.0f, 4.0f, 21.0f, 17.0f);
                c.drawRoundRect(rect, 5.0f, 5.0f, p);
                path.moveTo(8.0f, 17.0f);
                path.lineTo(8.0f, 21.0f);
                path.lineTo(12.5f, 17.0f);
                c.drawPath(path, p);
                break;
            case 2:
                rect.set(9.0f, 2.5f, 15.0f, 13.5f);
                c.drawRoundRect(rect, 3.0f, 3.0f, p);
                rect.set(5.0f, 7.0f, 19.0f, 18.0f);
                c.drawArc(rect, 0.0f, 180.0f, false, p);
                c.drawLine(12.0f, 18.0f, 12.0f, 22.0f, p);
                c.drawLine(8.5f, 22.0f, 15.5f, 22.0f, p);
                break;
            case 3:
                p.setStyle(Paint.Style.FILL);
                rect.set(6.0f, 6.0f, 18.0f, 18.0f);
                c.drawRoundRect(rect, 3.0f, 3.0f, p);
                break;
            case 4:
                c.drawCircle(12.0f, 12.0f, 9.0f, p);
                p.setStyle(Paint.Style.FILL);
                c.drawCircle(8.0f, 10.0f, 1.4f, p);
                c.drawCircle(12.0f, 7.5f, 1.4f, p);
                c.drawCircle(16.0f, 10.0f, 1.4f, p);
                c.drawCircle(14.5f, 15.0f, 1.8f, p);
                break;
            case 5:
                c.drawLine(3.0f, 6.0f, 21.0f, 6.0f, p);
                c.drawLine(3.0f, 12.0f, 21.0f, 12.0f, p);
                c.drawLine(3.0f, 18.0f, 21.0f, 18.0f, p);
                p.setStyle(Paint.Style.FILL);
                c.drawCircle(8.0f, 6.0f, 2.6f, p);
                c.drawCircle(16.0f, 12.0f, 2.6f, p);
                c.drawCircle(10.0f, 18.0f, 2.6f, p);
                break;
            case 6:
                path.moveTo(15.0f, 5.0f);
                path.lineTo(8.0f, 12.0f);
                path.lineTo(15.0f, 19.0f);
                c.drawPath(path, p);
                break;
            case 7:
                c.drawCircle(8.0f, 15.0f, 4.2f, p);
                c.drawLine(11.0f, 12.0f, 20.0f, 3.0f, p);
                c.drawLine(17.0f, 6.0f, 19.5f, 8.5f, p);
                c.drawLine(14.5f, 8.5f, 16.5f, 10.5f, p);
                break;
            case 8:
                path.moveTo(3.0f, 11.0f);
                path.lineTo(21.0f, 3.0f);
                path.lineTo(14.0f, 21.0f);
                path.lineTo(11.0f, 13.0f);
                path.close();
                c.drawPath(path, p);
                c.drawLine(11.0f, 13.0f, 21.0f, 3.0f, p);
                break;
            case 9:
                path.moveTo(4.5f, 12.5f);
                path.lineTo(10.0f, 18.0f);
                path.lineTo(20.0f, 6.5f);
                c.drawPath(path, p);
                break;
            case 10:
                c.drawCircle(12.0f, 4.5f, 2.0f, p);
                c.drawLine(5.0f, 9.0f, 19.0f, 9.0f, p);
                c.drawLine(12.0f, 9.0f, 12.0f, 15.0f, p);
                c.drawLine(12.0f, 15.0f, 8.5f, 21.0f, p);
                c.drawLine(12.0f, 15.0f, 15.5f, 21.0f, p);
                break;
            case 11:
                c.drawLine(4.0f, 10.0f, 4.0f, 14.0f, p);
                c.drawLine(8.0f, 6.0f, 8.0f, 18.0f, p);
                c.drawLine(12.0f, 3.0f, 12.0f, 21.0f, p);
                c.drawLine(16.0f, 7.0f, 16.0f, 17.0f, p);
                c.drawLine(20.0f, 10.0f, 20.0f, 14.0f, p);
                break;
            case 12:
                path.moveTo(12.0f, 20.5f);
                path.cubicTo(4.0f, 14.0f, 2.5f, 9.0f, 6.5f, 6.2f);
                path.cubicTo(9.0f, 4.5f, 11.3f, 5.8f, 12.0f, 7.6f);
                path.cubicTo(12.7f, 5.8f, 15.0f, 4.5f, 17.5f, 6.2f);
                path.cubicTo(21.5f, 9.0f, 20.0f, 14.0f, 12.0f, 20.5f);
                path.close();
                c.drawPath(path, p);
                break;
            case SPARK /* 13 */:
                path.moveTo(12.0f, 3.0f);
                path.lineTo(14.0f, 10.0f);
                path.lineTo(21.0f, 12.0f);
                path.lineTo(14.0f, 14.0f);
                path.lineTo(12.0f, 21.0f);
                path.lineTo(10.0f, 14.0f);
                path.lineTo(3.0f, 12.0f);
                path.lineTo(10.0f, 10.0f);
                path.close();
                c.drawPath(path, p);
                break;
            case MUSIC /* 14 */:
                c.drawLine(9.0f, 18.0f, 9.0f, 5.0f, p);
                c.drawLine(9.0f, 5.0f, 19.0f, 3.0f, p);
                c.drawLine(19.0f, 3.0f, 19.0f, 16.0f, p);
                c.drawCircle(6.5f, 18.0f, 2.5f, p);
                c.drawCircle(16.5f, 16.0f, 2.5f, p);
                break;
            case 15:
                rect.set(4.0f, 4.0f, 20.0f, 20.0f);
                c.drawRoundRect(rect, 2.5f, 2.5f, p);
                c.drawLine(8.0f, 9.0f, 16.0f, 9.0f, p);
                c.drawLine(8.0f, 13.0f, 13.0f, 13.0f, p);
                break;
            case 16:
                path.moveTo(4.0f, 20.0f);
                path.lineTo(5.0f, 15.0f);
                path.lineTo(16.0f, 4.0f);
                path.lineTo(20.0f, 8.0f);
                path.lineTo(9.0f, 19.0f);
                path.close();
                c.drawPath(path, p);
                c.drawLine(14.0f, 6.0f, 18.0f, 10.0f, p);
                break;
            case CLOUD /* 17 */:
                path.moveTo(7.0f, 18.0f);
                path.cubicTo(3.0f, 18.0f, 3.0f, 12.0f, 7.5f, 12.0f);
                path.cubicTo(8.0f, 7.0f, 16.0f, 7.0f, 16.8f, 12.0f);
                path.cubicTo(21.0f, 12.0f, 21.0f, 18.0f, 17.0f, 18.0f);
                path.close();
                c.drawPath(path, p);
                break;
            case CAL /* 18 */:
                rect.set(3.5f, 5.0f, 20.5f, 20.0f);
                c.drawRoundRect(rect, 3.0f, 3.0f, p);
                c.drawLine(3.5f, 10.0f, 20.5f, 10.0f, p);
                c.drawLine(8.0f, 3.0f, 8.0f, 7.0f, p);
                c.drawLine(16.0f, 3.0f, 16.0f, 7.0f, p);
                break;
            case CHEVRON /* 19 */:
                path.moveTo(9.0f, 5.0f);
                path.lineTo(16.0f, 12.0f);
                path.lineTo(9.0f, 19.0f);
                c.drawPath(path, p);
                break;
            case CAMERA /* 20 */:
                rect.set(2.5f, 7.0f, 21.5f, 20.0f);
                c.drawRoundRect(rect, 3.5f, 3.5f, p);
                path.moveTo(8.0f, 7.0f);
                path.lineTo(9.5f, 4.0f);
                path.lineTo(14.5f, 4.0f);
                path.lineTo(16.0f, 7.0f);
                c.drawPath(path, p);
                c.drawCircle(12.0f, 13.5f, 3.8f, p);
                break;
            case FLIP /* 21 */:
                rect.set(4.0f, 4.0f, 20.0f, 20.0f);
                c.drawArc(rect, 200.0f, 120.0f, false, p);
                c.drawArc(rect, 20.0f, 120.0f, false, p);
                path.moveTo(16.5f, 2.5f);
                path.lineTo(18.8f, 5.2f);
                path.lineTo(15.5f, 6.4f);
                c.drawPath(path, p);
                path.reset();
                path.moveTo(7.5f, 21.5f);
                path.lineTo(5.2f, 18.8f);
                path.lineTo(8.5f, 17.6f);
                c.drawPath(path, p);
                break;
            case PROFILE /* 22 */:
                c.drawCircle(12.0f, 8.0f, 4.0f, p);
                path.moveTo(4.0f, 21.0f);
                path.cubicTo(4.0f, 15.0f, 20.0f, 15.0f, 20.0f, 21.0f);
                c.drawPath(path, p);
                break;
            case CHAT_WORKSPACE /* 23 */:
                rect.set(2.5f, 3.0f, 18.0f, 16.5f);
                c.drawRoundRect(rect, 4.0f, 4.0f, p);
                path.moveTo(6.0f, 16.5f);
                path.lineTo(6.0f, 20.0f);
                path.lineTo(10.0f, 16.5f);
                c.drawPath(path, p);
                path.moveTo(7.0f, 8.0f);
                path.lineTo(5.5f, 10.0f);
                path.lineTo(7.0f, 12.0f);
                path.moveTo(11.0f, 8.0f);
                path.lineTo(12.5f, 10.0f);
                path.lineTo(11.0f, 12.0f);
                c.drawPath(path, p);
                rect.set(15.0f, 13.0f, 22.0f, 20.0f);
                c.drawRoundRect(rect, 1.5f, 1.5f, p);
                c.drawLine(17.0f, 15.5f, 20.0f, 15.5f, p);
                c.drawLine(17.0f, 17.5f, 20.0f, 17.5f, p);
                break;
            case PIN /* 24 */:
                path.moveTo(12.0f, 21.5f);
                path.cubicTo(5.0f, 14.5f, 4.5f, 11.0f, 4.5f, 9.5f);
                path.cubicTo(4.5f, 5.4f, 7.8f, 2.5f, 12.0f, 2.5f);
                path.cubicTo(16.2f, 2.5f, 19.5f, 5.4f, 19.5f, 9.5f);
                path.cubicTo(19.5f, 11.0f, 19.0f, 14.5f, 12.0f, 21.5f);
                c.drawPath(path, p);
                c.drawCircle(12.0f, 9.5f, 2.8f, p);
                break;
            case PLUS /* 25 */:
                path.moveTo(12.0f, 4.5f);
                path.lineTo(12.0f, 19.5f);
                path.moveTo(4.5f, 12.0f);
                path.lineTo(19.5f, 12.0f);
                c.drawPath(path, p);
                break;
            case EYE /* 26 */:
            case EYE_OFF /* 27 */:
                path.moveTo(2.0f, 12.0f);
                path.cubicTo(5.0f, 6.0f, 19.0f, 6.0f, 22.0f, 12.0f);
                path.cubicTo(19.0f, 18.0f, 5.0f, 18.0f, 2.0f, 12.0f);
                c.drawPath(path, p);
                c.drawCircle(12.0f, 12.0f, 3.0f, p);
                if (type == 27) {
                    c.drawLine(3.0f, 3.0f, 21.0f, 21.0f, p);
                }
                break;
        }
        c.restore();
    }
}
