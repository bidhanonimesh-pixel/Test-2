package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PremiumEnergyOrbView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\tJ\u000e\u0010#\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000bJ\b\u0010$\u001a\u00020!H\u0014J\b\u0010%\u001a\u00020!H\u0014J\u0010\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020\u000bH\u0014J\u0010\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020*H\u0014J\u0018\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/candy/assistant/PremiumEnergyOrbView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "density", "", "theme", "Lcom/candy/assistant/CandyTheme;", "styleIndex", "", "glow", "Landroid/graphics/Paint;", "core", "rim", "line", "dot", "spark", "plasmaPath", "Landroid/graphics/Path;", "count", "angles", "", "radii", "sizes", "phases", "time", "last", "", "running", "", "setTheme", "", "value", "setStyle", "onAttachedToWindow", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "onDraw", "c", "Landroid/graphics/Canvas;", "alpha", "color", "a", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class PremiumEnergyOrbView extends View {
    private final float[] angles;
    private final Paint core;
    private final int count;
    private final float density;
    private final Paint dot;
    private final Paint glow;
    private long last;
    private final Paint line;
    private final float[] phases;
    private final Path plasmaPath;
    private final float[] radii;
    private final Paint rim;
    private boolean running;
    private final float[] sizes;
    private final Paint spark;
    private int styleIndex;
    private CandyTheme theme;
    private float time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PremiumEnergyOrbView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = getResources().getDisplayMetrics().density;
        this.theme = CandyThemes.INSTANCE.getAurora();
        this.styleIndex = 4;
        this.glow = new Paint(1);
        this.core = new Paint(1);
        Paint $this$rim_u24lambda_u240 = new Paint(1);
        $this$rim_u24lambda_u240.setStyle(Paint.Style.STROKE);
        $this$rim_u24lambda_u240.setStrokeCap(Paint.Cap.ROUND);
        this.rim = $this$rim_u24lambda_u240;
        Paint $this$line_u24lambda_u241 = new Paint(1);
        $this$line_u24lambda_u241.setStyle(Paint.Style.STROKE);
        $this$line_u24lambda_u241.setStrokeCap(Paint.Cap.ROUND);
        this.line = $this$line_u24lambda_u241;
        this.dot = new Paint(1);
        Paint $this$spark_u24lambda_u242 = new Paint(1);
        $this$spark_u24lambda_u242.setStyle(Paint.Style.STROKE);
        $this$spark_u24lambda_u242.setStrokeCap(Paint.Cap.ROUND);
        this.spark = $this$spark_u24lambda_u242;
        this.plasmaPath = new Path();
        this.count = 280;
        int i = this.count;
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = i2 * 137.50777f;
        }
        this.angles = fArr;
        int i3 = this.count;
        float[] fArr2 = new float[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr2[i4] = (((i4 * 37) % 87) / 100.0f) + 0.12f;
        }
        this.radii = fArr2;
        int i5 = this.count;
        float[] fArr3 = new float[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            fArr3[i6] = (((i6 % 5) * 0.22f) + 0.45f) * this.density;
        }
        this.sizes = fArr3;
        int i7 = this.count;
        float[] fArr4 = new float[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            fArr4[i8] = i8 * 0.71f;
        }
        this.phases = fArr4;
    }

    public final void setTheme(CandyTheme value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.theme = value;
        invalidate();
    }

    public final void setStyle(int value) {
        this.styleIndex = RangesKt.coerceIn(value, 0, 14);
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
        float rr;
        float f;
        float rr2;
        float rr3;
        int accent3;
        int col;
        Canvas c2 = c;
        Intrinsics.checkNotNullParameter(c2, "c");
        float w = getWidth();
        float h = getHeight();
        if (w > 0.0f && h > 0.0f) {
            long now = System.nanoTime();
            float dt = this.last == 0 ? 0.016f : RangesKt.coerceIn((now - this.last) / 1.0E9f, 0.0f, 0.04f);
            this.last = now;
            this.time += dt;
            float cx = w * 0.5f;
            float cy = h * 0.5f;
            float r = Math.min(w, h) * 0.335f;
            float breathe = (((float) Math.sin(this.time * 1.25f)) * 0.018f) + 1.0f;
            float rr4 = r * breathe;
            if (this.styleIndex != 7) {
                float auraR = Math.min(w, h) * 0.49f;
                this.glow.setShader(new RadialGradient(cx, cy, auraR, new int[]{alpha(this.theme.getAccent2(), 100), alpha(this.theme.getAccent(), 64), alpha(this.theme.getAccent3(), 34), 0}, new float[]{0.0f, 0.4f, 0.72f, 1.0f}, Shader.TileMode.CLAMP));
                c2.drawCircle(cx, cy, auraR, this.glow);
                this.glow.setShader(null);
            }
            float w2 = w;
            this.core.setShader(new RadialGradient(cx - (0.23f * rr4), cy - (0.28f * rr4), rr4 * 1.45f, new int[]{alpha(this.theme.getAccent2(), this.styleIndex == 7 ? 28 : 72), alpha(this.theme.getAccent(), this.styleIndex == 7 ? 18 : 38), Color.rgb(3, 7, 30), Color.rgb(1, 3, 16)}, new float[]{0.0f, 0.3f, 0.73f, 1.0f}, Shader.TileMode.CLAMP));
            c2.drawCircle(cx, cy, rr4, this.core);
            this.core.setShader(null);
            int i = 0;
            for (int i2 = this.count; i < i2; i2 = i2) {
                double a = Math.toRadians(this.angles[i] + (this.time * (i % 2 == 0 ? 13.0f : -9.0f)));
                float pulse = (((float) Math.sin((this.time * 2.1f) + this.phases[i])) * 0.12f) + 0.88f;
                float ringR = this.radii[i] * rr4;
                float rr5 = rr4;
                float x = (((float) Math.cos(a)) * ringR) + cx;
                float y = (((float) Math.sin(a)) * ringR * 0.96f) + cy;
                switch (i % 3) {
                    case 0:
                        col = this.theme.getAccent();
                        break;
                    case 1:
                        col = this.theme.getAccent2();
                        break;
                    default:
                        col = this.theme.getAccent3();
                        break;
                }
                this.dot.setColor(alpha(col, (int) (95 + (145 * pulse))));
                c2 = c;
                c2.drawCircle(x, y, this.sizes[i] * pulse, this.dot);
                i++;
                rr4 = rr5;
            }
            float rr6 = rr4;
            int i3 = this.styleIndex;
            if (i3 == 3 || this.styleIndex == 8) {
                this.line.setColor(alpha(this.theme.getAccent(), 72));
                this.line.setStrokeWidth(this.density * 0.65f);
                for (int lat = -3; lat < 4; lat++) {
                    float yoff = (lat * rr6) / 4.0f;
                    float half = (float) Math.sqrt(RangesKt.coerceAtLeast((rr6 * rr6) - (yoff * yoff), 0.0f));
                    c.drawOval(cx - half, (cy + yoff) - (rr6 * 0.12f), cx + half, cy + yoff + (rr6 * 0.12f), this.line);
                }
                rr = rr6;
                for (int lon = 0; lon < 8; lon++) {
                    Math.toRadians((lon * 22.5f) + (this.time * 5.0f));
                    c.save();
                    c2.rotate((lon * 22.5f) + (this.time * 5.0f), cx, cy);
                    c.drawOval(cx - (rr * 0.34f), cy - rr, cx + (rr * 0.34f), cy + rr, this.line);
                    c.restore();
                }
            } else {
                rr = rr6;
            }
            if (this.styleIndex != 7 && this.styleIndex != 8) {
                int layer = 0;
                while (layer < 3) {
                    this.plasmaPath.reset();
                    int j = 0;
                    while (true) {
                        double a2 = ((double) (j / 112)) * 6.283185307179586d;
                        long now2 = now;
                        float wobble = (((float) Math.sin((5.0d * a2) + (((double) this.time) * ((((double) layer) * 0.22d) + 1.4d)))) * 0.045f) + (((float) Math.sin(((11.0d * a2) - (((double) this.time) * 1.05d)) + ((double) layer))) * 0.022f) + (((float) Math.cos((3.0d * a2) + (((double) this.time) * 0.8d))) * 0.018f);
                        float rad = ((layer * 0.055f) + 1.1f + wobble) * rr;
                        float x2 = (((float) Math.cos(a2)) * rad) + cx;
                        float y2 = (((float) Math.sin(a2)) * rad * 0.92f) + cy;
                        Path path = this.plasmaPath;
                        if (j == 0) {
                            path.moveTo(x2, y2);
                        } else {
                            path.lineTo(x2, y2);
                        }
                        if (j != 112) {
                            j++;
                            now = now2;
                        } else {
                            this.plasmaPath.close();
                            Paint paint = this.line;
                            CandyTheme candyTheme = this.theme;
                            switch (layer) {
                                case 1:
                                    accent3 = candyTheme.getAccent3();
                                    break;
                                case 2:
                                    accent3 = candyTheme.getAccent();
                                    break;
                                default:
                                    accent3 = candyTheme.getAccent2();
                                    break;
                            }
                            paint.setColor(alpha(accent3, 110 - (layer * 22)));
                            this.line.setStrokeWidth(this.density * (layer == 0 ? 3.2f : 1.3f));
                            c2 = c;
                            c2.drawPath(this.plasmaPath, this.line);
                            layer++;
                            now = now2;
                        }
                    }
                }
            }
            int k = 0;
            while (k < 3) {
                float inset = rr * ((k * (this.styleIndex == 13 ? 0.12f : 0.085f)) + 1.05f);
                this.rim.setColor(alpha((this.styleIndex + k) % 3 == 1 ? this.theme.getAccent3() : (this.styleIndex + k) % 3 == 2 ? this.theme.getAccent() : this.theme.getAccent2(), this.styleIndex == 7 ? 85 : 155 - (k * 28)));
                this.rim.setStrokeWidth(this.density * (this.styleIndex == 12 ? 2.0f : 1.2f - (k * 0.18f)));
                float start = (this.time * ((this.styleIndex + k) % 2 == 1 ? -34.0f : 25.0f)) + (k * ((this.styleIndex * 2.0f) + 75.0f));
                switch (this.styleIndex) {
                    case 0:
                    case 5:
                    case 9:
                        f = 78.0f;
                        break;
                    case 2:
                    case 7:
                        f = 250.0f;
                        break;
                    case 12:
                        f = 155.0f;
                        break;
                    default:
                        f = (k * 15.0f) + 118.0f;
                        break;
                }
                float sweep = f;
                float f2 = cx - inset;
                float f3 = 0.72f;
                float f4 = cy - (((this.styleIndex == 3 || this.styleIndex == 8) ? 0.72f : 0.92f) * inset);
                float f5 = cx + inset;
                if (this.styleIndex != 3) {
                    rr2 = rr;
                    rr3 = 1.1E-44f;
                    if (this.styleIndex != 8) {
                        f3 = 0.92f;
                    }
                } else {
                    rr2 = rr;
                    rr3 = 1.1E-44f;
                }
                float rr7 = rr2;
                float cy2 = cy;
                c.drawArc(f2, f4, f5, cy + (f3 * inset), start, sweep, false, this.rim);
                float f6 = cx - inset;
                float rr8 = cy2 - (inset * 0.92f);
                float f7 = cx + inset;
                float f8 = (inset * 0.92f) + cy2;
                float f9 = start + 190.0f;
                float cx2 = cx;
                float h2 = h;
                int k2 = k;
                float w3 = w2;
                int k3 = this.styleIndex == 7 ? 1103626240 : 1113063424;
                c.drawArc(f6, rr8, f7, f8, f9, k3, false, this.rim);
                double a3 = Math.toRadians(start + 118.0f);
                float sx = cx2 + (((float) Math.cos(a3)) * inset);
                float sy = cy2 + (((float) Math.sin(a3)) * inset * 0.92f);
                this.spark.setColor(alpha(k2 == 1 ? this.theme.getAccent3() : -1, 225));
                this.spark.setStrokeWidth(this.density * 1.5f);
                float f10 = 4;
                c.drawLine(sx - (this.density * f10), sy, (this.density * f10) + sx, sy, this.spark);
                c.drawLine(sx, sy - (this.density * f10), sx, sy + (this.density * f10), this.spark);
                c.drawCircle(sx, sy, this.density * 2.2f, this.dot);
                cx = cx2;
                cy = cy2;
                h = h2;
                w2 = w3;
                k = k2 + 1;
                c2 = c;
                rr = rr7;
            }
            this.rim.setColor(alpha(this.theme.getAccent(), 165));
            this.rim.setStrokeWidth(this.density * 1.1f);
            c2.drawCircle(cx, cy, rr, this.rim);
            if (this.running) {
                postInvalidateDelayed(33L);
            }
        }
    }

    private final int alpha(int color, int a) {
        return Color.argb(RangesKt.coerceIn(a, 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(color), Color.green(color), Color.blue(color));
    }
}
