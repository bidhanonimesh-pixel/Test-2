package com.candy.assistant;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CandyDesign.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007J\u0018\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014H\u0014J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001eH\u0014R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/candy/assistant/SlideSwitch;", "Landroid/view/View;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "value", "", "checked", "getChecked", "()Z", "density", "", "pos", "trackPaint", "Landroid/graphics/Paint;", "knobPaint", "anim", "Landroid/animation/ValueAnimator;", "onColor", "", "offColor", "setChecked", "", "on", "onMeasure", "widthSpec", "heightSpec", "onDraw", "canvas", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class SlideSwitch extends View {
    private ValueAnimator anim;
    private boolean checked;
    private final float density;
    private final Paint knobPaint;
    private final int offColor;
    private final int onColor;
    private float pos;
    private final Paint trackPaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideSwitch(Context ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.density = ctx.getResources().getDisplayMetrics().density;
        this.trackPaint = new Paint(1);
        Paint $this$knobPaint_u24lambda_u240 = new Paint(1);
        $this$knobPaint_u24lambda_u240.setColor(-1);
        this.knobPaint = $this$knobPaint_u24lambda_u240;
        this.onColor = Color.rgb(70, 200, 140);
        this.offColor = Color.argb(120, 120, 125, 140);
        setClickable(false);
        setFocusable(false);
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final void setChecked(boolean on) {
        this.checked = on;
        ValueAnimator valueAnimator = this.anim;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator $this$setChecked_u24lambda_u242 = ValueAnimator.ofFloat(this.pos, on ? 1.0f : 0.0f);
        $this$setChecked_u24lambda_u242.setDuration(180L);
        $this$setChecked_u24lambda_u242.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.candy.assistant.SlideSwitch$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                SlideSwitch.setChecked$lambda$2$lambda$1(SlideSwitch.this, valueAnimator2);
            }
        });
        $this$setChecked_u24lambda_u242.start();
        this.anim = $this$setChecked_u24lambda_u242;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setChecked$lambda$2$lambda$1(SlideSwitch this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.pos = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int widthSpec, int heightSpec) {
        setMeasuredDimension((int) (52 * this.density), (int) (30 * this.density));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float w = getWidth();
        float h = getHeight();
        Paint paint = this.trackPaint;
        Object objEvaluate = new ArgbEvaluator().evaluate(this.pos, Integer.valueOf(this.offColor), Integer.valueOf(this.onColor));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        paint.setColor(((Integer) objEvaluate).intValue());
        float f = 2;
        canvas.drawRoundRect(0.0f, 0.0f, w, h, h / f, h / f, this.trackPaint);
        float pad = 3 * this.density;
        float r = (h / f) - pad;
        float cx = pad + r + (((w - (f * pad)) - (f * r)) * this.pos);
        canvas.drawCircle(cx, h / f, r, this.knobPaint);
    }
}
