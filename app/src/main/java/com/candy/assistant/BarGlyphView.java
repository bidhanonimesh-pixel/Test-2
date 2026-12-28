package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CodingKit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/candy/assistant/BarGlyphView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "kind", "", "tint", "<init>", "(Landroid/content/Context;II)V", "p", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "v", "getTint", "()I", "setTint", "(I)V", "onDraw", "", "c", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BarGlyphView extends View {
    private final int kind;
    private final Paint p;
    private final Path path;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarGlyphView(Context context, int kind, int tint) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.kind = kind;
        Paint $this$p_u24lambda_u240 = new Paint(1);
        $this$p_u24lambda_u240.setStyle(Paint.Style.FILL);
        $this$p_u24lambda_u240.setColor(tint);
        this.p = $this$p_u24lambda_u240;
        this.path = new Path();
    }

    public /* synthetic */ BarGlyphView(Context context, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i, (i3 & 4) != 0 ? -1 : i2);
    }

    public final int getTint() {
        return this.p.getColor();
    }

    public final void setTint(int v) {
        this.p.setColor(v);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        float w = getWidth();
        float h = getHeight();
        if (this.kind == 0) {
            this.path.reset();
            this.path.moveTo(w * 0.28f, 0.18f * h);
            this.path.lineTo(w * 0.82f, 0.5f * h);
            this.path.lineTo(0.28f * w, 0.82f * h);
            this.path.close();
            c.drawPath(this.path, this.p);
            return;
        }
        float r = 0.09f * w;
        c.drawCircle(w / 2.0f, 0.22f * h, r, this.p);
        c.drawCircle(w / 2.0f, 0.5f * h, r, this.p);
        c.drawCircle(w / 2.0f, 0.78f * h, r, this.p);
    }
}
