package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CandyWakeOverlayView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u0012J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/candy/assistant/CandyWakeOverlayView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "d", "", "ring", "Landroid/graphics/Paint;", "core", "started", "", "theme", "Lcom/candy/assistant/CandyTheme;", "running", "", "setTheme", "", "t", "stop", "onDraw", "c", "Landroid/graphics/Canvas;", "withA", "", "a", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyWakeOverlayView extends View {
    private final Paint core;
    private final float d;
    private final Paint ring;
    private boolean running;
    private long started;
    private CandyTheme theme;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CandyWakeOverlayView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = getResources().getDisplayMetrics().density;
        Paint $this$ring_u24lambda_u240 = new Paint(1);
        $this$ring_u24lambda_u240.setStyle(Paint.Style.STROKE);
        this.ring = $this$ring_u24lambda_u240;
        Paint $this$core_u24lambda_u241 = new Paint(1);
        $this$core_u24lambda_u241.setStyle(Paint.Style.FILL);
        this.core = $this$core_u24lambda_u241;
        this.started = System.nanoTime();
        this.theme = CandyThemes.INSTANCE.getAurora();
        this.running = true;
    }

    public final void setTheme(CandyTheme t) {
        Intrinsics.checkNotNullParameter(t, "t");
        this.theme = t;
        invalidate();
    }

    public final void stop() {
        this.running = false;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (this.running) {
            float t = (System.nanoTime() - this.started) / 1.0E9f;
            float cx = getWidth() / 2.0f;
            float cy = getHeight() / 2.0f;
            float base = RangesKt.coerceAtLeast(Math.min(getWidth(), getHeight()) * 0.12f, this.d * 34.0f);
            float pulse = (((float) Math.sin(5.5f * t)) * 0.08f) + 1.0f;
            float r = base * pulse;
            Paint $this$onDraw_u24lambda_u242 = new Paint(1);
            $this$onDraw_u24lambda_u242.setShader(new RadialGradient(cx, cy, r * 2.2f, new int[]{withA(this.theme.getAccent2(), 180), withA(this.theme.getAccent(), 55), 0}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
            c.drawCircle(cx, cy, r * 2.1f, $this$onDraw_u24lambda_u242);
            this.ring.setShader(null);
            this.ring.setColor(withA(this.theme.getAccent2(), 180));
            this.ring.setStrokeWidth(this.d * 5.0f);
            c.drawCircle(cx, cy, r, this.ring);
            this.ring.setColor(withA(this.theme.getAccent(), 230));
            this.ring.setStrokeWidth(this.d * 2.0f);
            c.drawCircle(cx, cy, r * ((((float) Math.sin(4.0f * t)) * 0.08f) + 1.18f), this.ring);
            this.core.setShader(new RadialGradient(cx, cy, r, new int[]{withA(this.theme.getAccent2(), 230), withA(this.theme.getAccent(), 180), withA(this.theme.getBgTop(), 210)}, (float[]) null, Shader.TileMode.CLAMP));
            c.drawCircle(cx, cy, r * 0.72f, this.core);
            for (int i = 0; i < 12; i++) {
                float a = (1.8f * t) + (i * 0.5235988f);
                float rr = r * ((((float) Math.sin((3.0f * t) + i)) * 0.12f) + 1.35f);
                Paint p = new Paint(1);
                p.setColor(i % 2 == 0 ? this.theme.getAccent() : this.theme.getAccent3());
                c.drawCircle((((float) Math.cos(a)) * rr) + cx, (((float) Math.sin(a)) * rr) + cy, this.d * 2.2f, p);
            }
            if (t < 1.4f) {
                postInvalidateOnAnimation();
            } else {
                this.running = false;
            }
        }
    }

    private final int withA(int c, int a) {
        return Color.argb(a, Color.red(c), Color.green(c), Color.blue(c));
    }
}
