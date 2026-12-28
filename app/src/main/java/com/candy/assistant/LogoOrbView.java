package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.view.View;
import java.util.List;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LogoOrbView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\t\u0018\u0000 n2\u00020\u0001:\u0001nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020-J\b\u0010I\u001a\u00020GH\u0014J\b\u0010J\u001a\u00020GH\u0014J\u0010\u0010K\u001a\u00020G2\u0006\u0010L\u001a\u00020-H\u0014J\u0018\u0010M\u001a\u00020G2\u0006\u0010N\u001a\u00020\u00012\u0006\u0010L\u001a\u00020-H\u0014J\u0018\u0010O\u001a\u00020-2\u0006\u0010P\u001a\u00020-2\u0006\u0010Q\u001a\u00020-H\u0002J\u0018\u0010R\u001a\u00020-2\u0006\u0010P\u001a\u00020-2\u0006\u0010S\u001a\u00020\u0014H\u0002J\u0010\u0010T\u001a\u00020G2\u0006\u0010U\u001a\u00020VH\u0014J`\u0010W\u001a\u00020G2\u0006\u0010U\u001a\u00020V2\u0006\u0010X\u001a\u00020\u00142\u0006\u0010Y\u001a\u00020\u00142\u0006\u0010Z\u001a\u00020\u00142\u0006\u0010[\u001a\u00020\u00142\u0006\u0010\\\u001a\u00020\u00142\u0006\u0010]\u001a\u00020\u00142\u0006\u0010^\u001a\u00020\u00142\u0006\u0010_\u001a\u00020-2\u0006\u0010`\u001a\u00020-2\u0006\u0010a\u001a\u00020-H\u0002JJ\u0010b\u001a\u00020G2\u0006\u0010U\u001a\u00020V2\u0006\u0010Z\u001a\u00020\u00142\u0006\u0010[\u001a\u00020\u00142\u0006\u0010c\u001a\u00020\u00142\u0006\u0010d\u001a\u00020\u00142\u0006\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020\u00142\b\b\u0002\u0010Q\u001a\u00020-H\u0002JH\u0010h\u001a\u00020G2\u0006\u0010U\u001a\u00020V2\u0006\u0010Z\u001a\u00020\u00142\u0006\u0010[\u001a\u00020\u00142\u0006\u0010\\\u001a\u00020\u00142\u0006\u0010^\u001a\u00020\u00142\u0006\u0010_\u001a\u00020-2\u0006\u0010`\u001a\u00020-2\u0006\u0010a\u001a\u00020-H\u0002J$\u0010i\u001a\u00020G2\u0006\u0010j\u001a\u0002082\u0006\u0010k\u001a\u00020\u00142\n\u0010l\u001a\u00020A\"\u00020\u0014H\u0002J8\u0010m\u001a\u00020G2\u0006\u0010U\u001a\u00020V2\u0006\u0010Z\u001a\u00020\u00142\u0006\u0010[\u001a\u00020\u00142\u0006\u0010\\\u001a\u00020\u00142\u0006\u0010_\u001a\u00020-2\u0006\u0010`\u001a\u00020-H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001a\u0010$\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u000bR$\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u000e\u0010+\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020-X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006o"}, d2 = {"Lcom/candy/assistant/LogoOrbView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "active", "", "getActive", "()Z", "setActive", "(Z)V", "voiceState", "Lcom/candy/assistant/VoiceState;", "getVoiceState", "()Lcom/candy/assistant/VoiceState;", "setVoiceState", "(Lcom/candy/assistant/VoiceState;)V", "micLevelSource", "Lkotlin/Function0;", "", "getMicLevelSource", "()Lkotlin/jvm/functions/Function0;", "setMicLevelSource", "(Lkotlin/jvm/functions/Function0;)V", "speechLevelSource", "getSpeechLevelSource", "setSpeechLevelSource", "radiusFactor", "getRadiusFactor", "()F", "setRadiusFactor", "(F)V", "orbSide", "getOrbSide", "setOrbSide", "fullScreen", "getFullScreen", "setFullScreen", "centerProvider", "Landroid/graphics/PointF;", "getCenterProvider", "setCenterProvider", "d", "style", "", "time", "last", "", "running", "level", "fill", "Landroid/graphics/Paint;", "stroke", "textPaint", "wave", "Landroid/graphics/Path;", "logo", "spark", "oval", "Landroid/graphics/RectF;", "rot", "Landroid/graphics/Matrix;", "pn", "psx", "", "psy", "psp", "psz", "pph", "setStyle", "", "value", "onAttachedToWindow", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "onVisibilityChanged", "changedView", "a", "color", "alpha", "mixWhite", "t", "onDraw", "c", "Landroid/graphics/Canvas;", "ambient", "w", "h", "cx", "cy", "r", "reach", "boost", "ca", "cb", "cg", "ring", "rad", "wd", "colors", "", "deg", "orb", "poly", "p", "s", "xy", "drawLogo", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class LogoOrbView extends View {
    public static final int COUNT = 12;
    private boolean active;
    private Function0<? extends PointF> centerProvider;
    private final float d;
    private final Paint fill;
    private boolean fullScreen;
    private long last;
    private float level;
    private final Path logo;
    private Function0<Float> micLevelSource;
    private float orbSide;
    private final RectF oval;
    private final int pn;
    private final float[] pph;
    private final float[] psp;
    private final float[] psx;
    private final float[] psy;
    private final float[] psz;
    private float radiusFactor;
    private final Matrix rot;
    private boolean running;
    private final Path spark;
    private Function0<Float> speechLevelSource;
    private final Paint stroke;
    private int style;
    private final Paint textPaint;
    private float time;
    private VoiceState voiceState;
    private final Path wave;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> NAMES = CollectionsKt.listOf(new String[]{"Ember", "Neon Sky", "Violet", "Aurora", "Crimson", "Orbit", "Prism", "Pulse", "Echo", "Volt", "Silk", "Nova"});
    private static final List<String> HINTS = CollectionsKt.listOf(new String[]{"Red glow ring with a sharp C", "Cyan neon ring with a rounded C", "Purple haze with an curved C", "Mint green waves with a flowing C", "Deep crimson with a solid bold C", "Blue orbit with a dotted C", "Magenta prism with a split C", "Voice bars that dance with sound", "Teal double-line C with echo", "Golden amber with a slashed C", "Indigo silk ribbon C", "Coral nova with a spark above the C"});
    private static final int[][] PAL = {new int[]{-50354, -26005, -50354}, new int[]{-14490369, -11694593, -14494738}, new int[]{-5011201, -34087, -6591489}, new int[]{-12714072, -14494738, -14688096}, new int[]{-53931, -4124129, -2024120}, new int[]{-9787137, -5796870, -11564033}, new int[]{-42031, -19605, -45117}, new int[]{-45715, -11930, -45715}, new int[]{-13773633, -10443270, -15419226}, new int[]{-11702, -30147, -20448}, new int[]{-7627777, -2055169, -9602049}, new int[]{-34215, -49791, -42386}};

    /* JADX INFO: compiled from: LogoOrbView.kt */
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
    public LogoOrbView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.voiceState = VoiceState.IDLE;
        this.radiusFactor = 0.27f;
        this.d = getResources().getDisplayMetrics().density;
        this.fill = new Paint(1);
        Paint $this$stroke_u24lambda_u240 = new Paint(1);
        $this$stroke_u24lambda_u240.setStyle(Paint.Style.STROKE);
        $this$stroke_u24lambda_u240.setStrokeCap(Paint.Cap.ROUND);
        $this$stroke_u24lambda_u240.setStrokeJoin(Paint.Join.ROUND);
        this.stroke = $this$stroke_u24lambda_u240;
        Paint $this$textPaint_u24lambda_u241 = new Paint(1);
        $this$textPaint_u24lambda_u241.setTextAlign(Paint.Align.CENTER);
        $this$textPaint_u24lambda_u241.setTypeface(Typeface.create("sans-serif-medium", 1));
        $this$textPaint_u24lambda_u241.setLetterSpacing(0.34f);
        this.textPaint = $this$textPaint_u24lambda_u241;
        this.wave = new Path();
        this.logo = new Path();
        this.spark = new Path();
        this.oval = new RectF();
        this.rot = new Matrix();
        this.pn = 38;
        int i = this.pn;
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = ((i2 * 7919) % 1000) / 1000.0f;
        }
        this.psx = fArr;
        int i3 = this.pn;
        float[] fArr2 = new float[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr2[i4] = ((i4 * 6151) % 1000) / 1000.0f;
        }
        this.psy = fArr2;
        int i5 = this.pn;
        float[] fArr3 = new float[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            fArr3[i6] = ((((i6 * 131) % 100) / 100.0f) * 0.012f) + 0.004f;
        }
        this.psp = fArr3;
        int i7 = this.pn;
        float[] fArr4 = new float[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            fArr4[i8] = ((((i8 * 53) % 100) / 100.0f) * 1.7f) + 0.7f;
        }
        this.psz = fArr4;
        int i9 = this.pn;
        float[] fArr5 = new float[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            fArr5[i10] = (((i10 * 97) % 100) / 100.0f) * 6.28f;
        }
        this.pph = fArr5;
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

    public final float getOrbSide() {
        return this.orbSide;
    }

    public final void setOrbSide(float f) {
        this.orbSide = f;
    }

    public final boolean getFullScreen() {
        return this.fullScreen;
    }

    public final void setFullScreen(boolean z) {
        this.fullScreen = z;
    }

    public final Function0<PointF> getCenterProvider() {
        return (Function0<PointF>) this.centerProvider;
    }

    public final void setCenterProvider(Function0<? extends PointF> function0) {
        this.centerProvider = (Function0<PointF>) function0;
    }

    /* JADX INFO: compiled from: LogoOrbView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/candy/assistant/LogoOrbView$Companion;", "", "<init>", "()V", "COUNT", "", "NAMES", "", "", "getNAMES", "()Ljava/util/List;", "HINTS", "getHINTS", "PAL", "", "", "[[I", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getNAMES() {
            return LogoOrbView.NAMES;
        }

        public final List<String> getHINTS() {
            return LogoOrbView.HINTS;
        }
    }

    public final void setStyle(int value) {
        this.style = RangesKt.coerceIn(value, 0, 11);
        invalidate();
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
    protected void onVisibilityChanged(View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 0) {
            this.last = 0L;
            invalidate();
        }
    }

    private final int a(int color, int alpha) {
        return Color.argb(RangesKt.coerceIn(alpha, 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(color), Color.green(color), Color.blue(color));
    }

    private final int mixWhite(int color, float t) {
        float k = RangesKt.coerceIn(t, 0.0f, 1.0f);
        return Color.rgb((int) (Color.red(color) + ((255 - Color.red(color)) * k)), (int) (Color.green(color) + ((255 - Color.green(color)) * k)), (int) (Color.blue(color) + ((255 - Color.blue(color)) * k)));
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        float fFloatValue;
        Function0<? extends PointF> function0;
        Intrinsics.checkNotNullParameter(c, "c");
        if (getWidth() > 0 && getHeight() > 0) {
            long now = System.nanoTime();
            float dt = this.last == 0 ? 0.016f : RangesKt.coerceIn((now - this.last) / 1.0E9f, 0.0f, 0.05f);
            this.last = now;
            this.time += ((this.level * 1.3f) + 1.0f) * dt;
            switch (WhenMappings.$EnumSwitchMapping$0[this.voiceState.ordinal()]) {
                case 1:
                    Function0<Float> function1 = this.micLevelSource;
                    fFloatValue = function1 == null ? 0.0f : function1.invoke().floatValue();
                    break;
                case 2:
                    Function0<Float> function2 = this.speechLevelSource;
                    fFloatValue = function2 == null ? 0.0f : function2.invoke().floatValue();
                    break;
                case 3:
                    fFloatValue = (((float) Math.sin(this.time * 5.0f)) * 0.12f) + 0.22f;
                    break;
                default:
                    fFloatValue = 0.0f;
                    break;
            }
            float target = RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f);
            this.level += (target - this.level) * (1.0f - ((float) Math.exp((-dt) / (target > this.level ? 0.045f : 0.18f))));
            int[] pal = PAL[this.style];
            int ca = pal[0];
            int cb = pal[1];
            int cg = pal[2];
            float w = getWidth();
            float h = getHeight();
            PointF pointFInvoke = null;
            if (this.fullScreen && (function0 = this.centerProvider) != null) {
                pointFInvoke = function0.invoke();
            }
            PointF cp = pointFInvoke;
            float cx = cp != null ? cp.x : w / 2.0f;
            float cy = cp != null ? cp.y : h / 2.0f;
            float side = this.orbSide > 0.0f ? this.orbSide : Math.min(w, h);
            float r = this.radiusFactor * side * ((((float) Math.sin(this.time * 1.7f)) * 0.02f) + 1.0f + (this.level * 0.09f));
            float boost = this.active ? 1.0f : 0.8f;
            float reach = this.fullScreen ? Math.max(Math.max((float) Math.hypot(cx, cy), (float) Math.hypot(w - cx, cy)), Math.max((float) Math.hypot(cx, h - cy), (float) Math.hypot(w - cx, h - cy))) : Math.min(w, h) / 2.0f;
            ambient(c, w, h, cx, cy, r, reach, boost, ca, cb, cg);
            orb(c, cx, cy, r, boost, ca, cb, cg);
            if (this.running) {
                postInvalidateOnAnimation();
            }
        }
    }

    private final void ambient(Canvas c, float w, float h, float cx, float cy, float r, float reach, float boost, int ca, int cb, int cg) {
        float gr;
        float f = cx;
        float freq = Math.max(r * 2.6f, (this.fullScreen ? 0.95f : 1.0f) * reach);
        float f2 = 95;
        float f3 = 30;
        this.fill.setShader(new RadialGradient(cx, cy, freq, new int[]{a(cg, (int) ((f2 * boost) + (this.level * 90))), a(cg, (int) ((34 * boost) + (this.level * f3))), 0}, new float[]{0.0f, 0.42f, 1.0f}, Shader.TileMode.CLAMP));
        c.drawCircle(f, cy, freq, this.fill);
        this.fill.setShader(null);
        float amp = ((this.level * 0.5f) + 0.42f) * r;
        int k = 0;
        for (int i = 3; k < i; i = 3) {
            this.wave.reset();
            float yBase = ((k - 1) * r * 0.3f) + cy;
            float freq2 = (k * 0.45f) + 1.4f;
            float spd = ((k * 0.35f) + 0.9f) * (k % 2 == 0 ? 1.0f : -1.0f);
            int i2 = 0;
            while (true) {
                float t = i2 / 56;
                float x = t * w;
                gr = freq;
                float env = (RangesKt.coerceIn(1.0f - (Math.abs(x - f) / Math.max(w, 1.0f)), 0.0f, 1.0f) * 0.45f) + 0.55f;
                float freq3 = freq2;
                float spd2 = spd;
                float y = (((float) Math.sin((2.0f * t * 3.1415927f * freq2) + (this.time * spd) + (k * 1.7f))) * amp * env) + yBase;
                Path path = this.wave;
                if (i2 == 0) {
                    path.moveTo(x, y);
                } else {
                    path.lineTo(x, y);
                }
                if (i2 == 56) {
                    break;
                }
                i2++;
                w = w;
                freq2 = freq3;
                spd = spd2;
                freq = gr;
            }
            int col = k == 1 ? cb : ca;
            this.stroke.setStrokeWidth(this.d * 7.0f);
            this.stroke.setColor(a(col, (int) ((22 * boost) + (this.level * f3))));
            c.drawPath(this.wave, this.stroke);
            this.stroke.setStrokeWidth((((2 - k) * 0.3f) + 1.1f) * this.d);
            this.stroke.setColor(a(col, (int) ((f2 * boost) + (this.level * 70))));
            c.drawPath(this.wave, this.stroke);
            k++;
            freq = gr;
        }
        float r0 = 1.18f * r;
        int k2 = 0;
        while (k2 < 4) {
            float p = ((this.time * ((this.level * 0.1f) + 0.16f)) + (k2 * 0.25f)) % 1.0f;
            float rad = (Math.max(reach - r0, 1.0f) * p) + r0;
            float fade = (float) Math.pow(1.0f - p, 1.6f);
            this.stroke.setStrokeWidth((2.6f - (1.6f * p)) * this.d);
            this.stroke.setColor(a(k2 % 2 == 0 ? ca : cb, (int) ((150 * fade * boost) + (this.level * 70 * fade))));
            c.drawCircle(cx, cy, rad, this.stroke);
            k2++;
            f = cx;
        }
        int i3 = 0;
        int i4 = this.pn;
        while (i3 < i4) {
            float px = (((this.psx[i3] + ((this.time * this.psp[i3]) * (i3 % 2 == 0 ? 1.0f : -1.0f))) % 1.0f) + 1.0f) % 1.0f;
            float py = (((this.psy[i3] - ((this.time * this.psp[i3]) * 0.8f)) % 1.0f) + 1.0f) % 1.0f;
            float tw = (((float) Math.sin((this.time * ((this.psp[i3] * 60.0f) + 1.4f)) + this.pph[i3])) * 0.5f) + 0.5f;
            this.fill.setColor(a(i3 % 3 == 0 ? cb : ca, (int) ((40 + (150 * tw)) * boost)));
            c.drawCircle(px * w, py * h, this.psz[i3] * this.d * ((this.level * 0.5f) + 1.0f), this.fill);
            i3++;
            r0 = r0;
        }
    }

    static /* synthetic */ void ring$default(LogoOrbView logoOrbView, Canvas canvas, float f, float f2, float f3, float f4, int[] iArr, float f5, int i, int i2, Object obj) {
        logoOrbView.ring(canvas, f, f2, f3, f4, iArr, f5, (i2 & 128) != 0 ? 255 : i);
    }

    private final void ring(Canvas c, float cx, float cy, float rad, float wd, int[] colors, float deg, int alpha) {
        this.stroke.setStrokeWidth(wd);
        SweepGradient sg = new SweepGradient(cx, cy, colors, (float[]) null);
        this.rot.reset();
        this.rot.postRotate(deg, cx, cy);
        sg.setLocalMatrix(this.rot);
        this.stroke.setShader(sg);
        this.stroke.setAlpha(alpha);
        c.drawCircle(cx, cy, rad, this.stroke);
        this.stroke.setShader(null);
        this.stroke.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
    }

    private final void orb(Canvas c, float cx, float cy, float r, float boost, int ca, int cb, int cg) {
        this.fill.setShader(new RadialGradient(cx, cy, r * 1.9f, new int[]{0, a(cg, (int) ((120 * boost) + (this.level * 110))), a(cg, (int) (30 * boost)), 0}, new float[]{0.45f, 0.62f, 0.82f, 1.0f}, Shader.TileMode.CLAMP));
        c.drawCircle(cx, cy, r * 1.9f, this.fill);
        this.fill.setShader(null);
        this.stroke.setStrokeWidth(this.d * 2.0f);
        this.stroke.setColor(a(ca, (int) (170 * boost)));
        for (int i = 0; i < 54; i++) {
            float ang = ((i / 54) * 2.0f * 3.1415927f) + (this.time * 0.2f);
            float wv = (((float) Math.sin((5.0f * ang) + (this.time * 4.0f))) * 0.5f) + 0.5f;
            float len = r * ((((this.level * 0.55f) + 0.1f) * wv) + 0.06f);
            float b0 = r * 1.42f;
            c.drawLine(cx + (((float) Math.cos(ang)) * b0), cy + (((float) Math.sin(ang)) * b0), cx + (((float) Math.cos(ang)) * (b0 + len)), cy + (((float) Math.sin(ang)) * (b0 + len)), this.stroke);
        }
        ring$default(this, c, cx, cy, r * 1.16f, this.d * 2.6f, new int[]{0, ca, cb, ca, 0}, this.time * 80.0f, 0, 128, null);
        ring(c, cx, cy, r * 1.3f, this.d * 1.4f, new int[]{0, cb, ca, 0}, (-this.time) * 55.0f, 170);
        this.fill.setShader(new RadialGradient(cx - (r * 0.2f), cy - (0.35f * r), r * 1.25f, new int[]{-13952474, -15922670, -16448504}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
        c.drawCircle(cx, cy, r, this.fill);
        this.fill.setShader(null);
        this.fill.setColor(a(cg, (int) (26 + (this.level * 40))));
        c.drawCircle(cx, cy, r, this.fill);
        this.stroke.setStrokeWidth(this.d * 1.8f);
        this.stroke.setShader(new LinearGradient(cx - r, cy - r, cx + r, cy + r, new int[]{ca, cb, ca}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawCircle(cx, cy, r, this.stroke);
        this.stroke.setShader(null);
        this.stroke.setStrokeWidth(this.d * 0.8f);
        this.stroke.setColor(a(ca, 70));
        c.drawCircle(cx, cy, r * 0.88f, this.stroke);
        this.oval.set(cx - (0.62f * r), cy - (0.88f * r), (r * 0.1f) + cx, cy - (0.34f * r));
        this.fill.setColor(a(-1, 34));
        c.drawOval(this.oval, this.fill);
        drawLogo(c, cx, cy, r, ca, cb);
        if (r > this.d * 24.0f) {
            this.textPaint.setTextSize(0.17f * r);
            this.textPaint.setColor(a(-1, 215));
            c.drawText("CANDY", cx, (0.76f * r) + cy, this.textPaint);
        }
    }

    private final void poly(Path p, float s, float... xy) {
        for (int i = 0; i < xy.length; i += 2) {
            float x = xy[i] * s;
            float y = xy[i + 1] * s;
            if (i == 0) {
                p.moveTo(x, y);
            } else {
                p.lineTo(x, y);
            }
        }
    }

    private final void drawLogo(Canvas c, float cx, float cy, float r, int ca, int cb) {
        float s = 0.46f * r;
        float pulse = (this.level * 0.1f) + 1.0f;
        float lw = 0.36f * s;
        boolean sparkOn = this.style == 11;
        this.logo.reset();
        this.logo.moveTo(s * 0.68f, (-s) * 0.78f);
        this.logo.cubicTo((-s) * 0.92f, (-s) * 1.12f, (-s) * 1.08f, s * 1.12f, s * 0.68f, s * 0.78f);
        if (this.style == 7) {
            lw = s * 0.3f;
        }
        if (this.style == 8) {
            lw = s * 0.25f;
        }
        if (this.style == 9) {
            lw = s * 0.32f;
        }
        float lw2 = lw;
        c.save();
        c.translate(cx, cy - (r * 0.06f));
        c.scale(pulse, pulse);
        LinearGradient body = new LinearGradient(0.0f, -s, 0.0f, s, new int[]{mixWhite(ca, 0.6f), ca, cb}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.stroke.setStrokeWidth(lw2 * 2.0f);
        this.stroke.setColor(a(ca, (int) (60 + (this.level * 120))));
        c.drawPath(this.logo, this.stroke);
        this.stroke.setStrokeWidth(lw2);
        this.stroke.setShader(body);
        this.stroke.setStrokeJoin((this.style == 0 || this.style == 9) ? Paint.Join.MITER : Paint.Join.ROUND);
        this.stroke.setStrokeCap(this.style == 0 ? Paint.Cap.SQUARE : Paint.Cap.ROUND);
        c.drawPath(this.logo, this.stroke);
        this.stroke.setShader(null);
        this.stroke.setStrokeJoin(Paint.Join.ROUND);
        this.stroke.setStrokeCap(Paint.Cap.ROUND);
        if (this.style == 8) {
            c.save();
            c.translate(0.0f, 0.28f * s);
            c.scale(0.62f, 0.62f);
            this.stroke.setStrokeWidth(lw2 * 1.1f);
            this.stroke.setColor(a(cb, 150));
            c.drawPath(this.logo, this.stroke);
            c.restore();
        }
        if (sparkOn) {
            float sp = ((((float) Math.sin(this.time * 3.0f)) * 0.06f) + 0.3f + (this.level * 0.08f)) * s;
            float sy = (-s) * 1.12f;
            this.spark.reset();
            this.spark.moveTo(0.0f, sy - sp);
            this.spark.quadTo(0.0f, sy, 0.0f + sp, sy);
            this.spark.quadTo(0.0f, sy, 0.0f, sy + sp);
            this.spark.quadTo(0.0f, sy, 0.0f - sp, sy);
            this.spark.quadTo(0.0f, sy, 0.0f, sy - sp);
            this.fill.setColor(-1);
            c.drawPath(this.spark, this.fill);
        }
        c.restore();
    }
}
