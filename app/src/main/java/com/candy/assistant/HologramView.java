package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.view.View;
import java.util.Arrays;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: HologramView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010g\u001a\u00020hH\u0002J@\u0010i\u001a\u00020h2\u0006\u0010j\u001a\u00020k2\u0006\u0010l\u001a\u00020\u00142\u0006\u0010m\u001a\u00020\u00142\u0006\u0010n\u001a\u00020\u00142\u0006\u0010o\u001a\u00020B2\u0006\u0010p\u001a\u00020B2\u0006\u0010q\u001a\u00020BH\u0002J(\u0010r\u001a\u00020h2\u0006\u0010s\u001a\u00020B2\u0006\u0010t\u001a\u00020B2\u0006\u0010u\u001a\u00020B2\u0006\u0010v\u001a\u00020BH\u0014J\b\u0010w\u001a\u00020hH\u0014J\b\u0010x\u001a\u00020hH\u0014J\u0010\u0010y\u001a\u00020h2\u0006\u0010z\u001a\u00020BH\u0014J \u0010{\u001a\u00020\u00142\u0006\u0010|\u001a\u00020\u00142\u0006\u0010}\u001a\u00020\u00142\u0006\u0010~\u001a\u00020\u0014H\u0002J\u0010\u0010\u007f\u001a\u00020h2\u0006\u0010j\u001a\u00020kH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001a\u0010$\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u000bR\u001a\u0010'\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\t\"\u0004\b)\u0010\u000bR\u001a\u0010*\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\t\"\u0004\b,\u0010\u000bR\u000e\u0010-\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020=0?X\u0082\u0004¢\u0006\u0004\n\u0002\u0010@R\u000e\u0010A\u001a\u00020BX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010F\u001a\b\u0012\u0004\u0012\u00020=0?X\u0082\u0004¢\u0006\u0004\n\u0002\u0010@R\u000e\u0010G\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020BX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020XX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020XX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020[X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010e\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010f\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0080\u0001"}, d2 = {"Lcom/candy/assistant/HologramView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "active", "", "getActive", "()Z", "setActive", "(Z)V", "voiceState", "Lcom/candy/assistant/VoiceState;", "getVoiceState", "()Lcom/candy/assistant/VoiceState;", "setVoiceState", "(Lcom/candy/assistant/VoiceState;)V", "micLevelSource", "Lkotlin/Function0;", "", "getMicLevelSource", "()Lkotlin/jvm/functions/Function0;", "setMicLevelSource", "(Lkotlin/jvm/functions/Function0;)V", "speechLevelSource", "getSpeechLevelSource", "setSpeechLevelSource", "radiusFactor", "getRadiusFactor", "()F", "setRadiusFactor", "(F)V", "cornerDp", "getCornerDp", "setCornerDp", "showBackdrop", "getShowBackdrop", "setShowBackdrop", "onLight", "getOnLight", "setOnLight", "showBubble", "getShowBubble", "setShowBubble", "d", "time", "angle", "ringAngle", "last", "", "running", "level", "amp", "pBase", "pGain", "pRot", "pWave", "pRing", "pScale", "col", "", "palette", "", "[[F", "n", "", "px", "py", "pz", "groups", "counts", "", "starN", "starX", "starY", "starP", "starS", "ringR", "ringT1", "ringT2", "bg", "Landroid/graphics/Paint;", "edge", "pts", "fill", "ring", "clip", "Landroid/graphics/Path;", "ringPath", "rect", "Landroid/graphics/RectF;", "glassPaint", "rimPaint", "glassR", "glassLight", "shFresnel", "Landroid/graphics/Shader;", "shSheen", "shCaustic", "shRim", "shSpec", "shGlint", "buildGlass", "", "drawBubble", "c", "Landroid/graphics/Canvas;", "cx", "cy", "sc", "cr", "cg", "cb", "onSizeChanged", "w", "h", "ow", "oh", "onAttachedToWindow", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "approach", "cur", "to", "k", "onDraw", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class HologramView extends View {
    private boolean active;
    private float amp;
    private float angle;
    private final Paint bg;
    private final Path clip;
    private final float[] col;
    private float cornerDp;
    private final int[] counts;
    private final float d;
    private final Paint edge;
    private final Paint fill;
    private boolean glassLight;
    private final Paint glassPaint;
    private float glassR;
    private final float[][] groups;
    private long last;
    private float level;
    private Function0<Float> micLevelSource;
    private final int n;
    private boolean onLight;
    private float pBase;
    private float pGain;
    private float pRing;
    private float pRot;
    private float pScale;
    private float pWave;
    private final float[][] palette;
    private final Paint pts;
    private final float[] px;
    private final float[] py;
    private final float[] pz;
    private float radiusFactor;
    private final RectF rect;
    private final Paint rimPaint;
    private final Paint ring;
    private float ringAngle;
    private final Path ringPath;
    private final float[] ringR;
    private final float[] ringT1;
    private final float[] ringT2;
    private boolean running;
    private Shader shCaustic;
    private Shader shFresnel;
    private Shader shGlint;
    private Shader shRim;
    private Shader shSheen;
    private Shader shSpec;
    private boolean showBackdrop;
    private boolean showBubble;
    private Function0<Float> speechLevelSource;
    private final int starN;
    private final float[] starP;
    private final float[] starS;
    private final float[] starX;
    private final float[] starY;
    private float time;
    private VoiceState voiceState;

    /* JADX INFO: compiled from: HologramView.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VoiceState.values().length];
            try {
                iArr[VoiceState.LISTENING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[VoiceState.SPEAKING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[VoiceState.THINKING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HologramView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.voiceState = VoiceState.IDLE;
        this.radiusFactor = 0.3f;
        this.cornerDp = 28.0f;
        this.showBackdrop = true;
        this.showBubble = true;
        this.d = getResources().getDisplayMetrics().density;
        this.amp = 0.18f;
        this.pBase = 0.18f;
        this.pRot = 0.2f;
        this.pWave = 1.0f;
        this.pRing = 1.0f;
        this.pScale = 1.0f;
        this.col = new float[]{110.0f, 225.0f, 235.0f};
        this.palette = new float[][]{new float[]{110.0f, 225.0f, 235.0f}, new float[]{235.0f, 240.0f, 247.0f}, new float[]{235.0f, 190.0f, 75.0f}, new float[]{170.0f, 135.0f, 255.0f}, new float[]{255.0f, 115.0f, 175.0f}};
        this.n = 900;
        this.px = new float[this.n];
        this.py = new float[this.n];
        this.pz = new float[this.n];
        float[][] fArr = new float[8][];
        for (int i = 0; i < 8; i++) {
            fArr[i] = new float[this.n * 2];
        }
        this.groups = fArr;
        this.counts = new int[8];
        this.starN = 90;
        this.starX = new float[this.starN];
        this.starY = new float[this.starN];
        this.starP = new float[this.starN];
        this.starS = new float[this.starN];
        this.ringR = new float[]{1.55f, 1.72f, 1.88f};
        this.ringT1 = new float[]{0.9f, 1.3f, 0.4f};
        this.ringT2 = new float[]{0.4f, -0.3f, 0.9f};
        Paint $this$bg_u24lambda_u240 = new Paint(1);
        $this$bg_u24lambda_u240.setColor(-16645110);
        $this$bg_u24lambda_u240.setStyle(Paint.Style.FILL);
        this.bg = $this$bg_u24lambda_u240;
        Paint $this$edge_u24lambda_u241 = new Paint(1);
        $this$edge_u24lambda_u241.setStyle(Paint.Style.STROKE);
        this.edge = $this$edge_u24lambda_u241;
        Paint $this$pts_u24lambda_u242 = new Paint(1);
        $this$pts_u24lambda_u242.setStyle(Paint.Style.STROKE);
        $this$pts_u24lambda_u242.setStrokeCap(Paint.Cap.ROUND);
        this.pts = $this$pts_u24lambda_u242;
        Paint $this$fill_u24lambda_u243 = new Paint(1);
        $this$fill_u24lambda_u243.setStyle(Paint.Style.FILL);
        this.fill = $this$fill_u24lambda_u243;
        Paint $this$ring_u24lambda_u244 = new Paint(1);
        $this$ring_u24lambda_u244.setStyle(Paint.Style.STROKE);
        this.ring = $this$ring_u24lambda_u244;
        this.clip = new Path();
        this.ringPath = new Path();
        this.rect = new RectF();
        Paint $this$glassPaint_u24lambda_u245 = new Paint(1);
        $this$glassPaint_u24lambda_u245.setStyle(Paint.Style.FILL);
        this.glassPaint = $this$glassPaint_u24lambda_u245;
        Paint $this$rimPaint_u24lambda_u246 = new Paint(1);
        $this$rimPaint_u24lambda_u246.setStyle(Paint.Style.STROKE);
        this.rimPaint = $this$rimPaint_u24lambda_u246;
        float golden = (3.0f - ((float) Math.sqrt(5.0f))) * 3.1415927f;
        int i2 = this.n;
        for (int i3 = 0; i3 < i2; i3++) {
            float y = 1.0f - (((i3 + 0.5f) / this.n) * 2.0f);
            float r = (float) Math.sqrt(RangesKt.coerceAtLeast(1.0f - (y * y), 0.0f));
            float th = i3 * golden;
            this.px[i3] = ((float) Math.cos(th)) * r;
            this.py[i3] = y;
            this.pz[i3] = ((float) Math.sin(th)) * r;
        }
        int i4 = this.starN;
        for (int i5 = 0; i5 < i4; i5++) {
            this.starX[i5] = ((i5 * 7919) % 1000) / 1000.0f;
            this.starY[i5] = (((i5 * 6007) + 331) % 1000) / 1000.0f;
            this.starP[i5] = (i5 * 2.399f) % 6.283f;
            this.starS[i5] = ((((i5 * 37) % 10) / 10.0f) * 1.1f) + 0.6f;
        }
    }

    public final boolean getActive() {
        return this.active;
    }

    public final void setActive(boolean z) {
        this.active = z;
    }

    public final VoiceState getVoiceState() {
        return this.voiceState;
    }

    public final void setVoiceState(VoiceState voiceState) {
        Intrinsics.checkNotNullParameter(voiceState, "<set-?>");
        this.voiceState = voiceState;
    }

    public final Function0<Float> getMicLevelSource() {
        return this.micLevelSource;
    }

    public final void setMicLevelSource(Function0<Float> function0) {
        this.micLevelSource = function0;
    }

    public final Function0<Float> getSpeechLevelSource() {
        return this.speechLevelSource;
    }

    public final void setSpeechLevelSource(Function0<Float> function0) {
        this.speechLevelSource = function0;
    }

    public final float getRadiusFactor() {
        return this.radiusFactor;
    }

    public final void setRadiusFactor(float f) {
        this.radiusFactor = f;
    }

    public final float getCornerDp() {
        return this.cornerDp;
    }

    public final void setCornerDp(float f) {
        this.cornerDp = f;
    }

    public final boolean getShowBackdrop() {
        return this.showBackdrop;
    }

    public final void setShowBackdrop(boolean z) {
        this.showBackdrop = z;
    }

    public final boolean getOnLight() {
        return this.onLight;
    }

    public final void setOnLight(boolean z) {
        this.onLight = z;
    }

    public final boolean getShowBubble() {
        return this.showBubble;
    }

    public final void setShowBubble(boolean z) {
        this.showBubble = z;
    }

    private final void buildGlass() {
        float side = Math.min(getWidth(), getHeight());
        float r = this.radiusFactor * side * 1.3f;
        if (r <= 0.0f) {
            return;
        }
        this.glassR = r;
        this.glassLight = this.onLight;
        int edgeC = this.onLight ? 4873606 : 12577279;
        Function2 a = new Function2() { // from class: com.candy.assistant.HologramView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(HologramView.buildGlass$lambda$7(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            }
        };
        this.shFresnel = new RadialGradient(0.0f, 0.0f, r, new int[]{((Number) a.invoke(0, Integer.valueOf(edgeC))).intValue(), ((Number) a.invoke(0, Integer.valueOf(edgeC))).intValue(), ((Number) a.invoke(Integer.valueOf(this.onLight ? 34 : 28), Integer.valueOf(edgeC))).intValue(), ((Number) a.invoke(Integer.valueOf(this.onLight ? 110 : 120), Integer.valueOf(edgeC))).intValue()}, new float[]{0.0f, 0.66f, 0.9f, 1.0f}, Shader.TileMode.CLAMP);
        this.shSheen = new RadialGradient(0.38f * (-r), 0.42f * (-r), r * 0.95f, new int[]{((Number) a.invoke(Integer.valueOf(this.onLight ? 70 : 62), 16777215)).intValue(), ((Number) a.invoke(0, 16777215)).intValue()}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.shCaustic = new RadialGradient(r * 0.3f, r * 0.62f, r * 0.62f, new int[]{((Number) a.invoke(Integer.valueOf(this.onLight ? 40 : 54), 11071743)).intValue(), ((Number) a.invoke(0, 11071743)).intValue()}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        int rimA = this.onLight ? 120 : 110;
        this.shRim = new SweepGradient(0.0f, 0.0f, new int[]{((Number) a.invoke(Integer.valueOf(rimA), 6284272)).intValue(), ((Number) a.invoke(Integer.valueOf(rimA), 10980351)).intValue(), ((Number) a.invoke(Integer.valueOf(rimA), 16744383)).intValue(), ((Number) a.invoke(Integer.valueOf(rimA), 16765803)).intValue(), ((Number) a.invoke(Integer.valueOf(rimA), 6284272)).intValue()}, (float[]) null);
        this.shSpec = new RadialGradient(0.0f, 0.0f, r * 0.26f, new int[]{((Number) a.invoke(Integer.valueOf(this.onLight ? 235 : 215), 16777215)).intValue(), ((Number) a.invoke(0, 16777215)).intValue()}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.shGlint = new RadialGradient(0.0f, 0.0f, r * 0.09f, new int[]{((Number) a.invoke(190, 16777215)).intValue(), ((Number) a.invoke(0, 16777215)).intValue()}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildGlass$lambda$7(int al, int rgb) {
        return (al << 24) | (16777215 & rgb);
    }

    private final void drawBubble(Canvas c, float cx, float cy, float sc, int cr, int cg, int cb) {
        if (this.glassR <= 0.0f || this.glassLight != this.onLight || this.shFresnel == null) {
            buildGlass();
        }
        float r = this.glassR;
        if (r <= 0.0f) {
            return;
        }
        c.save();
        c.translate(cx, cy);
        c.scale(((this.level * 0.025f) + 1.0f) * sc, ((this.level * 0.025f) + 1.0f) * sc);
        this.glassPaint.setShader(null);
        this.glassPaint.setColor(Color.argb(this.onLight ? 20 : 16, cr, cg, cb));
        c.drawCircle(0.0f, 0.0f, r, this.glassPaint);
        this.glassPaint.setShader(this.shFresnel);
        c.drawCircle(0.0f, 0.0f, r, this.glassPaint);
        this.glassPaint.setShader(this.shSheen);
        c.drawCircle(0.0f, 0.0f, r, this.glassPaint);
        this.glassPaint.setShader(this.shCaustic);
        c.drawCircle(0.0f, 0.0f, r, this.glassPaint);
        c.save();
        c.rotate(this.time * 16.0f);
        this.rimPaint.setShader(this.shRim);
        this.rimPaint.setStrokeWidth(this.d * 2.2f);
        c.drawCircle(0.0f, 0.0f, r - (this.d * 1.1f), this.rimPaint);
        c.restore();
        c.save();
        c.translate((-r) * 0.42f, (-r) * 0.5f);
        c.rotate(-38.0f);
        c.scale(1.0f, 0.52f);
        this.glassPaint.setShader(this.shSpec);
        c.drawCircle(0.0f, 0.0f, 0.26f * r, this.glassPaint);
        c.restore();
        c.save();
        c.translate(0.5f * r, 0.46f * r);
        this.glassPaint.setShader(this.shGlint);
        c.drawCircle(0.0f, 0.0f, 0.09f * r, this.glassPaint);
        c.restore();
        this.glassPaint.setShader(null);
        this.rimPaint.setShader(null);
        c.restore();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int ow, int oh) {
        super.onSizeChanged(w, h, ow, oh);
        this.rect.set(0.0f, 0.0f, w, h);
        this.glassR = 0.0f;
        this.clip.reset();
        float r = this.cornerDp * this.d;
        this.clip.addRoundRect(this.rect, r, r, Path.Direction.CW);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.running = true;
        this.last = 0L;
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

    private final float approach(float cur, float to, float k) {
        return ((to - cur) * k) + cur;
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        float fFloatValue;
        float tRot;
        float tScale;
        float[] tc;
        float tRing;
        float tBase;
        float tWave;
        float tGain;
        int cg;
        int hb;
        int hg;
        int cb2;
        int cb3;
        int hr;
        int cb4;
        int hb2;
        int hr2;
        int cg2;
        int cr;
        int bk;
        Intrinsics.checkNotNullParameter(c, "c");
        if (getWidth() > 0 && getHeight() > 0) {
            long now = System.nanoTime();
            float dt = this.last == 0 ? 0.016f : RangesKt.coerceIn((now - this.last) / 1.0E9f, 0.0f, 0.05f);
            this.last = now;
            this.time += dt;
            switch (WhenMappings.$EnumSwitchMapping$0[this.voiceState.ordinal()]) {
                case 1:
                    Function0<Float> function0 = this.micLevelSource;
                    fFloatValue = function0 == null ? 0.0f : function0.invoke().floatValue();
                    break;
                case 2:
                    Function0<Float> function1 = this.speechLevelSource;
                    fFloatValue = function1 == null ? 0.0f : function1.invoke().floatValue();
                    break;
                default:
                    fFloatValue = 0.0f;
                    break;
            }
            float target = RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f);
            this.level += (target - this.level) * (1.0f - ((float) Math.exp((-dt) / (target > this.level ? 0.045f : 0.18f))));
            switch (WhenMappings.$EnumSwitchMapping$0[this.voiceState.ordinal()]) {
                case 1:
                    float[] tc2 = this.palette[1];
                    tRot = 0.3f;
                    Unit unit = Unit.INSTANCE;
                    tScale = 1.04f;
                    tc = tc2;
                    tRing = 0.3f;
                    tBase = 1.4f;
                    tWave = 1.3f;
                    tGain = 1.2f;
                    break;
                case 2:
                    float[] tc3 = this.palette[4];
                    tRot = 0.35f;
                    Unit unit2 = Unit.INSTANCE;
                    tScale = 1.06f;
                    tc = tc3;
                    tRing = 0.3f;
                    tBase = 1.8f;
                    tWave = 1.5f;
                    tGain = 1.4f;
                    break;
                case 3:
                    float[] tc4 = this.palette[2];
                    tRot = 0.9f;
                    Unit unit3 = Unit.INSTANCE;
                    tScale = 0.9f;
                    tc = tc4;
                    tRing = 0.5f;
                    tBase = 3.0f;
                    tWave = 0.0f;
                    tGain = 2.4f;
                    break;
                default:
                    float[] tc5 = this.palette[((int) (this.time / 5.0f)) % this.palette.length];
                    tRot = 0.2f;
                    Unit unit4 = Unit.INSTANCE;
                    tScale = 1.0f;
                    tc = tc5;
                    tRing = 0.18f;
                    tBase = 1.0f;
                    tWave = 0.0f;
                    tGain = 1.0f;
                    break;
            }
            float tScale2 = tScale;
            float k = 1.0f - ((float) Math.exp((-dt) / 0.25f));
            int i = 0;
            while (i < 3) {
                long now2 = now;
                float target2 = target;
                this.col[i] = approach(this.col[i], tc[i], this.voiceState == VoiceState.IDLE ? 1.0f - ((float) Math.exp((-dt) / 0.9f)) : k);
                i++;
                now = now2;
                target = target2;
                tc = tc;
            }
            this.pBase = approach(this.pBase, tRing, k);
            this.pGain = approach(this.pGain, tWave, k);
            this.pRot = approach(this.pRot, tRot, k);
            this.pWave = approach(this.pWave, tGain, k);
            this.pRing = approach(this.pRing, tBase, k);
            float tScale3 = tScale2;
            this.pScale = approach(this.pScale, tScale3, k);
            float tg = this.pBase + (this.pGain * this.level);
            if (this.voiceState == VoiceState.THINKING) {
                tg += ((float) Math.sin(this.time * 4.0f)) * 0.15f;
            }
            if (this.voiceState == VoiceState.IDLE) {
                tg += ((float) Math.sin(this.time * 1.5f)) * 0.05f;
            }
            this.amp += (tg - this.amp) * (1.0f - ((float) Math.exp((-dt) / 0.08f)));
            if (this.amp > 1.1f) {
                this.amp = 1.1f;
            }
            this.angle += this.pRot * dt;
            this.ringAngle += this.pRing * dt;
            if (this.onLight) {
                int cr2 = (int) (this.col[0] * 0.5f);
                cg = (int) (this.col[1] * 0.5f);
                int cb5 = (int) (this.col[2] * 0.5f);
                int hr3 = (int) (this.col[0] * 0.3f);
                int hg2 = (int) (this.col[1] * 0.3f);
                hb = hg2;
                hg = cr2;
                cb2 = cb5;
                cb3 = hr3;
                hr = (int) (this.col[2] * 0.3f);
            } else {
                int cr3 = (int) this.col[0];
                cg = (int) this.col[1];
                int cb6 = (int) this.col[2];
                int hr4 = (int) ((this.col[0] * 0.4f) + 153.0f);
                int hg3 = (int) ((this.col[1] * 0.4f) + 153.0f);
                hb = hg3;
                hg = cr3;
                cb2 = cb6;
                cb3 = hr4;
                hr = (int) ((this.col[2] * 0.4f) + 153.0f);
            }
            int ink = this.onLight ? -15326914 : -1;
            float aMul = this.onLight ? 1.4f : 1.0f;
            c.save();
            if (this.showBackdrop) {
                c.clipPath(this.clip);
                c.drawRect(this.rect, this.bg);
            }
            Paint paint = this.pts;
            float tRot2 = this.d;
            paint.setStrokeWidth(tRot2 * 1.2f);
            int i2 = 0;
            int i3 = this.starN;
            while (i2 < i3) {
                int i4 = i3;
                float tGain2 = tWave;
                float tBase2 = tRing;
                this.pts.setColor(Color.argb((int) (RangesKt.coerceIn((((float) Math.sin((this.time * 1.5f) + this.starP[i2])) * 0.3f) + 0.25f, 0.0f, 1.0f) * (this.onLight ? 0.7f : 1.0f) * 255.0f), Color.red(ink), Color.green(ink), Color.blue(ink)));
                this.pts.setStrokeWidth(this.starS[i2] * this.d);
                c.drawPoint(this.starX[i2] * getWidth(), this.starY[i2] * getHeight(), this.pts);
                i2++;
                tWave = tGain2;
                i3 = i4;
                tRing = tBase2;
                dt = dt;
            }
            int i5 = getWidth();
            float cx = i5 / 2.0f;
            float cy = getHeight() / 2.0f;
            float side = Math.min(getWidth(), getHeight());
            float R = this.radiusFactor * side * this.pScale * ((((float) Math.sin(this.time * 1.4f)) * 0.02f) + 1.0f);
            float ca = (float) Math.cos(this.angle);
            float sa = (float) Math.sin(this.angle);
            int hg4 = ink;
            float tilt = (((float) Math.sin(this.time * 0.4f)) * 0.12f) + 0.3f;
            int cg3 = cg;
            float ct = (float) Math.cos(tilt);
            int cb7 = cb2;
            float st = (float) Math.sin(tilt);
            Arrays.fill(this.counts, 0);
            float wv = this.pWave;
            float hlLimit = 0.16f * Math.max(this.amp, 0.2f);
            int hg5 = 0;
            int i6 = this.n;
            while (hg5 < i6) {
                int i7 = i6;
                float x = this.px[hg5];
                float tScale4 = tScale3;
                float y = this.py[hg5];
                float side2 = side;
                float z = this.pz[hg5];
                int cr4 = hg;
                int hb3 = hr;
                int hr5 = cb3;
                int i8 = hg5;
                float r = (this.amp * ((((float) Math.sin((y * 5.0f * wv) + (this.time * 3.2f * wv))) * 0.22f) + (((float) Math.sin(((x * 4.0f) * wv) - ((this.time * 2.4f) * wv))) * 0.14f) + (((float) Math.sin((6.0f * z) + (this.time * 4.0f))) * 0.1f))) + 1.0f;
                float x0 = x * r;
                float y0 = y * r;
                float z0 = z * r;
                float xr = (x0 * ca) + (z0 * sa);
                float zr = ((-x0) * sa) + (z0 * ca);
                float yr = (y0 * ct) - (zr * st);
                float zr2 = (y0 * st) + (zr * ct);
                float s = 1.0f / (1.0f - (zr2 * 0.18f));
                int bucket = RangesKt.coerceIn((int) ((zr2 + 1.0f) * 0.5f * 4.0f), 0, 3);
                int hg6 = hb;
                int g = (Math.abs(r - 1.0f) > hlLimit ? 4 : 0) + bucket;
                float[] arr = this.groups[g];
                float ct2 = ct;
                int o = this.counts[g] * 2;
                arr[o] = cx + (xr * R * s);
                arr[o + 1] = cy + (yr * R * s);
                int[] iArr = this.counts;
                iArr[g] = iArr[g] + 1;
                hb = hg6;
                i6 = i7;
                tScale3 = tScale4;
                side = side2;
                hr = hb3;
                hg = cr4;
                ct = ct2;
                hg5 = i8 + 1;
                cb3 = hr5;
            }
            int hr6 = cb3;
            float side3 = side;
            int hb4 = hr;
            int cr5 = hg;
            int hg7 = hb;
            int g2 = 0;
            while (g2 < 8) {
                if (this.counts[g2] == 0) {
                    sa = sa;
                    cb4 = cb7;
                    hb2 = hb4;
                    hr2 = hr6;
                } else {
                    int bk2 = g2 & 3;
                    boolean hl = g2 >= 4;
                    this.pts.setStrokeWidth((hl ? 1.8f : 1.2f) * this.d * ((bk2 * 0.1f) + 0.85f));
                    float f = bk2;
                    float alpha = (hl ? (f * 0.17f) + 0.45f : (f * 0.2f) + 0.2f) * aMul;
                    Paint paint2 = this.pts;
                    if (hl) {
                        hb2 = hb4;
                        hr2 = hr6;
                        bk = Color.argb(RangesKt.coerceIn((int) (alpha * 255.0f), 0, KotlinVersion.MAX_COMPONENT_VALUE), hr2, hg7, hb2);
                        cg2 = cg3;
                        cb4 = cb7;
                        cr = cr5;
                    } else {
                        hb2 = hb4;
                        hr2 = hr6;
                        int iCoerceIn = RangesKt.coerceIn((int) (alpha * 255.0f), 0, KotlinVersion.MAX_COMPONENT_VALUE);
                        cg2 = cg3;
                        cb4 = cb7;
                        cr = cr5;
                        bk = Color.argb(iCoerceIn, cr, cg2, cb4);
                    }
                    paint2.setColor(bk);
                    cg3 = cg2;
                    cr5 = cr;
                    c.drawPoints(this.groups[g2], 0, this.counts[g2] * 2, this.pts);
                }
                g2++;
                cb7 = cb4;
                hr6 = hr2;
                hb4 = hb2;
                sa = sa;
                st = st;
            }
            int cb8 = cb7;
            int hg8 = hb4;
            int hr7 = hr6;
            this.ring.setStrokeWidth(this.d * 0.9f);
            this.ring.setColor(Color.argb(this.onLight ? 150 : 100, hr7, hg7, hg8));
            int dotsPer = this.voiceState == VoiceState.THINKING ? 3 : 1;
            int idx = 0;
            while (idx < 3) {
                float rr = this.ringR[idx] * R;
                float ry = (this.ringAngle * 0.15f * (idx % 2 == 1 ? -1.0f : 1.0f)) + idx;
                float ca2 = ca;
                int cb9 = cb8;
                int hr8 = hr7;
                float rx = this.ringT1[idx] + (this.ringT2[idx] * ((float) Math.sin(this.time * 0.3f)));
                float c1 = (float) Math.cos(ry);
                float s1 = (float) Math.sin(ry);
                float s2 = (float) Math.sin(rx);
                this.ringPath.rewind();
                int i9 = 0;
                while (true) {
                    float rx2 = rx;
                    if (i9 < 91) {
                        float a = (i9 / 90.0f) * 2.0f * 3.1415927f;
                        float wv2 = wv;
                        int hb5 = hg8;
                        float ppx = ((float) Math.cos(a)) * rr;
                        int idx2 = idx;
                        int hg9 = hg7;
                        float ppz = ((float) Math.sin(a)) * rr;
                        float xx = (ppx * c1) + (ppz * s1);
                        float zz = ((-ppx) * s1) + (ppz * c1);
                        float ppz2 = cx + xx;
                        float xx2 = cy - (zz * s2);
                        if (i9 == 0) {
                            this.ringPath.moveTo(ppz2, xx2);
                        } else {
                            this.ringPath.lineTo(ppz2, xx2);
                        }
                        i9++;
                        hg7 = hg9;
                        rx = rx2;
                        wv = wv2;
                        idx = idx2;
                        hg8 = hb5;
                    } else {
                        int idx3 = idx;
                        float wv3 = wv;
                        int hb6 = hg8;
                        int dotsPer2 = hg7;
                        c.drawPath(this.ringPath, this.ring);
                        int ink2 = hg4;
                        this.fill.setColor(ink2);
                        int q = 0;
                        while (q < dotsPer) {
                            int idx4 = idx3;
                            float a2 = (this.ringAngle * ((idx4 * 0.25f) + 0.7f) * 3.0f) + (idx4 * 2.0f) + (q * 2.1f);
                            int hg10 = dotsPer2;
                            float ppx2 = ((float) Math.cos(a2)) * rr;
                            int dotsPer3 = dotsPer;
                            float ppz3 = ((float) Math.sin(a2)) * rr;
                            float xx3 = (ppx2 * c1) + (ppz3 * s1);
                            float zz2 = ((-ppx2) * s1) + (ppz3 * c1);
                            c.drawCircle(cx + xx3, cy - (zz2 * s2), this.d * 2.6f, this.fill);
                            q++;
                            dotsPer = dotsPer3;
                            dotsPer2 = hg10;
                            idx3 = idx4;
                            rr = rr;
                            c1 = c1;
                            ry = ry;
                        }
                        int hg11 = dotsPer2;
                        idx = idx3 + 1;
                        ca = ca2;
                        wv = wv3;
                        hg7 = hg11;
                        cb8 = cb9;
                        hg8 = hb6;
                        hr7 = hr8;
                        hg4 = ink2;
                    }
                }
            }
            int cb10 = cb8;
            int hr9 = hr7;
            int hb7 = hg8;
            int ink3 = hg4;
            int ink4 = hg7;
            this.fill.setColor(Color.argb(this.onLight ? 30 : 20, hr9, ink4, hb7));
            c.drawCircle(cx, cy, ((this.amp * 10.0f) + 24.0f) * this.d, this.fill);
            this.fill.setColor(Color.argb(this.onLight ? 70 : 50, hr9, ink4, hb7));
            c.drawCircle(cx, cy, ((this.amp * 5.0f) + 13.0f) * this.d, this.fill);
            this.fill.setColor(ink3);
            c.drawCircle(cx, cy, this.d * 4.5f, this.fill);
            if (this.showBubble) {
                drawBubble(c, cx, cy, R / (side3 * this.radiusFactor), cr5, cg3, cb10);
            }
            c.restore();
            if (this.showBackdrop) {
                this.edge.setStrokeWidth(this.d * 1.0f);
                this.edge.setColor(Color.argb(60, hr9, ink4, hb7));
                float r2 = this.cornerDp * this.d;
                c.drawRoundRect((this.d * 0.5f) + this.rect.left, (this.d * 0.5f) + this.rect.top, this.rect.right - (this.d * 0.5f), this.rect.bottom - (this.d * 0.5f), r2, r2, this.edge);
            }
            if (this.running) {
                postInvalidateOnAnimation();
            }
        }
    }
}
