package com.candy.assistant;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.View;
import java.util.Random;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SplashView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 W2\u00020\u0001:\u0001WB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J\u0018\u0010:\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\u000eH\u0002J\u0010\u0010=\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020\u000eH\u0002J\u0010\u0010?\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020\u000eH\u0002J\u0010\u0010@\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020\u000eH\u0002J\b\u0010A\u001a\u00020&H\u0002J(\u0010B\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u0012H\u0014J\u0010\u0010G\u001a\u00020\b2\u0006\u0010;\u001a\u00020HH\u0014J8\u0010I\u001a\u00020\b2\u0006\u0010;\u001a\u00020H2\u0006\u0010C\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020\u000eH\u0002J0\u0010M\u001a\u00020\b2\u0006\u0010;\u001a\u00020H2\u0006\u0010C\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020\u000eH\u0002J@\u0010N\u001a\u00020\b2\u0006\u0010;\u001a\u00020H2\u0006\u0010>\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020\u000eH\u0002J0\u0010T\u001a\u00020\b2\u0006\u0010;\u001a\u00020H2\u0006\u0010C\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020\u000eH\u0002J0\u0010U\u001a\u00020\b2\u0006\u0010;\u001a\u00020H2\u0006\u0010C\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020\u000eH\u0002J0\u0010V\u001a\u00020\b2\u0006\u0010;\u001a\u00020H2\u0006\u0010C\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020\u000eH\u0002R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/candy/assistant/SplashView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onFinished", "Lkotlin/Function0;", "", "getOnFinished", "()Lkotlin/jvm/functions/Function0;", "setOnFinished", "(Lkotlin/jvm/functions/Function0;)V", "density", "", "dp", "v", "cPink", "", "cPurple", "cBlue", "cCyan", "startMs", "", "finishPosted", "", "bmp", "Landroid/graphics/Bitmap;", "p", "Landroid/graphics/Paint;", "img", "stroke", "text", "rect", "Landroid/graphics/RectF;", "mtx", "Landroid/graphics/Matrix;", "heart", "Landroid/graphics/Path;", "vignette", "Landroid/graphics/Shader;", "bottomShade", "n", "hx", "", "hs", "hv", "ho", "hw", "hp", "hc", "", "fn", "fx", "fy", "fs", "fph", "fc", "a", "c", "f", "c01", "x", "easeOut", "easeInOut", "heartPath", "onSizeChanged", "w", "h", "ow", "oh", "onDraw", "Landroid/graphics/Canvas;", "drawArt", "k", "sec", "master", "drawRisingHearts", "drawNeonHeart", "y", "size", "color", "alpha", "strokeScale", "drawTitle", "drawLoadingLine", "drawBar", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class SplashView extends View {
    public static final long DURATION_MS = 3200;
    private static final float FACE_X = 0.6f;
    private static final float FACE_Y = 0.385f;
    private static final float FADE_IN_MS = 450.0f;
    private static final float FADE_OUT_MS = 300.0f;
    private final Bitmap bmp;
    private Shader bottomShade;
    private final int cBlue;
    private final int cCyan;
    private final int cPink;
    private final int cPurple;
    private final float density;
    private final int[] fc;
    private boolean finishPosted;
    private final int fn;
    private final float[] fph;
    private final float[] fs;
    private final float[] fx;
    private final float[] fy;
    private final int[] hc;
    private final Path heart;
    private final float[] ho;
    private final float[] hp;
    private final float[] hs;
    private final float[] hv;
    private final float[] hw;
    private final float[] hx;
    private final Paint img;
    private final Matrix mtx;
    private final int n;
    private Function0<Unit> onFinished;
    private final Paint p;
    private final RectF rect;
    private long startMs;
    private final Paint stroke;
    private final Paint text;
    private Shader vignette;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashView(Context context) {
        super(context);
        Bitmap bitmapDecodeResource;
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = getResources().getDisplayMetrics().density;
        this.cPink = -41784;
        this.cPurple = -4953089;
        this.cBlue = -10835713;
        this.cCyan = -9443329;
        try {
            bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.candy_loading_bg);
        } catch (Throwable th) {
            bitmapDecodeResource = null;
        }
        this.bmp = bitmapDecodeResource;
        this.p = new Paint(1);
        this.img = new Paint(3);
        Paint $this$stroke_u24lambda_u240 = new Paint(1);
        $this$stroke_u24lambda_u240.setStyle(Paint.Style.STROKE);
        $this$stroke_u24lambda_u240.setStrokeCap(Paint.Cap.ROUND);
        $this$stroke_u24lambda_u240.setStrokeJoin(Paint.Join.ROUND);
        this.stroke = $this$stroke_u24lambda_u240;
        Paint $this$text_u24lambda_u241 = new Paint(1);
        $this$text_u24lambda_u241.setTextAlign(Paint.Align.CENTER);
        this.text = $this$text_u24lambda_u241;
        this.rect = new RectF();
        this.mtx = new Matrix();
        this.heart = heartPath();
        this.n = 22;
        this.hx = new float[this.n];
        this.hs = new float[this.n];
        this.hv = new float[this.n];
        this.ho = new float[this.n];
        this.hw = new float[this.n];
        this.hp = new float[this.n];
        this.hc = new int[this.n];
        this.fn = 7;
        this.fx = new float[this.fn];
        this.fy = new float[this.fn];
        this.fs = new float[this.fn];
        this.fph = new float[this.fn];
        this.fc = new int[this.fn];
        int[] cols = {this.cPink, this.cPurple, this.cBlue, this.cCyan, this.cPink};
        Random r = new Random(7L);
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            this.hx[i2] = (r.nextFloat() * 0.88f) + 0.06f;
            this.hs[i2] = (r.nextFloat() * 15.0f) + 7.0f;
            this.hv[i2] = (r.nextFloat() * 0.12f) + 0.1f;
            this.ho[i2] = (i2 / this.n) + (r.nextFloat() * 0.04f);
            this.hw[i2] = (r.nextFloat() * 14.0f) + 6.0f;
            this.hp[i2] = r.nextFloat() * 6.28f;
            this.hc[i2] = cols[r.nextInt(cols.length)];
        }
        int i3 = this.fn;
        for (int i4 = 0; i4 < i3; i4++) {
            float ang = r.nextFloat() * 6.28f;
            float rad = (r.nextFloat() * 0.13f) + 0.05f;
            this.fx[i4] = (((float) Math.cos(ang)) * rad) + FACE_X;
            this.fy[i4] = (((float) Math.sin(ang)) * rad * 0.8f) + FACE_Y;
            this.fs[i4] = (r.nextFloat() * 4.5f) + 3.5f;
            this.fph[i4] = r.nextFloat() * 6.28f;
            this.fc[i4] = cols[r.nextInt(cols.length)];
        }
    }

    public final Function0<Unit> getOnFinished() {
        return this.onFinished;
    }

    public final void setOnFinished(Function0<Unit> function0) {
        this.onFinished = function0;
    }

    private final float dp(float v) {
        return this.density * v;
    }

    private final int a(int c, float f) {
        return Color.argb(RangesKt.coerceIn((int) (255.0f * f), 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(c), Color.green(c), Color.blue(c));
    }

    private final float c01(float x) {
        return RangesKt.coerceIn(x, 0.0f, 1.0f);
    }

    private final float easeOut(float x) {
        float t = 1.0f - c01(x);
        return 1.0f - ((t * t) * t);
    }

    private final float easeInOut(float x) {
        float v = c01(x);
        return v * v * (3.0f - (2.0f * v));
    }

    private final Path heartPath() {
        Path h = new Path();
        h.moveTo(0.0f, 0.42f);
        h.cubicTo(-0.62f, -0.02f, -0.52f, -0.62f, -0.24f, -0.52f);
        h.cubicTo(-0.1f, -0.48f, -0.02f, -0.38f, 0.0f, -0.28f);
        h.cubicTo(0.02f, -0.38f, 0.1f, -0.48f, 0.24f, -0.52f);
        h.cubicTo(0.52f, -0.62f, 0.62f, -0.02f, 0.0f, 0.42f);
        h.close();
        return h;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int ow, int oh) {
        super.onSizeChanged(w, h, ow, oh);
        this.vignette = new RadialGradient(w / 2.0f, 0.42f * h, 0.75f * h, new int[]{0, 0, a(-16645096, 0.55f)}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
        this.bottomShade = new LinearGradient(0.0f, h * 0.66f, 0.0f, h, new int[]{0, a(-16645096, 0.55f), a(-16645096, 0.88f)}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (this.startMs == 0) {
            this.startMs = SystemClock.uptimeMillis();
        }
        long el = SystemClock.uptimeMillis() - this.startMs;
        float sec = el / 1000.0f;
        float w = getWidth();
        float h = getHeight();
        float fadeIn = easeInOut(el / FADE_IN_MS);
        float fadeOut = 1.0f - easeInOut((el - 2900.0f) / FADE_OUT_MS);
        float master = fadeIn * fadeOut;
        c.drawColor(-16645096);
        drawArt(c, w, h, el / 3200.0f, sec, master);
        this.p.setShader(this.vignette);
        this.p.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        c.drawRect(0.0f, 0.0f, w, h, this.p);
        this.p.setShader(this.bottomShade);
        c.drawRect(0.0f, 0.0f, w, h, this.p);
        this.p.setShader(null);
        drawRisingHearts(c, w, h, sec, master);
        drawTitle(c, w, h, sec, master);
        drawLoadingLine(c, w, h, sec, master);
        drawBar(c, w, h, sec, master);
        if (el >= DURATION_MS) {
            if (!this.finishPosted) {
                this.finishPosted = true;
                post(new Runnable() { // from class: com.candy.assistant.SplashView$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SplashView.onDraw$lambda$2(SplashView.this);
                    }
                });
                return;
            }
            return;
        }
        postInvalidateOnAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDraw$lambda$2(SplashView this$0) {
        Function0<Unit> function0 = this$0.onFinished;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void drawArt(Canvas c, float w, float h, float k, float sec, float master) {
        Bitmap b = this.bmp;
        if (b == null) {
            return;
        }
        float iw = b.getWidth();
        float ih = b.getHeight();
        float cover = Math.max(w / iw, h / ih);
        float zoom = cover * ((0.07f * k) + 1.04f);
        float dw = iw * zoom;
        float dh = ih * zoom;
        float driftX = (w - dw) * ((((float) Math.sin(sec * 0.8f)) * 0.12f) + 0.5f);
        float top = (h - dh) * 0.18f;
        c.save();
        this.mtx.reset();
        this.mtx.postScale(zoom, zoom);
        this.mtx.postTranslate(driftX, top);
        c.concat(this.mtx);
        this.img.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        c.drawBitmap(b, 0.0f, 0.0f, this.img);
        int i = this.fn;
        int i2 = 0;
        while (i2 < i) {
            float pulse = (((float) Math.sin((2.6f * sec) + this.fph[i2])) * 0.5f) + 0.5f;
            float s = ((this.fs[i2] * ((pulse * 0.5f) + 0.8f)) * this.density) / zoom;
            drawNeonHeart(c, this.fx[i2] * iw, this.fy[i2] * ih, s * 2.4f, this.fc[i2], ((0.65f * pulse) + 0.25f) * master, 1.0f / zoom);
            i2++;
            i = i;
            top = top;
            driftX = driftX;
        }
        c.restore();
    }

    private final void drawRisingHearts(Canvas c, float w, float h, float sec, float master) {
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            float prog = ((this.hv[i2] * sec) + this.ho[i2]) % 1.0f;
            float y = h * (1.04f - (1.12f * prog));
            float x = (this.hx[i2] * w) + (((float) Math.sin((1.6f * sec) + this.hp[i2])) * dp(this.hw[i2]));
            float al = easeOut(prog / 0.12f) * (1.0f - easeInOut((prog - 0.72f) / 0.28f)) * master;
            if (al > 0.01f) {
                float s = dp(this.hs[i2]) * ((((float) Math.sin((3.0f * sec) + this.hp[i2])) * 0.25f) + 0.85f);
                drawNeonHeart(c, x, y, s, this.hc[i2], al * 0.95f, 1.0f);
            }
        }
    }

    private final void drawNeonHeart(Canvas c, float x, float y, float size, int color, float alpha, float strokeScale) {
        c.save();
        c.translate(x, y);
        c.scale(size, size);
        this.p.setStyle(Paint.Style.FILL);
        this.p.setShader(null);
        this.p.setColor(a(color, 0.12f * alpha));
        c.drawPath(this.heart, this.p);
        float unit = 1.0f / size;
        this.stroke.setShader(null);
        this.stroke.setColor(a(color, 0.22f * alpha));
        this.stroke.setStrokeWidth(dp(5.0f) * unit * strokeScale);
        c.drawPath(this.heart, this.stroke);
        this.stroke.setColor(a(color, 0.45f * alpha));
        this.stroke.setStrokeWidth(dp(2.8f) * unit * strokeScale);
        c.drawPath(this.heart, this.stroke);
        this.stroke.setColor(a(-1, 0.95f * alpha));
        this.stroke.setStrokeWidth(dp(1.1f) * unit * strokeScale);
        c.drawPath(this.heart, this.stroke);
        c.restore();
    }

    private final void drawTitle(Canvas c, float w, float h, float sec, float master) {
        float k = easeOut((sec - 0.15f) / 0.7f);
        if (k <= 0.0f) {
            return;
        }
        float ty = (0.8f * h) + ((1.0f - k) * dp(16.0f));
        this.text.setTypeface(Typeface.create("sans-serif", 1));
        this.text.setTextSize(0.135f * w);
        this.text.setLetterSpacing(0.22f);
        this.text.setColor(-1);
        this.text.setShadowLayer(dp(22.0f), 0.0f, 0.0f, a(this.cBlue, 0.95f * k * master));
        this.text.setAlpha((int) (KotlinVersion.MAX_COMPONENT_VALUE * k * master));
        c.drawText("CANDY", (w / 2.0f) + ((this.text.getLetterSpacing() * this.text.getTextSize()) / 2.0f), ty, this.text);
        this.text.setShadowLayer(dp(8.0f), 0.0f, 0.0f, a(this.cPurple, 0.9f * k * master));
        c.drawText("CANDY", (w / 2.0f) + ((this.text.getLetterSpacing() * this.text.getTextSize()) / 2.0f), ty, this.text);
        this.text.clearShadowLayer();
    }

    private final void drawLoadingLine(Canvas c, float w, float h, float sec, float master) {
        float k = easeOut((sec - 0.45f) / FACE_X);
        if (k <= 0.0f) {
            return;
        }
        float y = h * 0.85f;
        this.text.setTypeface(Typeface.create("sans-serif-medium", 0));
        this.text.setTextSize(0.036f * w);
        this.text.setLetterSpacing(0.04f);
        this.text.setColor(-1);
        this.text.setAlpha((int) (225 * k * master));
        this.text.setShadowLayer(dp(6.0f), 0.0f, 0.0f, a(this.cBlue, 0.8f * k * master));
        float tw = this.text.measureText("Ek second... load ho raha hai");
        float heartSz = this.text.getTextSize() * 1.05f;
        float total = tw + (1.5f * heartSz);
        float x0 = (w / 2.0f) - (total / 2.0f);
        c.save();
        c.translate(x0 + (tw / 2.0f), y);
        c.drawText("Ek second... load ho raha hai", 0.0f, 0.0f, this.text);
        c.restore();
        this.text.clearShadowLayer();
        float beat = (((float) Math.sin(sec * 6.0f)) * 0.14f) + 1.0f;
        drawNeonHeart(c, x0 + tw + (0.95f * heartSz), y - (this.text.getTextSize() * 0.32f), heartSz * beat, this.cPink, k * master, 1.0f);
    }

    private final void drawBar(Canvas c, float w, float h, float sec, float master) {
        float k = easeOut((sec - FACE_X) / 0.5f);
        if (k <= 0.0f) {
            return;
        }
        float bw = 0.42f * w;
        float bh = dp(4.0f);
        float x0 = (w / 2.0f) - (bw / 2.0f);
        float y = 0.885f * h;
        this.p.setStyle(Paint.Style.FILL);
        this.p.setShader(null);
        this.p.setColor(-1);
        this.p.setAlpha((int) (34 * k * master));
        this.rect.set(x0, y, x0 + bw, y + bh);
        c.drawRoundRect(this.rect, bh, bh, this.p);
        float seg = 0.34f * bw;
        float ping = 0.5f - (((float) Math.cos((3.1415927f * sec) * 1.1f)) * 0.5f);
        float sx = ((bw - seg) * ping) + x0;
        this.p.setShader(new LinearGradient(sx, 0.0f, sx + seg, 0.0f, new int[]{this.cBlue, this.cPurple, this.cPink}, (float[]) null, Shader.TileMode.CLAMP));
        this.p.setAlpha((int) (KotlinVersion.MAX_COMPONENT_VALUE * k * master));
        this.rect.set(sx, y, sx + seg, y + bh);
        this.p.setShadowLayer(dp(8.0f), 0.0f, 0.0f, a(this.cPurple, 0.9f * k * master));
        c.drawRoundRect(this.rect, bh, bh, this.p);
        this.p.clearShadowLayer();
        this.p.setShader(null);
    }
}
