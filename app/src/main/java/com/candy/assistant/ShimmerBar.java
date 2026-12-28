package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CodingKit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/candy/assistant/ShimmerBar;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "track", "Landroid/graphics/Paint;", "seg", "r", "Landroid/graphics/RectF;", "v", "", "running", "getRunning", "()Z", "setRunning", "(Z)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class ShimmerBar extends View {
    private final RectF r;
    private boolean running;
    private final Paint seg;
    private final Paint track;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerBar(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint $this$track_u24lambda_u240 = new Paint(1);
        $this$track_u24lambda_u240.setColor(Color.argb(40, 143, 179, 217));
        this.track = $this$track_u24lambda_u240;
        this.seg = new Paint(1);
        this.r = new RectF();
    }

    public final boolean getRunning() {
        return this.running;
    }

    public final void setRunning(boolean v) {
        this.running = v;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float w = getWidth();
        float h = getHeight();
        if (w <= 0.0f || h <= 0.0f) {
            return;
        }
        this.r.set(0.0f, 0.0f, w, h);
        canvas.drawRoundRect(this.r, h / 2.0f, h / 2.0f, this.track);
        if (this.running) {
            float f = (SystemClock.uptimeMillis() % 1600) / 1600;
            float segW = w * 0.35f;
            float x = (-segW) + ((w + segW) * f);
            this.seg.setShader(new LinearGradient(x, 0.0f, x + segW, 0.0f, new int[]{0, Ocean.INSTANCE.getCYAN(), Ocean.INSTANCE.getVIOLET(), 0}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, w, h);
            canvas.drawRoundRect(x, 0.0f, x + segW, h, h / 2.0f, h / 2.0f, this.seg);
            canvas.restore();
            postInvalidateOnAnimation();
        }
    }
}
