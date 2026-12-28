package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CandyStyle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001ZB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u00107\u001a\u00020\u0015J\u001d\u00108\u001a\n :*\u0004\u0018\u000109092\u0006\u0010;\u001a\u00020<H\u0002¢\u0006\u0002\u0010=J\u0010\u0010>\u001a\u00020\u001b2\u0006\u0010?\u001a\u00020\u0005H\u0002J\u0010\u0010@\u001a\u00020\u001b2\u0006\u0010?\u001a\u00020\u0005H\u0002J\u000e\u0010A\u001a\u00020B2\u0006\u0010;\u001a\u00020<J\u001e\u0010C\u001a\u00020B2\u0006\u0010;\u001a\u00020<2\u0006\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u0005J\u000e\u0010F\u001a\u00020B2\u0006\u0010;\u001a\u00020<J\u001e\u0010G\u001a\u00020\n2\u0006\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020\n2\u0006\u0010J\u001a\u00020\u001bJ\u001a\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010;\u001a\u00020<2\u0006\u0010O\u001a\u00020\u0005H\u0002J\u0012\u0010P\u001a\u0004\u0018\u00010M2\u0006\u0010;\u001a\u00020<H\u0002J\u000e\u0010U\u001a\u00020B2\u0006\u0010V\u001a\u00020SJ\u000e\u0010W\u001a\u00020B2\u0006\u0010X\u001a\u00020YR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u001a\u0010#\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001a\u0010&\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\u0013R\u001a\u0010)\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0011\"\u0004\b+\u0010\u0013R#\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050.0-¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R#\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050.0-¢\u0006\b\n\u0000\u001a\u0004\b2\u00100R#\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050.0-¢\u0006\b\n\u0000\u001a\u0004\b4\u00100R#\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050.0-¢\u0006\b\n\u0000\u001a\u0004\b6\u00100R\u0010\u0010K\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0RX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/candy/assistant/CandyStyle;", "", "<init>", "()V", "GLASS", "", "FLAT", "SOFT", "CLAY", "version", "", "getVersion", "()I", "setVersion", "(I)V", "surface", "getSurface", "()Ljava/lang/String;", "setSurface", "(Ljava/lang/String;)V", "holoFx", "", "getHoloFx", "()Z", "setHoloFx", "(Z)V", "cornerScale", "", "getCornerScale", "()F", "setCornerScale", "(F)V", "textScale", "getTextScale", "setTextScale", "font", "getFont", "setFont", "cornerKey", "getCornerKey", "setCornerKey", "sizeKey", "getSizeKey", "setSizeKey", "FONTS", "", "Lkotlin/Pair;", "getFONTS", "()Ljava/util/List;", "SIZES", "getSIZES", "SURFACES", "getSURFACES", "CORNERS", "getCORNERS", "textIsDefault", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "scaleOfSize", "k", "scaleOfCorner", "load", "", "set", "kind", "key", "reset", "blend", "a", "b", "f", "cachedFont", "cachedTf", "Landroid/graphics/Typeface;", "resFont", "name", "family", "bases", "Ljava/util/WeakHashMap;", "Landroid/widget/TextView;", "Lcom/candy/assistant/CandyStyle$Base;", "styleText", "t", "refreshTree", "v", "Landroid/view/View;", "Base", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyStyle {
    private static String cachedFont;
    private static Typeface cachedTf;
    private static volatile int version;
    public static final CandyStyle INSTANCE = new CandyStyle();
    public static final String GLASS = "glass";
    private static volatile String surface = GLASS;
    private static volatile boolean holoFx = true;
    private static volatile float cornerScale = 1.7f;
    private static volatile float textScale = 1.0f;
    private static volatile String font = "system";
    private static volatile String cornerKey = "pillow";
    private static volatile String sizeKey = "default";
    private static final List<Pair<String, String>> FONTS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("nunito", "Nunito"), TuplesKt.to("inter", "Inter"), TuplesKt.to("system", "System"), TuplesKt.to("serif", "Serif"), TuplesKt.to("mono", "Monospace"), TuplesKt.to("hand", "Handwritten")});
    private static final List<Pair<String, String>> SIZES = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("small", "Chhota"), TuplesKt.to("default", "Default"), TuplesKt.to("large", "Bada"), TuplesKt.to("xlarge", "Aur bada")});
    public static final String FLAT = "flat";
    public static final String SOFT = "soft";
    public static final String CLAY = "clay";
    private static final List<Pair<String, String>> SURFACES = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(FLAT, "Holo Flat"), TuplesKt.to(GLASS, "Holo Glass"), TuplesKt.to(SOFT, "Holo Soft"), TuplesKt.to(CLAY, "Holo Clay")});
    private static final List<Pair<String, String>> CORNERS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("sharp", "Nukeele"), TuplesKt.to(SOFT, "Halke gol"), TuplesKt.to("round", "Gol"), TuplesKt.to("pillow", "Takiye jaise")});
    private static final WeakHashMap<TextView, Base> bases = new WeakHashMap<>();

    private CandyStyle() {
    }

    public final int getVersion() {
        return version;
    }

    public final void setVersion(int i) {
        version = i;
    }

    public final String getSurface() {
        return surface;
    }

    public final void setSurface(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        surface = str;
    }

    public final boolean getHoloFx() {
        return holoFx;
    }

    public final void setHoloFx(boolean z) {
        holoFx = z;
    }

    public final float getCornerScale() {
        return cornerScale;
    }

    public final void setCornerScale(float f) {
        cornerScale = f;
    }

    public final float getTextScale() {
        return textScale;
    }

    public final void setTextScale(float f) {
        textScale = f;
    }

    public final String getFont() {
        return font;
    }

    public final void setFont(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        font = str;
    }

    public final String getCornerKey() {
        return cornerKey;
    }

    public final void setCornerKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        cornerKey = str;
    }

    public final String getSizeKey() {
        return sizeKey;
    }

    public final void setSizeKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        sizeKey = str;
    }

    public final List<Pair<String, String>> getFONTS() {
        return FONTS;
    }

    public final List<Pair<String, String>> getSIZES() {
        return SIZES;
    }

    public final List<Pair<String, String>> getSURFACES() {
        return SURFACES;
    }

    public final List<Pair<String, String>> getCORNERS() {
        return CORNERS;
    }

    public final boolean textIsDefault() {
        if (Intrinsics.areEqual(font, "system")) {
            return (textScale > 1.0f ? 1 : (textScale == 1.0f ? 0 : -1)) == 0;
        }
        return false;
    }

    private final SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences("mira_settings", 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x002e A[ORIG_RETURN, RETURN] */
    private final float scaleOfSize(String k) {
        switch (k) {
            case "xlarge":
                return 1.25f;
            case "large":
                return 1.12f;
            case "small":
                return 0.9f;
            default:
                return 1.0f;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x002e A[ORIG_RETURN, RETURN] */
    private final float scaleOfCorner(String k) {
        switch (k) {
            case "pillow":
                return 1.7f;
            case "soft":
                return 0.6f;
            case "sharp":
                return 0.25f;
            default:
                return 1.0f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void load(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        SharedPreferences p = prefs(c);
        String str = "system";
        String string = p.getString("style_font", "system");
        if (string == null) {
            string = "";
        }
        String str2 = string;
        if (!StringsKt.isBlank(str2)) {
            str = str2;
        }
        font = str;
        String str3 = GLASS;
        String it = p.getString("style_surface", GLASS);
        if (it == null) {
            it = "";
        }
        switch (it.hashCode()) {
            case 3056225:
                if (it.equals(CLAY)) {
                    str3 = it;
                }
                break;
            case 3145593:
                if (it.equals(FLAT)) {
                    str3 = it;
                }
                break;
            case 3535914:
                if (it.equals(SOFT)) {
                    str3 = it;
                }
                break;
            case 98436988:
                if (it.equals(GLASS)) {
                    str3 = it;
                }
                break;
        }
        surface = str3;
        String str4 = "pillow";
        String string2 = p.getString("style_corner", "pillow");
        if (string2 == null) {
            string2 = "";
        }
        String str5 = string2;
        if (!StringsKt.isBlank(str5)) {
            str4 = str5;
        }
        cornerKey = str4;
        holoFx = true;
        String str6 = "default";
        String string3 = p.getString("style_size", "default");
        String str7 = string3 != null ? string3 : "";
        if (!StringsKt.isBlank(str7)) {
            str6 = str7;
        }
        sizeKey = str6;
        cornerScale = scaleOfCorner(cornerKey);
        textScale = scaleOfSize(sizeKey);
        cachedFont = null;
        version++;
    }

    public final void set(Context c, String kind, String key) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(key, "key");
        prefs(c).edit().putString("style_" + kind, key).apply();
        load(c);
    }

    public final void reset(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        prefs(c).edit().remove("style_font").remove("style_surface").remove("style_corner").remove("style_size").apply();
        load(c);
    }

    public final int blend(int a, int b, float f) {
        return Color.rgb(RangesKt.coerceIn((int) (Color.red(a) + ((Color.red(b) - Color.red(a)) * f)), 0, KotlinVersion.MAX_COMPONENT_VALUE), RangesKt.coerceIn((int) (Color.green(a) + ((Color.green(b) - Color.green(a)) * f)), 0, KotlinVersion.MAX_COMPONENT_VALUE), RangesKt.coerceIn((int) (Color.blue(a) + ((Color.blue(b) - Color.blue(a)) * f)), 0, KotlinVersion.MAX_COMPONENT_VALUE));
    }

    private final Typeface resFont(Context c, String name) {
        try {
            int id = c.getResources().getIdentifier(name, "font", c.getPackageName());
            if (id != 0) {
                return c.getResources().getFont(id);
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    private final Typeface family(Context c) {
        Typeface tf;
        if (Intrinsics.areEqual(cachedFont, font)) {
            return cachedTf;
        }
        switch (font) {
            case "nunito":
                tf = resFont(c, "nunito");
                if (tf == null) {
                    tf = Typeface.create("sans-serif-medium", 0);
                }
                break;
            case "hand":
                tf = Typeface.create("cursive", 0);
                break;
            case "mono":
                tf = Typeface.MONOSPACE;
                break;
            case "inter":
                tf = resFont(c, "inter");
                if (tf == null) {
                    tf = Typeface.create("sans-serif", 0);
                }
                break;
            case "serif":
                tf = Typeface.SERIF;
                break;
            default:
                tf = null;
                break;
        }
        cachedFont = font;
        cachedTf = tf;
        return tf;
    }

    /* JADX INFO: compiled from: CandyStyle.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/candy/assistant/CandyStyle$Base;", "", "tf", "Landroid/graphics/Typeface;", "px", "", "<init>", "(Landroid/graphics/Typeface;F)V", "getTf", "()Landroid/graphics/Typeface;", "getPx", "()F", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Base {
        private final float px;
        private final Typeface tf;

        public Base(Typeface tf, float px) {
            this.tf = tf;
            this.px = px;
        }

        public final float getPx() {
            return this.px;
        }

        public final Typeface getTf() {
            return this.tf;
        }
    }

    public final void styleText(TextView t) {
        Intrinsics.checkNotNullParameter(t, "t");
        try {
            Base b = bases.get(t);
            if (b == null && textIsDefault()) {
                return;
            }
            if (b == null) {
                b = new Base(t.getTypeface(), t.getTextSize());
                bases.put(t, b);
            }
            if (b.getTf() == Typeface.MONOSPACE) {
                return;
            }
            Context context = t.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Typeface fam = family(context);
            Typeface tf = b.getTf();
            int style = tf != null ? tf.getStyle() : 0;
            t.setTypeface(fam == null ? b.getTf() : Typeface.create(fam, style));
            t.setTextSize(0, b.getPx() * textScale);
        } catch (Throwable th) {
        }
    }

    public final void refreshTree(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v instanceof TextView) {
            styleText((TextView) v);
        }
        v.invalidate();
        if (v instanceof ViewGroup) {
            int childCount = ((ViewGroup) v).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) v).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                refreshTree(childAt);
            }
        }
    }
}
