package com.candy.assistant;

import android.graphics.Color;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import okio.Segment;

/* JADX INFO: compiled from: CandyTheme.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u0010J \u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0010H\u0002J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0010HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u008b\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u0010;\u001a\u00020%2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u0005HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0011\u0010$\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b$\u0010&¨\u0006?"}, d2 = {"Lcom/candy/assistant/CandyTheme;", "", "name", "", "bgTop", "", "bgBottom", "surface", "surface2", "text", "muted", "accent", "accent2", "accentSoft", "accent3", "light", "", "tagline", "<init>", "(Ljava/lang/String;IIIIIIIIIIFLjava/lang/String;)V", "getName", "()Ljava/lang/String;", "getBgTop", "()I", "getBgBottom", "getSurface", "getSurface2", "getText", "getMuted", "getAccent", "getAccent2", "getAccentSoft", "getAccent3", "getLight", "()F", "getTagline", "isLight", "", "()Z", "lerp", "to", "f", "mix", "a", "b", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final /* data */ class CandyTheme {
    private final int accent;
    private final int accent2;
    private final int accent3;
    private final int accentSoft;
    private final int bgBottom;
    private final int bgTop;
    private final float light;
    private final int muted;
    private final String name;
    private final int surface;
    private final int surface2;
    private final String tagline;
    private final int text;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String component1() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int component10() {
        return this.accentSoft;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int component11() {
        return this.accent3;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final float component12() {
        return this.light;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String component13() {
        return this.tagline;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int component2() {
        return this.bgTop;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int component3() {
        return this.bgBottom;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int component4() {
        return this.surface;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int component5() {
        return this.surface2;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int component6() {
        return this.text;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int component7() {
        return this.muted;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int component8() {
        return this.accent;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int component9() {
        return this.accent2;
    }

    public final CandyTheme copy(String name, int bgTop, int bgBottom, int surface, int surface2, int text, int muted, int accent, int accent2, int accentSoft, int accent3, float light, String tagline) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tagline, "tagline");
        return new CandyTheme(name, bgTop, bgBottom, surface, surface2, text, muted, accent, accent2, accentSoft, accent3, light, tagline);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CandyTheme)) {
            return false;
        }
        CandyTheme candyTheme = (CandyTheme) other;
        return Intrinsics.areEqual(this.name, candyTheme.name) && this.bgTop == candyTheme.bgTop && this.bgBottom == candyTheme.bgBottom && this.surface == candyTheme.surface && this.surface2 == candyTheme.surface2 && this.text == candyTheme.text && this.muted == candyTheme.muted && this.accent == candyTheme.accent && this.accent2 == candyTheme.accent2 && this.accentSoft == candyTheme.accentSoft && this.accent3 == candyTheme.accent3 && Float.compare(this.light, candyTheme.light) == 0 && Intrinsics.areEqual(this.tagline, candyTheme.tagline);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.name.hashCode() * 31) + Integer.hashCode(this.bgTop)) * 31) + Integer.hashCode(this.bgBottom)) * 31) + Integer.hashCode(this.surface)) * 31) + Integer.hashCode(this.surface2)) * 31) + Integer.hashCode(this.text)) * 31) + Integer.hashCode(this.muted)) * 31) + Integer.hashCode(this.accent)) * 31) + Integer.hashCode(this.accent2)) * 31) + Integer.hashCode(this.accentSoft)) * 31) + Integer.hashCode(this.accent3)) * 31) + Float.hashCode(this.light)) * 31) + this.tagline.hashCode();
    }

    public String toString() {
        return "CandyTheme(name=" + this.name + ", bgTop=" + this.bgTop + ", bgBottom=" + this.bgBottom + ", surface=" + this.surface + ", surface2=" + this.surface2 + ", text=" + this.text + ", muted=" + this.muted + ", accent=" + this.accent + ", accent2=" + this.accent2 + ", accentSoft=" + this.accentSoft + ", accent3=" + this.accent3 + ", light=" + this.light + ", tagline=" + this.tagline + ")";
    }

    public CandyTheme(String name, int bgTop, int bgBottom, int surface, int surface2, int text, int muted, int accent, int accent2, int accentSoft, int accent3, float light, String tagline) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tagline, "tagline");
        this.name = name;
        this.bgTop = bgTop;
        this.bgBottom = bgBottom;
        this.surface = surface;
        this.surface2 = surface2;
        this.text = text;
        this.muted = muted;
        this.accent = accent;
        this.accent2 = accent2;
        this.accentSoft = accentSoft;
        this.accent3 = accent3;
        this.light = light;
        this.tagline = tagline;
    }

    public /* synthetic */ CandyTheme(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, i3, i4, i5, i6, i7, i8, i9, (i11 & Segment.SHARE_MINIMUM) != 0 ? Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 92, 200) : i10, (i11 & 2048) != 0 ? 0.0f : f, (i11 & 4096) != 0 ? "" : str2);
    }

    public final String getName() {
        return this.name;
    }

    public final int getBgTop() {
        return this.bgTop;
    }

    public final int getBgBottom() {
        return this.bgBottom;
    }

    public final int getSurface() {
        return this.surface;
    }

    public final int getSurface2() {
        return this.surface2;
    }

    public final int getText() {
        return this.text;
    }

    public final int getMuted() {
        return this.muted;
    }

    public final int getAccent() {
        return this.accent;
    }

    public final int getAccent2() {
        return this.accent2;
    }

    public final int getAccentSoft() {
        return this.accentSoft;
    }

    public final int getAccent3() {
        return this.accent3;
    }

    public final float getLight() {
        return this.light;
    }

    public final String getTagline() {
        return this.tagline;
    }

    public final boolean isLight() {
        return this.light >= 0.5f;
    }

    public final CandyTheme lerp(CandyTheme to, float f) {
        Intrinsics.checkNotNullParameter(to, "to");
        return f >= 1.0f ? to : new CandyTheme(to.name, mix(this.bgTop, to.bgTop, f), mix(this.bgBottom, to.bgBottom, f), mix(this.surface, to.surface, f), mix(this.surface2, to.surface2, f), mix(this.text, to.text, f), mix(this.muted, to.muted, f), mix(this.accent, to.accent, f), mix(this.accent2, to.accent2, f), mix(this.accentSoft, to.accentSoft, f), mix(this.accent3, to.accent3, f), this.light + ((to.light - this.light) * f), to.tagline);
    }

    private static final int mix$ch(float $f, int x, int y) {
        return RangesKt.coerceIn((int) (x + ((y - x) * $f)), 0, KotlinVersion.MAX_COMPONENT_VALUE);
    }

    private final int mix(int a, int b, float f) {
        return Color.argb(mix$ch(f, Color.alpha(a), Color.alpha(b)), mix$ch(f, Color.red(a), Color.red(b)), mix$ch(f, Color.green(a), Color.green(b)), mix$ch(f, Color.blue(a), Color.blue(b)));
    }
}
