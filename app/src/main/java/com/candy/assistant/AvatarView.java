package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.view.View;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AvatarView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u00106\u001a\u00020\u0018H\u0002J\u0018\u00107\u001a\u0002082\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u000208H\u0002J\u0010\u0010;\u001a\u0002082\u0006\u0010<\u001a\u00020\u0016H\u0002J\u0010\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0016H\u0002J0\u0010@\u001a\u00020>2\u0006\u00109\u001a\u00020A2\u0006\u0010B\u001a\u00020\u00182\u0006\u0010C\u001a\u00020\u00162\u0006\u0010D\u001a\u00020\u00162\u0006\u0010E\u001a\u00020\u0016H\u0002J\u0010\u0010F\u001a\u00020>2\u0006\u00109\u001a\u00020AH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)R\u0010\u0010*\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/candy/assistant/AvatarView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "theme", "Lcom/candy/assistant/CandyTheme;", "getTheme", "()Lcom/candy/assistant/CandyTheme;", "setTheme", "(Lcom/candy/assistant/CandyTheme;)V", "listening", "", "getListening", "()Z", "setListening", "(Z)V", "speaking", "getSpeaking", "setSpeaking", "d", "", "fill", "Landroid/graphics/Paint;", "add", "wavePaint", "tGlow", "tFill", "tEdge", "tShine", "textPaints", "", "[Landroid/graphics/Paint;", "m", "Landroid/graphics/Matrix;", "wave", "", "baseShader", "Landroid/graphics/Shader;", "blob", "[Landroid/graphics/Shader;", "specShader", "fresnelShader", "domeShader", "swirlA", "swirlB", "shineShader", "shaderKey", "", "phase", "last", "talk", "textW", "textPaint", "withA", "", "c", "a", "alphaInt", "f", "build", "", "r", "disc", "Landroid/graphics/Canvas;", "p", "ox", "oy", "rad", "onDraw", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AvatarView extends View {
    private final Paint add;
    private Shader baseShader;
    private final Shader[] blob;
    private final float d;
    private Shader domeShader;
    private final Paint fill;
    private Shader fresnelShader;
    private long last;
    private boolean listening;
    private final Matrix m;
    private float phase;
    private long shaderKey;
    private Shader shineShader;
    private boolean speaking;
    private Shader specShader;
    private Shader swirlA;
    private Shader swirlB;
    private final Paint tEdge;
    private final Paint tFill;
    private final Paint tGlow;
    private final Paint tShine;
    private float talk;
    private final Paint[] textPaints;
    private float textW;
    private CandyTheme theme;
    private final float[] wave;
    private final Paint wavePaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.theme = CandyThemes.INSTANCE.getAurora();
        this.d = getResources().getDisplayMetrics().density;
        this.fill = new Paint(1);
        Paint $this$add_u24lambda_u240 = new Paint(1);
        $this$add_u24lambda_u240.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        this.add = $this$add_u24lambda_u240;
        Paint $this$wavePaint_u24lambda_u241 = new Paint(1);
        $this$wavePaint_u24lambda_u241.setStyle(Paint.Style.STROKE);
        $this$wavePaint_u24lambda_u241.setStrokeCap(Paint.Cap.ROUND);
        this.wavePaint = $this$wavePaint_u24lambda_u241;
        this.tGlow = textPaint();
        this.tFill = textPaint();
        Paint $this$tEdge_u24lambda_u242 = textPaint();
        $this$tEdge_u24lambda_u242.setStyle(Paint.Style.STROKE);
        this.tEdge = $this$tEdge_u24lambda_u242;
        this.tShine = textPaint();
        this.textPaints = new Paint[]{this.tGlow, this.tFill, this.tEdge, this.tShine};
        this.m = new Matrix();
        this.wave = new float[104];
        this.blob = new Shader[3];
    }

    public final CandyTheme getTheme() {
        return this.theme;
    }

    public final void setTheme(CandyTheme candyTheme) {
        Intrinsics.checkNotNullParameter(candyTheme, "<set-?>");
        this.theme = candyTheme;
    }

    public final boolean getListening() {
        return this.listening;
    }

    public final void setListening(boolean z) {
        this.listening = z;
    }

    public final boolean getSpeaking() {
        return this.speaking;
    }

    public final void setSpeaking(boolean z) {
        this.speaking = z;
    }

    private final Paint textPaint() {
        Paint $this$textPaint_u24lambda_u243 = new Paint(1);
        $this$textPaint_u24lambda_u243.setTypeface(Typeface.create("sans-serif-medium", 1));
        $this$textPaint_u24lambda_u243.setTextAlign(Paint.Align.CENTER);
        $this$textPaint_u24lambda_u243.setLetterSpacing(0.2f);
        return $this$textPaint_u24lambda_u243;
    }

    private final int withA(int c, int a) {
        return Color.argb(RangesKt.coerceIn(a, 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(c), Color.green(c), Color.blue(c));
    }

    private final int alphaInt(float f) {
        return RangesKt.coerceIn((int) (255.0f * f), 0, KotlinVersion.MAX_COMPONENT_VALUE);
    }

    private final void build(float r) {
        int a0 = this.theme.getAccent();
        int a1 = this.theme.getAccent2();
        int a2 = this.theme.getAccent3();
        int[] cols = {a0, a1, a2};
        this.baseShader = new RadialGradient(0.0f, -0.3f, 1.3f, new int[]{Color.rgb(30, 22, 78), Color.rgb(12, 10, 40), Color.rgb(6, 6, 22)}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
        for (int i = 0; i < 3; i++) {
            this.blob[i] = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{withA(cols[i], 235), withA(cols[i], 110), 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        }
        this.specShader = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{Color.argb(230, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), Color.argb(60, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), 0}, new float[]{0.0f, 0.4f, 1.0f}, Shader.TileMode.CLAMP);
        this.fresnelShader = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{0, 0, Color.argb(60, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), Color.argb(140, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE)}, new float[]{0.0f, 0.72f, 0.93f, 1.0f}, Shader.TileMode.CLAMP);
        this.domeShader = new LinearGradient(0.0f, -1.0f, 0.0f, 0.1f, new int[]{Color.argb(110, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), Color.argb(24, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), 0}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
        RadialGradient centerFade = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{0, Color.argb(KotlinVersion.MAX_COMPONENT_VALUE, 0, 0, 0), Color.argb(KotlinVersion.MAX_COMPONENT_VALUE, 0, 0, 0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        SweepGradient sa = new SweepGradient(0.0f, 0.0f, new int[]{withA(a0, 200), 0, withA(a1, 200), 0, withA(a0, 200)}, new float[]{0.0f, 0.3f, 0.55f, 0.82f, 1.0f});
        SweepGradient sb = new SweepGradient(0.0f, 0.0f, new int[]{withA(a2, 180), 0, Color.argb(110, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), 0, withA(a2, 180)}, new float[]{0.0f, 0.28f, 0.52f, 0.78f, 1.0f});
        this.swirlA = new ComposeShader(sa, centerFade, PorterDuff.Mode.DST_IN);
        this.swirlB = new ComposeShader(sb, centerFade, PorterDuff.Mode.DST_IN);
        for (Paint p : this.textPaints) {
            p.setTextSize(100.0f);
        }
        float mw = this.tFill.measureText("CANDY");
        float size = mw > 0.0f ? ((r * 1.22f) * 100.0f) / mw : 0.4f * r;
        for (Paint p2 : this.textPaints) {
            p2.setTextSize(size);
        }
        this.textW = r * 1.22f;
        this.tFill.setShader(new LinearGradient((-this.textW) / 2.0f, 0.0f, this.textW / 2.0f, 0.0f, new int[]{a0, -1, a1, a2}, new float[]{0.0f, 0.3f, 0.65f, 1.0f}, Shader.TileMode.CLAMP));
        this.tEdge.setStrokeWidth(this.d * 0.9f);
        this.tEdge.setColor(Color.argb(150, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE));
        this.shineShader = new LinearGradient(-1.0f, 0.0f, 1.0f, 0.0f, new int[]{0, Color.argb(200, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.tShine.setShader(this.shineShader);
    }

    private final void disc(Canvas c, Paint p, float ox, float oy, float rad) {
        c.save();
        c.translate(ox, oy);
        c.scale(rad, rad);
        c.drawCircle(0.0f, 0.0f, 1.0f, p);
        c.restore();
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        float tx;
        float ty;
        Intrinsics.checkNotNullParameter(c, "c");
        super.onDraw(c);
        int w = getWidth();
        int h = getHeight();
        if (w > 0 && h > 0) {
            long now = System.nanoTime();
            float dt = this.last == 0 ? 0.016f : RangesKt.coerceIn((now - this.last) / 1.0E9f, 0.0f, 0.05f);
            this.last = now;
            this.phase += dt;
            float energy = VoiceOrbView.INSTANCE.getSharedEnergy();
            float amp = VoiceOrbView.INSTANCE.getSharedAmp();
            float r = Math.min(w, h) * 0.5f;
            this.talk += ((this.speaking ? 1.0f : 0.0f) - this.talk) * Math.min(1.0f, dt * 6.0f);
            long key = ((long) ((int) r)) + (31 * ((((((long) this.theme.getAccent()) * 31) + ((long) this.theme.getAccent2())) * 31) + ((long) this.theme.getAccent3())));
            if (key != this.shaderKey) {
                this.shaderKey = key;
                build(r);
            }
            float sc = (((float) Math.sin(this.phase * 1.3f)) * 0.012f) + 0.965f + (amp * 0.02f);
            float drift = ((energy * 1.5f) + 1.0f) * 0.45f;
            float glowK = (energy * 0.45f) + 0.55f;
            c.save();
            c.translate(w / 2.0f, h / 2.0f);
            c.scale(sc, sc);
            this.fill.setShader(this.baseShader);
            this.fill.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
            float glowK2 = glowK;
            float r2 = r;
            disc(c, this.fill, 0.0f, 0.0f, r);
            int i = 0;
            while (i < 3) {
                float ph = (this.phase * drift * ((i * 0.35f) + 0.9f)) + (i * 2.094f);
                float r3 = r2;
                float ox = ((float) Math.cos(ph)) * r3 * 0.28f;
                float oy = ((float) Math.sin((1.31f * ph) + i)) * r3 * 0.26f;
                float br = r3 * ((((float) Math.sin((this.phase * 1.3f) + (i * 2.0f))) * 0.06f) + 0.7f);
                this.add.setShader(this.blob[i]);
                float glowK3 = glowK2;
                this.add.setAlpha(alphaInt(glowK3));
                disc(c, this.add, ox, oy, br);
                i++;
                r2 = r3;
                w = w;
                glowK2 = glowK3;
            }
            float glowK4 = glowK2;
            float r4 = r2;
            c.save();
            c.rotate(((this.phase * 20.0f) * (energy + 1.0f)) % 360.0f);
            this.add.setShader(this.swirlA);
            this.add.setAlpha(alphaInt((glowK4 * 0.45f) + 0.15f));
            disc(c, this.add, 0.0f, 0.0f, r4 * 0.98f);
            c.restore();
            c.save();
            c.rotate((((-this.phase) * 28.0f) * (energy + 1.0f)) % 360.0f);
            this.add.setShader(this.swirlB);
            this.add.setAlpha(alphaInt((glowK4 * 0.4f) + 0.1f));
            disc(c, this.add, 0.0f, 0.0f, r4 * 0.98f);
            c.restore();
            this.add.setShader(this.specShader);
            this.add.setAlpha(alphaInt((0.35f * amp) + 0.3f));
            disc(c, this.add, 0.0f, 0.0f, r4 * ((amp * 0.08f) + 0.52f));
            Paint.FontMetrics fm = this.tFill.getFontMetrics();
            float ty2 = ((-(fm.ascent + fm.descent)) / 2.0f) - ((0.05f * r4) * this.talk);
            float tx2 = (this.tFill.getTextSize() * 0.2f) / 2.0f;
            float pulseA = (((float) Math.sin(this.phase * 2.2f)) * 0.08f) + 0.92f;
            this.tGlow.setColor(withA(this.theme.getAccent2(), alphaInt(pulseA * 0.65f)));
            this.tGlow.setShadowLayer(this.d * ((14.0f * amp) + 10.0f), 0.0f, 0.0f, withA(this.theme.getAccent2(), 230));
            c.drawText("CANDY", tx2, ty2, this.tGlow);
            this.tGlow.setColor(withA(this.theme.getAccent(), alphaInt(pulseA * 0.55f)));
            this.tGlow.setShadowLayer(this.d * ((6.0f * amp) + 4.0f), 0.0f, 0.0f, withA(this.theme.getAccent(), 230));
            c.drawText("CANDY", tx2, ty2, this.tGlow);
            this.tFill.setAlpha(alphaInt(pulseA));
            c.drawText("CANDY", tx2, ty2, this.tFill);
            c.drawText("CANDY", tx2, ty2, this.tEdge);
            float sp = (this.phase % 4.2f) / 2.4f;
            if (sp < 1.0f) {
                this.m.setScale(this.textW * 0.3f, 1.0f);
                this.m.postTranslate(this.textW * ((1.5f * sp) - 0.75f), 0.0f);
                Shader shader = this.shineShader;
                if (shader != null) {
                    shader.setLocalMatrix(this.m);
                }
                c.drawText("CANDY", tx2, ty2, this.tShine);
            }
            if (this.talk > 0.02f) {
                float half = r4 * 0.62f;
                float yBase = 0.46f * r4;
                float px = -half;
                float py = yBase;
                int i2 = 0;
                while (true) {
                    tx = tx2;
                    ty = ty2;
                    float u = i2 / 26;
                    float x = (-half) + (half * 2.0f * u);
                    float win = 1.0f - (((u * 2.0f) - 1.0f) * ((u * 2.0f) - 1.0f));
                    long key2 = key;
                    float y = (((float) Math.sin((18.0f * u) + (this.phase * 10.0f))) * amp * r4 * 0.09f * win * this.talk) + yBase;
                    if (i2 > 0) {
                        int o = (i2 - 1) * 4;
                        this.wave[o] = px;
                        this.wave[o + 1] = py;
                        this.wave[o + 2] = x;
                        this.wave[o + 3] = y;
                    }
                    px = x;
                    py = y;
                    if (i2 == 26) {
                        break;
                    }
                    i2++;
                    tx2 = tx;
                    ty2 = ty;
                    key = key2;
                }
                this.wavePaint.setStrokeWidth(this.d * 1.8f);
                this.wavePaint.setColor(withA(this.theme.getAccent(), alphaInt(this.talk * 0.9f)));
                c.drawLines(this.wave, 0, 26 * 4, this.wavePaint);
            } else {
                tx = tx2;
                ty = ty2;
            }
            this.fill.setShader(this.domeShader);
            this.fill.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
            c.save();
            c.scale(r4, r4);
            c.drawOval(-0.82f, -0.97f, 0.82f, 0.12f, this.fill);
            c.restore();
            this.fill.setShader(this.fresnelShader);
            this.fill.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
            disc(c, this.fill, 0.0f, 0.0f, r4);
            c.restore();
            if (energy > 0.15f || this.talk > 0.02f) {
                postInvalidateOnAnimation();
            } else {
                postInvalidateDelayed(33L);
            }
        }
    }
}
