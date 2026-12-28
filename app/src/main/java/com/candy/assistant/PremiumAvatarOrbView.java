package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PremiumAvatarOrbView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020#J\u000e\u0010;\u001a\u0002092\u0006\u0010:\u001a\u00020%J\b\u0010<\u001a\u000209H\u0014J\b\u0010=\u001a\u000209H\u0014J\u0010\u0010>\u001a\u0002092\u0006\u0010?\u001a\u00020%H\u0014J\u0010\u0010@\u001a\u0002092\u0006\u0010A\u001a\u00020BH\u0014J(\u0010C\u001a\u0002092\u0006\u0010A\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u0014H\u0002J(\u0010G\u001a\u0002092\u0006\u0010A\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u0014H\u0002J(\u0010H\u001a\u0002092\u0006\u0010A\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u0014H\u0002J(\u0010I\u001a\u0002092\u0006\u0010A\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u0014H\u0002J(\u0010J\u001a\u0002092\u0006\u0010A\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u0014H\u0002J(\u0010K\u001a\u0002092\u0006\u0010A\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u0014H\u0002J(\u0010L\u001a\u0002092\u0006\u0010A\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u0014H\u0002J(\u0010M\u001a\u0002092\u0006\u0010A\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u0014H\u0002J\u0018\u0010N\u001a\u00020%2\u0006\u0010O\u001a\u00020%2\u0006\u0010P\u001a\u00020%H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020%X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/candy/assistant/PremiumAvatarOrbView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "active", "", "getActive", "()Z", "setActive", "(Z)V", "voiceState", "Lcom/candy/assistant/VoiceState;", "getVoiceState", "()Lcom/candy/assistant/VoiceState;", "setVoiceState", "(Lcom/candy/assistant/VoiceState;)V", "micLevelSource", "Lkotlin/Function0;", "", "getMicLevelSource", "()Lkotlin/jvm/functions/Function0;", "setMicLevelSource", "(Lkotlin/jvm/functions/Function0;)V", "speechLevelSource", "getSpeechLevelSource", "setSpeechLevelSource", "radiusFactor", "getRadiusFactor", "()F", "setRadiusFactor", "(F)V", "d", "theme", "Lcom/candy/assistant/CandyTheme;", "style", "", "time", "last", "", "running", "level", "fill", "Landroid/graphics/Paint;", "dot", "line", "path", "Landroid/graphics/Path;", "oval", "Landroid/graphics/RectF;", "particleCount", "particleAngle", "", "particleRadius", "particleSize", "setTheme", "", "value", "setStyle", "onAttachedToWindow", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "onDraw", "c", "Landroid/graphics/Canvas;", "drawVoiceBars", "cx", "cy", "r", "drawAurora", "drawCelestial", "drawSolar", "drawCrystal", "drawNebula", "drawPrism", "drawCore", "alpha", "color", "a", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class PremiumAvatarOrbView extends View {
    private boolean active;
    private final float d;
    private final Paint dot;
    private final Paint fill;
    private long last;
    private float level;
    private final Paint line;
    private Function0<Float> micLevelSource;
    private final RectF oval;
    private final float[] particleAngle;
    private final int particleCount;
    private final float[] particleRadius;
    private final float[] particleSize;
    private final Path path;
    private float radiusFactor;
    private boolean running;
    private Function0<Float> speechLevelSource;
    private int style;
    private CandyTheme theme;
    private float time;
    private VoiceState voiceState;

    /* JADX INFO: compiled from: PremiumAvatarOrbView.kt */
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PremiumAvatarOrbView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.voiceState = VoiceState.IDLE;
        this.radiusFactor = 0.285f;
        this.d = getResources().getDisplayMetrics().density;
        this.theme = CandyThemes.INSTANCE.getAurora();
        this.fill = new Paint(1);
        this.dot = new Paint(1);
        Paint $this$line_u24lambda_u240 = new Paint(1);
        $this$line_u24lambda_u240.setStyle(Paint.Style.STROKE);
        $this$line_u24lambda_u240.setStrokeCap(Paint.Cap.ROUND);
        this.line = $this$line_u24lambda_u240;
        this.path = new Path();
        this.oval = new RectF();
        this.particleCount = 96;
        int i = this.particleCount;
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = i2 * 137.50777f;
        }
        this.particleAngle = fArr;
        int i3 = this.particleCount;
        float[] fArr2 = new float[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr2[i4] = (((i4 * 37) % 67) / 100.0f) + 0.28f;
        }
        this.particleRadius = fArr2;
        int i5 = this.particleCount;
        float[] fArr3 = new float[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            fArr3[i6] = (((i6 % 4) * 0.2f) + 0.45f) * this.d;
        }
        this.particleSize = fArr3;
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

    public final void setTheme(CandyTheme value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.theme = value;
        invalidate();
    }

    public final void setStyle(int value) {
        this.style = RangesKt.coerceIn(value, 0, 5);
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
    protected void onDraw(Canvas c) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(c, "c");
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        long now = System.nanoTime();
        float dt = this.last == 0 ? 0.016f : RangesKt.coerceIn((now - this.last) / 1.0E9f, 0.0f, 0.05f);
        this.last = now;
        this.time += ((this.level * 1.8f) + 1.0f) * dt;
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
        float cx = getWidth() / 2.0f;
        float cy = getHeight() / 2.0f;
        float r = Math.min(getWidth(), getHeight()) * this.radiusFactor;
        float pulse = (this.level * 0.075f) + (((float) Math.sin(this.time * 1.7f)) * 0.018f) + 1.0f;
        float rr = r * pulse;
        int glowAlpha = this.active ? ((int) (this.level * 115)) + 105 : 72;
        this.fill.setShader(new RadialGradient(cx, cy, Math.min(getWidth(), getHeight()) * 0.49f, new int[]{alpha(this.theme.getAccent2(), glowAlpha), alpha(this.theme.getAccent(), glowAlpha / 2), 0}, new float[]{0.0f, 0.46f, 1.0f}, Shader.TileMode.CLAMP));
        c.drawCircle(cx, cy, Math.min(getWidth(), getHeight()) * 0.49f, this.fill);
        this.fill.setShader(null);
        drawVoiceBars(c, cx, cy, rr);
        switch (this.style) {
            case 0:
                drawAurora(c, cx, cy, rr);
                break;
            case 1:
                drawCelestial(c, cx, cy, rr);
                break;
            case 2:
                drawSolar(c, cx, cy, rr);
                break;
            case 3:
                drawCrystal(c, cx, cy, rr);
                break;
            case 4:
                drawNebula(c, cx, cy, rr);
                break;
            default:
                drawPrism(c, cx, cy, rr);
                break;
        }
        drawCore(c, cx, cy, rr);
        if (!this.running || !isShown()) {
            return;
        }
        postInvalidateDelayed(33L);
    }

    private final void drawVoiceBars(Canvas c, float cx, float cy, float r) {
        this.line.setStrokeWidth(this.d * 1.25f);
        for (int i = 0; i < 64; i++) {
            float a = (((i * 2.0f) * 3.1415927f) / 64) + (this.time * 0.08f);
            float wave = (Math.abs(((float) Math.sin((i * 0.73f) + (this.time * 5.2f))) * ((float) Math.cos((i * 0.29f) - (this.time * 3.1f)))) * 0.65f) + 0.35f;
            float len = (this.d * ((((float) Math.sin((this.time * 2.0f) + i)) * 1.4f) + 2.2f)) + (0.19f * r * this.level * wave);
            float inner = 1.35f * r;
            this.line.setColor(alpha(i % 3 == 0 ? this.theme.getAccent() : i % 3 == 1 ? this.theme.getAccent2() : this.theme.getAccent3(), (int) (70 + (this.level * 175))));
            c.drawLine(cx + (((float) Math.cos(a)) * inner), cy + (((float) Math.sin(a)) * inner), cx + (((float) Math.cos(a)) * (inner + len)), cy + (((float) Math.sin(a)) * (inner + len)), this.line);
        }
    }

    private final void drawAurora(Canvas c, float cx, float cy, float r) {
        int accent2;
        for (int layer = 0; layer < 3; layer++) {
            this.path.reset();
            for (int j = 0; j < 97; j++) {
                float a = (j / 96.0f) * 2.0f * 3.1415927f;
                float wobble = ((float) Math.sin(((layer + 4.0f) * a) + (this.time * ((layer * 0.25f) + 1.2f)))) * ((this.level * 0.035f) + 0.035f);
                float rad = ((layer * 0.07f) + 1.08f + wobble) * r;
                float x = (((float) Math.cos(a)) * rad) + cx;
                float y = (((float) Math.sin(a)) * rad * 0.94f) + cy;
                Path path = this.path;
                if (j == 0) {
                    path.moveTo(x, y);
                } else {
                    path.lineTo(x, y);
                }
            }
            this.path.close();
            Paint paint = this.line;
            CandyTheme candyTheme = this.theme;
            switch (layer) {
                case 0:
                    accent2 = candyTheme.getAccent2();
                    break;
                case 1:
                    accent2 = candyTheme.getAccent();
                    break;
                default:
                    accent2 = candyTheme.getAccent3();
                    break;
            }
            paint.setColor(alpha(accent2, 190 - (layer * 38)));
            this.line.setStrokeWidth(this.d * (2.4f - (layer * 0.55f)));
            c.drawPath(this.path, this.line);
        }
    }

    private final void drawCelestial(Canvas c, float cx, float cy, float r) {
        int k = 0;
        while (k < 3) {
            float rad = r * ((k * 0.12f) + 1.02f);
            this.oval.set(cx - rad, cy - (((k * 0.08f) + 0.68f) * rad), cx + rad, cy + (((k * 0.08f) + 0.68f) * rad));
            this.line.setStrokeWidth(this.d * 1.2f);
            this.line.setColor(alpha(k == 1 ? this.theme.getAccent3() : this.theme.getAccent2(), 155 - (k * 24)));
            float start = (this.time * (k % 2 == 0 ? 24.0f : -31.0f)) + (k * 70.0f);
            c.drawArc(this.oval, start, 205.0f, false, this.line);
            double a = Math.toRadians(205.0f + start);
            float x = (((float) Math.cos(a)) * rad) + cx;
            float y = cy + (((float) Math.sin(a)) * rad * ((k * 0.08f) + 0.68f));
            this.dot.setColor(alpha(-1, 235));
            c.drawCircle(x, y, this.d * ((this.level * 2.0f) + 2.4f), this.dot);
            this.dot.setColor(alpha(this.theme.getAccent2(), 95));
            c.drawCircle(x, y, this.d * ((this.level * 4.0f) + 5.5f), this.dot);
            k++;
        }
    }

    private final void drawSolar(Canvas c, float cx, float cy, float r) {
        for (int i = 0; i < 36; i++) {
            float a = (((i * 2.0f) * 3.1415927f) / 36.0f) + (this.time * 0.16f);
            float f = 2.2f;
            float flare = (((((float) Math.sin((this.time * 2.2f) + (i * 1.8f))) * 0.5f) + 0.5f) * 0.07f) + 0.06f + (this.level * 0.12f);
            float inner = r * 1.02f;
            this.line.setColor(alpha(i % 2 == 0 ? this.theme.getAccent2() : this.theme.getAccent3(), ((int) (this.level * 120)) + 120));
            Paint paint = this.line;
            float f2 = this.d;
            if (i % 3 != 0) {
                f = 1.0f;
            }
            paint.setStrokeWidth(f2 * f);
            c.drawLine(cx + (((float) Math.cos(a)) * inner), cy + (((float) Math.sin(a)) * inner), cx + (((float) Math.cos(a)) * r * (flare + 1.02f)), cy + (((float) Math.sin(a)) * r * (1.02f + flare)), this.line);
        }
        this.line.setStrokeWidth(this.d * 2.0f);
        this.oval.set(cx - (r * 1.13f), cy - (r * 1.13f), cx + (r * 1.13f), cy + (1.13f * r));
        c.drawArc(this.oval, this.time * 32.0f, 105.0f, false, this.line);
        c.drawArc(this.oval, (this.time * 32.0f) + 180.0f, 105.0f, false, this.line);
    }

    private final void drawCrystal(Canvas c, float cx, float cy, float r) {
        int layer = 0;
        while (layer < 2) {
            this.path.reset();
            int i = 0;
            while (true) {
                float a = (((i * 2.0f) * 3.1415927f) / 10) + (this.time * (layer == 0 ? 0.13f : -0.09f));
                float rad = (1.13f - (layer * 0.18f)) * r;
                float x = cx + (((float) Math.cos(a)) * rad);
                float y = cy + (((float) Math.sin(a)) * rad);
                Path path = this.path;
                if (i == 0) {
                    path.moveTo(x, y);
                } else {
                    path.lineTo(x, y);
                }
                if (i == 10) {
                    break;
                } else {
                    i++;
                }
            }
            Paint paint = this.line;
            CandyTheme candyTheme = this.theme;
            paint.setColor(alpha(layer == 0 ? candyTheme.getAccent2() : candyTheme.getAccent3(), 175 - (layer * 55)));
            this.line.setStrokeWidth(this.d * 1.3f);
            c.drawPath(this.path, this.line);
            layer++;
        }
        this.line.setColor(alpha(this.theme.getAccent(), ((int) (this.level * 100)) + 80));
        this.line.setStrokeWidth(this.d * 0.75f);
        for (int i2 = 0; i2 < 10; i2++) {
            float a2 = (((i2 * 2.0f) * 3.1415927f) / 10) + (this.time * 0.13f);
            c.drawLine(cx, cy, cx + (((float) Math.cos(a2)) * r * 1.13f), cy + (((float) Math.sin(a2)) * r * 1.13f), this.line);
        }
    }

    private final void drawNebula(Canvas c, float cx, float cy, float r) {
        int i = this.particleCount;
        for (int i2 = 0; i2 < i; i2++) {
            double a = Math.toRadians(this.particleAngle[i2] + (this.time * (i2 % 2 == 0 ? 14.0f : -10.0f)));
            float rad = this.particleRadius[i2] * r * ((this.level * 0.1f) + 1.0f);
            this.dot.setColor(alpha(i2 % 3 == 0 ? this.theme.getAccent() : i2 % 3 == 1 ? this.theme.getAccent2() : this.theme.getAccent3(), ((i2 % 5) * 25) + 100));
            c.drawCircle((((float) Math.cos(a)) * rad) + cx, (((float) Math.sin(a)) * rad) + cy, this.particleSize[i2] * (this.level + 1.0f), this.dot);
        }
        drawAurora(c, cx, cy, 0.96f * r);
    }

    private final void drawPrism(Canvas c, float cx, float cy, float r) {
        this.oval.set(cx - (r * 1.15f), cy - (r * 1.15f), (r * 1.15f) + cx, (1.15f * r) + cy);
        for (int i = 0; i < 12; i++) {
            float start = (i * 30.0f) + (this.time * (i % 2 == 0 ? 12.0f : -8.0f));
            this.line.setColor(alpha(i % 3 == 0 ? this.theme.getAccent() : i % 3 == 1 ? this.theme.getAccent2() : this.theme.getAccent3(), 205));
            this.line.setStrokeWidth(this.d * (i % 3 == 0 ? 3.0f : 1.7f));
            c.drawArc(this.oval, start + 3.0f, (this.level * 8.0f) + 19.0f, false, this.line);
        }
        this.line.setColor(alpha(-1, 100));
        this.line.setStrokeWidth(this.d * 0.8f);
        c.drawCircle(cx, cy, 0.91f * r, this.line);
    }

    private final void drawCore(Canvas c, float cx, float cy, float r) {
        int accent2;
        this.fill.setShader(new RadialGradient(cx - (0.25f * r), cy - (0.28f * r), r * 1.4f, new int[]{alpha(this.theme.getAccent2(), 220), alpha(this.theme.getAccent(), 125), Color.rgb(5, 8, 28), Color.rgb(2, 4, 16)}, new float[]{0.0f, 0.34f, 0.72f, 1.0f}, Shader.TileMode.CLAMP));
        c.drawCircle(cx, cy, r, this.fill);
        this.fill.setShader(null);
        if (this.style != 4) {
            int i = this.particleCount / 2;
            for (int i2 = 0; i2 < i; i2++) {
                double a = Math.toRadians(this.particleAngle[i2] + (this.time * 11.0f));
                float rad = this.particleRadius[i2] * r * 0.82f;
                this.dot.setColor(alpha(i2 % 2 == 0 ? this.theme.getAccent2() : -1, ((i2 % 4) * 30) + 80));
                c.drawCircle((((float) Math.cos(a)) * rad) + cx, (((float) Math.sin(a)) * rad) + cy, this.particleSize[i2], this.dot);
            }
        }
        if (this.active && (this.voiceState == VoiceState.LISTENING || this.voiceState == VoiceState.SPEAKING)) {
            for (int k = 0; k < 3; k++) {
                this.path.reset();
                for (int j = 0; j < 33; j++) {
                    float u = ((j / 32.0f) * 2.0f) - 1.0f;
                    float envelope = 1.0f - (u * u);
                    float x = (u * r * 0.72f) + cx;
                    float y = (((float) Math.sin(((k + 3.0f) * u * 3.1415927f) + (this.time * (k + 6.0f)))) * r * ((this.level * 0.18f) + 0.025f) * envelope) + cy;
                    Path path = this.path;
                    if (j == 0) {
                        path.moveTo(x, y);
                    } else {
                        path.lineTo(x, y);
                    }
                }
                Paint paint = this.line;
                switch (k) {
                    case 0:
                        accent2 = -1;
                        break;
                    case 1:
                        accent2 = this.theme.getAccent2();
                        break;
                    default:
                        accent2 = this.theme.getAccent3();
                        break;
                }
                paint.setColor(alpha(accent2, 220 - (k * 45)));
                this.line.setStrokeWidth(this.d * (1.8f - (k * 0.35f)));
                c.drawPath(this.path, this.line);
            }
        }
        this.fill.setShader(new LinearGradient(cx, cy - r, cx, cy, Color.argb(105, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), 0, Shader.TileMode.CLAMP));
        this.oval.set(cx - (r * 0.78f), cy - (0.9f * r), (0.78f * r) + cx, cy - (0.08f * r));
        c.drawOval(this.oval, this.fill);
        this.fill.setShader(null);
        this.line.setColor(alpha(-1, 170));
        this.line.setStrokeWidth(this.d * 1.1f);
        c.drawCircle(cx, cy, r, this.line);
    }

    private final int alpha(int color, int a) {
        return Color.argb(RangesKt.coerceIn(a, 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(color), Color.green(color), Color.blue(color));
    }
}
