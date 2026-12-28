package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ParticleSphereView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u00105\u001a\u0002062\u0006\u00107\u001a\u00020#J\b\u00108\u001a\u000206H\u0014J\b\u00109\u001a\u000206H\u0014J\u0010\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020#H\u0014J \u0010<\u001a\u00020#2\u0006\u0010=\u001a\u00020#2\u0006\u0010>\u001a\u00020#2\u0006\u0010?\u001a\u00020\u0014H\u0002J\u0010\u0010@\u001a\u0002062\u0006\u0010A\u001a\u00020BH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020#X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/candy/assistant/ParticleSphereView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "active", "", "getActive", "()Z", "setActive", "(Z)V", "voiceState", "Lcom/candy/assistant/VoiceState;", "getVoiceState", "()Lcom/candy/assistant/VoiceState;", "setVoiceState", "(Lcom/candy/assistant/VoiceState;)V", "micLevelSource", "Lkotlin/Function0;", "", "getMicLevelSource", "()Lkotlin/jvm/functions/Function0;", "setMicLevelSource", "(Lkotlin/jvm/functions/Function0;)V", "speechLevelSource", "getSpeechLevelSource", "setSpeechLevelSource", "radiusFactor", "getRadiusFactor", "()F", "setRadiusFactor", "(F)V", "d", "style", "", "time", "angle", "last", "", "running", "level", "n", "px", "", "py", "pz", "seed", "size", "mixv", "dot", "Landroid/graphics/Paint;", "glow", "setStyle", "", "value", "onAttachedToWindow", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "lerp", "a", "b", "t", "onDraw", "c", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class ParticleSphereView extends View {
    private boolean active;
    private float angle;
    private final float d;
    private final Paint dot;
    private final Paint glow;
    private long last;
    private float level;
    private Function0<Float> micLevelSource;
    private final float[] mixv;
    private final int n;
    private final float[] px;
    private final float[] py;
    private final float[] pz;
    private float radiusFactor;
    private boolean running;
    private final float[] seed;
    private final float[] size;
    private Function0<Float> speechLevelSource;
    private int style;
    private float time;
    private VoiceState voiceState;

    /* JADX INFO: compiled from: ParticleSphereView.kt */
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
    public ParticleSphereView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.voiceState = VoiceState.IDLE;
        this.radiusFactor = 0.36f;
        this.d = getResources().getDisplayMetrics().density;
        this.n = 900;
        this.px = new float[this.n];
        this.py = new float[this.n];
        this.pz = new float[this.n];
        this.seed = new float[this.n];
        this.size = new float[this.n];
        this.mixv = new float[this.n];
        this.dot = new Paint(1);
        this.glow = new Paint(1);
        float golden = (3.0f - ((float) Math.sqrt(5.0f))) * 3.1415927f;
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            float shell = 1.0f;
            float y = 1.0f - ((i2 / (this.n - 1.0f)) * 2.0f);
            float rad = (float) Math.sqrt(RangesKt.coerceAtLeast(1.0f - (y * y), 0.0f));
            float th = i2 * golden;
            if (i2 % 5 == 0) {
                shell = ((((i2 * 37) % 100) * 0.2f) / 100.0f) + 0.78f;
            }
            this.px[i2] = ((float) Math.cos(th)) * rad * shell;
            this.pz[i2] = ((float) Math.sin(th)) * rad * shell;
            this.py[i2] = y * shell;
            this.seed[i2] = ((i2 * 7919) % 1000) / 1000.0f;
            this.size[i2] = (((((i2 * 131) % 100) / 100.0f) * 1.25f) + 0.55f) * this.d;
            this.mixv[i2] = ((i2 * 6151) % 1000) / 1000.0f;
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

    public final void setStyle(int value) {
        this.style = RangesKt.coerceIn(value, 0, 1);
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

    private final int lerp(int a, int b, float t) {
        float k = RangesKt.coerceIn(t, 0.0f, 1.0f);
        return Color.rgb((int) (Color.red(a) + ((Color.red(b) - Color.red(a)) * k)), (int) (Color.green(a) + ((Color.green(b) - Color.green(a)) * k)), (int) (Color.blue(a) + ((Color.blue(b) - Color.blue(a)) * k)));
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        float fFloatValue;
        int i;
        int iArgb;
        int deep;
        int iLerp;
        int col;
        int alpha;
        Intrinsics.checkNotNullParameter(c, "c");
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        long now = System.nanoTime();
        float dt = this.last == 0 ? 0.016f : RangesKt.coerceIn((now - this.last) / 1.0E9f, 0.0f, 0.05f);
        this.last = now;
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
                fFloatValue = (((float) Math.sin(this.time * 4.0f)) * 0.1f) + 0.2f;
                break;
            default:
                fFloatValue = 0.0f;
                break;
        }
        float target = RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f);
        this.level += (target - this.level) * (1.0f - ((float) Math.exp((-dt) / (target > this.level ? 0.045f : 0.2f))));
        this.time += dt;
        this.angle += ((this.level * 1.4f) + 0.22f + (this.voiceState == VoiceState.THINKING ? 0.6f : 0.0f)) * dt;
        float cx = getWidth() / 2.0f;
        float cy = getHeight() / 2.0f;
        float side = Math.min(getWidth(), getHeight());
        float R = this.radiusFactor * side * ((((float) Math.sin(this.time * 1.4f)) * 0.015f) + 1.0f + (this.level * 0.08f));
        float boost = this.active ? 1.0f : 0.8f;
        int i2 = 60;
        int c0 = this.style == 0 ? Color.argb((int) ((70 * boost) + (this.level * 90)), 200, 60, KotlinVersion.MAX_COMPONENT_VALUE) : Color.argb((int) ((55 * boost) + (this.level * 80)), 20, 70, KotlinVersion.MAX_COMPONENT_VALUE);
        if (this.style == 0) {
            i = (int) (30 * boost);
        } else {
            i = (int) (22 * boost);
            i2 = 20;
        }
        int c1 = Color.argb(i, i2, 120, KotlinVersion.MAX_COMPONENT_VALUE);
        this.glow.setShader(new RadialGradient(cx, cy, R * 1.55f, new int[]{0, c0, c1, 0}, new float[]{0.55f, 0.7f, 0.85f, 1.0f}, Shader.TileMode.CLAMP));
        c.drawCircle(cx, cy, R * 1.55f, this.glow);
        this.glow.setShader(null);
        this.dot.setColor(Color.argb(120, 4, 4, 18));
        c.drawCircle(cx, cy, 0.99f * R, this.dot);
        float ca = (float) Math.cos(this.angle);
        float sa = (float) Math.sin(this.angle);
        float ct = (float) Math.cos(0.32f);
        float st = (float) Math.sin(0.32f);
        int pink = -49717;
        int cyan = -8388624;
        int deep2 = -14723585;
        int green = -10682426;
        int i3 = this.n;
        int i4 = 0;
        while (i4 < i3) {
            int i5 = i3;
            int deep3 = deep2;
            float x1 = (this.px[i4] * ca) + (this.pz[i4] * sa);
            float sa2 = sa;
            float z1 = ((-this.px[i4]) * sa) + (this.pz[i4] * ca);
            float y2 = (this.py[i4] * ct) - (z1 * st);
            float ca2 = ca;
            float z2 = (this.py[i4] * st) + (z1 * ct);
            float ct2 = ct;
            float ct3 = this.time;
            float st2 = st;
            float tw = (((float) Math.sin((ct3 * ((this.seed[i4] * 4.0f) + 2.0f)) + (this.seed[i4] * 40.0f))) * 0.45f) + 0.55f;
            float burst = (this.level * 0.22f * this.seed[i4] * (i4 % 3 == 0 ? 1.0f : 0.3f)) + 1.0f;
            float sx = cx + (x1 * R * burst);
            float burst2 = cy + (y2 * R * burst);
            float front = (z2 + 1.0f) * 0.5f;
            float z3 = 1.0f - (z2 * z2);
            if (this.style == 0) {
                float t = ((-0.5f) * x1) + 0.5f + ((this.mixv[i4] - 0.5f) * 0.55f);
                col = this.mixv[i4] > 0.72f ? cyan : lerp(-12998913, pink, t);
                alpha = (int) (((this.level * 0.5f) + 1.0f) * ((front * 0.55f) + 0.25f + (0.55f * z3)) * tw * 255.0f * boost);
                deep = deep3;
            } else {
                if (this.mixv[i4] > 0.66f) {
                    iLerp = lerp(cyan, green, this.mixv[i4]);
                    deep = deep3;
                } else {
                    deep = deep3;
                    iLerp = lerp(deep, -12934913, z3);
                }
                col = iLerp;
                alpha = (int) (((0.42f * front) + 0.18f + (0.85f * z3)) * tw * 255.0f * boost * ((this.level * 0.6f) + 1.0f));
            }
            Paint paint = this.dot;
            int cyan2 = cyan;
            int green2 = green;
            int green3 = RangesKt.coerceIn(alpha, 0, KotlinVersion.MAX_COMPONENT_VALUE);
            int iRed = Color.red(col);
            int iGreen = Color.green(col);
            int alpha2 = Color.blue(col);
            paint.setColor(Color.argb(green3, iRed, iGreen, alpha2));
            c.drawCircle(sx, burst2, this.size[i4] * ((0.5f * front) + 0.7f) * ((this.level * 0.6f * this.seed[i4]) + 1.0f), this.dot);
            i4++;
            deep2 = deep;
            i3 = i5;
            sa = sa2;
            ca = ca2;
            ct = ct2;
            st = st2;
            pink = pink;
            cyan = cyan2;
            green = green2;
        }
        float rimW = this.style == 0 ? 2.2f : 1.6f;
        this.dot.setStyle(Paint.Style.STROKE);
        this.dot.setStrokeWidth(this.d * rimW);
        Paint paint2 = this.dot;
        if (this.style == 0) {
            iArgb = Color.argb(RangesKt.coerceIn((int) (110 + (this.level * 120)), 0, KotlinVersion.MAX_COMPONENT_VALUE), 160, 90, KotlinVersion.MAX_COMPONENT_VALUE);
        } else {
            float f = 120;
            iArgb = Color.argb(RangesKt.coerceIn((int) (f + (this.level * f)), 0, KotlinVersion.MAX_COMPONENT_VALUE), 30, 100, KotlinVersion.MAX_COMPONENT_VALUE);
        }
        paint2.setColor(iArgb);
        c.drawCircle(cx, cy, R * ((this.level * 0.02f) + 1.0f), this.dot);
        this.dot.setStyle(Paint.Style.FILL);
        if (this.running) {
            postInvalidateOnAnimation();
        }
    }
}
