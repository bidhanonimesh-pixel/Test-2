package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PremiumMicOrbView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\tJ\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000bJ\b\u0010\u001c\u001a\u00020\u0019H\u0014J\b\u0010\u001d\u001a\u00020\u0019H\u0014J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u000bH\u0014J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"H\u0014J\u0018\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/candy/assistant/PremiumMicOrbView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "d", "", "theme", "Lcom/candy/assistant/CandyTheme;", "style", "", "time", "last", "", "running", "", "fill", "Landroid/graphics/Paint;", "dot", "line", "mic", "oval", "Landroid/graphics/RectF;", "setTheme", "", "value", "setStyle", "onAttachedToWindow", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "onDraw", "c", "Landroid/graphics/Canvas;", "alpha", "color", "a", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class PremiumMicOrbView extends View {
    private final float d;
    private final Paint dot;
    private final Paint fill;
    private long last;
    private final Paint line;
    private final Paint mic;
    private final RectF oval;
    private boolean running;
    private int style;
    private CandyTheme theme;
    private float time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PremiumMicOrbView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = getResources().getDisplayMetrics().density;
        this.theme = CandyThemes.INSTANCE.getAurora();
        this.fill = new Paint(1);
        this.dot = new Paint(1);
        Paint $this$line_u24lambda_u240 = new Paint(1);
        $this$line_u24lambda_u240.setStyle(Paint.Style.STROKE);
        $this$line_u24lambda_u240.setStrokeCap(Paint.Cap.ROUND);
        this.line = $this$line_u24lambda_u240;
        Paint $this$mic_u24lambda_u241 = new Paint(1);
        $this$mic_u24lambda_u241.setColor(-1);
        $this$mic_u24lambda_u241.setStyle(Paint.Style.STROKE);
        $this$mic_u24lambda_u241.setStrokeCap(Paint.Cap.ROUND);
        this.mic = $this$mic_u24lambda_u241;
        this.oval = new RectF();
    }

    public final void setTheme(CandyTheme value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.theme = value;
        invalidate();
    }

    public final void setStyle(int value) {
        this.style = RangesKt.coerceIn(value, 0, 14);
        invalidate();
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.running = true;
        this.last = 0L;
        invalidate();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.running = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        this.running = visibility == 0;
        if (this.running) {
            this.last = 0L;
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        int i;
        float f;
        float f2;
        float f3;
        int i2;
        Intrinsics.checkNotNullParameter(c, "c");
        float w = getWidth();
        float h = getHeight();
        if (w <= 0.0f || h <= 0.0f) {
            return;
        }
        long now = System.nanoTime();
        float dt = this.last == 0 ? 0.033f : RangesKt.coerceIn((now - this.last) / 1.0E9f, 0.0f, 0.05f);
        this.last = now;
        this.time += dt;
        float cx = w / 2.0f;
        float cy = h / 2.0f;
        float r = Math.min(w, h) * 0.31f;
        float pulse = (((float) Math.sin(this.time * 2.0f)) * 0.035f) + 1.0f;
        if (this.style != 7) {
            i = 7;
            this.fill.setShader(new RadialGradient(cx, cy, Math.min(w, h) * 0.49f, new int[]{alpha(this.theme.getAccent2(), 110), alpha(this.theme.getAccent(), 55), 0}, new float[]{0.0f, 0.52f, 1.0f}, Shader.TileMode.CLAMP));
            c.drawCircle(cx, cy, Math.min(w, h) * 0.49f, this.fill);
            this.fill.setShader(null);
        } else {
            i = 7;
        }
        int i3 = 4;
        int i4 = 1;
        this.fill.setColor(alpha(this.style == i ? Color.rgb(1, 4, 18) : this.theme.getBgBottom(), 235));
        c.drawCircle(cx, cy, 1.24f * r, this.fill);
        int i5 = 5;
        switch (this.style) {
            case 2:
            case 7:
            case 8:
            case 12:
                break;
            case 3:
            case Icons.SPARK /* 13 */:
                i3 = 5;
                break;
            default:
                i3 = 3;
                break;
        }
        int ringCount = i3;
        int k = 0;
        while (true) {
            int i6 = 8;
            if (k < ringCount) {
                float rr = r * ((k * (this.style == 13 ? 0.105f : 0.15f)) + 1.2f);
                this.line.setColor(alpha((this.style + k) % 3 == 0 ? this.theme.getAccent() : (this.style + k) % 3 == i4 ? this.theme.getAccent2() : this.theme.getAccent3(), this.style == i ? 105 : 150 - (k * 22)));
                this.line.setStrokeWidth(this.d * (k == 0 ? 1.7f : 0.8f));
                c.save();
                if (this.style == 3 || this.style == 8) {
                    c.scale(1.0f, ((this.style % 3) * 0.04f) + 0.72f, cx, cy);
                }
                c.rotate((this.time * (k % 2 == i4 ? -28.0f : 19.0f)) + (k * 63.0f) + (this.style * 13.0f), cx, cy);
                this.oval.set(cx - rr, cy - (((this.style == 3 || this.style == 8) ? 0.78f : 0.92f) * rr), cx + rr, (((this.style == 3 || this.style == 8) ? 0.78f : 0.92f) * rr) + cy);
                switch (this.style) {
                    case 0:
                    case 5:
                        f3 = 110.0f;
                        break;
                    case 2:
                    case 7:
                        f3 = 300.0f;
                        break;
                    case 8:
                    case 12:
                        f3 = 155.0f;
                        break;
                    default:
                        f3 = 218.0f;
                        break;
                }
                float sweep = f3;
                int k2 = k;
                int ringCount2 = ringCount;
                c.drawArc(this.oval, ((this.style * 11.0f) + 38.0f) % 360.0f, sweep, false, this.line);
                if (this.style == 0 || this.style == i5 || this.style == 9) {
                    i2 = 1;
                    c.drawArc(this.oval, ((this.time * 22.0f) + 205.0f) % 360.0f, 35.0f, false, this.line);
                } else {
                    i2 = 1;
                }
                c.restore();
                k = k2 + 1;
                cx = cx;
                cy = cy;
                i4 = i2;
                ringCount = ringCount2;
                i5 = 5;
                i = 7;
            } else {
                int i7 = i4;
                float cy2 = cy;
                float cx2 = cx;
                int ticks = new int[]{36, 48, 60, 72, 54, 44, 80, 96, 88, 52, 64, 40, 84, 72, 32}[this.style];
                int i8 = 0;
                while (i8 < ticks) {
                    double a = Math.toRadians(((i8 * 360.0f) / ticks) + (this.time * (this.style % 2 == 0 ? 11.0f : -8.0f)));
                    int i9 = i8 % (this.style == 2 ? 5 : 6) == 0 ? i7 : 0;
                    float inner = r * 1.3f;
                    float f4 = this.d;
                    float fSin = (float) Math.sin((this.time * 2.0f) + i8);
                    if (i9 != 0) {
                        f = fSin * 1.5f;
                        f2 = 4.0f;
                    } else {
                        f = fSin * 0.8f;
                        f2 = 1.8f;
                    }
                    float outer = inner + (f4 * (f + f2));
                    this.line.setColor(alpha(i8 % 3 == 0 ? this.theme.getAccent() : i8 % 3 == i7 ? this.theme.getAccent2() : this.theme.getAccent3(), i9 != 0 ? 225 : 125));
                    this.line.setStrokeWidth(this.d * (i9 != 0 ? 1.2f : 0.65f));
                    c.drawLine(cx2 + (((float) Math.cos(a)) * inner), cy2 + (((float) Math.sin(a)) * inner), cx2 + (((float) Math.cos(a)) * outer), cy2 + (((float) Math.sin(a)) * outer), this.line);
                    i8++;
                    i6 = 8;
                    cx2 = cx2;
                    ticks = ticks;
                    i7 = 1;
                }
                float cx3 = cx2;
                int i10 = i6;
                if (this.style == 7) {
                    for (int i11 = 0; i11 < 90; i11++) {
                        double a2 = Math.toRadians((i11 * 137.5f) + (this.time * (i11 % 2 == 0 ? 9.0f : -6.0f)));
                        float rad = (((i11 % 29) / 36.0f) + 0.18f) * r;
                        this.dot.setColor(alpha(i11 % 4 == 0 ? this.theme.getAccent2() : i11 % 3 == 0 ? this.theme.getAccent3() : Color.rgb(120, 185, KotlinVersion.MAX_COMPONENT_VALUE), ((i11 % 6) * 25) + 90));
                        c.drawCircle(cx3 + (((float) Math.cos(a2)) * rad), cy2 + (((float) Math.sin(a2)) * rad), this.d * (((i11 % 3) * 0.25f) + 0.45f), this.dot);
                    }
                } else {
                    int i12 = this.style;
                    if (i12 == i10 || this.style == 3) {
                        this.line.setColor(alpha(this.theme.getAccent2(), 90));
                        this.line.setStrokeWidth(this.d * 0.55f);
                        for (int i13 = 0; i13 < i10; i13++) {
                            double a3 = Math.toRadians((i13 * 45.0f) + (this.time * 8.0f));
                            c.drawLine(cx3 + (((float) Math.cos(a3)) * r * 0.22f), cy2 + (((float) Math.sin(a3)) * r * 0.22f), cx3 + (((float) Math.cos(a3)) * r * 0.86f), cy2 + (((float) Math.sin(a3)) * r * 0.86f), this.line);
                        }
                    }
                }
                this.fill.setShader(new RadialGradient(cx3 - (0.2f * r), cy2 - (0.25f * r), r * 1.5f, new int[]{alpha(this.theme.getAccent2(), this.style == 7 ? 80 : 175), alpha(this.theme.getAccent(), this.style == 7 ? 45 : 85), alpha(this.style == 7 ? Color.rgb(0, 2, 12) : this.theme.getBgBottom(), 240)}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP));
                c.drawCircle(cx3, cy2, r * pulse, this.fill);
                this.fill.setShader(null);
                this.line.setColor(alpha(-1, 205));
                this.line.setStrokeWidth(this.d * 1.15f);
                c.drawCircle(cx3, cy2, r * pulse, this.line);
                this.mic.setColor(-1);
                this.mic.setStrokeWidth(this.d * 1.9f);
                float mh = r * 0.72f;
                float mw = r * 0.34f;
                this.oval.set(cx3 - mw, cy2 - (mh * 0.68f), cx3 + mw, (0.36f * mh) + cy2);
                c.drawRoundRect(this.oval, mw, mw, this.mic);
                this.oval.set(cx3 - (0.53f * r), cy2 - (0.23f * r), (0.53f * r) + cx3, (0.43f * r) + cy2);
                c.drawArc(this.oval, 0.0f, 180.0f, false, this.mic);
                c.drawLine(cx3, cy2 + (0.43f * r), cx3, cy2 + (r * 0.68f), this.mic);
                c.drawLine(cx3 - (0.32f * r), cy2 + (r * 0.68f), cx3 + (0.32f * r), cy2 + (0.68f * r), this.mic);
                if (!this.running || !isShown()) {
                    return;
                }
                postInvalidateDelayed(33L);
                return;
            }
        }
    }

    private final int alpha(int color, int a) {
        return Color.argb(RangesKt.coerceIn(a, 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(color), Color.green(color), Color.blue(color));
    }
}
