package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CandyStyle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/candy/assistant/SwatchView;", "Landroid/view/View;", "ctx", "Landroid/content/Context;", "c1", "", "c2", "c3", "<init>", "(Landroid/content/Context;III)V", "p", "Landroid/graphics/Paint;", "r", "Landroid/graphics/RectF;", "ring", "onDraw", "", "c", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class SwatchView extends View {
    private final int c1;
    private final int c2;
    private final int c3;
    private final Paint p;
    private final RectF r;
    private final Paint ring;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwatchView(Context ctx, int c1, int c2, int c3) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.c1 = c1;
        this.c2 = c2;
        this.c3 = c3;
        this.p = new Paint(1);
        this.r = new RectF();
        Paint $this$ring_u24lambda_u240 = new Paint(1);
        $this$ring_u24lambda_u240.setStyle(Paint.Style.STROKE);
        $this$ring_u24lambda_u240.setColor(Color.argb(70, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE));
        this.ring = $this$ring_u24lambda_u240;
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        float w = getWidth();
        float h = getHeight();
        if (w <= 0.0f || h <= 0.0f) {
            return;
        }
        float rad = h / 2.0f;
        this.r.set(0.0f, 0.0f, w, h);
        int save = c.save();
        Path $this$onDraw_u24lambda_u241 = new Path();
        $this$onDraw_u24lambda_u241.addRoundRect(this.r, rad, rad, Path.Direction.CW);
        c.clipPath($this$onDraw_u24lambda_u241);
        this.p.setColor(this.c1);
        c.drawRect(0.0f, 0.0f, w * 0.34f, h, this.p);
        this.p.setColor(this.c2);
        c.drawRect(w * 0.34f, 0.0f, w * 0.68f, h, this.p);
        this.p.setColor(this.c3);
        c.drawRect(w * 0.68f, 0.0f, w, h, this.p);
        c.restoreToCount(save);
        this.ring.setStrokeWidth(getResources().getDisplayMetrics().density);
        c.drawRoundRect(this.r.left + 0.5f, this.r.top + 0.5f, this.r.right - 0.5f, this.r.bottom - 0.5f, rad, rad, this.ring);
    }
}
