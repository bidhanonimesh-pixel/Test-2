package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThemeRibbonView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/candy/assistant/ThemeRibbonView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "theme", "Lcom/candy/assistant/CandyTheme;", "<init>", "(Landroid/content/Context;Lcom/candy/assistant/CandyTheme;)V", "paint", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "onDraw", "", "c", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class ThemeRibbonView extends View {
    private final Paint paint;
    private final Path path;
    private final CandyTheme theme;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeRibbonView(Context context, CandyTheme theme) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.theme = theme;
        Paint $this$paint_u24lambda_u240 = new Paint(1);
        $this$paint_u24lambda_u240.setStyle(Paint.Style.STROKE);
        $this$paint_u24lambda_u240.setStrokeCap(Paint.Cap.ROUND);
        this.paint = $this$paint_u24lambda_u240;
        this.path = new Path();
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        super.onDraw(c);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        int[] colors = {this.theme.getAccent2(), this.theme.getAccent(), this.theme.getAccent3()};
        for (int i = 0; i < 3; i++) {
            float y = getHeight() * ((i * 0.19f) + 0.25f);
            this.path.reset();
            this.path.moveTo((-getWidth()) * 0.08f, (getHeight() * 0.15f) + y);
            this.path.cubicTo(getWidth() * 0.22f, y - (getHeight() * 0.34f), getWidth() * 0.56f, y + (getHeight() * 0.38f), getWidth() * 1.08f, y - (getHeight() * 0.16f));
            this.paint.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, new int[]{0, colors[i], 0}, new float[]{0.0f, 0.52f, 1.0f}, Shader.TileMode.CLAMP));
            this.paint.setStrokeWidth(getResources().getDisplayMetrics().density * (8.0f - (i * 1.8f)));
            this.paint.setAlpha(170 - (i * 25));
            c.drawPath(this.path, this.paint);
        }
        this.paint.setShader(null);
    }
}
