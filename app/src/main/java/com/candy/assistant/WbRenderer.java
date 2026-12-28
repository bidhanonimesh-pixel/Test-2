package com.candy.assistant;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainWhiteboard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\tJ0\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010\u0016\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\tH\u0002J \u0010\u0019\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\tH\u0002J \u0010\u001a\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\tH\u0002J \u0010\u001b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\tH\u0002¨\u0006\u001c"}, d2 = {"Lcom/candy/assistant/WbRenderer;", "", "<init>", "()V", "draw", "", "canvas", "Landroid/graphics/Canvas;", "w", "", "h", "ops", "", "Lcom/candy/assistant/WbOp;", "density", "label", "o", "Lorg/json/JSONObject;", "x", "y", "p", "Landroid/graphics/Paint;", "px", "k", "", "py", "pw", "ph", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class WbRenderer {
    public static final WbRenderer INSTANCE = new WbRenderer();

    private WbRenderer() {
    }

    /* JADX WARN: Code duplicated, block: B:50:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:51:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:55:0x02eb A[LOOP:2: B:53:0x02e5->B:55:0x02eb, LOOP_END] */
    public final void draw(Canvas canvas, float w, float h, List<WbOp> ops, float density) {
        Paint stroke;
        boolean z;
        Paint stroke2;
        Paint stroke3;
        Object obj;
        float size;
        int i;
        List<String> lines;
        float y;
        WbRenderer wbRenderer = this;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        Intrinsics.checkNotNullParameter(ops, "ops");
        int accent = Color.rgb(34, 229, KotlinVersion.MAX_COMPONENT_VALUE);
        Paint $this$draw_u24lambda_u240 = new Paint(1);
        $this$draw_u24lambda_u240.setStyle(Paint.Style.STROKE);
        $this$draw_u24lambda_u240.setStrokeWidth(3.0f * density);
        $this$draw_u24lambda_u240.setStrokeCap(Paint.Cap.ROUND);
        $this$draw_u24lambda_u240.setStrokeJoin(Paint.Join.ROUND);
        Paint stroke4 = $this$draw_u24lambda_u240;
        Paint $this$draw_u24lambda_u241 = new Paint(1);
        $this$draw_u24lambda_u241.setStyle(Paint.Style.FILL);
        Paint fill = $this$draw_u24lambda_u241;
        Paint $this$draw_u24lambda_u242 = new Paint(1);
        $this$draw_u24lambda_u242.setTextSize(16.0f * density);
        Paint text = $this$draw_u24lambda_u242;
        for (WbOp op : ops) {
            JSONObject o = op.getJson();
            int color = WbParser.INSTANCE.color(o.optString("color"), -1);
            stroke4.setColor(color);
            fill.setColor(color);
            text.setColor(color);
            String t = op.getT();
            accent = accent;
            fill = fill;
            Paint text2 = text;
            switch (t.hashCode()) {
                case -1360216880:
                    Canvas canvas3 = canvas2;
                    Paint stroke5 = stroke4;
                    if (t.equals("circle")) {
                        wbRenderer = this;
                        float cx = wbRenderer.px(o, "x", w);
                        float cy = wbRenderer.py(o, "y", h);
                        float rr = (RangesKt.coerceIn((float) o.optDouble("r", 5.0d), 0.0f, 100.0f) / 100.0f) * Math.min(w, h);
                        canvas3.drawCircle(cx, cy, rr, stroke5);
                        label(canvas, o, cx - rr, (cy - rr) - (density * 6.0f), text2);
                        text = text2;
                        stroke4 = stroke5;
                        canvas2 = canvas;
                    } else {
                        wbRenderer = this;
                        text = text2;
                        stroke4 = stroke5;
                        canvas2 = canvas3;
                    }
                    break;
                case 3244:
                    Canvas canvas4 = canvas2;
                    stroke3 = stroke4;
                    obj = "eq";
                    if (t.equals(obj)) {
                        size = RangesKt.coerceIn((float) o.optDouble("size", 16.0d), 8.0f, 60.0f);
                        text2.setTextSize(size * density);
                        if (Intrinsics.areEqual(op.getT(), obj)) {
                            i = 1;
                            text2.setTypeface(Typeface.create(Typeface.MONOSPACE, 1));
                        } else {
                            i = 1;
                        }
                        String strOptString = o.optString("text");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        String str = strOptString;
                        String[] strArr = new String[i];
                        strArr[0] = "\n";
                        lines = StringsKt.split$default((CharSequence) str, strArr, false, 0, 6, (Object) null);
                        y = (((float) o.optDouble("y", 0.0d)) / 100.0f) * h;
                        for (String ln : lines) {
                            canvas.drawText(ln, (((float) o.optDouble("x", 0.0d)) / 100.0f) * w, y, text2);
                            y += text2.getTextSize() * 1.3f;
                            size = size;
                            lines = lines;
                        }
                        wbRenderer = this;
                        text = text2;
                        stroke4 = stroke3;
                        canvas2 = canvas;
                    } else {
                        stroke4 = stroke3;
                        text = text2;
                        canvas2 = canvas4;
                        wbRenderer = this;
                    }
                    break;
                case 110873:
                    if (t.equals("pen")) {
                        JSONArray pts = o.optJSONArray("points");
                        if (pts == null) {
                            text = text2;
                        } else {
                            Path path = new Path();
                            int i2 = 0;
                            int length = pts.length();
                            while (i2 < length) {
                                JSONArray p = pts.optJSONArray(i2);
                                if (p == null) {
                                    stroke2 = stroke4;
                                } else {
                                    float x = (RangesKt.coerceIn((float) p.optDouble(0, 0.0d), 0.0f, 100.0f) / 100.0f) * w;
                                    stroke2 = stroke4;
                                    float y2 = (RangesKt.coerceIn((float) p.optDouble(1, 0.0d), 0.0f, 100.0f) / 100.0f) * h;
                                    if (i2 == 0) {
                                        path.moveTo(x, y2);
                                    } else {
                                        path.lineTo(x, y2);
                                    }
                                }
                                i2++;
                                stroke4 = stroke2;
                            }
                            stroke = stroke4;
                            canvas.drawPath(path, stroke);
                            z = true;
                            wbRenderer = this;
                            text = text2;
                            stroke4 = stroke;
                            canvas2 = canvas;
                        }
                    } else {
                        text = text2;
                    }
                    break;
                case 3321844:
                    if (t.equals("line")) {
                        canvas.drawLine(wbRenderer.px(o, "x1", w), wbRenderer.py(o, "y1", h), wbRenderer.px(o, "x2", w), wbRenderer.py(o, "y2", h), stroke4);
                        text = text2;
                    } else {
                        text = text2;
                    }
                    break;
                case 3496420:
                    if (t.equals("rect")) {
                        RectF r = new RectF(wbRenderer.px(o, "x", w), wbRenderer.py(o, "y", h), wbRenderer.px(o, "x", w) + wbRenderer.pw(o, "w", w), wbRenderer.py(o, "y", h) + wbRenderer.ph(o, "h", h));
                        canvas2.drawRoundRect(r, density * 10.0f, 10.0f * density, stroke4);
                        label(canvas, o, r.left + (8.0f * density), r.top - (density * 6.0f), text2);
                        text = text2;
                    } else {
                        text = text2;
                    }
                    break;
                case 3556653:
                    if (t.equals("text")) {
                        stroke3 = stroke4;
                        obj = "eq";
                        size = RangesKt.coerceIn((float) o.optDouble("size", 16.0d), 8.0f, 60.0f);
                        text2.setTextSize(size * density);
                        if (Intrinsics.areEqual(op.getT(), obj)) {
                            i = 1;
                            text2.setTypeface(Typeface.create(Typeface.MONOSPACE, 1));
                        } else {
                            i = 1;
                        }
                        String strOptString2 = o.optString("text");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        String str2 = strOptString2;
                        String[] strArr2 = new String[i];
                        strArr2[0] = "\n";
                        lines = StringsKt.split$default((CharSequence) str2, strArr2, false, 0, 6, (Object) null);
                        y = (((float) o.optDouble("y", 0.0d)) / 100.0f) * h;
                        while (r3.hasNext()) {
                            canvas.drawText(ln, (((float) o.optDouble("x", 0.0d)) / 100.0f) * w, y, text2);
                            y += text2.getTextSize() * 1.3f;
                            size = size;
                            lines = lines;
                        }
                        wbRenderer = this;
                        text = text2;
                        stroke4 = stroke3;
                        canvas2 = canvas;
                    } else {
                        text = text2;
                    }
                    break;
                case 93090825:
                    if (t.equals("arrow")) {
                        float x1 = wbRenderer.px(o, "x1", w);
                        float y1 = wbRenderer.py(o, "y1", h);
                        float x2 = wbRenderer.px(o, "x2", w);
                        float y3 = wbRenderer.py(o, "y2", h);
                        canvas.drawLine(x1, y1, x2, y3, stroke4);
                        double ang = Math.atan2(y3 - y1, x2 - x1);
                        float head = density * 14.0f;
                        Iterator it = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(-0.45d), Double.valueOf(0.45d)}).iterator();
                        while (it.hasNext()) {
                            double d = ((Number) it.next()).doubleValue();
                            canvas.drawLine(x2, y3, x2 - ((float) (((double) head) * Math.cos(ang + d))), y3 - ((float) (((double) head) * Math.sin(ang + d))), stroke4);
                            head = head;
                        }
                        text = text2;
                    } else {
                        text = text2;
                    }
                    break;
                default:
                    stroke = stroke4;
                    z = true;
                    text = text2;
                    stroke4 = stroke;
                    canvas2 = canvas;
                    break;
            }
        }
    }

    private final void label(Canvas canvas, JSONObject o, float x, float y, Paint p) {
        String s = o.optString("label");
        Intrinsics.checkNotNull(s);
        if (StringsKt.isBlank(s)) {
            return;
        }
        float saved = p.getTextSize();
        p.setTextSize(0.85f * saved);
        canvas.drawText(StringsKt.take(s, 40), x, y, p);
        p.setTextSize(saved);
    }

    private final float px(JSONObject o, String k, float w) {
        return (RangesKt.coerceIn((float) o.optDouble(k, 0.0d), 0.0f, 100.0f) / 100.0f) * w;
    }

    private final float py(JSONObject o, String k, float h) {
        return (RangesKt.coerceIn((float) o.optDouble(k, 0.0d), 0.0f, 100.0f) / 100.0f) * h;
    }

    private final float pw(JSONObject o, String k, float w) {
        return (RangesKt.coerceIn((float) o.optDouble(k, 0.0d), 0.0f, 100.0f) / 100.0f) * w;
    }

    private final float ph(JSONObject o, String k, float h) {
        return (RangesKt.coerceIn((float) o.optDouble(k, 0.0d), 0.0f, 100.0f) / 100.0f) * h;
    }
}
