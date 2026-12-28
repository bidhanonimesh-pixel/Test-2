package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.view.View;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VoiceOrbView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 i2\u00020\u0001:\u0001iB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\rJ\u0010\u0010B\u001a\u00020-2\u0006\u0010C\u001a\u00020\u001dH\u0002J\u0018\u0010D\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020\u001d2\u0006\u0010E\u001a\u00020\u001dH\u0002J\u0010\u0010F\u001a\u00020\u001d2\u0006\u0010G\u001a\u00020\u000fH\u0002J\b\u0010H\u001a\u00020@H\u0014J\b\u0010I\u001a\u00020@H\u0014J\u0010\u0010J\u001a\u00020@2\u0006\u0010K\u001a\u00020\u001dH\u0014J(\u0010L\u001a\u00020@2\u0006\u0010M\u001a\u00020\u001d2\u0006\u0010N\u001a\u00020\u001d2\u0006\u0010O\u001a\u00020\u001d2\u0006\u0010P\u001a\u00020\u001dH\u0014J\u0010\u0010Q\u001a\u00020@2\u0006\u0010C\u001a\u00020RH\u0014J:\u0010S\u001a\u00020@2\u0006\u0010C\u001a\u00020R2\b\u0010T\u001a\u0004\u0018\u00010-2\u0006\u0010U\u001a\u00020\u000f2\u0006\u0010V\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020\u000fH\u0002J8\u0010X\u001a\u00020@2\u0006\u0010C\u001a\u00020R2\u0006\u0010Y\u001a\u00020'2\u0006\u0010Z\u001a\u00020\u000f2\u0006\u0010[\u001a\u00020\u000f2\u0006\u0010\\\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020\u000fH\u0002J8\u0010]\u001a\u00020@2\u0006\u0010C\u001a\u00020R2\u0006\u0010^\u001a\u00020\u000f2\u0006\u0010_\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020\u001d2\u0006\u0010E\u001a\u00020\u000fH\u0002JH\u0010a\u001a\u00020@2\u0006\u0010C\u001a\u00020R2\u0006\u0010b\u001a\u00020\u000f2\u0006\u0010c\u001a\u00020\u000f2\u0006\u0010d\u001a\u00020\u000f2\u0006\u0010e\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020\u001d2\u0006\u0010E\u001a\u00020\u000fH\u0002J\u0018\u0010f\u001a\u00020@2\u0006\u0010g\u001a\u00020\u000f2\u0006\u0010h\u001a\u00020\u0007H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006j"}, d2 = {"Lcom/candy/assistant/VoiceOrbView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "state", "Lcom/candy/assistant/VoiceState;", "getState", "()Lcom/candy/assistant/VoiceState;", "setState", "(Lcom/candy/assistant/VoiceState;)V", "theme", "Lcom/candy/assistant/CandyTheme;", "d", "", "time", "last", "", "running", "", "sw", "", "spinA", "spinB", "spinC", "spinR", "spinD", "barCount", "", "bars", "bv", "glowPaint", "Landroid/graphics/Paint;", "discPaint", "ringPaint", "barPaint", "dotPaint", "ringA", "Landroid/graphics/RectF;", "ringB", "ringC", "palette", "", "sweepComet", "Landroid/graphics/Shader;", "sweepLoop", "sweepLoop2", "glow0", "glow1", "glow2", "satN", "satR", "satM", "satP", "satZ", "pn", "pa", "pd", "ps", "pz", "pc", "pl", "setTheme", "", "t", "unitGlow", "c", "withA", "a", "alphaInt", "f", "onAttachedToWindow", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "onSizeChanged", "w", "h", "oldw", "oldh", "onDraw", "Landroid/graphics/Canvas;", "drawGlow", "sh", "ox", "oy", "rad", "neonArc", "rect", "start", "sweep", "wd", "dot", "x", "y", "color", "ellipseDot", "ea", "eb", "tiltDeg", "tDeg", "updateParticles", "dt", "s", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class VoiceOrbView extends View {
    private static final float DEG = 0.017453292f;
    public static final float RADIUS_FRACTION = 0.3f;
    private final int barCount;
    private final Paint barPaint;
    private final float[] bars;
    private final float[] bv;
    private final float d;
    private final Paint discPaint;
    private final Paint dotPaint;
    private Shader glow0;
    private Shader glow1;
    private Shader glow2;
    private final Paint glowPaint;
    private long last;
    private final float[] pa;
    private final int[] palette;
    private final int[] pc;
    private final float[] pd;
    private final float[] pl;
    private final int pn;
    private final float[] ps;
    private final float[] pz;
    private final RectF ringA;
    private final RectF ringB;
    private final RectF ringC;
    private final Paint ringPaint;
    private boolean running;
    private final int[] satM;
    private final int satN;
    private final float[] satP;
    private final float[] satR;
    private final float[] satZ;
    private float spinA;
    private float spinB;
    private float spinC;
    private float spinD;
    private float spinR;
    private VoiceState state;
    private final float[] sw;
    private Shader sweepComet;
    private Shader sweepLoop;
    private Shader sweepLoop2;
    private CandyTheme theme;
    private float time;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile float sharedEnergy = 0.12f;
    private static volatile float sharedAmp = 0.12f;

    /* JADX INFO: compiled from: VoiceOrbView.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VoiceState.values().length];
            try {
                iArr[VoiceState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[VoiceState.LISTENING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[VoiceState.THINKING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[VoiceState.SPEAKING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: VoiceOrbView.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/candy/assistant/VoiceOrbView$Companion;", "", "<init>", "()V", "RADIUS_FRACTION", "", "sharedEnergy", "getSharedEnergy", "()F", "setSharedEnergy", "(F)V", "sharedAmp", "getSharedAmp", "setSharedAmp", "DEG", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final float getSharedEnergy() {
            return VoiceOrbView.sharedEnergy;
        }

        public final void setSharedEnergy(float f) {
            VoiceOrbView.sharedEnergy = f;
        }

        public final float getSharedAmp() {
            return VoiceOrbView.sharedAmp;
        }

        public final void setSharedAmp(float f) {
            VoiceOrbView.sharedAmp = f;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceOrbView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.state = VoiceState.IDLE;
        this.theme = CandyThemes.INSTANCE.getAurora();
        this.d = getResources().getDisplayMetrics().density;
        this.sw = new float[4];
        this.barCount = 72;
        this.bars = new float[this.barCount * 4];
        this.bv = new float[this.barCount];
        this.glowPaint = new Paint(1);
        Paint $this$discPaint_u24lambda_u240 = new Paint(1);
        $this$discPaint_u24lambda_u240.setStyle(Paint.Style.FILL);
        this.discPaint = $this$discPaint_u24lambda_u240;
        Paint $this$ringPaint_u24lambda_u241 = new Paint(1);
        $this$ringPaint_u24lambda_u241.setStyle(Paint.Style.STROKE);
        $this$ringPaint_u24lambda_u241.setStrokeCap(Paint.Cap.ROUND);
        this.ringPaint = $this$ringPaint_u24lambda_u241;
        Paint $this$barPaint_u24lambda_u242 = new Paint(1);
        $this$barPaint_u24lambda_u242.setStyle(Paint.Style.STROKE);
        $this$barPaint_u24lambda_u242.setStrokeCap(Paint.Cap.ROUND);
        this.barPaint = $this$barPaint_u24lambda_u242;
        Paint $this$dotPaint_u24lambda_u243 = new Paint(1);
        $this$dotPaint_u24lambda_u243.setStyle(Paint.Style.FILL);
        this.dotPaint = $this$dotPaint_u24lambda_u243;
        this.ringA = new RectF();
        this.ringB = new RectF();
        this.ringC = new RectF();
        this.palette = new int[3];
        this.satN = 8;
        this.satR = new float[this.satN];
        this.satM = new int[this.satN];
        this.satP = new float[this.satN];
        this.satZ = new float[this.satN];
        this.pn = 24;
        this.pa = new float[this.pn];
        this.pd = new float[this.pn];
        this.ps = new float[this.pn];
        this.pz = new float[this.pn];
        this.pc = new int[this.pn];
        this.pl = new float[this.pn];
        this.sw[0] = 1.0f;
        int i = this.satN;
        for (int k = 0; k < i; k++) {
            this.satR[k] = ((k % 6) * 0.05f) + 1.16f;
            int m = (k % 3) + 1;
            this.satM[k] = k % 2 == 0 ? m : -m;
            this.satP[k] = k * 0.785f;
            this.satZ[k] = this.d * (((k % 4) * 0.25f) + 1.0f);
        }
        setTheme(this.theme);
    }

    public final VoiceState getState() {
        return this.state;
    }

    public final void setState(VoiceState voiceState) {
        Intrinsics.checkNotNullParameter(voiceState, "<set-?>");
        this.state = voiceState;
    }

    public final void setTheme(CandyTheme t) {
        Intrinsics.checkNotNullParameter(t, "t");
        this.theme = t;
        this.palette[0] = t.getAccent();
        this.palette[1] = t.getAccent2();
        this.palette[2] = t.getAccent3();
        this.sweepComet = new SweepGradient(0.0f, 0.0f, new int[]{withA(t.getAccent(), 0), t.getAccent(), t.getAccent2(), t.getAccent3(), -1}, new float[]{0.0f, 0.3f, 0.6f, 0.88f, 1.0f});
        this.sweepLoop = new SweepGradient(0.0f, 0.0f, new int[]{t.getAccent(), t.getAccent2(), t.getAccent3(), t.getAccent()}, (float[]) null);
        this.sweepLoop2 = new SweepGradient(0.0f, 0.0f, new int[]{t.getAccent2(), t.getAccent3(), t.getAccent(), t.getAccent2()}, (float[]) null);
        this.glow0 = unitGlow(t.getAccent());
        this.glow1 = unitGlow(t.getAccent2());
        this.glow2 = unitGlow(t.getAccent3());
        this.discPaint.setColor(withA(t.getBgTop(), t.isLight() ? 150 : 135));
        invalidate();
    }

    private final Shader unitGlow(int c) {
        return new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{withA(c, 200), withA(c, 70), 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
    }

    private final int withA(int c, int a) {
        return Color.argb(RangesKt.coerceIn(a, 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(c), Color.green(c), Color.blue(c));
    }

    private final int alphaInt(float f) {
        return RangesKt.coerceIn((int) (255.0f * f), 0, KotlinVersion.MAX_COMPONENT_VALUE);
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

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        float b = Math.min(w, h) * 0.3f;
        this.ringA.set(b * (-1.3f), (-1.3f) * b, b * 1.3f, 1.3f * b);
        this.ringB.set((-1.43f) * b, (-1.08f) * b, 1.43f * b, 1.08f * b);
        this.ringC.set((-1.5f) * b, (-1.18f) * b, 1.5f * b, 1.18f * b);
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        float dt;
        Intrinsics.checkNotNullParameter(c, "c");
        int w = getWidth();
        int h = getHeight();
        if (w > 0 && h > 0) {
            long now = System.nanoTime();
            float f = 0.0f;
            float dt2 = this.last == 0 ? 0.016f : RangesKt.coerceIn((now - this.last) / 1.0E9f, 0.0f, 0.05f);
            this.last = now;
            this.time += dt2;
            VoiceState s = this.state;
            int i = 0;
            while (i < 4) {
                float tg = s.ordinal() == i ? 1.0f : f;
                float[] fArr = this.sw;
                fArr[i] = fArr[i] + ((tg - this.sw[i]) * Math.min(1.0f, dt2 * 4.0f));
                i++;
                f = 0.0f;
            }
            float energy = (this.sw[0] * 0.12f) + (this.sw[1] * 0.5f) + (this.sw[2] * 0.4f) + (this.sw[3] * 1.0f);
            float speedMul = this.sw[0] + (this.sw[1] * 1.9f) + (this.sw[2] * 4.6f) + (this.sw[3] * 2.8f);
            float env = (Math.abs(((float) Math.sin(this.time * 7.1f)) * ((float) Math.sin((this.time * 2.7f) + 1.0f))) * 0.45f) + 0.55f;
            float amp = energy * ((1.0f - this.sw[3]) + (this.sw[3] * env));
            sharedEnergy = energy;
            sharedAmp = amp;
            float k = dt2 * speedMul;
            this.spinA = (this.spinA + (34.0f * k)) % 360.0f;
            this.spinB = (this.spinB + (22.0f * k)) % 360.0f;
            this.spinC = (this.spinC + (14.0f * k)) % 360.0f;
            this.spinR = (this.spinR + (30.0f * k)) % 360.0f;
            this.spinD = (this.spinD + (k * 0.35f)) % 6.2831855f;
            float base = Math.min(w, h) * 0.3f;
            float breath = (((0.015f * energy) + 0.02f) * ((float) Math.sin(this.time * ((1.2f * energy) + 1.2f)))) + 1.0f + (amp * 0.05f * this.sw[3]) + (this.sw[1] * 0.022f * ((float) Math.sin(this.time * 3.4f)));
            float r = base * breath;
            float bright = (Math.min(1.0f, energy * 1.5f) * 0.38f) + 0.62f;
            c.save();
            c.translate(w / 2.0f, h / 2.0f);
            float gA = (this.sw[0] * 0.6f) + (this.sw[1] * 1.0f) + (this.sw[2] * 0.55f) + (this.sw[3] * 0.7f);
            float gB = (this.sw[0] * 0.5f) + (this.sw[1] * 0.25f) + (this.sw[2] * 1.0f) + (this.sw[3] * 0.9f);
            float gC = (this.sw[0] * 0.35f) + (this.sw[2] * 0.5f) + (this.sw[3] * 1.0f);
            float gk = (energy * 0.45f) + 0.4f;
            drawGlow(c, this.glow0, 0.0f, 0.0f, ((0.06f * amp) + 1.0f) * 1.55f * base, gA * gk);
            drawGlow(c, this.glow1, ((float) Math.cos(this.time * 0.5f)) * base * 0.12f, ((float) Math.sin(this.time * 0.4f)) * base * 0.1f, base * 1.3f * ((0.05f * amp) + 1.0f), gB * gk);
            drawGlow(c, this.glow2, ((float) Math.cos((this.time * 0.43f) + 2.0f)) * base * 0.15f, ((float) Math.sin((this.time * 0.37f) + 1.0f)) * base * 0.12f, 1.12f * base * ((0.06f * amp) + 1.0f), gC * gk);
            c.drawCircle(0.0f, 0.0f, r * 0.92f, this.discPaint);
            float rip = RangesKt.coerceIn((energy - 0.1f) * 2.2f, 0.0f, 1.0f);
            if (rip > 0.02f) {
                this.ringPaint.setShader(null);
                for (int i2 = 0; i2 < 2; i2++) {
                    float ph = ((this.time * ((energy * 0.35f) + 0.3f)) + (i2 * 0.5f)) % 1.0f;
                    float f2 = (1.0f - ph) * (1.0f - ph);
                    this.ringPaint.setColor(this.palette[i2]);
                    this.ringPaint.setAlpha(RangesKt.coerceIn((int) (140.0f * f2 * rip), 0, KotlinVersion.MAX_COMPONENT_VALUE));
                    this.ringPaint.setStrokeWidth(this.d * (((1.0f - ph) * 1.6f) + 1.0f));
                    c.drawCircle(0.0f, 0.0f, r * ((0.38f * ph) + 1.05f), this.ringPaint);
                }
            }
            float barVis = (this.sw[1] * 0.85f) + this.sw[3] + (this.sw[2] * 0.1f);
            if (barVis <= 0.03f) {
                dt = dt2;
            } else {
                float inner = (1.05f * r) + (this.d * 2.0f);
                float step = 6.2831855f / this.barCount;
                float maxLen = 0.2f * base;
                float spd = (5.5f * energy) + 3.2f;
                float sm = Math.min(1.0f, 16.0f * dt2);
                int i3 = this.barCount;
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = i3;
                    float dt3 = dt2;
                    int w2 = w;
                    int h2 = h;
                    float n = (Math.abs(((float) Math.sin((i4 * 0.9f) + (this.time * spd))) * ((float) Math.sin(((i4 * 0.37f) - (this.time * 2.3f)) + 1.3f))) * 0.7f) + 0.3f;
                    float[] fArr2 = this.bv;
                    float spd2 = spd;
                    fArr2[i4] = fArr2[i4] + (((n * amp) - this.bv[i4]) * sm);
                    float len = (this.d * 2.2f) + (this.bv[i4] * maxLen);
                    float ang = i4 * step;
                    float cs = (float) Math.cos(ang);
                    float maxLen2 = maxLen;
                    float step2 = step;
                    float sn = (float) Math.sin(ang);
                    int o = i4 * 4;
                    this.bars[o] = cs * inner;
                    this.bars[o + 1] = sn * inner;
                    this.bars[o + 2] = (inner + len) * cs;
                    this.bars[o + 3] = (inner + len) * sn;
                    i4++;
                    step = step2;
                    i3 = i5;
                    dt2 = dt3;
                    w = w2;
                    h = h2;
                    spd = spd2;
                    maxLen = maxLen2;
                    sm = sm;
                }
                dt = dt2;
                this.barPaint.setShader(this.sweepLoop);
                this.barPaint.setStrokeWidth(this.d * 2.3f);
                this.barPaint.setAlpha(alphaInt(Math.min(1.0f, barVis)));
                c.save();
                c.rotate(this.spinR);
                c.drawLines(this.bars, 0, this.barCount * 4, this.barPaint);
                c.restore();
            }
            float tiltC = (-32.0f) - (this.spinC * 0.3f);
            c.save();
            c.rotate(tiltC);
            this.ringPaint.setShader(null);
            this.ringPaint.setColor(withA(this.theme.getAccent(), 46));
            this.ringPaint.setStrokeWidth(this.d * 1.0f);
            c.drawOval(this.ringC, this.ringPaint);
            this.ringPaint.setShader(this.sweepLoop);
            float r2 = r;
            neonArc(c, this.ringC, this.spinC * 1.5f, (this.sw[2] * 30.0f * ((float) Math.sin(this.time * 1.9f))) + 70.0f, this.d * 1.4f, bright * 0.75f);
            c.restore();
            float tiltB = (this.spinC * 0.5f) + 28.0f;
            c.save();
            c.rotate(tiltB);
            this.ringPaint.setShader(this.sweepLoop2);
            neonArc(c, this.ringB, -this.spinB, (this.sw[2] * 34.0f * ((float) Math.sin(this.time * 2.2f))) + 118.0f, this.d * 1.7f, bright * 0.9f);
            neonArc(c, this.ringB, (-this.spinB) + 180.0f, 52.0f, this.d * 1.3f, bright * 0.7f);
            c.restore();
            float rA = 1.3f * base;
            c.save();
            c.rotate(this.spinA);
            this.ringPaint.setShader(this.sweepComet);
            neonArc(c, this.ringA, 0.0f, 359.0f, this.d * 2.4f, bright);
            c.restore();
            if (this.sw[2] > 0.02f) {
                c.save();
                c.rotate((-this.spinA) * 1.4f);
                this.ringPaint.setShader(this.sweepLoop);
                neonArc(c, this.ringA, 40.0f, (((float) Math.sin(this.time * 2.6f)) * 40.0f) + 60.0f, this.d * 1.8f, bright * this.sw[2]);
                c.restore();
            }
            this.ringPaint.setShader(null);
            this.ringPaint.setColor(withA(this.theme.getAccent(), 120));
            this.ringPaint.setStrokeWidth(this.d * 1.1f);
            c.drawCircle(0.0f, 0.0f, r2, this.ringPaint);
            c.save();
            c.rotate(this.spinR);
            this.ringPaint.setShader(this.sweepLoop);
            this.ringPaint.setStrokeWidth(this.d * 8.0f);
            this.ringPaint.setAlpha(alphaInt(bright * 0.2f));
            c.drawCircle(0.0f, 0.0f, r2, this.ringPaint);
            this.ringPaint.setStrokeWidth(this.d * 2.2f);
            this.ringPaint.setAlpha(alphaInt(bright));
            c.drawCircle(0.0f, 0.0f, r2, this.ringPaint);
            c.restore();
            this.ringPaint.setShader(null);
            float headA = (this.spinA - 1.0f) * DEG;
            dot(c, ((float) Math.cos(headA)) * rA, ((float) Math.sin(headA)) * rA, this.d * 2.6f, -1, bright);
            int i6 = 0;
            while (i6 < 3) {
                ellipseDot(c, base * 1.43f, base * 1.08f, tiltB, (-this.spinB) + 59.0f + (i6 * 120.0f), this.d * 2.3f, this.palette[(i6 + 1) % 3], bright);
                i6++;
                r2 = r2;
                tiltB = tiltB;
            }
            float r3 = r2;
            float dt4 = dt;
            for (int i7 = 0; i7 < 2; i7++) {
                ellipseDot(c, base * 1.5f, base * 1.18f, tiltC, (this.spinC * 1.5f) + 35.0f + (i7 * 180.0f), this.d * 2.0f, this.palette[(i7 * 2) % 3], bright * 0.9f);
            }
            int i8 = this.satN;
            for (int i9 = 0; i9 < i8; i9++) {
                float ang2 = (this.spinD * this.satM[i9]) + this.satP[i9];
                float rr = this.satR[i9] * base;
                float tw = (((((float) Math.sin((this.time * 2.0f) + (this.satP[i9] * 3.0f))) * 0.5f) + 0.5f) * 0.55f) + 0.45f;
                this.dotPaint.setColor(withA(this.palette[i9 % 3], alphaInt(0.85f * tw)));
                c.drawCircle(((float) Math.cos(ang2)) * rr, ((float) Math.sin(ang2)) * rr, this.satZ[i9], this.dotPaint);
            }
            updateParticles(dt4, s);
            int i10 = this.pn;
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.pl[i11] > 0.0f) {
                    float p = this.pd[i11];
                    float dist = r3 * ((p * 0.4f) + 1.12f);
                    this.dotPaint.setColor(withA(this.palette[this.pc[i11]], (int) (Math.min(1.0f, (1.6f * energy) + 0.2f) * (1.0f - p) * 190.0f)));
                    c.drawCircle(((float) Math.cos(this.pa[i11])) * dist, ((float) Math.sin(this.pa[i11])) * dist, this.pz[i11] * (1.0f - (p * 0.5f)), this.dotPaint);
                }
            }
            c.restore();
            if (this.running) {
                if (s != VoiceState.IDLE || this.sw[0] <= 0.97f) {
                    postInvalidateOnAnimation();
                } else {
                    postInvalidateDelayed(33L);
                }
            }
        }
    }

    private final void drawGlow(Canvas c, Shader sh, float ox, float oy, float rad, float a) {
        this.glowPaint.setShader(sh);
        this.glowPaint.setAlpha(alphaInt(a));
        c.save();
        c.translate(ox, oy);
        c.scale(rad, rad);
        c.drawCircle(0.0f, 0.0f, 1.0f, this.glowPaint);
        c.restore();
    }

    private final void neonArc(Canvas c, RectF rect, float start, float sweep, float wd, float a) {
        this.ringPaint.setStrokeWidth(3.6f * wd);
        this.ringPaint.setAlpha(alphaInt(0.2f * a));
        c.drawArc(rect, start, sweep, false, this.ringPaint);
        this.ringPaint.setStrokeWidth(wd);
        this.ringPaint.setAlpha(alphaInt(a));
        c.drawArc(rect, start, sweep, false, this.ringPaint);
    }

    private final void dot(Canvas c, float x, float y, float rad, int color, float a) {
        this.dotPaint.setColor(withA(color, alphaInt(0.27f * a)));
        c.drawCircle(x, y, 2.6f * rad, this.dotPaint);
        this.dotPaint.setColor(withA(color, alphaInt(a)));
        c.drawCircle(x, y, rad, this.dotPaint);
    }

    private final void ellipseDot(Canvas c, float ea, float eb, float tiltDeg, float tDeg, float rad, int color, float a) {
        float t = tDeg * DEG;
        float ph = DEG * tiltDeg;
        float px = ((float) Math.cos(t)) * ea;
        float py = ((float) Math.sin(t)) * eb;
        float cph = (float) Math.cos(ph);
        float sph = (float) Math.sin(ph);
        dot(c, (px * cph) - (py * sph), (px * sph) + (py * cph), rad, color, a);
    }

    private final void updateParticles(float dt, VoiceState s) {
        float rate;
        switch (WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
                rate = 0.08f;
                break;
            case 2:
                rate = 0.45f;
                break;
            case 3:
                rate = 0.35f;
                break;
            case 4:
                rate = 1.0f;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int i = this.pn;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.pl[i2] > 0.0f) {
                float[] fArr = this.pd;
                fArr[i2] = fArr[i2] + (this.ps[i2] * dt);
                if (this.pd[i2] >= 1.0f) {
                    this.pl[i2] = 0.0f;
                }
            } else if (Random.INSTANCE.nextFloat() < rate * dt) {
                this.pa[i2] = Random.INSTANCE.nextFloat() * 6.2831855f;
                this.pd[i2] = 0.0f;
                this.ps[i2] = (Random.INSTANCE.nextFloat() * 0.45f) + 0.3f;
                this.pz[i2] = this.d * ((Random.INSTANCE.nextFloat() * 1.8f) + 1.1f);
                this.pc[i2] = Random.INSTANCE.nextInt(3);
                this.pl[i2] = 1.0f;
            }
        }
    }
}
