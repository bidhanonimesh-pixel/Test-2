package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CodingKit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/candy/assistant/JellyfishView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "glow", "Landroid/graphics/Paint;", "bell", "rim", "tent", "path", "Landroid/graphics/Path;", "oval", "Landroid/graphics/RectF;", "busy", "", "getBusy", "()Z", "setBusy", "(Z)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class JellyfishView extends View {
    private final Paint bell;
    private boolean busy;
    private final Paint glow;
    private final RectF oval;
    private final Path path;
    private final Paint rim;
    private final Paint tent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JellyfishView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.glow = new Paint(1);
        this.bell = new Paint(1);
        Paint $this$rim_u24lambda_u240 = new Paint(1);
        $this$rim_u24lambda_u240.setStyle(Paint.Style.STROKE);
        this.rim = $this$rim_u24lambda_u240;
        Paint $this$tent_u24lambda_u241 = new Paint(1);
        $this$tent_u24lambda_u241.setStyle(Paint.Style.STROKE);
        $this$tent_u24lambda_u241.setStrokeCap(Paint.Cap.ROUND);
        this.tent = $this$tent_u24lambda_u241;
        this.path = new Path();
        this.oval = new RectF();
    }

    public final boolean getBusy() {
        return this.busy;
    }

    public final void setBusy(boolean z) {
        this.busy = z;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float w = getWidth();
        float h = getHeight();
        if (w <= 0.0f || h <= 0.0f) {
            return;
        }
        float t = SystemClock.uptimeMillis() / 1000.0f;
        float speed = this.busy ? 3.2f : 1.6f;
        float pulse = (((float) Math.sin(t * speed)) * 0.5f) + 0.5f;
        float bob = ((float) Math.sin(t * speed * 0.5f)) * h * 0.03f;
        float cx = w / 2.0f;
        float bw = w * ((0.04f * pulse) + 0.3f);
        float bh = h * (0.3f - (pulse * 0.05f));
        float top = (0.14f * h) + bob;
        this.glow.setShader(new RadialGradient(cx, top + bh, w * 0.55f, new int[]{Color.argb(this.busy ? 120 : 70, 76, 224, 245), 0}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawCircle(cx, top + bh, 0.55f * w, this.glow);
        this.bell.setShader(new LinearGradient(0.0f, top, 0.0f, top + (bh * 1.4f), new int[]{Color.argb(235, 76, 224, 245), Color.argb(215, 155, 108, KotlinVersion.MAX_COMPONENT_VALUE)}, (float[]) null, Shader.TileMode.CLAMP));
        this.oval.set(cx - bw, top, cx + bw, (bh * 2.0f) + top);
        canvas.drawArc(this.oval, 180.0f, 180.0f, true, this.bell);
        this.rim.setStrokeWidth(0.025f * w);
        this.rim.setColor(Color.argb(150, 230, 243, KotlinVersion.MAX_COMPONENT_VALUE));
        canvas.drawArc(this.oval, 180.0f, 180.0f, false, this.rim);
        this.tent.setStrokeWidth(0.035f * w);
        int n = 5;
        float y0 = top + bh;
        float len = 0.46f * h;
        int i = 0;
        while (i < n) {
            float x0 = (cx - (0.78f * bw)) + (i * ((1.56f * bw) / (n - 1)));
            this.path.reset();
            this.path.moveTo(x0, y0);
            int s = 1;
            while (s < 9) {
                float f = s / 8.0f;
                int n2 = n;
                float len2 = len;
                float x = (((float) Math.sin((t * speed * 1.4f) + (i * 0.9f) + (f * 2.0f * 3.1415927f))) * w * 0.05f * f) + x0;
                this.path.lineTo(x, (len2 * f) + y0 + bob);
                s++;
                n = n2;
                len = len2;
            }
            int n3 = n;
            float len3 = len;
            this.tent.setColor(Color.argb(i % 2 == 0 ? 170 : 120, 140, 190, KotlinVersion.MAX_COMPONENT_VALUE));
            canvas.drawPath(this.path, this.tent);
            i++;
            n = n3;
            len = len3;
        }
        postInvalidateOnAnimation();
    }
}
