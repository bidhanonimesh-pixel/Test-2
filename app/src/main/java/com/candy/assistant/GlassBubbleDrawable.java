package com.candy.assistant;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CandyDesign.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n2\u0006\u0010C\u001a\u00020\nH\u0002J \u0010D\u001a\u00020\n2\u0006\u0010C\u001a\u00020\n2\u0006\u0010E\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u0003H\u0002J\u0010\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0014J\b\u0010K\u001a\u00020HH\u0002J\b\u0010L\u001a\u00020\u0005H\u0002J \u0010M\u001a\u00020H2\u0006\u0010N\u001a\u00020\u00032\u0006\u0010O\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u0003H\u0002J\u0018\u0010[\u001a\u00020H2\u0006\u0010N\u001a\u00020\u00032\u0006\u0010O\u001a\u00020\u0003H\u0002J\u0010\u0010\\\u001a\u00020H2\u0006\u0010B\u001a\u00020]H\u0002J\u0010\u0010^\u001a\u00020H2\u0006\u0010B\u001a\u00020]H\u0002J\u0010\u0010_\u001a\u00020H2\u0006\u0010B\u001a\u00020]H\u0016J\u0010\u0010`\u001a\u00020H2\u0006\u0010a\u001a\u00020\nH\u0016J\u0012\u0010b\u001a\u00020H2\b\u0010c\u001a\u0004\u0018\u00010dH\u0016J\b\u0010e\u001a\u00020\nH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0013\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR$\u0010\u001b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010 \u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u000fR\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010%\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000fR\u000e\u0010(\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010/\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR$\u00102\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\r\"\u0004\b4\u0010\u000fR\u000e\u00105\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006f"}, d2 = {"Lcom/candy/assistant/GlassBubbleDrawable;", "Landroid/graphics/drawable/Drawable;", "density", "", "round", "", "radiusDp", "<init>", "(FZF)V", "v", "", "bodyTint", "getBodyTint", "()I", "setBodyTint", "(I)V", "tint2", "getTint2", "setTint2", "strong", "getStrong", "()F", "setStrong", "(F)V", "glowColor", "getGlowColor", "setGlowColor", "clear", "getClear", "()Z", "setClear", "(Z)V", "outline", "getOutline", "setOutline", "outlinePaint", "Landroid/graphics/Paint;", "surfaceColor", "getSurfaceColor", "setSurfaceColor", "styleVer", "surfPaint", "surfStroke", "surfRect", "Landroid/graphics/RectF;", "surfClip", "Landroid/graphics/Path;", "onLight", "getOnLight", "setOnLight", "themeTint", "getThemeTint", "setThemeTint", "body", "vignette", "bottomGlow", "rim", "gloss", "spec", "shadow", "shape", "glossRect", "specRect", "clip", "corner", "al", "c", "a", "mix", "b", "f", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "rebuild", "isCard", "rebuildClear", "w", "h", "s", "holoGlow", "holoStreak", "holoGlowColor", "holoCard", "holoStreakOn", "holoGlowK", "holoRimK", "holoRimW", "holoGlossK", "holoPinkK", "rebuildHolo", "drawHolo", "Landroid/graphics/Canvas;", "drawSurface", "draw", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class GlassBubbleDrawable extends Drawable {
    private final Paint body;
    private int bodyTint;
    private final Paint bottomGlow;
    private boolean clear;
    private final Path clip;
    private float corner;
    private final float density;
    private final Paint gloss;
    private final RectF glossRect;
    private int glowColor;
    private boolean holoCard;
    private float holoGlossK;
    private final Paint holoGlow;
    private int holoGlowColor;
    private float holoGlowK;
    private float holoPinkK;
    private float holoRimK;
    private float holoRimW;
    private final Paint holoStreak;
    private boolean holoStreakOn;
    private boolean onLight;
    private int outline;
    private final Paint outlinePaint;
    private final float radiusDp;
    private final Paint rim;
    private final boolean round;
    private final Paint shadow;
    private final RectF shape;
    private final Paint spec;
    private final RectF specRect;
    private float strong;
    private int styleVer;
    private final Path surfClip;
    private final Paint surfPaint;
    private final RectF surfRect;
    private final Paint surfStroke;
    private int surfaceColor;
    private int themeTint;
    private int tint2;
    private final Paint vignette;

    public GlassBubbleDrawable(float density, boolean round, float radiusDp) {
        this.density = density;
        this.round = round;
        this.radiusDp = radiusDp;
        this.bodyTint = Color.rgb(155, 92, KotlinVersion.MAX_COMPONENT_VALUE);
        this.tint2 = Color.rgb(34, 229, KotlinVersion.MAX_COMPONENT_VALUE);
        this.strong = 1.0f;
        this.glowColor = Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 79, 216);
        Paint $this$outlinePaint_u24lambda_u240 = new Paint(1);
        $this$outlinePaint_u24lambda_u240.setStyle(Paint.Style.STROKE);
        this.outlinePaint = $this$outlinePaint_u24lambda_u240;
        this.surfaceColor = Color.rgb(30, 40, 90);
        this.styleVer = -1;
        this.surfPaint = new Paint(1);
        Paint $this$surfStroke_u24lambda_u241 = new Paint(1);
        $this$surfStroke_u24lambda_u241.setStyle(Paint.Style.STROKE);
        this.surfStroke = $this$surfStroke_u24lambda_u241;
        this.surfRect = new RectF();
        this.surfClip = new Path();
        this.body = new Paint(1);
        this.vignette = new Paint(1);
        this.bottomGlow = new Paint(1);
        Paint $this$rim_u24lambda_u242 = new Paint(1);
        $this$rim_u24lambda_u242.setStyle(Paint.Style.STROKE);
        this.rim = $this$rim_u24lambda_u242;
        this.gloss = new Paint(1);
        this.spec = new Paint(1);
        this.shadow = new Paint(1);
        this.shape = new RectF();
        this.glossRect = new RectF();
        this.specRect = new RectF();
        this.clip = new Path();
        Paint $this$holoGlow_u24lambda_u243 = new Paint(1);
        $this$holoGlow_u24lambda_u243.setStyle(Paint.Style.STROKE);
        this.holoGlow = $this$holoGlow_u24lambda_u243;
        this.holoStreak = new Paint(1);
        this.holoGlowColor = Color.rgb(160, 104, KotlinVersion.MAX_COMPONENT_VALUE);
        this.holoStreakOn = true;
        this.holoGlowK = 1.0f;
        this.holoRimK = 1.0f;
        this.holoGlossK = 1.0f;
        this.holoPinkK = 1.0f;
    }

    public /* synthetic */ GlassBubbleDrawable(float f, boolean z, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, (i & 2) != 0 ? true : z, (i & 4) != 0 ? 16.0f : f2);
    }

    public final int getBodyTint() {
        return this.bodyTint;
    }

    public final void setBodyTint(int v) {
        this.bodyTint = v;
        rebuild();
        invalidateSelf();
    }

    public final int getTint2() {
        return this.tint2;
    }

    public final void setTint2(int v) {
        this.tint2 = v;
        rebuild();
        invalidateSelf();
    }

    public final float getStrong() {
        return this.strong;
    }

    public final void setStrong(float v) {
        this.strong = v;
        rebuild();
        invalidateSelf();
    }

    public final int getGlowColor() {
        return this.glowColor;
    }

    public final void setGlowColor(int v) {
        this.glowColor = v;
        rebuild();
        invalidateSelf();
    }

    public final boolean getClear() {
        return this.clear;
    }

    public final void setClear(boolean v) {
        this.clear = v;
        rebuild();
        invalidateSelf();
    }

    public final int getOutline() {
        return this.outline;
    }

    public final void setOutline(int v) {
        this.outline = v;
        invalidateSelf();
    }

    public final int getSurfaceColor() {
        return this.surfaceColor;
    }

    public final void setSurfaceColor(int v) {
        if (this.surfaceColor != v) {
            this.surfaceColor = v;
            invalidateSelf();
        }
    }

    public final boolean getOnLight() {
        return this.onLight;
    }

    public final void setOnLight(boolean v) {
        if (this.onLight != v) {
            this.onLight = v;
            rebuild();
            invalidateSelf();
        }
    }

    public final int getThemeTint() {
        return this.themeTint;
    }

    public final void setThemeTint(int v) {
        if (this.themeTint != v) {
            this.themeTint = v;
            rebuild();
            invalidateSelf();
        }
    }

    private final int al(int c, int a) {
        return Color.argb(RangesKt.coerceIn(a, 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(c), Color.green(c), Color.blue(c));
    }

    private final int mix(int a, int b, float f) {
        return Color.rgb(RangesKt.coerceIn((int) (Color.red(a) + ((Color.red(b) - Color.red(a)) * f)), 0, KotlinVersion.MAX_COMPONENT_VALUE), RangesKt.coerceIn((int) (Color.green(a) + ((Color.green(b) - Color.green(a)) * f)), 0, KotlinVersion.MAX_COMPONENT_VALUE), RangesKt.coerceIn((int) (Color.blue(a) + ((Color.blue(b) - Color.blue(a)) * f)), 0, KotlinVersion.MAX_COMPONENT_VALUE));
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        rebuild();
    }

    private final void rebuild() {
        this.styleVer = CandyStyle.INSTANCE.getVersion();
        Rect b = getBounds();
        Intrinsics.checkNotNullExpressionValue(b, "getBounds(...)");
        if (b.width() <= 0 || b.height() <= 0) {
            return;
        }
        float inset = this.density * 1.5f;
        this.shape.set(b.left + inset, b.top + inset, b.right - inset, (b.bottom - inset) - this.density);
        float w = this.shape.width();
        float h = this.shape.height();
        this.corner = this.round ? Math.min(w, h) / 2.0f : Math.min(this.radiusDp * this.density * CandyStyle.INSTANCE.getCornerScale(), Math.min(w, h) / 2.0f);
        this.clip.reset();
        this.clip.addRoundRect(this.shape, this.corner, this.corner, Path.Direction.CW);
        rebuildHolo(w, h);
    }

    private final boolean isCard() {
        return !this.round && (this.shape.width() > this.shape.height() * 1.5f || Math.min(this.shape.width(), this.shape.height()) > this.density * 90.0f);
    }

    private final void rebuildClear(float w, float h, float s) {
        int a1;
        int a2;
        int wash;
        LinearGradient linearGradient;
        boolean card = isCard();
        int navy = Color.rgb(8, 12, 48);
        if (this.onLight) {
            a1 = card ? 215 : ((int) (40 * s)) + 205;
        } else {
            a1 = card ? ((int) (10 * s)) + 20 : ((int) (26 * s)) + 38;
        }
        if (this.onLight) {
            a2 = card ? 150 : ((int) (40 * s)) + 120;
        } else {
            a2 = card ? 3 : 8 + ((int) (8 * s));
        }
        int edge0 = Color.rgb(70, 82, 140);
        int edge = this.themeTint != 0 ? mix(edge0, this.themeTint, 0.3f) : edge0;
        int iMix = -1;
        if (this.themeTint == 0) {
            wash = -1;
        } else {
            wash = mix(-1, this.themeTint, this.onLight ? 0.16f : 0.42f);
        }
        Paint paint = this.body;
        float f = this.shape.left;
        float f2 = this.shape.top;
        float f3 = this.shape.right;
        float f4 = this.shape.bottom;
        int iAl = al(wash, a1);
        if (this.themeTint != 0) {
            iMix = mix(-1, this.themeTint, this.onLight ? 0.3f : 0.6f);
        }
        paint.setShader(new LinearGradient(f, f2, f3, f4, iAl, al(iMix, ((this.themeTint == 0 || this.onLight) ? 0 : 6) + a2), Shader.TileMode.CLAMP));
        if (card) {
            this.vignette.setShader(new LinearGradient(0.0f, this.shape.top, 0.0f, this.shape.bottom, new int[]{0, 0, this.onLight ? al(edge, 38) : al(navy, 28)}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            this.bottomGlow.setShader(new LinearGradient(0.0f, this.shape.bottom - Math.min(0.45f * h, this.density * 28.0f), 0.0f, this.shape.bottom, new int[]{0, al(wash, this.onLight ? 130 : 26)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            float hc = Math.min(h, this.density * 64.0f);
            this.glossRect.set(this.shape.left + (this.corner * 0.55f), this.shape.top + (hc * 0.05f), this.shape.right - (this.corner * 0.55f), this.shape.top + (0.4f * hc));
            this.gloss.setShader(new LinearGradient(0.0f, this.glossRect.top, 0.0f, this.glossRect.bottom, al(-1, this.onLight ? 200 : 38), al(-1, 0), Shader.TileMode.CLAMP));
            this.specRect.set(this.shape.left + (this.corner * 0.9f), this.shape.top + (hc * 0.09f), this.shape.left + (this.corner * 0.9f) + Math.min(0.05f * w, this.density * 14.0f), this.shape.top + (0.09f * hc) + Math.min(0.08f * h, this.density * 5.0f));
        } else {
            this.vignette.setShader(new RadialGradient(this.shape.centerX(), this.shape.centerY() - (h * 0.06f), Math.max(w, h) * 0.62f, new int[]{0, 0, this.onLight ? al(edge, 70) : al(navy, 60)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            this.bottomGlow.setShader(new RadialGradient(this.shape.centerX(), this.shape.bottom - (0.06f * h), w * 0.55f, new int[]{al(wash, this.onLight ? 230 : ((int) (30 * s)) + 60), 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            this.glossRect.set(this.shape.left + (w * 0.1f), this.shape.top + (0.05f * h), this.shape.right - (0.1f * w), this.shape.top + (0.5f * h));
            this.gloss.setShader(new LinearGradient(0.0f, this.glossRect.top, 0.0f, this.glossRect.bottom, al(-1, this.onLight ? 250 : 110), al(-1, 0), Shader.TileMode.CLAMP));
            this.specRect.set(this.shape.left + (0.2f * w), this.shape.top + (0.12f * h), this.shape.left + (0.36f * w), this.shape.top + (0.24f * h));
        }
        this.rim.setStrokeWidth(this.density * 1.3f);
        Paint paint2 = this.rim;
        if (this.onLight) {
            linearGradient = new LinearGradient(this.shape.left, this.shape.top, this.shape.left, this.shape.bottom, new int[]{al(-1, KotlinVersion.MAX_COMPONENT_VALUE), al(edge, 55), al(edge, 120)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        } else {
            linearGradient = new LinearGradient(this.shape.left, this.shape.top, this.shape.left, this.shape.bottom, new int[]{al(-1, 170), al(-1, 22), al(-1, 80)}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
        }
        paint2.setShader(linearGradient);
        this.spec.setColor(al(-1, 245));
        this.shadow.setColor(this.onLight ? al(edge, 75) : al(-16777216, 70));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void rebuildHolo(float w, float h) {
        int bodyA;
        float f;
        float f2;
        float f3;
        float f4;
        int iMix;
        int i;
        float s = RangesKt.coerceIn(this.strong, 0.0f, 1.0f);
        this.holoCard = isCard();
        int acc = this.themeTint != 0 ? this.themeTint : Color.rgb(110, 190, KotlinVersion.MAX_COMPONENT_VALUE);
        int cyan = mix(acc, Color.rgb(90, 210, KotlinVersion.MAX_COMPONENT_VALUE), 0.55f);
        int violet = mix(acc, Color.rgb(165, 105, KotlinVersion.MAX_COMPONENT_VALUE), 0.6f);
        int pink = mix(acc, Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 98, 208), 0.65f);
        this.holoGlowColor = violet;
        String v = CandyStyle.INSTANCE.getSurface();
        int bodyB = 150;
        switch (v) {
            case "clay":
                bodyA = 190;
                break;
            case "flat":
                bodyA = 150;
                break;
            case "soft":
                bodyA = 118;
                break;
            default:
                bodyA = 96;
                break;
        }
        switch (v.hashCode()) {
            case 3056225:
                if (!v.equals(CandyStyle.CLAY)) {
                    bodyB = 52;
                }
                break;
            case 3145593:
                if (!v.equals(CandyStyle.FLAT)) {
                    bodyB = 52;
                } else {
                    bodyB = 120;
                }
                break;
            case 3535914:
                if (!v.equals(CandyStyle.SOFT)) {
                    bodyB = 52;
                } else {
                    bodyB = 70;
                }
                break;
            default:
                bodyB = 52;
                break;
        }
        this.holoStreakOn = Intrinsics.areEqual(v, CandyStyle.GLASS) || Intrinsics.areEqual(v, CandyStyle.CLAY);
        switch (v) {
            case "clay":
                f = 1.4f;
                break;
            case "flat":
                f = 0.0f;
                break;
            case "soft":
                f = 2.2f;
                break;
            default:
                f = 1.0f;
                break;
        }
        this.holoGlowK = f;
        this.holoRimK = Intrinsics.areEqual(v, CandyStyle.SOFT) ? 0.45f : Intrinsics.areEqual(v, CandyStyle.FLAT) ? 0.8f : 1.0f;
        switch (v) {
            case "clay":
                f2 = 2.4f;
                break;
            case "flat":
                f2 = 1.1f;
                break;
            case "soft":
                f2 = 1.2f;
                break;
            default:
                f2 = 0.0f;
                break;
        }
        this.holoRimW = f2;
        switch (v) {
            case "clay":
                f3 = 1.25f;
                break;
            case "flat":
                f3 = 0.0f;
                break;
            case "soft":
                f3 = 0.5f;
                break;
            default:
                f3 = 1.0f;
                break;
        }
        this.holoGlossK = f3;
        switch (v) {
            case "clay":
                f4 = 1.3f;
                break;
            case "flat":
                f4 = 0.0f;
                break;
            case "soft":
                f4 = 0.6f;
                break;
            default:
                f4 = 1.0f;
                break;
        }
        this.holoPinkK = f4;
        int top = this.onLight ? al(-1, (int) (205 * (Intrinsics.areEqual(v, CandyStyle.FLAT) ? 0.9f : 1.0f))) : al(mix(this.surfaceColor, violet, 0.32f), bodyA + ((int) (44 * s)));
        if (this.onLight) {
            iMix = mix(-1, violet, 0.14f);
            i = 135;
        } else {
            iMix = mix(this.surfaceColor, -16777216, 0.3f);
            i = bodyB + ((int) (26 * s));
        }
        int bot = al(iMix, i);
        this.body.setShader(new LinearGradient(this.shape.left, this.shape.top, this.shape.right, this.shape.bottom, top, bot, Shader.TileMode.CLAMP));
        this.holoStreak.setShader(new LinearGradient(this.shape.left, this.shape.top, this.shape.left + (0.85f * w), this.shape.top + (1.0f * h), new int[]{al(-1, 0), al(-1, this.onLight ? 130 : 56), al(-1, 0)}, new float[]{0.1f, 0.27f, 0.44f}, Shader.TileMode.CLAMP));
        if (this.holoCard) {
            this.bottomGlow.setShader(new LinearGradient(0.0f, this.shape.bottom - Math.min(h * 0.5f, this.density * 30.0f), 0.0f, this.shape.bottom, new int[]{0, al(pink, (int) ((this.onLight ? 70 : 58) * this.holoPinkK))}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        } else {
            this.bottomGlow.setShader(new RadialGradient(this.shape.centerX(), this.shape.bottom - (0.06f * h), w * 0.58f, new int[]{al(pink, (int) ((this.onLight ? 110 : ((int) (40 * s)) + 96) * this.holoPinkK)), 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        float hc = this.holoCard ? Math.min(h, this.density * 64.0f) : h;
        this.glossRect.set(this.shape.left + (this.corner * 0.55f), this.shape.top + (0.05f * hc), this.shape.right - (this.corner * 0.55f), this.shape.top + ((this.holoCard ? 0.38f : 0.48f) * hc));
        this.gloss.setShader(new LinearGradient(0.0f, this.glossRect.top, 0.0f, this.glossRect.bottom, al(-1, (int) ((this.onLight ? 210 : 84) * this.holoGlossK)), al(-1, 0), Shader.TileMode.CLAMP));
        this.specRect.set(this.shape.left + (0.2f * w), this.shape.top + (0.12f * h), this.shape.left + (0.36f * w), this.shape.top + (0.24f * h));
        this.spec.setColor(al(-1, 235));
        this.rim.setStrokeWidth(this.density * (this.holoRimW > 0.0f ? this.holoRimW : this.holoCard ? 1.5f : 1.7f));
        this.rim.setShader(new LinearGradient(this.shape.left, this.shape.top, this.shape.right, this.shape.bottom, new int[]{al(cyan, (int) ((this.onLight ? 235 : 250) * this.holoRimK)), al(violet, (int) ((this.onLight ? 200 : 215) * this.holoRimK)), al(pink, (int) ((this.onLight ? 225 : 245) * this.holoRimK))}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
        this.shadow.setColor(al(mix(violet, -16777216, 0.65f), this.onLight ? 40 : 80));
    }

    private final void drawHolo(Canvas c) {
        int i;
        float d = this.density;
        boolean sel = this.outline != 0;
        float so = d * 1.4f;
        c.drawRoundRect(this.shape.left + so, this.shape.top + (1.8f * so), this.shape.right - so, this.shape.bottom + (1.4f * so), this.corner, this.corner, this.shadow);
        c.drawRoundRect(this.shape, this.corner, this.corner, this.body);
        c.save();
        c.clipPath(this.clip);
        if (this.holoStreakOn) {
            c.drawRect(this.shape, this.holoStreak);
        }
        if (this.holoPinkK > 0.0f) {
            c.drawRect(this.shape, this.bottomGlow);
        }
        c.restore();
        if (sel) {
            i = 80;
        } else {
            i = this.onLight ? 26 : 44;
        }
        int ga = i;
        this.holoGlow.setColor(this.holoGlowColor);
        if (this.holoGlowK > 0.0f) {
            for (int k = 1; k < 4; k++) {
                float sw = d * 2.2f * k * (this.holoGlowK > 1.5f ? 1.6f : 1.0f);
                float inset = sw / 2.0f;
                this.holoGlow.setStrokeWidth(sw);
                this.holoGlow.setAlpha(RangesKt.coerceIn((int) ((ga * this.holoGlowK) / k), 0, KotlinVersion.MAX_COMPONENT_VALUE));
                float rr = Math.max(this.corner - inset, 0.0f);
                c.drawRoundRect(this.shape.left + inset, this.shape.top + inset, this.shape.right - inset, this.shape.bottom - inset, rr, rr, this.holoGlow);
            }
        }
        if (this.holoGlossK > 0.0f) {
            c.drawRoundRect(this.glossRect, this.glossRect.height() / 2.0f, this.glossRect.height() / 2.0f, this.gloss);
        }
        if (!this.holoCard && this.holoGlossK > 0.0f) {
            c.drawOval(this.specRect, this.spec);
        }
        float half = this.rim.getStrokeWidth() / 2.0f;
        c.drawRoundRect(this.shape.left + half, this.shape.top + half, this.shape.right - half, this.shape.bottom - half, this.corner, this.corner, this.rim);
        if (sel) {
            this.outlinePaint.setColor(this.outline);
            this.outlinePaint.setStrokeWidth(d * 2.2f);
            float o = this.outlinePaint.getStrokeWidth() / 2.0f;
            c.drawRoundRect(this.shape.left + o, this.shape.top + o, this.shape.right - o, this.shape.bottom - o, this.corner, this.corner, this.outlinePaint);
        }
    }

    private final void drawSurface(Canvas c) {
        float r;
        int i;
        float f;
        int top;
        int bot;
        String st = CandyStyle.INSTANCE.getSurface();
        int base = this.surfaceColor;
        boolean dark = !this.onLight;
        float d = this.density;
        RectF rr = this.surfRect;
        rr.set(this.shape.left + d, this.shape.top + d, this.shape.right - d, this.shape.bottom - (4.0f * d));
        float r2 = Math.min(this.corner, Math.min(rr.width(), rr.height()) / 2.0f);
        this.surfClip.reset();
        this.surfClip.addRoundRect(rr, r2, r2, Path.Direction.CW);
        float f2 = 0.35f;
        if (Intrinsics.areEqual(st, CandyStyle.CLAY)) {
            boolean panel = Math.min(rr.width(), rr.height()) > 90.0f * d;
            int sh = dark ? Color.rgb(3, 6, 24) : mix(base, Color.rgb(70, 92, 170), 0.62f);
            int steps = 9;
            int k = 9;
            while (true) {
                if (k <= 0) {
                    break;
                }
                float f3 = k / steps;
                float grow = (panel ? 1.6f : 1.1f) * d * k;
                float dy = (panel ? 9.0f : 5.5f) * d * ((0.65f * f3) + f2);
                this.surfPaint.setShader(null);
                this.surfPaint.setColor(al(sh, RangesKt.coerceAtLeast((int) ((dark ? 17 : 15) * (1.15f - f3)), 2)));
                c.drawRoundRect(rr.left - (grow * 0.5f), (rr.top + dy) - (grow * 0.5f), rr.right + (grow * 0.5f), rr.bottom + dy + (grow * 0.5f), r2 + (grow * 0.5f), r2 + (grow * 0.5f), this.surfPaint);
                k--;
                r2 = r2;
                steps = steps;
                sh = sh;
                f2 = 0.35f;
            }
            float r3 = r2;
            if (!dark) {
                this.surfPaint.setColor(al(-1, 220));
                c.drawRoundRect(rr.left - (d * 1.6f), rr.top - (1.6f * d), rr.right - (d * 1.2f), rr.bottom - (1.2f * d), r3, r3, this.surfPaint);
            }
            if (dark) {
                int top2 = mix(base, -1, panel ? 0.035f : 0.08f);
                int bot2 = mix(base, -16777216, panel ? 0.13f : 0.06f);
                top = top2;
                bot = bot2;
            } else {
                int top3 = mix(base, -1, panel ? 0.55f : 0.7f);
                int bot3 = mix(base, Color.rgb(150, 168, 222), panel ? 0.12f : 0.2f);
                top = top3;
                bot = bot3;
            }
            this.surfPaint.setShader(new LinearGradient(0.0f, rr.top, 0.0f, rr.bottom, top, bot, Shader.TileMode.CLAMP));
            c.drawRoundRect(rr, r3, r3, this.surfPaint);
            this.surfPaint.setShader(null);
            this.surfStroke.setStrokeWidth(1.4f * d);
            this.surfStroke.setShader(new LinearGradient(0.0f, rr.top, 0.0f, rr.top + Math.min(rr.height() * 0.5f, 40.0f * d), al(-1, dark ? 40 : 200), 0, Shader.TileMode.CLAMP));
            float h2 = this.surfStroke.getStrokeWidth() / 2.0f;
            c.drawRoundRect(rr.left + h2, rr.top + h2, rr.right - h2, rr.bottom - h2, Math.max(r3 - h2, 0.0f), Math.max(r3 - h2, 0.0f), this.surfStroke);
            this.surfStroke.setShader(null);
            r = r3;
        } else if (!Intrinsics.areEqual(st, CandyStyle.SOFT)) {
            this.surfPaint.setShader(null);
            this.surfPaint.setColor(al(base, 245));
            c.drawRoundRect(rr, r2, r2, this.surfPaint);
            this.surfStroke.setShader(null);
            this.surfStroke.setStrokeWidth(d);
            this.surfStroke.setColor(dark ? al(-1, 34) : al(-16777216, 40));
            r = r2;
            c.drawRoundRect((d / 2.0f) + rr.left, (d / 2.0f) + rr.top, rr.right - (d / 2.0f), rr.bottom - (d / 2.0f), r2, r2, this.surfStroke);
        } else {
            this.surfPaint.setShader(null);
            this.surfPaint.setColor(al(dark ? -16777216 : mix(base, Color.rgb(60, 70, 120), 0.5f), dark ? 70 : 40));
            c.drawRoundRect((1.5f * d) + rr.left, (d * 2.2f) + rr.top, (0.5f * d) + rr.right, (2.8f * d) + rr.bottom, r2, r2, this.surfPaint);
            this.surfPaint.setColor(al(-1, dark ? 14 : 210));
            c.drawRoundRect(rr.left - (d * 0.8f), rr.top - (d * 0.8f), rr.right - (d * 0.8f), rr.bottom - (0.8f * d), r2, r2, this.surfPaint);
            Paint paint = this.surfPaint;
            float f4 = rr.top;
            float f5 = rr.bottom;
            if (dark) {
                f = 0.05f;
                i = -1;
            } else {
                i = -1;
                f = 0.35f;
            }
            paint.setShader(new LinearGradient(0.0f, f4, 0.0f, f5, mix(base, i, f), mix(base, -16777216, dark ? 0.06f : 0.03f), Shader.TileMode.CLAMP));
            c.drawRoundRect(rr, r2, r2, this.surfPaint);
            this.surfPaint.setShader(null);
            r = r2;
        }
        if (this.outline != 0) {
            this.outlinePaint.setColor(this.outline);
            this.outlinePaint.setStrokeWidth(d * 2.2f);
            float o = this.outlinePaint.getStrokeWidth() / 2.0f;
            c.drawRoundRect(rr.left + o, rr.top + o, rr.right - o, rr.bottom - o, r, r, this.outlinePaint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (this.styleVer != CandyStyle.INSTANCE.getVersion()) {
            rebuild();
        }
        if (this.shape.width() <= 0.0f) {
            return;
        }
        drawHolo(c);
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
