package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CandyDesign.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/candy/assistant/MiniOrbView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "t", "Lcom/candy/assistant/CandyTheme;", "<init>", "(Landroid/content/Context;Lcom/candy/assistant/CandyTheme;)V", "d", "", "p", "Landroid/graphics/Paint;", "onDraw", "", "c", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class MiniOrbView extends View {
    private final float d;
    private final Paint p;
    private final CandyTheme t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniOrbView(Context context, CandyTheme t) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t, "t");
        this.t = t;
        this.d = getResources().getDisplayMetrics().density;
        this.p = new Paint(1);
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        float cx = getWidth() / 2.0f;
        float cy = getHeight() / 2.0f;
        float r = Math.min(getWidth(), getHeight()) * 0.27f;
        c.save();
        c.translate(cx, cy);
        c.scale(r * 2.4f, 2.4f * r);
        this.p.setStyle(Paint.Style.FILL);
        this.p.setShader(new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{Color.argb(190, Color.red(this.t.getAccent2()), Color.green(this.t.getAccent2()), Color.blue(this.t.getAccent2())), Color.argb(70, Color.red(this.t.getAccent()), Color.green(this.t.getAccent()), Color.blue(this.t.getAccent())), 0}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
        c.drawCircle(0.0f, 0.0f, 1.0f, this.p);
        c.restore();
        this.p.setShader(null);
        this.p.setStyle(Paint.Style.STROKE);
        this.p.setStrokeWidth(this.d * 2.0f);
        this.p.setColor(this.t.getAccent());
        c.drawCircle(cx, cy, 1.25f * r, this.p);
        this.p.setColor(this.t.getAccent3());
        this.p.setAlpha(150);
        c.drawCircle(cx, cy, 1.5f * r, this.p);
        this.p.setStyle(Paint.Style.FILL);
        this.p.setShader(new LinearGradient(cx - r, cy - r, cx + r, cy + r, this.t.getAccent2(), this.t.getAccent(), Shader.TileMode.CLAMP));
        c.drawCircle(cx, cy, r, this.p);
        this.p.setShader(null);
    }
}
