package com.candy.assistant;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CandyDesign.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0010J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 H\u0014J\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\u001cH\u0002J\u0010\u0010&\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\"H\u0016J\u0012\u0010)\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020\"H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/candy/assistant/GlassDrawable;", "Landroid/graphics/drawable/Drawable;", "density", "", "radiusDp", "<init>", "(FF)V", "level", "getLevel", "()F", "setLevel", "(F)V", "glow", "getGlow", "setGlow", "theme", "Lcom/candy/assistant/CandyTheme;", "fill", "Landroid/graphics/Paint;", "border", "sheen", "halo", "rect", "Landroid/graphics/RectF;", "inner", "innerRect", "corner", "applyTheme", "", "t", "onBoundsChange", "bounds", "Landroid/graphics/Rect;", "a", "", "c", "alpha", "rebuild", "draw", "Landroid/graphics/Canvas;", "setAlpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class GlassDrawable extends Drawable {
    private final Paint border;
    private final Paint corner;
    private final float density;
    private float glow;
    private final Paint halo;
    private final Paint inner;
    private final RectF innerRect;
    private final float radiusDp;
    private final RectF rect;
    private final Paint sheen;
    private float level = 1.0f;
    private CandyTheme theme = CandyThemes.INSTANCE.getAurora();
    private final Paint fill = new Paint(1);

    public GlassDrawable(float density, float radiusDp) {
        this.density = density;
        this.radiusDp = radiusDp;
        Paint $this$border_u24lambda_u240 = new Paint(1);
        $this$border_u24lambda_u240.setStyle(Paint.Style.STROKE);
        this.border = $this$border_u24lambda_u240;
        this.sheen = new Paint(1);
        Paint $this$halo_u24lambda_u241 = new Paint(1);
        $this$halo_u24lambda_u241.setStyle(Paint.Style.STROKE);
        this.halo = $this$halo_u24lambda_u241;
        this.rect = new RectF();
        Paint $this$inner_u24lambda_u242 = new Paint(1);
        $this$inner_u24lambda_u242.setStyle(Paint.Style.STROKE);
        this.inner = $this$inner_u24lambda_u242;
        this.innerRect = new RectF();
        this.corner = new Paint(1);
    }

    @Override // android.graphics.drawable.Drawable
    public final float getLevel() {
        return this.level;
    }

    public final void setLevel(float f) {
        this.level = f;
    }

    public final float getGlow() {
        return this.glow;
    }

    public final void setGlow(float f) {
        this.glow = f;
    }

    public final void applyTheme(CandyTheme t) {
        Intrinsics.checkNotNullParameter(t, "t");
        this.theme = t;
        rebuild();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        rebuild();
    }

    private final int a(int c, int alpha) {
        return Color.argb(RangesKt.coerceIn(alpha, 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(c), Color.green(c), Color.blue(c));
    }

    private final void rebuild() {
        Rect b = getBounds();
        Intrinsics.checkNotNullExpressionValue(b, "getBounds(...)");
        if (b.width() <= 0 || b.height() <= 0) {
            return;
        }
        float l = this.theme.getLight();
        int darkTop = a(this.theme.getSurface2(), (int) Math.min(this.level * 150.0f, 200.0f));
        int darkBot = a(this.theme.getSurface(), (int) Math.min(this.level * 175.0f, 215.0f));
        this.fill.setShader(new LinearGradient(0.0f, b.top, 0.0f, b.bottom, rebuild$mixC(l, darkTop, Color.argb(235, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE)), rebuild$mixC(l, darkBot, Color.argb(180, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE)), Shader.TileMode.CLAMP));
        this.border.setShader(new LinearGradient(b.left, b.top, b.right, b.bottom, new int[]{a(this.theme.getAccent(), (int) rebuild$m(l, 235.0f, 170.0f)), a(this.theme.getAccent2(), (int) rebuild$m(l, 140.0f, 60.0f)), a(this.theme.getAccent3(), (int) rebuild$m(l, 225.0f, 140.0f))}, (float[]) null, Shader.TileMode.CLAMP));
        this.sheen.setShader(new LinearGradient(0.0f, b.top, 0.0f, b.top + (b.height() * 0.55f), Color.argb((int) rebuild$m(l, 20.0f, 140.0f), KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), 0, Shader.TileMode.CLAMP));
        this.halo.setColor(a(this.theme.getAccent2(), KotlinVersion.MAX_COMPONENT_VALUE));
    }

    private static final float rebuild$m(float l, float dark, float lite) {
        return ((lite - dark) * l) + dark;
    }

    private static final int rebuild$mixC(float l, int x, int y) {
        return Color.argb(RangesKt.coerceIn((int) rebuild$m(l, Color.alpha(x), Color.alpha(y)), 0, KotlinVersion.MAX_COMPONENT_VALUE), RangesKt.coerceIn((int) rebuild$m(l, Color.red(x), Color.red(y)), 0, KotlinVersion.MAX_COMPONENT_VALUE), RangesKt.coerceIn((int) rebuild$m(l, Color.green(x), Color.green(y)), 0, KotlinVersion.MAX_COMPONENT_VALUE), RangesKt.coerceIn((int) rebuild$m(l, Color.blue(x), Color.blue(y)), 0, KotlinVersion.MAX_COMPONENT_VALUE));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas c) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(c, "c");
        Rect b = getBounds();
        Intrinsics.checkNotNullExpressionValue(b, "getBounds(...)");
        if (b.width() <= 0 || b.height() <= 0) {
            return;
        }
        if (this.glow > 0.0f) {
            f = this.density;
            f2 = 3.5f;
        } else {
            f = this.density;
            f2 = 0.75f;
        }
        float inset = f * f2;
        this.rect.set(b.left + inset, b.top + inset, b.right - inset, b.bottom - inset);
        float r = Math.min(this.radiusDp * this.density, Math.min(this.rect.width(), this.rect.height()) / 2.0f);
        if (this.glow > 0.0f) {
            this.halo.setStrokeWidth(this.density * 6.0f);
            this.halo.setAlpha((int) (28 * this.glow));
            c.drawRoundRect(this.rect, r, r, this.halo);
            this.halo.setStrokeWidth(this.density * 3.0f);
            this.halo.setAlpha((int) (60 * this.glow));
            c.drawRoundRect(this.rect, r, r, this.halo);
        }
        c.drawRoundRect(this.rect, r, r, this.fill);
        c.drawRoundRect(this.rect, r, r, this.sheen);
        float cr = Math.max(this.rect.width(), this.rect.height()) * 0.85f;
        this.corner.setShader(new RadialGradient(this.rect.left, this.rect.top, cr, a(this.theme.getAccent2(), (int) (34 * (1.0f - (this.theme.getLight() * 0.6f)))), 0, Shader.TileMode.CLAMP));
        c.drawRoundRect(this.rect, r, r, this.corner);
        this.border.setStrokeWidth(this.density * 1.1f);
        c.drawRoundRect(this.rect, r, r, this.border);
        float ins = this.density * 1.6f;
        this.innerRect.set(this.rect.left + ins, this.rect.top + ins, this.rect.right - ins, this.rect.bottom - ins);
        this.inner.setStrokeWidth(this.density * 0.8f);
        this.inner.setColor(Color.argb(RangesKt.coerceIn((int) (22 + (90 * this.theme.getLight())), 0, KotlinVersion.MAX_COMPONENT_VALUE), KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE));
        float ir = Math.max(r - ins, 0.0f);
        c.drawRoundRect(this.innerRect, ir, ir, this.inner);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }
}
