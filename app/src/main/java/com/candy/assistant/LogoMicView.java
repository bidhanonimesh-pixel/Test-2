package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.view.View;
import java.util.List;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LogoMicView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0018\u0018\u0000 \\2\u00020\u0001:\u0001\\B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u00102\u001a\u0002032\u0006\u00104\u001a\u00020#J\b\u00105\u001a\u000203H\u0014J\b\u00106\u001a\u000203H\u0014J\u0010\u00107\u001a\u0002032\u0006\u00108\u001a\u00020#H\u0014J\u0018\u00109\u001a\u00020#2\u0006\u0010:\u001a\u00020#2\u0006\u0010;\u001a\u00020#H\u0002J\u0010\u0010<\u001a\u0002032\u0006\u0010=\u001a\u00020>H\u0014JJ\u0010?\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u00142\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00142\b\b\u0002\u0010;\u001a\u00020#H\u0002JH\u0010G\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010H\u001a\u00020\u00142\u0006\u0010I\u001a\u00020#2\u0006\u0010J\u001a\u00020\u00142\u0006\u0010:\u001a\u00020#2\u0006\u0010K\u001a\u00020\u0014H\u0002J@\u0010L\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u00020#2\u0006\u0010P\u001a\u00020#H\u0002J0\u0010Q\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00142\u0006\u0010R\u001a\u00020#H\u0002J@\u0010S\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u00020#2\u0006\u0010P\u001a\u00020#H\u0002J@\u0010T\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u00020#2\u0006\u0010P\u001a\u00020#H\u0002J@\u0010U\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u00020#2\u0006\u0010P\u001a\u00020#H\u0002J@\u0010V\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u00020#2\u0006\u0010P\u001a\u00020#H\u0002J@\u0010W\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u00020#2\u0006\u0010P\u001a\u00020#H\u0002J@\u0010X\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u00020#2\u0006\u0010P\u001a\u00020#H\u0002J@\u0010Y\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u00020#2\u0006\u0010P\u001a\u00020#H\u0002J@\u0010Z\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u00020#2\u0006\u0010P\u001a\u00020#H\u0002J@\u0010[\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u00020#2\u0006\u0010P\u001a\u00020#H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/candy/assistant/LogoMicView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "active", "", "getActive", "()Z", "setActive", "(Z)V", "voiceState", "Lcom/candy/assistant/VoiceState;", "getVoiceState", "()Lcom/candy/assistant/VoiceState;", "setVoiceState", "(Lcom/candy/assistant/VoiceState;)V", "micLevelSource", "Lkotlin/Function0;", "", "getMicLevelSource", "()Lkotlin/jvm/functions/Function0;", "setMicLevelSource", "(Lkotlin/jvm/functions/Function0;)V", "speechLevelSource", "getSpeechLevelSource", "setSpeechLevelSource", "radiusFactor", "getRadiusFactor", "()F", "setRadiusFactor", "(F)V", "d", "style", "", "time", "last", "", "running", "level", "fill", "Landroid/graphics/Paint;", "stroke", "path", "Landroid/graphics/Path;", "oval", "Landroid/graphics/RectF;", "logoPath", "logoW", "setStyle", "", "value", "onAttachedToWindow", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "a", "color", "alpha", "onDraw", "c", "Landroid/graphics/Canvas;", "ring", "cx", "cy", "rad", "w", "colors", "", "rot", "bars", "r0", "count", "maxLen", "width", "core", "r", "c1", "c2", "c3", "logo", "accent", "neonHalo", "goldCrown", "plasma", "prism", "flare", "crystal", "cosmic", "petals", "ripple", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class LogoMicView extends View {
    private boolean active;
    private final float d;
    private final Paint fill;
    private long last;
    private float level;
    private final Path logoPath;
    private float logoW;
    private Function0<Float> micLevelSource;
    private final RectF oval;
    private final Path path;
    private float radiusFactor;
    private boolean running;
    private Function0<Float> speechLevelSource;
    private final Paint stroke;
    private int style;
    private float time;
    private VoiceState voiceState;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> NAMES = CollectionsKt.listOf((Object[]) new String[]{"Neon Halo", "Royal Gold", "Plasma Pulse", "Emerald Prism", "Crimson Flare", "Ice Crystal", "Cosmic Orbit", "Rose Quartz", "Quantum Ripple"});
    private static final List<String> HINTS = CollectionsKt.listOf((Object[]) new String[]{"Cyan-violet sweeping halo with voice bars", "Golden crown rays on a deep black core", "Magenta plasma ring that surges with sound", "Emerald facets with a prism glow", "Fiery flare spikes that burst when Candy speaks", "Frozen crystal spikes with icy shimmer", "Indigo orbits with travelling stars", "Rose-gold petals that bloom with your voice", "Rainbow ripples spreading from the logo"});
    private static final int[][] PAL = {new int[]{-14489857, -9806593, -5223169}, new int[]{-10645, -26066, -3656}, new int[]{-49717, -7656449, -12747777}, new int[]{-13893712, -16731228, -4784277}, new int[]{-46531, -24804, -7558}, new int[]{-4197121, -11553025, -1}, new int[]{-8754177, -13747201, -8588289}, new int[]{-19513, -41837, -9816}, new int[]{-45715, -13246209, -7536819}};

    /* JADX INFO: compiled from: LogoMicView.kt */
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
    public LogoMicView(Context context) {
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
        this.path = new Path();
        this.oval = new RectF();
        this.logoPath = new Path();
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

    /* JADX INFO: compiled from: LogoMicView.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/candy/assistant/LogoMicView$Companion;", "", "<init>", "()V", "NAMES", "", "", "getNAMES", "()Ljava/util/List;", "HINTS", "getHINTS", "PAL", "", "", "[[I", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getNAMES() {
            return LogoMicView.NAMES;
        }

        public final List<String> getHINTS() {
            return LogoMicView.HINTS;
        }
    }

    public final void setStyle(int value) {
        this.style = RangesKt.coerceIn(value, 0, 8);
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

    private final int a(int color, int alpha) {
        return Color.argb(RangesKt.coerceIn(alpha, 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(color), Color.green(color), Color.blue(color));
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        float fFloatValue;
        float cy;
        float cx;
        int c2;
        Intrinsics.checkNotNullParameter(c, "c");
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        long now = System.nanoTime();
        float dt = this.last == 0 ? 0.016f : RangesKt.coerceIn((now - this.last) / 1.0E9f, 0.0f, 0.05f);
        this.last = now;
        this.time += ((this.level * 1.6f) + 1.0f) * dt;
        switch (WhenMappings.$EnumSwitchMapping$0[this.voiceState.ordinal()]) {
            case 1:
                Function0<Float> function0 = this.micLevelSource;
                fFloatValue = function0 == null ? 0.0f : function0.invoke().floatValue();
                break;
            case 2:
                Function0<Float> function1 = this.speechLevelSource;
                fFloatValue = function1 == null ? 0.0f : function1.invoke().floatValue();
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
        int c1 = pal[0];
        int c3 = pal[1];
        int c4 = pal[2];
        float cx2 = getWidth() / 2.0f;
        float cy2 = getHeight() / 2.0f;
        float side = Math.min(getWidth(), getHeight());
        float r = this.radiusFactor * side * ((((float) Math.sin(this.time * 1.7f)) * 0.02f) + 1.0f + (this.level * 0.09f));
        float boost = this.active ? 1.0f : 0.72f;
        this.fill.setShader(new RadialGradient(cx2, cy2, side * 0.5f, new int[]{a(c3, (int) ((120 * boost) + (this.level * 110))), a(c1, (int) (55 * boost)), 0}, new float[]{0.25f, 0.62f, 1.0f}, Shader.TileMode.CLAMP));
        c.drawCircle(cx2, cy2, side * 0.5f, this.fill);
        this.fill.setShader(null);
        switch (this.style) {
            case 0:
                cy = cy2;
                cx = cx2;
                c2 = c3;
                neonHalo(c, cx, cy, r, c1, c2, c4);
                break;
            case 1:
                cy = cy2;
                cx = cx2;
                c2 = c3;
                goldCrown(c, cx, cy, r, c1, c2, c4);
                break;
            case 2:
                cy = cy2;
                cx = cx2;
                c2 = c3;
                plasma(c, cx, cy, r, c1, c2, c4);
                break;
            case 3:
                cy = cy2;
                cx = cx2;
                c2 = c3;
                prism(c, cx, cy, r, c1, c2, c4);
                break;
            case 4:
                cy = cy2;
                cx = cx2;
                c2 = c3;
                flare(c, cx, cy, r, c1, c2, c4);
                break;
            case 5:
                cy = cy2;
                cx = cx2;
                c2 = c3;
                crystal(c, cx, cy, r, c1, c2, c4);
                break;
            case 6:
                cy = cy2;
                cx = cx2;
                c2 = c3;
                cosmic(c, cx, cy, r, c1, c2, c4);
                break;
            case 7:
                cy = cy2;
                cx = cx2;
                c2 = c3;
                petals(c, cx2, cy2, r, c1, c3, c4);
                break;
            default:
                cy = cy2;
                cx = cx2;
                c2 = c3;
                ripple(c, cx, cy, r, c1, c2, c4);
                break;
        }
        float f = cx;
        float f2 = cy;
        core(c, f, f2, r, c1, c2, c4);
        logo(c, f, f2, r, c4);
        if (this.running) {
            postInvalidateOnAnimation();
        }
    }

    static /* synthetic */ void ring$default(LogoMicView logoMicView, Canvas canvas, float f, float f2, float f3, float f4, int[] iArr, float f5, int i, int i2, Object obj) {
        logoMicView.ring(canvas, f, f2, f3, f4, iArr, f5, (i2 & 128) != 0 ? 255 : i);
    }

    private final void ring(Canvas c, float cx, float cy, float rad, float w, int[] colors, float rot, int alpha) {
        this.stroke.setStrokeWidth(w);
        SweepGradient sg = new SweepGradient(cx, cy, colors, (float[]) null);
        Matrix m = new Matrix();
        m.postRotate(rot, cx, cy);
        sg.setLocalMatrix(m);
        this.stroke.setShader(sg);
        this.stroke.setAlpha(alpha);
        c.drawCircle(cx, cy, rad, this.stroke);
        this.stroke.setShader(null);
        this.stroke.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
    }

    private final void bars(Canvas c, float cx, float cy, float r0, int count, float maxLen, int color, float width) {
        this.stroke.setStrokeWidth(width);
        this.stroke.setColor(color);
        for (int i = 0; i < count; i++) {
            float ang = ((i / count) * 2.0f * 3.1415927f) + (this.time * 0.25f);
            float wave = (((float) Math.sin((5.0f * ang) + (this.time * 4.0f))) * 0.5f * (this.level + 0.4f)) + 0.5f;
            float len = ((((this.level * 0.9f) + 0.35f) * wave) + 0.12f) * maxLen;
            c.drawLine(cx + (((float) Math.cos(ang)) * r0), cy + (((float) Math.sin(ang)) * r0), cx + (((float) Math.cos(ang)) * (r0 + len)), cy + (((float) Math.sin(ang)) * (r0 + len)), this.stroke);
        }
    }

    private final void core(Canvas c, float cx, float cy, float r, int c1, int c2, int c3) {
        this.fill.setShader(new RadialGradient(cx - (r * 0.3f), cy - (0.35f * r), r * 1.25f, new int[]{a(-1, 70), a(c2, 150), Color.argb(245, 8, 8, 20)}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP));
        c.drawCircle(cx, cy, r, this.fill);
        this.fill.setShader(null);
        this.stroke.setStrokeWidth(this.d * 1.6f);
        this.stroke.setShader(new LinearGradient(cx - r, cy - r, cx + r, cy + r, new int[]{c3, c1, c2}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawCircle(cx, cy, r, this.stroke);
        this.stroke.setShader(null);
        this.oval.set(cx - (0.62f * r), cy - (0.86f * r), (0.1f * r) + cx, cy - (0.3f * r));
        this.fill.setColor(a(-1, 60));
        c.drawOval(this.oval, this.fill);
    }

    private final void logo(Canvas c, float cx, float cy, float r, int accent) {
        float w = 0.98f * r;
        float h = r * 0.78f;
        if (!(this.logoW == w)) {
            this.logoW = w;
            this.logoPath.reset();
            this.logoPath.moveTo(w * 0.55f, (-h) * 0.48f);
            this.logoPath.cubicTo((-w) * 0.78f, (-h) * 0.88f, (-w) * 0.82f, h * 0.88f, w * 0.55f, h * 0.48f);
        }
        float pulse = (this.level * 0.12f) + 1.0f;
        c.save();
        c.translate(cx, cy + (0.04f * r));
        c.scale(pulse, pulse);
        this.stroke.setStrokeWidth(0.3f * r);
        this.stroke.setColor(a(accent, (int) (70 + (this.level * 120))));
        c.drawPath(this.logoPath, this.stroke);
        this.stroke.setStrokeWidth(0.15f * r);
        this.stroke.setShader(new LinearGradient(0.0f, (-h) / 2.0f, 0.0f, h / 2.0f, new int[]{-1, a(accent, KotlinVersion.MAX_COMPONENT_VALUE)}, (float[]) null, Shader.TileMode.CLAMP));
        c.drawPath(this.logoPath, this.stroke);
        this.stroke.setShader(null);
        c.restore();
        float sx = (0.52f * r) + cx;
        float sy = cy - (0.5f * r);
        float sp = ((((float) Math.sin(this.time * 3.0f)) * 0.05f) + 0.13f + (this.level * 0.06f)) * r;
        this.path.reset();
        this.path.moveTo(sx, sy - sp);
        this.path.quadTo(sx, sy, sx + sp, sy);
        this.path.quadTo(sx, sy, sx, sy + sp);
        this.path.quadTo(sx, sy, sx - sp, sy);
        this.path.quadTo(sx, sy, sx, sy - sp);
        this.fill.setColor(-1);
        c.drawPath(this.path, this.fill);
    }

    private final void neonHalo(Canvas c, float cx, float cy, float r, int c1, int c2, int c3) {
        ring$default(this, c, cx, cy, r * 1.22f, this.d * 3.0f, new int[]{0, c1, c2, c3, 0}, this.time * 90.0f, 0, 128, null);
        ring(c, cx, cy, r * 1.38f, this.d * 2.0f, new int[]{0, c3, c1, 0}, (-this.time) * 60.0f, 200);
        bars(c, cx, cy, r * 1.5f, 48, r * 0.5f, a(c1, 220), this.d * 2.2f);
    }

    private final void goldCrown(Canvas c, float cx, float cy, float r, int c1, int c2, int c3) {
        this.stroke.setColor(a(c1, 230));
        this.stroke.setStrokeWidth(this.d * 2.4f);
        for (int i = 0; i < 24; i++) {
            float ang = (((i * 2.0f) * 3.1415927f) / 24) + (this.time * 0.12f);
            boolean big = i % 2 == 0;
            float len = (big ? 0.52f : 0.28f) * r * ((this.level * 0.9f) + 1.0f);
            float r0 = 1.18f * r;
            c.drawLine(cx + (((float) Math.cos(ang)) * r0), cy + (((float) Math.sin(ang)) * r0), cx + (((float) Math.cos(ang)) * (r0 + len)), cy + (((float) Math.sin(ang)) * (r0 + len)), this.stroke);
        }
        ring$default(this, c, cx, cy, r * 1.14f, this.d * 3.4f, new int[]{c3, c1, c2, c1, c3}, this.time * 40.0f, 0, 128, null);
    }

    private final void plasma(Canvas c, float cx, float cy, float r, int c1, int c2, int c3) {
        int i;
        for (int k = 0; k < 3; k++) {
            this.path.reset();
            float base = ((k * 0.1f) + 1.2f) * r;
            while (true) {
                float ang = ((i * 2.0f) * 3.1415927f) / 90;
                float wob = ((float) Math.sin(((k + 4) * ang) + (this.time * (k + 2.2f)))) * r * ((this.level * 0.22f) + 0.05f);
                float x = (((float) Math.cos(ang)) * (base + wob)) + cx;
                float y = (((float) Math.sin(ang)) * (base + wob)) + cy;
                Path path = this.path;
                if (i == 0) {
                    path.moveTo(x, y);
                } else {
                    path.lineTo(x, y);
                }
                i = i != 90 ? i + 1 : 0;
            }
            this.path.close();
            this.stroke.setStrokeWidth((3.0f - (k * 0.6f)) * this.d);
            this.stroke.setColor(a(new int[]{c1, c2, c3}[k], 230 - (k * 40)));
            c.drawPath(this.path, this.stroke);
        }
    }

    private final void prism(Canvas c, float cx, float cy, float r, int c1, int c2, int c3) {
        int k = 0;
        while (k < 2) {
            this.path.reset();
            float rad = ((k * 0.14f) + 1.25f) * r;
            float rot = this.time * (k == 0 ? 0.35f : -0.25f);
            for (int i = 0; i < 6; i++) {
                float ang = ((i * 3.1415927f) / 3.0f) + rot;
                float x = (((float) Math.cos(ang)) * rad) + cx;
                float y = (((float) Math.sin(ang)) * rad) + cy;
                Path path = this.path;
                if (i == 0) {
                    path.moveTo(x, y);
                } else {
                    path.lineTo(x, y);
                }
            }
            this.path.close();
            this.stroke.setStrokeWidth(this.d * 2.6f);
            this.stroke.setColor(a(k == 0 ? c1 : c3, 235));
            c.drawPath(this.path, this.stroke);
            k++;
        }
        bars(c, cx, cy, r * 1.55f, 36, r * 0.4f, a(c2, 210), this.d * 2.0f);
    }

    private final void flare(Canvas c, float cx, float cy, float r, int c1, int c2, int c3) {
        for (int i = 0; i < 18; i++) {
            float ang = (((i * 2.0f) * 3.1415927f) / 18) + (this.time * 0.3f);
            float flick = (((float) Math.sin((this.time * 6.0f) + (i * 1.7f))) * 0.4f) + 0.6f;
            float len = r * ((flick * 0.35f) + 0.35f + (this.level * 1.0f));
            float r0 = 1.1f * r;
            this.stroke.setStrokeWidth(this.d * 4.0f);
            this.stroke.setColor(a(i % 2 == 0 ? c1 : c2, 235));
            c.drawLine(cx + (((float) Math.cos(ang)) * r0), cy + (((float) Math.sin(ang)) * r0), cx + (((float) Math.cos(ang)) * (r0 + len)), cy + (((float) Math.sin(ang)) * (r0 + len)), this.stroke);
        }
        ring$default(this, c, cx, cy, r * 1.12f, this.d * 3.0f, new int[]{c1, c2, c3, c1}, this.time * 120.0f, 0, 128, null);
    }

    private final void crystal(Canvas c, float cx, float cy, float r, int c1, int c2, int c3) {
        for (int i = 0; i < 12; i++) {
            float ang = (((i * 2.0f) * 3.1415927f) / 12) + (this.time * 0.08f);
            float len = (i % 2 == 0 ? 0.62f : 0.34f) * r * ((this.level * 0.8f) + 1.0f);
            float r0 = 1.12f * r;
            this.path.reset();
            this.path.moveTo(cx + (((float) Math.cos(ang - 0.07f)) * r0), cy + (((float) Math.sin(ang - 0.07f)) * r0));
            this.path.lineTo(cx + (((float) Math.cos(ang)) * (r0 + len)), cy + (((float) Math.sin(ang)) * (r0 + len)));
            this.path.lineTo(cx + (((float) Math.cos(ang + 0.07f)) * r0), cy + (((float) Math.sin(0.07f + ang)) * r0));
            this.path.close();
            this.fill.setColor(a(i % 2 == 0 ? c1 : c2, 215));
            c.drawPath(this.path, this.fill);
        }
        ring$default(this, c, cx, cy, r * 1.1f, this.d * 2.4f, new int[]{c3, c2, c1, c3}, (-this.time) * 50.0f, 0, 128, null);
    }

    private final void cosmic(Canvas c, float cx, float cy, float r, int c1, int c2, int c3) {
        int k = 0;
        while (k < 3) {
            this.oval.set(cx - ((1.45f - (k * 0.12f)) * r), cy - (((k * 0.12f) + 0.7f) * r), ((1.45f - (k * 0.12f)) * r) + cx, (r * ((k * 0.12f) + 0.7f)) + cy);
            c.save();
            c.rotate((k * 60.0f) + (this.time * 12.0f), cx, cy);
            this.stroke.setStrokeWidth(this.d * 1.8f);
            this.stroke.setColor(a(k == 1 ? c3 : c1, 190));
            c.drawOval(this.oval, this.stroke);
            float t = this.time * ((k * 0.5f) + 1.4f);
            this.fill.setColor(-1);
            c.drawCircle(((((float) Math.cos(t)) * this.oval.width()) / 2.0f) + cx, cy + ((((float) Math.sin(t)) * this.oval.height()) / 2.0f), ((this.level * 3.0f) + 3.0f) * this.d, this.fill);
            c.restore();
            k++;
        }
        ring$default(this, c, cx, cy, r * 1.1f, this.d * 2.4f, new int[]{c1, c2, c3, c1}, this.time * 70.0f, 0, 128, null);
    }

    private final void petals(Canvas c, float cx, float cy, float r, int c1, int c2, int c3) {
        int n = 8;
        int i = 0;
        while (i < n) {
            float ang = (((i * 2.0f) * 3.1415927f) / n) + (this.time * 0.2f);
            float len = ((((float) Math.sin((this.time * 2.0f) + i)) * 0.1f) + 0.55f + (this.level * 0.7f)) * r;
            float r0 = 1.0f * r;
            float mx = cx + (((float) Math.cos(ang)) * ((len * 0.55f) + r0));
            float my = cy + (((float) Math.sin(ang)) * ((0.55f * len) + r0));
            float ex = cx + (((float) Math.cos(ang)) * (r0 + len));
            float ey = cy + (((float) Math.sin(ang)) * (r0 + len));
            float sx = cx + (((float) Math.cos(ang)) * r0);
            float sy = cy + (((float) Math.sin(ang)) * r0);
            float nx = (-((float) Math.sin(ang))) * len * 0.38f;
            float ny = ((float) Math.cos(ang)) * len * 0.38f;
            this.path.reset();
            this.path.moveTo(sx, sy);
            int n2 = n;
            this.path.quadTo(mx + nx, my + ny, ex, ey);
            this.path.quadTo(mx - nx, my - ny, sx, sy);
            this.fill.setColor(a(i % 2 == 0 ? c1 : c3, 190));
            c.drawPath(this.path, this.fill);
            this.stroke.setStrokeWidth(this.d * 1.4f);
            this.stroke.setColor(a(c2, 240));
            c.drawPath(this.path, this.stroke);
            i++;
            n = n2;
        }
    }

    private final void ripple(Canvas c, float cx, float cy, float r, int c1, int c2, int c3) {
        int[] cols = {c1, c2, c3};
        for (int k = 0; k < 4; k++) {
            float p = ((this.time * 0.35f) + (k * 0.25f)) % 1.0f;
            float rad = ((((this.level * 0.9f) + 0.65f) * p) + 1.05f) * r;
            this.stroke.setStrokeWidth((3.4f - (2.4f * p)) * this.d);
            this.stroke.setColor(a(cols[k % 3], (int) ((1.0f - p) * 235)));
            c.drawCircle(cx, cy, rad, this.stroke);
        }
        ring$default(this, c, cx, cy, r * 1.1f, this.d * 2.6f, new int[]{c1, c2, c3, c1}, this.time * 100.0f, 0, 128, null);
    }
}
