package com.candy.assistant;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainWhiteboard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bJ\u001f\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/candy/assistant/WbParser;", "", "<init>", "()V", "TYPES", "", "", "parse", "", "Lcom/candy/assistant/WbOp;", "arr", "Lorg/json/JSONArray;", "num", "", "o", "Lorg/json/JSONObject;", "k", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Float;", "valid", "", "t", "color", "", "s", "fallback", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class WbParser {
    public static final WbParser INSTANCE = new WbParser();
    private static final Set<String> TYPES = SetsKt.setOf((Object[]) new String[]{"text", "line", "arrow", "rect", "circle", "eq", "pen"});

    private WbParser() {
    }

    public final List<WbOp> parse(JSONArray arr) {
        Intrinsics.checkNotNullParameter(arr, "arr");
        ArrayList out = new ArrayList();
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = arr.optJSONObject(i);
            if (o != null) {
                String t = o.optString("t");
                if (TYPES.contains(t)) {
                    Intrinsics.checkNotNull(t);
                    if (valid(t, o)) {
                        out.add(new WbOp(t, o));
                    }
                }
            }
        }
        return out;
    }

    private final Float num(JSONObject o, String k) {
        if (!o.has(k)) {
            return null;
        }
        double v = o.optDouble(k, Double.NaN);
        if (Double.isNaN(v) || Double.isInfinite(v)) {
            return null;
        }
        return Float.valueOf(RangesKt.coerceIn((float) v, 0.0f, 100.0f));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x009b  */
    /* JADX WARN: Code duplicated, block: B:76:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[LOOP:0: B:33:0x0083->B:79:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final boolean valid(String t, JSONObject o) {
        String strOptString;
        Iterable $this$all$iv;
        String it;
        boolean z;
        switch (t.hashCode()) {
            case -1360216880:
                if (t.equals("circle")) {
                    return (num(o, "x") == null || num(o, "y") == null || num(o, "r") == null) ? false : true;
                }
                return false;
            case 3244:
                if (!t.equals("eq")) {
                    return false;
                }
                if (num(o, "x") != null && num(o, "y") != null) {
                    strOptString = o.optString("text");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    if (!StringsKt.isBlank(strOptString)) {
                        return true;
                    }
                }
                return false;
            case 110873:
                if (!t.equals("pen")) {
                    return false;
                }
                JSONArray pts = o.optJSONArray("points");
                return pts != null && pts.length() >= 2;
            case 3321844:
                if (!t.equals("line")) {
                    return false;
                }
                $this$all$iv = CollectionsKt.listOf((Object[]) new String[]{"x1", "y1", "x2", "y2"});
                if (!($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
                    return true;
                }
                for (Object element$iv : $this$all$iv) {
                    it = (String) element$iv;
                    if (INSTANCE.num(o, it) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return false;
                    }
                }
                return true;
            case 3496420:
                if (t.equals("rect")) {
                    return (num(o, "x") == null || num(o, "y") == null || num(o, "w") == null || num(o, "h") == null) ? false : true;
                }
                return false;
            case 3556653:
                if (!t.equals("text")) {
                    return false;
                }
                if (num(o, "x") != null) {
                    strOptString = o.optString("text");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    if (!StringsKt.isBlank(strOptString)) {
                        return true;
                    }
                }
                return false;
            case 93090825:
                if (!t.equals("arrow")) {
                    return false;
                }
                $this$all$iv = CollectionsKt.listOf((Object[]) new String[]{"x1", "y1", "x2", "y2"});
                if (!($this$all$iv instanceof Collection)) {
                    break;
                }
                while (r2.hasNext()) {
                    it = (String) element$iv;
                    if (INSTANCE.num(o, it) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return false;
                    }
                }
                return true;
            default:
                return false;
        }
    }

    public final int color(String s, int fallback) {
        int iRgb;
        String str = s;
        if (str == null || StringsKt.isBlank(str)) {
            return fallback;
        }
        try {
            return Color.parseColor(StringsKt.trim((CharSequence) s).toString());
        } catch (Exception e) {
            String lowerCase = StringsKt.trim((CharSequence) s).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase) {
                case "purple":
                    iRgb = Color.rgb(170, 110, KotlinVersion.MAX_COMPONENT_VALUE);
                    break;
                case "yellow":
                    iRgb = Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 221, 80);
                    break;
                case "red":
                    iRgb = Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 80, 80);
                    break;
                case "blue":
                    iRgb = Color.rgb(90, 150, KotlinVersion.MAX_COMPONENT_VALUE);
                    break;
                case "pink":
                    iRgb = Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 90, 200);
                    break;
                case "green":
                    iRgb = Color.rgb(80, 230, 140);
                    break;
                case "white":
                    iRgb = -1;
                    break;
                default:
                    iRgb = fallback;
                    break;
            }
            return iRgb;
        }
    }
}
