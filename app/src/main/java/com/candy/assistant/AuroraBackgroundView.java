package com.candy.assistant;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.net.Uri;
import android.view.View;
import java.io.InputStream;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AuroraBackgroundView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001dJ\u000e\u0010:\u001a\u00020 2\u0006\u0010;\u001a\u00020\tJ\u0010\u0010<\u001a\u00020 2\b\u0010=\u001a\u0004\u0018\u00010>J(\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u00020.2\u0006\u0010A\u001a\u00020.2\u0006\u0010B\u001a\u00020.2\u0006\u0010C\u001a\u00020.H\u0014J\b\u0010D\u001a\u00020 H\u0002J\b\u0010E\u001a\u00020 H\u0014J\b\u0010F\u001a\u00020 H\u0014J\u0010\u0010G\u001a\u00020 2\u0006\u0010H\u001a\u00020.H\u0014J\u0010\u0010I\u001a\u00020 2\u0006\u0010J\u001a\u00020KH\u0014J \u0010L\u001a\u00020 2\u0006\u0010J\u001a\u00020K2\u0006\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u0007H\u0002J(\u0010M\u001a\u00020 2\u0006\u0010J\u001a\u00020K2\u0006\u0010N\u001a\u00020.2\u0006\u0010O\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020.X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/candy/assistant/AuroraBackgroundView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "d", "", "theme", "Lcom/candy/assistant/CandyTheme;", "customImage", "Landroid/graphics/Bitmap;", "imagePaint", "Landroid/graphics/Paint;", "imageShade", "bg", "bgClay", "blobs", "", "[Landroid/graphics/Paint;", "pastel", "pastelR", "dot", "galaxyPaint", "blobR", "t", "last", "", "running", "", "galaxyMode", "setGalaxyMode", "", "enabled", "levelSource", "Lkotlin/Function0;", "getLevelSource", "()Lkotlin/jvm/functions/Function0;", "setLevelSource", "(Lkotlin/jvm/functions/Function0;)V", "holoFill", "holoRim", "voiceGlow", "floorGlow", "glowLevel", "holoVer", "", "nb", "bx", "", "by", "bsp", "brad", "n", "px", "py", "sp", "sz", "setTheme", "th", "setCustomImage", "uri", "Landroid/net/Uri;", "onSizeChanged", "w", "h", "ow", "oh", "rebuild", "onAttachedToWindow", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "onDraw", "c", "Landroid/graphics/Canvas;", "drawHolo", "drawBlob", "i", "x", "y", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AuroraBackgroundView extends View {
    private final Paint bg;
    private final Paint bgClay;
    private float blobR;
    private final Paint[] blobs;
    private final float[] brad;
    private final float[] bsp;
    private final float[] bx;
    private final float[] by;
    private Bitmap customImage;
    private final float d;
    private final Paint dot;
    private final Paint floorGlow;
    private boolean galaxyMode;
    private final Paint galaxyPaint;
    private float glowLevel;
    private final Paint holoFill;
    private final Paint holoRim;
    private int holoVer;
    private final Paint imagePaint;
    private final Paint imageShade;
    private long last;
    private Function0<Float> levelSource;
    private final int n;
    private final int nb;
    private final Paint[] pastel;
    private float pastelR;
    private final float[] px;
    private final float[] py;
    private boolean running;
    private final float[] sp;
    private final float[] sz;
    private float t;
    private CandyTheme theme;
    private final Paint voiceGlow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuroraBackgroundView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = getResources().getDisplayMetrics().density;
        this.theme = CandyThemes.INSTANCE.getAurora();
        this.imagePaint = new Paint(3);
        Paint $this$imageShade_u24lambda_u240 = new Paint(1);
        $this$imageShade_u24lambda_u240.setColor(Color.argb(72, 0, 0, 0));
        this.imageShade = $this$imageShade_u24lambda_u240;
        this.bg = new Paint();
        this.bgClay = new Paint();
        Paint[] paintArr = new Paint[3];
        for (int i = 0; i < 3; i++) {
            paintArr[i] = new Paint(1);
        }
        this.blobs = paintArr;
        Paint[] paintArr2 = new Paint[3];
        for (int i2 = 0; i2 < 3; i2++) {
            paintArr2[i2] = new Paint(1);
        }
        this.pastel = paintArr2;
        this.pastelR = 1.0f;
        this.dot = new Paint(1);
        this.galaxyPaint = new Paint(1);
        this.blobR = 1.0f;
        this.holoFill = new Paint(1);
        Paint $this$holoRim_u24lambda_u241 = new Paint(1);
        $this$holoRim_u24lambda_u241.setStyle(Paint.Style.STROKE);
        this.holoRim = $this$holoRim_u24lambda_u241;
        this.voiceGlow = new Paint(1);
        this.floorGlow = new Paint(1);
        this.holoVer = -1;
        this.nb = 7;
        int i3 = this.nb;
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr[i4] = Random.INSTANCE.nextFloat();
        }
        this.bx = fArr;
        int i5 = this.nb;
        float[] fArr2 = new float[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            fArr2[i6] = Random.INSTANCE.nextFloat();
        }
        this.by = fArr2;
        int i7 = this.nb;
        float[] fArr3 = new float[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            fArr3[i8] = (Random.INSTANCE.nextFloat() * 0.016f) + 0.01f;
        }
        this.bsp = fArr3;
        int i9 = this.nb;
        float[] fArr4 = new float[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            fArr4[i10] = this.d * ((Random.INSTANCE.nextFloat() * 26.0f) + 12.0f);
        }
        this.brad = fArr4;
        this.n = 26;
        int i11 = this.n;
        float[] fArr5 = new float[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            fArr5[i12] = Random.INSTANCE.nextFloat();
        }
        this.px = fArr5;
        int i13 = this.n;
        float[] fArr6 = new float[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            fArr6[i14] = Random.INSTANCE.nextFloat();
        }
        this.py = fArr6;
        int i15 = this.n;
        float[] fArr7 = new float[i15];
        for (int i16 = 0; i16 < i15; i16++) {
            fArr7[i16] = (Random.INSTANCE.nextFloat() * 0.03f) + 0.012f;
        }
        this.sp = fArr7;
        int i17 = this.n;
        float[] fArr8 = new float[i17];
        for (int i18 = 0; i18 < i17; i18++) {
            fArr8[i18] = this.d * ((Random.INSTANCE.nextFloat() * 1.8f) + 0.8f);
        }
        this.sz = fArr8;
    }

    public final void setGalaxyMode(boolean enabled) {
        this.galaxyMode = enabled;
        invalidate();
    }

    public final Function0<Float> getLevelSource() {
        return this.levelSource;
    }

    public final void setLevelSource(Function0<Float> function0) {
        this.levelSource = function0;
    }

    public final void setTheme(CandyTheme th) {
        Intrinsics.checkNotNullParameter(th, "th");
        this.theme = th;
        rebuild();
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[Catch: all -> 0x0072, LOOP:0: B:17:0x0034->B:19:0x0041, LOOP_END, TryCatch #0 {all -> 0x0072, blocks: (B:5:0x0007, B:7:0x001e, B:9:0x0027, B:14:0x002e, B:15:0x0031, B:17:0x0034, B:19:0x0041, B:20:0x0044, B:22:0x005b, B:24:0x0065, B:29:0x006c, B:30:0x006f, B:23:0x005d, B:27:0x006a, B:8:0x0020, B:12:0x002c), top: B:53:0x0007, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005b A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #0 {all -> 0x0072, blocks: (B:5:0x0007, B:7:0x001e, B:9:0x0027, B:14:0x002e, B:15:0x0031, B:17:0x0034, B:19:0x0041, B:20:0x0044, B:22:0x005b, B:24:0x0065, B:29:0x006c, B:30:0x006f, B:23:0x005d, B:27:0x006a, B:8:0x0020, B:12:0x002c), top: B:53:0x0007, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    public final void setCustomImage(Uri uri) {
        Bitmap bitmapDecodeStream;
        int sample;
        BitmapFactory.Options opts;
        InputStream inputStreamOpenInputStream;
        InputStream inputStream;
        if (uri == null) {
            bitmapDecodeStream = null;
        } else {
            try {
                BitmapFactory.Options bounds = new BitmapFactory.Options();
                bounds.inJustDecodeBounds = true;
                InputStream inputStreamOpenInputStream2 = getContext().getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream2 != null) {
                    InputStream inputStream2 = inputStreamOpenInputStream2;
                    try {
                        InputStream it = inputStream2;
                        BitmapFactory.decodeStream(it, null, bounds);
                        CloseableKt.closeFinally(inputStream2, null);
                        sample = 1;
                        while (Math.max(bounds.outWidth, bounds.outHeight) / sample > 2560) {
                            sample *= 2;
                        }
                        opts = new BitmapFactory.Options();
                        opts.inSampleSize = sample;
                        inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream != null) {
                            inputStream = inputStreamOpenInputStream;
                            try {
                                InputStream it2 = inputStream;
                                bitmapDecodeStream = BitmapFactory.decodeStream(it2, null, opts);
                                CloseableKt.closeFinally(inputStream, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(inputStream, th);
                                    throw th2;
                                }
                            }
                        } else {
                            bitmapDecodeStream = null;
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(inputStream2, th3);
                            throw th4;
                        }
                    }
                } else {
                    sample = 1;
                    while (Math.max(bounds.outWidth, bounds.outHeight) / sample > 2560) {
                        sample *= 2;
                    }
                    opts = new BitmapFactory.Options();
                    opts.inSampleSize = sample;
                    inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        inputStream = inputStreamOpenInputStream;
                        InputStream it3 = inputStream;
                        bitmapDecodeStream = BitmapFactory.decodeStream(it3, null, opts);
                        CloseableKt.closeFinally(inputStream, null);
                    } else {
                        bitmapDecodeStream = null;
                    }
                }
            } catch (Throwable th5) {
                bitmapDecodeStream = null;
            }
        }
        Bitmap decoded = bitmapDecodeStream;
        Bitmap it4 = this.customImage;
        if (it4 != null) {
            Bitmap bitmap = (it4 == decoded || it4.isRecycled()) ? false : true ? it4 : null;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.customImage = decoded;
        this.imageShade.setColor(this.theme.isLight() ? Color.argb(38, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE) : Color.argb(86, 0, 0, 0));
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int ow, int oh) {
        super.onSizeChanged(w, h, ow, oh);
        rebuild();
    }

    private final void rebuild() {
        int i;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        this.bg.setShader(new LinearGradient(0.0f, 0.0f, getWidth() * 0.6f, getHeight(), this.theme.getBgTop(), this.theme.getBgBottom(), Shader.TileMode.CLAMP));
        this.bgClay.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getHeight(), this.theme.getBgTop(), this.theme.getBgBottom(), Shader.TileMode.CLAMP));
        this.blobR = Math.max(getWidth(), getHeight()) * 0.55f;
        this.pastelR = Math.max(getWidth(), getHeight()) * 0.42f;
        int[] pc = {Color.rgb(247, 201, 221), Color.rgb(191, 227, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(211, 200, KotlinVersion.MAX_COMPONENT_VALUE)};
        int[] pa = {150, 165, 150};
        int i2 = 0;
        while (true) {
            if (i2 >= 3) {
                break;
            }
            this.pastel[i2].setShader(new RadialGradient(0.0f, 0.0f, this.pastelR, Color.argb(pa[i2], Color.red(pc[i2]), Color.green(pc[i2]), Color.blue(pc[i2])), 0, Shader.TileMode.CLAMP));
            i2++;
        }
        float l = this.theme.getLight();
        int[] cols = {this.theme.getAccent2(), this.theme.getAccent(), this.theme.getAccent3()};
        float f = 12;
        int[] alphas = {RangesKt.coerceAtMost((int) ((46 + (14 * l)) * 1.7f), KotlinVersion.MAX_COMPONENT_VALUE), RangesKt.coerceAtMost((int) ((34 + (f * l)) * 1.7f), KotlinVersion.MAX_COMPONENT_VALUE), RangesKt.coerceAtMost((int) ((28 + (f * l)) * 1.7f), KotlinVersion.MAX_COMPONENT_VALUE)};
        float gr = Math.max(getWidth(), getHeight()) * 0.4f;
        this.voiceGlow.setShader(new RadialGradient(0.0f, 0.0f, gr, new int[]{Color.argb(210, Color.red(this.theme.getAccent3()), Color.green(this.theme.getAccent3()), Color.blue(this.theme.getAccent3())), Color.argb(70, Color.red(this.theme.getAccent2()), Color.green(this.theme.getAccent2()), Color.blue(this.theme.getAccent2())), 0}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP));
        this.floorGlow.setShader(new RadialGradient(0.0f, 0.0f, getWidth() * 0.55f, Color.argb(this.theme.isLight() ? 60 : 84, Color.red(this.theme.getAccent()), Color.green(this.theme.getAccent()), Color.blue(this.theme.getAccent())), 0, Shader.TileMode.CLAMP));
        int i3 = 0;
        for (i = 3; i3 < i; i = 3) {
            int c = cols[i3];
            this.blobs[i3].setShader(new RadialGradient(0.0f, 0.0f, this.blobR, Color.argb(alphas[i3], Color.red(c), Color.green(c), Color.blue(c)), 0, Shader.TileMode.CLAMP));
            i3++;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.running = true;
        invalidate();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.running = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        this.running = visibility == 0;
        if (this.running) {
            this.last = 0L;
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        long now = System.nanoTime();
        float dt = this.last == 0 ? 0.033f : RangesKt.coerceIn((now - this.last) / 1.0E9f, 0.0f, 0.1f);
        this.last = now;
        this.t += 0.12f * dt;
        float w = getWidth();
        float h = getHeight();
        Bitmap custom = this.customImage;
        if (custom != null && !custom.isRecycled() && w > 0.0f && h > 0.0f) {
            float scale = Math.max(w / custom.getWidth(), h / custom.getHeight());
            float dw = custom.getWidth() * scale;
            float dh = custom.getHeight() * scale;
            RectF dst = new RectF((w - dw) / 2.0f, (h - dh) / 2.0f, (w + dw) / 2.0f, (h + dh) / 2.0f);
            c.drawBitmap(custom, (Rect) null, dst, this.imagePaint);
            this.imageShade.setColor(this.theme.isLight() ? Color.argb(38, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE) : Color.argb(86, 0, 0, 0));
            c.drawRect(0.0f, 0.0f, w, h, this.imageShade);
            float f = 1.0f;
            drawBlob(c, 0, ((((float) Math.sin(this.t * 1.0f)) * 0.15f) + 0.2f) * w, ((((float) Math.cos(this.t * 1.3f)) * 0.08f) + 0.18f) * h);
            drawBlob(c, 1, ((((float) Math.sin((this.t * 0.8f) + 2.0f)) * 0.1f) + 0.85f) * w, ((((float) Math.sin(this.t * 0.9f)) * 0.1f) + 0.5f) * h);
            drawBlob(c, 2, ((((float) Math.cos(this.t * 0.7f)) * 0.2f) + 0.3f) * w, ((((float) Math.sin(this.t)) * 0.05f) + 0.92f) * h);
            int pc = this.theme.isLight() ? this.theme.getAccent2() : -1;
            int i = 0;
            int i2 = this.n;
            while (i < i2) {
                float x = (this.px[i] + (((float) Math.sin((this.t * 3.0f * this.sp[i] * 20.0f) + i)) * 0.02f)) * w;
                float y = (f - ((this.py[i] + ((this.t * this.sp[i]) * 4.0f)) % f)) * h;
                int i3 = i;
                float tw = (((float) Math.sin((this.t * 18.0f) + (i * 1.7f))) * 0.5f) + 0.5f;
                this.dot.setColor(Color.argb((int) (26 + (70 * tw)), Color.red(pc), Color.green(pc), Color.blue(pc)));
                c.drawCircle(x, y, this.sz[i3], this.dot);
                i = i3 + 1;
                i2 = i2;
                f = 1.0f;
            }
            if (this.running) {
                postInvalidateDelayed(33L);
                return;
            }
            return;
        }
        if (this.holoVer != CandyStyle.INSTANCE.getVersion()) {
            this.holoVer = CandyStyle.INSTANCE.getVersion();
            rebuild();
        }
        drawHolo(c, w, h);
        if (!this.running || !CandyStyle.INSTANCE.getHoloFx()) {
            return;
        }
        postInvalidateDelayed(40L);
    }

    private final void drawHolo(Canvas c, float w, float h) {
        float f;
        float f2;
        float fCoerceIn;
        c.drawRect(0.0f, 0.0f, w, h, this.bg);
        drawBlob(c, 0, ((((float) Math.sin(this.t * 1.0f)) * 0.12f) + 0.2f) * w, ((((float) Math.cos(this.t * 1.3f)) * 0.06f) + 0.16f) * h);
        drawBlob(c, 1, ((((float) Math.sin((this.t * 0.8f) + 2.0f)) * 0.08f) + 0.88f) * w, h * ((((float) Math.sin(this.t * 0.9f)) * 0.08f) + 0.48f));
        drawBlob(c, 2, ((((float) Math.cos(this.t * 0.7f)) * 0.16f) + 0.3f) * w, ((((float) Math.sin(this.t)) * 0.04f) + 0.9f) * h);
        c.save();
        float f3 = 0.5f;
        c.translate(w * 0.5f, h * 0.9f);
        c.scale(1.0f, 0.38f);
        c.drawCircle(0.0f, 0.0f, 0.55f * w, this.floorGlow);
        c.restore();
        if (CandyStyle.INSTANCE.getHoloFx()) {
            int rimC = this.theme.isLight() ? this.theme.getAccent2() : -1;
            int i = 0;
            int i2 = this.nb;
            while (true) {
                f = 4.0f;
                f2 = 20.0f;
                if (i >= i2) {
                    break;
                }
                float x = (this.bx[i] + (((float) Math.sin((this.t * 2.2f * this.bsp[i] * 20.0f) + (i * 1.9f))) * 0.03f)) * w;
                float y = (1.0f - ((this.by[i] + ((this.t * this.bsp[i]) * 4.0f)) % 1.0f)) * h;
                float r = this.brad[i];
                this.holoFill.setColor(Color.argb(this.theme.isLight() ? 26 : 18, Color.red(this.theme.getAccent()), Color.green(this.theme.getAccent()), Color.blue(this.theme.getAccent())));
                c.drawCircle(x, y, r, this.holoFill);
                this.holoRim.setStrokeWidth(this.d * 1.1f);
                this.holoRim.setColor(Color.argb(this.theme.isLight() ? 120 : 96, Color.red(rimC), Color.green(rimC), Color.blue(rimC)));
                c.drawCircle(x, y, r, this.holoRim);
                this.holoFill.setColor(Color.argb(this.theme.isLight() ? 150 : 120, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE));
                c.drawCircle(x - (r * 0.38f), y - (r * 0.38f), 0.14f * r, this.holoFill);
                i++;
            }
            int[] sc = {this.theme.getAccent(), this.theme.getAccent2(), this.theme.getAccent3()};
            int i3 = 0;
            int i4 = this.n;
            while (i3 < i4) {
                float x2 = (this.px[i3] + (((float) Math.sin((this.t * 3.0f * this.sp[i3] * f2) + i3)) * 0.02f)) * w;
                float y2 = (1.0f - ((this.py[i3] + ((this.t * this.sp[i3]) * f)) % 1.0f)) * h;
                float tw = (((float) Math.sin((this.t * 18.0f) + (i3 * 1.7f))) * f3) + f3;
                int col = sc[i3 % 3];
                this.dot.setColor(Color.argb((int) (40 + (110 * tw)), Color.red(col), Color.green(col), Color.blue(col)));
                c.drawCircle(x2, y2, this.sz[i3], this.dot);
                i3++;
                f3 = 0.5f;
                f = 4.0f;
                f2 = 20.0f;
            }
            try {
                Function0<Float> function0 = this.levelSource;
                fCoerceIn = RangesKt.coerceIn(function0 != null ? function0.invoke().floatValue() : 0.0f, 0.0f, 1.0f);
            } catch (Throwable th) {
                fCoerceIn = 0.0f;
            }
            float lv = fCoerceIn;
            this.glowLevel += (lv - this.glowLevel) * 0.25f;
            if (this.glowLevel > 0.02f) {
                this.voiceGlow.setAlpha((int) (RangesKt.coerceAtMost(this.glowLevel * 1.5f, 1.0f) * 255.0f));
                c.save();
                c.translate(0.5f * w, h - (this.d * 54.0f));
                c.drawCircle(0.0f, 0.0f, Math.max(w, h) * 0.4f, this.voiceGlow);
                c.restore();
            }
        }
    }

    private final void drawBlob(Canvas c, int i, float x, float y) {
        c.save();
        c.translate(x, y);
        c.drawCircle(0.0f, 0.0f, this.blobR, this.blobs[i]);
        c.restore();
    }
}
