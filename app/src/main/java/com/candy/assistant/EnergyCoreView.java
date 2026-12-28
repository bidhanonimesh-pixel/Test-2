package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.SystemClock;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EnergyCoreView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 x2\u00020\u0001:\u0003vwxB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001eJ\u000e\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020 J\b\u0010V\u001a\u00020 H\u0014J\b\u0010W\u001a\u00020 H\u0014J\u0010\u0010X\u001a\u00020 2\u0006\u0010Y\u001a\u00020\u0007H\u0016J(\u0010Z\u001a\u00020 2\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010[\u001a\u00020\u001e2\u0006\u0010\\\u001a\u00020\u001e2\u0006\u0010]\u001a\u00020\u001eH\u0014J\u0010\u0010^\u001a\u00020 2\u0006\u0010_\u001a\u00020`H\u0016J\b\u0010a\u001a\u00020 H\u0002J\b\u0010b\u001a\u00020+H\u0002J\b\u0010c\u001a\u00020 H\u0002J\u0018\u0010d\u001a\u00020\u001e2\u0006\u0010e\u001a\u00020\u001e2\u0006\u0010f\u001a\u00020\u001eH\u0002J \u0010g\u001a\u00020\u001e2\u0006\u0010h\u001a\u00020\u001e2\u0006\u0010i\u001a\u00020\u001e2\u0006\u0010j\u001a\u00020\u0015H\u0002J\b\u0010k\u001a\u00020 H\u0002J\u0010\u0010l\u001a\u00020 2\u0006\u0010m\u001a\u00020NH\u0002J\u0010\u0010n\u001a\u00020\u00152\u0006\u0010#\u001a\u00020-H\u0002J\u0010\u0010o\u001a\u00020 2\u0006\u0010p\u001a\u00020\u0015H\u0002J\u0010\u0010q\u001a\u00020 2\u0006\u0010e\u001a\u00020rH\u0014J \u0010s\u001a\u00020 2\u0006\u0010e\u001a\u00020r2\u0006\u0010m\u001a\u00020N2\u0006\u0010t\u001a\u00020\u0015H\u0002J\u0010\u0010u\u001a\u00020 2\u0006\u0010e\u001a\u00020rH\u0002R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006y"}, d2 = {"Lcom/candy/assistant/EnergyCoreView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "v", "", "active", "getActive", "()Z", "setActive", "(Z)V", "Lcom/candy/assistant/VoiceState;", "voiceState", "getVoiceState", "()Lcom/candy/assistant/VoiceState;", "setVoiceState", "(Lcom/candy/assistant/VoiceState;)V", "micLevelSource", "Lkotlin/Function0;", "", "getMicLevelSource", "()Lkotlin/jvm/functions/Function0;", "setMicLevelSource", "(Lkotlin/jvm/functions/Function0;)V", "speechLevelSource", "getSpeechLevelSource", "setSpeechLevelSource", "micStyleIndex", "", "setMicStyle", "", "index", "setTheme", "t", "Lcom/candy/assistant/CandyTheme;", "showError", "d", "theme", "errorUntil", "", "mode", "Lcom/candy/assistant/EnergyCoreView$Mode;", "w", "", "attached", "lastNanos", "clock", "micS", "spS", "angA", "angB", "angC", "angP", "angPart", "angShim", "ripple", "wavePh", "tHalo", "tSpin", "tRing", "tPart", "tCore", "cx", "cy", "rr", "oval", "Landroid/graphics/RectF;", "clip", "Landroid/graphics/Path;", "wave", "fill", "Landroid/graphics/Paint;", "line", "dash", "glyph", "normal", "Lcom/candy/assistant/EnergyCoreView$Palette;", "warn", "pBase", "pRad", "pDir", "pSize", "bCos", "bSin", "onAttachedToWindow", "onDetachedFromWindow", "onVisibilityAggregated", "isVisible", "onSizeChanged", "h", "ow", "oh", "onInitializeAccessibilityNodeInfo", "info", "Landroid/view/accessibility/AccessibilityNodeInfo;", "refreshMode", "computeMode", "updateDescription", "a", "c", "alpha", "mixc", "x", "y", "f", "rebuild", "build", "p", "wsum", "step", "dt", "onDraw", "Landroid/graphics/Canvas;", "drawCore", "mul", "drawGlyph", "Mode", "Palette", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class EnergyCoreView extends View {

    @Deprecated
    public static final int BARS = 48;

    @Deprecated
    public static final float CORE = 0.54f;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long ERROR_MS = 3500;

    @Deprecated
    public static final int PARTS = 9;
    private boolean active;
    private float angA;
    private float angB;
    private float angC;
    private float angP;
    private float angPart;
    private float angShim;
    private boolean attached;
    private final float[] bCos;
    private final float[] bSin;
    private final Path clip;
    private float clock;
    private float cx;
    private float cy;
    private final float d;
    private final Paint dash;
    private long errorUntil;
    private final Paint fill;
    private final Paint glyph;
    private long lastNanos;
    private final Paint line;
    private Function0<Float> micLevelSource;
    private float micS;
    private int micStyleIndex;
    private Mode mode;
    private Palette normal;
    private final RectF oval;
    private final float[] pBase;
    private final float[] pDir;
    private final float[] pRad;
    private final float[] pSize;
    private float ripple;
    private float rr;
    private float spS;
    private Function0<Float> speechLevelSource;
    private final float[] tCore;
    private final float[] tHalo;
    private final float[] tPart;
    private final float[] tRing;
    private final float[] tSpin;
    private CandyTheme theme;
    private VoiceState voiceState;
    private final float[] w;
    private Palette warn;
    private final Path wave;
    private float wavePh;

    /* JADX INFO: compiled from: EnergyCoreView.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
            int[] iArr2 = new int[Mode.values().length];
            try {
                iArr2[Mode.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[Mode.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[Mode.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[Mode.LISTENING.ordinal()] = 4;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[Mode.PROCESSING.ordinal()] = 5;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[Mode.SPEAKING.ordinal()] = 6;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnergyCoreView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.voiceState = VoiceState.IDLE;
        this.d = getResources().getDisplayMetrics().density;
        this.theme = CandyThemes.INSTANCE.getAurora();
        this.mode = Mode.STOPPED;
        float[] it = new float[6];
        it[0] = 1.0f;
        this.w = it;
        this.tHalo = new float[]{0.16f, 0.42f, 0.55f, 0.62f, 0.62f, 0.55f};
        this.tSpin = new float[]{0.18f, 0.6f, 0.9f, 2.2f, 1.2f, 0.35f};
        this.tRing = new float[]{0.38f, 0.8f, 0.9f, 1.0f, 0.95f, 0.85f};
        this.tPart = new float[]{0.25f, 0.7f, 0.85f, 1.0f, 0.9f, 0.3f};
        this.tCore = new float[]{0.62f, 0.95f, 1.0f, 1.0f, 1.0f, 0.95f};
        this.oval = new RectF();
        this.clip = new Path();
        this.wave = new Path();
        Paint $this$fill_u24lambda_u241 = new Paint(1);
        $this$fill_u24lambda_u241.setStyle(Paint.Style.FILL);
        this.fill = $this$fill_u24lambda_u241;
        Paint $this$line_u24lambda_u242 = new Paint(1);
        $this$line_u24lambda_u242.setStyle(Paint.Style.STROKE);
        $this$line_u24lambda_u242.setStrokeCap(Paint.Cap.ROUND);
        this.line = $this$line_u24lambda_u242;
        Paint $this$dash_u24lambda_u243 = new Paint(1);
        $this$dash_u24lambda_u243.setStyle(Paint.Style.STROKE);
        this.dash = $this$dash_u24lambda_u243;
        Paint $this$glyph_u24lambda_u244 = new Paint(1);
        $this$glyph_u24lambda_u244.setColor(-1);
        this.glyph = $this$glyph_u24lambda_u244;
        this.normal = new Palette(-16711681, -65281, -16776961);
        this.warn = new Palette(Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 122, 66), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 72, 72), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 178, 64));
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            fArr[i] = ((i * 360.0f) / 9) + ((i % 3) * 11.0f);
        }
        this.pBase = fArr;
        float[] fArr2 = new float[9];
        for (int i2 = 0; i2 < 9; i2++) {
            fArr2[i2] = ((((i2 * 7) % 5) / 4.0f) * 0.15f) + 0.8f;
        }
        this.pRad = fArr2;
        float[] fArr3 = new float[9];
        for (int i3 = 0; i3 < 9; i3++) {
            fArr3[i3] = i3 % 2 == 0 ? 1.0f : -0.7f;
        }
        this.pDir = fArr3;
        float[] fArr4 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            fArr4[i4] = ((((i4 * 5) % 4) / 3.0f) * 0.9f) + 0.8f;
        }
        this.pSize = fArr4;
        float[] fArr5 = new float[48];
        for (int i5 = 0; i5 < 48; i5++) {
            fArr5[i5] = (float) Math.cos(((((double) (i5 * 2)) * 3.141592653589793d) / ((double) 48)) - 1.5707963267948966d);
        }
        this.bCos = fArr5;
        float[] fArr6 = new float[48];
        for (int i6 = 0; i6 < 48; i6++) {
            fArr6[i6] = (float) Math.sin(((((double) (i6 * 2)) * 3.141592653589793d) / ((double) 48)) - 1.5707963267948966d);
        }
        this.bSin = fArr6;
        setImportantForAccessibility(1);
        updateDescription();
        rebuild();
    }

    /* JADX INFO: compiled from: EnergyCoreView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/candy/assistant/EnergyCoreView$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "STOPPED", "IDLE", "LISTENING", "PROCESSING", "SPEAKING", "ERROR", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private enum Mode {
        STOPPED,
        IDLE,
        LISTENING,
        PROCESSING,
        SPEAKING,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    public final boolean getActive() {
        return this.active;
    }

    public final void setActive(boolean v) {
        if (this.active == v) {
            return;
        }
        this.active = v;
        if (v) {
            this.errorUntil = 0L;
        }
        refreshMode();
    }

    public final VoiceState getVoiceState() {
        return this.voiceState;
    }

    public final void setVoiceState(VoiceState v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.voiceState = v;
        refreshMode();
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

    public final void setMicStyle(int index) {
        this.micStyleIndex = RangesKt.coerceIn(index, 0, 14);
        rebuild();
        invalidate();
    }

    public final void setTheme(CandyTheme t) {
        Intrinsics.checkNotNullParameter(t, "t");
        this.theme = t;
        rebuild();
        invalidate();
    }

    public final void showError() {
        this.errorUntil = SystemClock.uptimeMillis() + ERROR_MS;
        refreshMode();
    }

    /* JADX INFO: compiled from: EnergyCoreView.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001c\u0010!\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/candy/assistant/EnergyCoreView$Palette;", "", "c1", "", "c2", "c3", "<init>", "(III)V", "getC1", "()I", "getC2", "getC3", "halo", "Landroid/graphics/Shader;", "getHalo", "()Landroid/graphics/Shader;", "setHalo", "(Landroid/graphics/Shader;)V", "cometA", "getCometA", "setCometA", "cometC", "getCometC", "setCometC", "core", "getCore", "setCore", "gloss", "getGloss", "setGloss", "rim", "getRim", "setRim", "shimmer", "getShimmer", "setShimmer", "bars", "", "getBars", "()[I", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Palette {
        private final int[] bars = new int[48];
        private final int c1;
        private final int c2;
        private final int c3;
        private Shader cometA;
        private Shader cometC;
        private Shader core;
        private Shader gloss;
        private Shader halo;
        private Shader rim;
        private Shader shimmer;

        public Palette(int c1, int c2, int c3) {
            this.c1 = c1;
            this.c2 = c2;
            this.c3 = c3;
        }

        public final int getC1() {
            return this.c1;
        }

        public final int getC2() {
            return this.c2;
        }

        public final int getC3() {
            return this.c3;
        }

        public final Shader getHalo() {
            return this.halo;
        }

        public final void setHalo(Shader shader) {
            this.halo = shader;
        }

        public final Shader getCometA() {
            return this.cometA;
        }

        public final void setCometA(Shader shader) {
            this.cometA = shader;
        }

        public final Shader getCometC() {
            return this.cometC;
        }

        public final void setCometC(Shader shader) {
            this.cometC = shader;
        }

        public final Shader getCore() {
            return this.core;
        }

        public final void setCore(Shader shader) {
            this.core = shader;
        }

        public final Shader getGloss() {
            return this.gloss;
        }

        public final void setGloss(Shader shader) {
            this.gloss = shader;
        }

        public final Shader getRim() {
            return this.rim;
        }

        public final void setRim(Shader shader) {
            this.rim = shader;
        }

        public final Shader getShimmer() {
            return this.shimmer;
        }

        public final void setShimmer(Shader shader) {
            this.shimmer = shader;
        }

        public final int[] getBars() {
            return this.bars;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.attached = true;
        this.lastNanos = 0L;
        invalidate();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.attached = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean isVisible) {
        super.onVisibilityAggregated(isVisible);
        if (isVisible) {
            this.lastNanos = 0L;
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int ow, int oh) {
        super.onSizeChanged(w, h, ow, oh);
        rebuild();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(info);
        info.setClassName("android.widget.Button");
    }

    private final void refreshMode() {
        Mode m = computeMode();
        if (m != this.mode) {
            this.mode = m;
            updateDescription();
        }
        if (this.attached) {
            invalidate();
        }
    }

    private final Mode computeMode() {
        if (SystemClock.uptimeMillis() < this.errorUntil) {
            return Mode.ERROR;
        }
        if (!this.active) {
            return Mode.STOPPED;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[this.voiceState.ordinal()]) {
            case 1:
                return Mode.IDLE;
            case 2:
                return Mode.LISTENING;
            case 3:
                return Mode.PROCESSING;
            case 4:
                return Mode.SPEAKING;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void updateDescription() {
        String str;
        switch (WhenMappings.$EnumSwitchMapping$1[this.mode.ordinal()]) {
            case 1:
                str = "Start Candy voice assistant";
                break;
            case 2:
                str = "Candy voice assistant needs attention. Tap to toggle";
                break;
            case 3:
                str = "Stop Candy voice assistant";
                break;
            case 4:
                str = "Stop Candy voice assistant. Listening";
                break;
            case 5:
                str = "Stop Candy voice assistant. Thinking";
                break;
            case 6:
                str = "Stop Candy voice assistant. Speaking";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        setContentDescription(str);
    }

    private final int a(int c, int alpha) {
        return (16777215 & c) | (RangesKt.coerceIn(alpha, 0, KotlinVersion.MAX_COMPONENT_VALUE) << 24);
    }

    private static final int mixc$ch(float $f, int p, int q) {
        return RangesKt.coerceIn((int) (p + ((q - p) * $f)), 0, KotlinVersion.MAX_COMPONENT_VALUE);
    }

    private final int mixc(int x, int y, float f) {
        return Color.rgb(mixc$ch(f, Color.red(x), Color.red(y)), mixc$ch(f, Color.green(x), Color.green(y)), mixc$ch(f, Color.blue(x), Color.blue(y)));
    }

    private final void rebuild() {
        this.normal = new Palette(this.theme.getAccent(), this.theme.getAccent2(), this.theme.getAccent3());
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        this.cx = getWidth() / 2.0f;
        this.cy = getHeight() / 2.0f;
        this.rr = Math.min(getWidth(), getHeight()) / 2.0f;
        this.clip.reset();
        this.clip.addCircle(this.cx, this.cy, this.rr * 0.54f * 0.93f, Path.Direction.CW);
        build(this.normal);
        build(this.warn);
        this.dash.setPathEffect(new DashPathEffect(new float[]{this.d * 5.0f, this.d * 4.0f}, 0.0f));
    }

    private final void build(Palette p) {
        int clear = a(p.getC1(), 0);
        float coreR = this.rr * 0.54f;
        p.setHalo(new RadialGradient(this.cx, this.cy, this.rr, new int[]{clear, a(p.getC2(), 0), a(p.getC2(), 120), a(p.getC1(), 52), clear}, new float[]{0.0f, 0.4f, 0.56f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
        p.setCometA(new SweepGradient(this.cx, this.cy, new int[]{a(p.getC1(), 0), a(p.getC1(), 0), a(p.getC1(), KotlinVersion.MAX_COMPONENT_VALUE)}, new float[]{0.0f, 0.55f, 1.0f}));
        p.setCometC(new SweepGradient(this.cx, this.cy, new int[]{a(p.getC2(), 0), a(p.getC2(), 0), a(p.getC2(), KotlinVersion.MAX_COMPONENT_VALUE)}, new float[]{0.0f, 0.6f, 1.0f}));
        p.setCore(new RadialGradient(this.cx - (0.25f * coreR), this.cy - (0.3f * coreR), coreR * 1.45f, new int[]{mixc(p.getC1(), -1, 0.45f), p.getC2(), mixc(p.getC2(), Color.rgb(8, 8, 36), 0.62f)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        p.setGloss(new LinearGradient(0.0f, this.cy - (0.92f * coreR), 0.0f, this.cy - (0.05f * coreR), a(-1, 125), a(-1, 0), Shader.TileMode.CLAMP));
        p.setRim(new LinearGradient(this.cx - coreR, this.cy - coreR, this.cx + coreR, this.cy + coreR, a(-1, 210), a(p.getC1(), 70), Shader.TileMode.CLAMP));
        p.setShimmer(new SweepGradient(this.cx, this.cy, new int[]{a(-1, 0), a(-1, 0), a(-1, 120), a(-1, 0)}, new float[]{0.0f, 0.55f, 0.8f, 0.86f}));
        int i = 0;
        while (i < 48) {
            float t = (i < 24 ? i : 47 - i) / 24.0f;
            p.getBars()[i] = t < 0.5f ? mixc(p.getC1(), p.getC2(), 2.0f * t) : mixc(p.getC2(), p.getC3(), (t - 0.5f) * 2.0f);
            i++;
        }
    }

    private final float wsum(float[] t) {
        float s = 0.0f;
        for (int i = 0; i < 6; i++) {
            s += this.w[i] * t[i];
        }
        return s;
    }

    private final void step(float dt) {
        float fCoerceIn;
        float tm;
        Mode m = computeMode();
        if (m != this.mode) {
            this.mode = m;
            updateDescription();
        }
        this.clock += dt;
        float k = 1.0f - ((float) Math.exp((-dt) / 0.18f));
        int i = 0;
        while (true) {
            fCoerceIn = 0.0f;
            if (i >= 6) {
                break;
            }
            float[] fArr = this.w;
            float f = fArr[i];
            if (i == this.mode.ordinal()) {
                fCoerceIn = 1.0f;
            }
            fArr[i] = f + ((fCoerceIn - this.w[i]) * k);
            i++;
        }
        if (this.mode == Mode.LISTENING) {
            Function0<Float> function0 = this.micLevelSource;
            tm = RangesKt.coerceIn(function0 != null ? function0.invoke().floatValue() : 0.0f, 0.0f, 1.0f);
        } else {
            tm = 0.0f;
        }
        if (this.mode == Mode.SPEAKING) {
            Function0<Float> function1 = this.speechLevelSource;
            fCoerceIn = RangesKt.coerceIn(function1 != null ? function1.invoke().floatValue() : 0.0f, 0.0f, 1.0f);
        }
        float ts = fCoerceIn;
        this.micS += (tm - this.micS) * (1.0f - ((float) Math.exp((-dt) / (tm > this.micS ? 0.04f : 0.16f))));
        this.spS += (ts - this.spS) * (1.0f - ((float) Math.exp((-dt) / (ts > this.spS ? 0.05f : 0.18f))));
        float spin = wsum(this.tSpin);
        this.angA = (this.angA + ((38.0f * spin) * dt)) % 360.0f;
        this.angB = (this.angB - ((24.0f * spin) * dt)) % 360.0f;
        this.angC = (this.angC + ((70.0f * spin) * dt)) % 360.0f;
        this.angP = (this.angP + (200.0f * dt)) % 360.0f;
        this.angPart = (this.angPart + (((0.4f + spin) * 22.0f) * dt)) % 360.0f;
        this.angShim = (this.angShim + (150.0f * dt)) % 360.0f;
        this.wavePh += ((this.spS * 5.0f) + 2.2f) * dt;
        this.ripple = (this.ripple + (((((this.micS * this.w[2]) + (this.spS * this.w[4])) * 0.9f) + 0.55f) * dt)) % 1.0f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (getWidth() <= 0 || this.rr <= 0.0f) {
            return;
        }
        long now = System.nanoTime();
        float dt = this.lastNanos == 0 ? 0.016f : RangesKt.coerceIn((now - this.lastNanos) / 1.0E9f, 0.0f, 0.05f);
        this.lastNanos = now;
        step(dt);
        float we = this.w[Mode.ERROR.ordinal()];
        if (we < 0.99f) {
            drawCore(c, this.normal, 1.0f - we);
        }
        if (we > 0.01f) {
            drawCore(c, this.warn, we);
        }
        drawGlyph(c);
        if (!this.attached || !isShown()) {
            return;
        }
        if (this.mode != Mode.STOPPED || this.w[0] <= 0.98f) {
            postInvalidateOnAnimation();
        } else {
            postInvalidateDelayed(50L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20, types: [android.graphics.PathEffect] */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r1v168, types: [android.graphics.Paint] */
    private final void drawCore(Canvas c, Palette p, float mul) {
        float f;
        int c1;
        int c2;
        Canvas canvas = c;
        float f2 = this.clock;
        float f3 = this.rr * 0.54f;
        int i = 2;
        float f4 = (this.micS * this.w[2]) + (this.spS * this.w[4]);
        float fWsum = wsum(this.tRing) * mul;
        float f5 = this.w[3];
        float fSin = (((float) Math.sin(f2 * 1.5f)) * 0.14f) + 0.86f;
        this.fill.setShader(p.getHalo());
        this.fill.setAlpha((int) (RangesKt.coerceIn((wsum(this.tHalo) * fSin) + (f4 * 0.35f), 0.0f, 1.0f) * 255.0f * mul));
        canvas.drawCircle(this.cx, this.cy, this.rr, this.fill);
        this.line.setStrokeWidth(this.d * 1.3f);
        this.line.setShader(p.getCometA());
        this.line.setAlpha((int) (fWsum * 255.0f));
        boolean z = true;
        float[] fArr = this.micStyleIndex == 13 ? new float[]{0.96f, 0.84f, 0.7f} : new float[]{0.95f, 0.88f, 0.8f};
        c.save();
        canvas.rotate(this.angA, this.cx, this.cy);
        int i2 = 7;
        Shader shader = null;
        if (this.micStyleIndex == 7) {
            this.line.setShader(null);
            this.line.setColor(a(p.getC1(), (int) (fWsum * 170.0f)));
            this.line.setPathEffect(new DashPathEffect(new float[]{this.d * 1.5f, this.d * 3.0f}, this.angA));
        }
        canvas.drawCircle(this.cx, this.cy, this.rr * fArr[0], this.line);
        this.line.setPathEffect(null);
        c.restore();
        this.dash.setColor(a(p.getC3(), (int) (150.0f * fWsum)));
        this.dash.setStrokeWidth(this.d * (this.micStyleIndex == 8 ? 0.65f : 1.0f));
        c.save();
        canvas.rotate(this.angB, this.cx, this.cy);
        if (this.micStyleIndex == 2 || this.micStyleIndex == 7) {
            this.dash.setPathEffect(new DashPathEffect(new float[]{this.d * 2.0f, this.d * 4.0f}, this.angB));
        }
        canvas.drawCircle(this.cx, this.cy, this.rr * fArr[1], this.dash);
        this.dash.setPathEffect(null);
        c.restore();
        this.line.setStrokeWidth(this.d * (this.micStyleIndex == 12 ? 2.3f : 1.7f));
        this.line.setShader(p.getCometC());
        this.line.setAlpha((int) (fWsum * 255.0f * (1.0f - (0.85f * f5))));
        c.save();
        canvas.rotate(this.angC, this.cx, this.cy);
        canvas.drawCircle(this.cx, this.cy, this.rr * fArr[2], this.line);
        c.restore();
        this.line.setShader(null);
        int i3 = new int[]{36, 48, 60, 72, 54, 44, 80, 96, 88, 52, 64, 40, 84, 72, 32}[this.micStyleIndex];
        float f6 = this.rr * (this.micStyleIndex == 13 ? 1.0f : 0.99f);
        int i4 = 0;
        while (i4 < i3) {
            double radians = Math.toRadians(((i4 * 360.0f) / i3) + (this.angA * (this.micStyleIndex % i == 0 ? 0.2f : -0.15f)));
            boolean z2 = i4 % ((this.micStyleIndex == i || this.micStyleIndex == i2) ? 4 : 6) == 0 ? z : false;
            float fSin2 = this.d * (z2 ? 5.0f : 2.0f) * ((((float) Math.sin((this.clock * 3.0f) + i4)) * 0.12f) + 1.0f);
            this.line.setShader(shader);
            this.line.setPathEffect((this.micStyleIndex == i2 || this.micStyleIndex == 2) ? new DashPathEffect(new float[]{this.d * 1.5f, this.d * 2.8f}, this.angA) : shader);
            this.line.setColor(a(i4 % 3 == 0 ? p.getC1() : i4 % 3 == 1 ? p.getC2() : p.getC3(), (int) ((z2 ? 205.0f : 100.0f) * fWsum * mul)));
            this.line.setStrokeWidth(this.d * (this.micStyleIndex == 12 ? 1.8f : 0.8f));
            c.drawLine((((float) Math.cos(radians)) * f6) + this.cx, (((float) Math.sin(radians)) * f6) + this.cy, (((float) Math.cos(radians)) * (f6 + fSin2)) + this.cx, (((float) Math.sin(radians)) * (f6 + fSin2)) + this.cy, this.line);
            this.line.setPathEffect(null);
            i4++;
            i2 = 7;
            i3 = i3;
            f4 = f4;
            z = true;
            i = 2;
            shader = null;
        }
        int i5 = i3;
        float f7 = f4;
        if (this.micStyleIndex == i2) {
            this.fill.setShader(null);
            for (int i6 = 0; i6 < 44; i6++) {
                double radians2 = Math.toRadians((i6 * 137.5f) + this.angPart);
                float f8 = this.rr * (((i6 % 23) / 30.0f) + 0.18f);
                this.fill.setColor(a(i6 % 3 == 0 ? p.getC2() : -1, (int) (((i6 % 5) * 25.0f) + 90.0f)));
                canvas.drawCircle(this.cx + (((float) Math.cos(radians2)) * f8), this.cy + (((float) Math.sin(radians2)) * f8), this.d * 0.75f, this.fill);
            }
        }
        if (f5 > 0.01f) {
            this.line.setStrokeWidth(this.d * 2.6f);
            this.oval.set(this.cx - (this.rr * 0.8f), this.cy - (this.rr * 0.8f), this.cx + (this.rr * 0.8f), this.cy + (this.rr * 0.8f));
            for (int i7 = 0; i7 < 3; i7++) {
                Paint paint = this.line;
                switch (i7) {
                    case 0:
                        c2 = p.getC1();
                        break;
                    case 1:
                        c2 = p.getC2();
                        break;
                    default:
                        c2 = p.getC3();
                        break;
                }
                paint.setColor(a(c2, (int) (f5 * 255.0f * mul)));
                c.drawArc(this.oval, this.angP + (i7 * 120.0f) + (((float) Math.sin(f2 * 1.7f)) * 28.0f), (((float) Math.sin((2.4f * f2) + (i7 * 2.1f))) * 35.0f) + 55.0f, false, this.line);
            }
        }
        float fWsum2 = wsum(this.tPart) * mul;
        if (fWsum2 > 0.02f) {
            int i8 = 0;
            while (i8 < 9) {
                float f9 = this.pBase[i8] + (this.angPart * this.pDir[i8]);
                float fSin3 = (this.rr * this.pRad[i8]) + (this.d * 0.8f * ((float) Math.sin((f2 * 1.3f) + i8)));
                int c3 = i8 % 3 == 0 ? p.getC1() : i8 % 3 == 1 ? p.getC2() : p.getC3();
                float f10 = this.d * this.pSize[i8];
                float f11 = fSin3 * 1.0f;
                float f12 = fWsum;
                this.oval.set(this.cx - f11, this.cy - f11, this.cx + f11, this.cy + f11);
                this.line.setStrokeWidth(1.1f * f10);
                this.line.setColor(a(c3, (int) (90.0f * fWsum2)));
                c.drawArc(this.oval, f9, (this.pDir[i8] > 0.0f ? -1.0f : 1.0f) * 16.0f, false, this.line);
                double radians3 = Math.toRadians(f9);
                this.fill.setShader(null);
                this.fill.setColor(a(c3, (int) (fWsum2 * 255.0f)));
                canvas.drawCircle(this.cx + (((float) Math.cos(radians3)) * fSin3), this.cy + (((float) Math.sin(radians3)) * fSin3), f10, this.fill);
                i8++;
                fWsum = f12;
                i5 = i5;
            }
        }
        float f13 = ((this.micS * this.w[2]) + (this.spS * this.w[4])) * 0.8f;
        if (f13 > 0.02f) {
            this.line.setStrokeWidth(this.d * 1.4f);
            int i9 = 0;
            while (i9 < 2) {
                float f14 = (this.ripple + (i9 * 0.5f)) % 1.0f;
                this.line.setColor(a(p.getC1(), (int) (200.0f * f13 * ((float) Math.pow(1.0f - f14, 1.5f)) * mul)));
                canvas.drawCircle(this.cx, this.cy, (((this.rr * 0.72f) - f3) * f14) + f3, this.line);
                i9++;
                fWsum2 = fWsum2;
                f13 = f13;
            }
            f = fWsum2;
        } else {
            f = fWsum2;
        }
        float f15 = (this.w[2] + (this.w[4] * 0.55f)) * mul;
        if (f15 > 0.02f) {
            this.line.setStrokeWidth(this.d * 1.7f);
            float f16 = this.rr * 0.6f;
            for (int i10 = 0; i10 < 48; i10++) {
                float fCoerceIn = this.rr * ((RangesKt.coerceIn((f7 * ((Math.abs(((float) Math.sin((i10 * 0.9f) + (7.0f * f2))) * ((float) Math.cos((i10 * 0.37f) - (5.0f * f2)))) * 0.65f) + 0.35f)) + 0.06f, 0.0f, 1.0f) * 0.105f) + 0.025f);
                this.line.setColor(a(p.getBars()[i10], (int) (235.0f * f15)));
                c.drawLine((this.bCos[i10] * f16) + this.cx, (this.bSin[i10] * f16) + this.cy, (this.bCos[i10] * (f16 + fCoerceIn)) + this.cx, (this.bSin[i10] * (f16 + fCoerceIn)) + this.cy, this.line);
            }
        }
        float fSin4 = (f7 * 0.06f) + 1.0f + (((float) Math.sin(f2 * 2.0f)) * 0.015f);
        c.save();
        canvas.scale(fSin4, fSin4, this.cx, this.cy);
        this.fill.setShader(p.getCore());
        this.fill.setAlpha((int) (wsum(this.tCore) * 255.0f * mul));
        canvas.drawCircle(this.cx, this.cy, f3, this.fill);
        float f17 = ((0.82f * f5) + 0.18f) * mul;
        this.fill.setShader(p.getShimmer());
        this.fill.setAlpha((int) (f17 * 255.0f));
        c.save();
        canvas.rotate(this.angShim, this.cx, this.cy);
        canvas.drawCircle(this.cx, this.cy, 0.97f * f3, this.fill);
        c.restore();
        float f18 = this.w[4];
        if (f18 > 0.01f) {
            c.save();
            canvas.clipPath(this.clip);
            float f19 = ((this.spS * 0.55f) + 0.1f) * f3;
            this.line.setShader(null);
            int i11 = 0;
            while (i11 < 3) {
                this.wave.reset();
                int i12 = 0;
                while (true) {
                    float f20 = ((i12 / 24) * 2.0f) - 1.0f;
                    float f21 = f17;
                    float f22 = f;
                    float f23 = f5;
                    float f24 = f2;
                    float fPow = (float) Math.pow(1.0f - (f20 * f20), 1.2f);
                    float f25 = this.cx + (f20 * f3);
                    float f26 = f19;
                    float fSin5 = this.cy + (f19 * fPow * ((float) Math.sin((((i11 * 0.9f) + 2.4f) * f20 * 3.1415927f) + (this.wavePh * ((i11 * 0.35f) + 1.0f)) + (i11 * 1.7f))));
                    Path path = this.wave;
                    if (i12 == 0) {
                        path.moveTo(f25, fSin5);
                    } else {
                        path.lineTo(f25, fSin5);
                    }
                    if (i12 != 24) {
                        i12++;
                        f5 = f23;
                        f = f22;
                        f17 = f21;
                        f2 = f24;
                        f19 = f26;
                    } else {
                        this.line.setStrokeWidth(this.d * (i11 == 0 ? 2.0f : 1.3f));
                        Paint paint2 = this.line;
                        switch (i11) {
                            case 0:
                                c1 = -1;
                                break;
                            case 1:
                                c1 = p.getC1();
                                break;
                            default:
                                c1 = p.getC3();
                                break;
                        }
                        paint2.setColor(a(c1, (int) (235.0f * f18 * mul * (i11 == 0 ? 1.0f : 0.8f))));
                        canvas = c;
                        canvas.drawPath(this.wave, this.line);
                        i11++;
                        f5 = f23;
                        f = f22;
                        f17 = f21;
                        f2 = f24;
                        f19 = f26;
                    }
                }
            }
            c.restore();
        }
        this.fill.setShader(p.getGloss());
        this.fill.setAlpha((int) (mul * 255.0f));
        this.oval.set(this.cx - (0.78f * f3), this.cy - (0.92f * f3), this.cx + (0.78f * f3), this.cy - (0.05f * f3));
        canvas.drawOval(this.oval, this.fill);
        this.line.setShader(p.getRim());
        this.line.setStrokeWidth(this.d * 1.3f);
        this.line.setAlpha((int) (mul * 255.0f));
        canvas.drawCircle(this.cx, this.cy, f3, this.line);
        this.line.setShader(null);
        this.fill.setShader(null);
        c.restore();
    }

    private final void drawGlyph(Canvas c) {
        float ga = (1.0f - this.w[4]) * (this.w[0] > 0.5f ? 0.85f : 1.0f);
        if (ga <= 0.02f) {
            return;
        }
        this.glyph.setAlpha((int) (255.0f * ga));
        boolean running = this.mode == Mode.LISTENING || this.mode == Mode.PROCESSING;
        Icons.INSTANCE.draw(c, running ? 3 : 2, this.cx, this.cy, 1.05f * this.rr * 0.54f, this.glyph);
    }

    /* JADX INFO: compiled from: EnergyCoreView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/candy/assistant/EnergyCoreView$Companion;", "", "<init>", "()V", "BARS", "", "PARTS", "CORE", "", "ERROR_MS", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
