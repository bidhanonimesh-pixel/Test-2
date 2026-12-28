package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CandyHeart.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\f2\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0012J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0012J\u0006\u0010\u001c\u001a\u00020\u001dJ\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"J\u001a\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020\tH\u0002J\u0018\u0010&\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0005H\u0002J\u001e\u0010(\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005J\u0016\u0010+\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u0005J\u001c\u0010-\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050/J\u000e\u00100\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u000203H\u0002J\u001a\u00104\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u00105\u001a\u00020\tJ\u000e\u00106\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u00107\u001a\u00020\u00122\b\u0010)\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00068"}, d2 = {"Lcom/candy/assistant/CandyHeart;", "", "<init>", "()V", "PREFS", "", "KEY_DIARY", "KEY_FOLLOW", "MAX_DIARY", "", "MAX_FOLLOW", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "nudgesOn", "", "setNudgesOn", "", "on", "cameraMoodOn", "setCameraMoodOn", "NAMES", "", "getNAMES", "()Ljava/util/Set;", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "name", "args", "Lorg/json/JSONObject;", "clean", "s", "max", "readArr", "key", "addMood", "label", "note", "addFollowUp", "what", "searchDiary", "toks", "", "moodPattern", "dayLabel", "ts", "", "lastMood", "maxAgeH", "diaryBlock", "isLowMood", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyHeart {
    private static final String KEY_DIARY = "diary";
    private static final String KEY_FOLLOW = "follow";
    private static final int MAX_DIARY = 240;
    private static final int MAX_FOLLOW = 20;
    private static final String PREFS = "candy_heart";
    public static final CandyHeart INSTANCE = new CandyHeart();
    private static final Set<String> NAMES = SetsKt.setOf("set_nudges");

    private CandyHeart() {
    }

    public final SharedPreferences prefs(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return c.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

    public final boolean nudgesOn(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return prefs(c).getBoolean("nudges_on", false);
    }

    public final void setNudgesOn(Context c, boolean on) {
        Intrinsics.checkNotNullParameter(c, "c");
        prefs(c).edit().putBoolean("nudges_on", on).apply();
        CandyNudges.INSTANCE.sync(c);
    }

    public final boolean cameraMoodOn(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return prefs(c).getBoolean("camera_mood", false);
    }

    public final void setCameraMoodOn(Context c, boolean on) {
        Intrinsics.checkNotNullParameter(c, "c");
        prefs(c).edit().putBoolean("camera_mood", on).apply();
    }

    public final Set<String> getNAMES() {
        return NAMES;
    }

    public final JSONArray declarations() {
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("name", "set_nudges").put("description", "Switch Candy's daily nudges (08:30 good-morning + 23:30 go-to-sleep message) ON or OFF. Call it ONLY when the user asks for it (e.g. 'subah raat yaad dilaya karo', 'nudges chalu karo', 'ab roz mat bolna', 'nudges band karo'). Never switch it on by yourself.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("on", new JSONObject().put("type", "STRING").put("description", "'true' to switch ON, 'false' to switch OFF"))).put("required", new JSONArray().put("on"))));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }

    public final ActionResult execute(Context c, String name, JSONObject args) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        if (!Intrinsics.areEqual(name, "set_nudges")) {
            return new ActionResult(false, "Unknown action: " + name);
        }
        Set of = SetsKt.setOf((Object[]) new String[]{"true", "on", "yes", "haan", "1"});
        String strOptString = args.optString("on");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String lowerCase = StringsKt.trim((CharSequence) strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        boolean on = of.contains(lowerCase);
        setNudgesOn(c, on);
        return new ActionResult(true, on ? "Nudges ON: roz subah 8:30 aur raat 11:30 par ek chhota sandesh bolungi. Pyaar se confirm karo." : "Nudges OFF: ab subah/raat apne aap nahi bolungi. Pyaar se confirm karo.");
    }

    private final String clean(String s, int max) {
        return StringsKt.take(StringsKt.trim((CharSequence) new Regex("\\s+").replace(new Regex("[\\r\\n\\t\"`]").replace(s == null ? "" : s, " "), " ")).toString(), max);
    }

    private final JSONArray readArr(Context c, String key) {
        try {
            String string = prefs(c).getString(key, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            if (string == null) {
                string = "";
            }
            return new JSONArray(string);
        } catch (Throwable th) {
            return new JSONArray();
        }
    }

    public final synchronized void addMood(Context c, String label, String note) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(note, "note");
        String l = clean(label, 40);
        if (StringsKt.isBlank(l)) {
            return;
        }
        JSONArray arr = readArr(c, KEY_DIARY);
        JSONArray out = new JSONArray();
        int start = Math.max(0, arr.length() - 239);
        int length = arr.length();
        for (int i = start; i < length; i++) {
            out.put(arr.get(i));
        }
        out.put(new JSONObject().put("ts", System.currentTimeMillis()).put("mood", l).put("note", clean(note, 140)));
        prefs(c).edit().putString(KEY_DIARY, out.toString()).apply();
    }

    public final synchronized void addFollowUp(Context c, String what) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(what, "what");
        String w = clean(what, 160);
        if (w.length() < 6) {
            return;
        }
        JSONArray arr = readArr(c, KEY_FOLLOW);
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = arr.optJSONObject(i);
            if (o != null && StringsKt.equals(o.optString("what"), w, true)) {
                return;
            }
        }
        JSONArray out = new JSONArray();
        int start = Math.max(0, arr.length() - 19);
        int length2 = arr.length();
        for (int i2 = start; i2 < length2; i2++) {
            out.put(arr.get(i2));
        }
        out.put(new JSONObject().put("ts", System.currentTimeMillis()).put("what", w).put("asked", false));
        prefs(c).edit().putString(KEY_FOLLOW, out.toString()).apply();
    }

    public final synchronized String searchDiary(Context c, List<String> toks) {
        String string;
        JSONArray arr;
        boolean z;
        Iterable toks2 = toks;
        synchronized (this) {
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(toks2, "toks");
            JSONArray arr2 = readArr(c, KEY_DIARY);
            StringBuilder sb = new StringBuilder();
            int n = 0;
            int i = arr2.length() - 1;
            while (-1 < i) {
                JSONObject o = arr2.optJSONObject(i);
                if (o == null) {
                    arr = arr2;
                } else {
                    String t = (o.optString("mood") + " " + o.optString("note")).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(t, "toLowerCase(...)");
                    Iterable $this$any$iv = toks2;
                    if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                        Iterator it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv = it.next();
                                String it2 = (String) element$iv;
                                arr = arr2;
                                if (StringsKt.contains$default((CharSequence) t, (CharSequence) it2, false, 2, (Object) null)) {
                                    z = true;
                                    break;
                                }
                                arr2 = arr;
                            } else {
                                arr = arr2;
                                z = false;
                                break;
                            }
                        }
                    } else {
                        arr = arr2;
                        z = false;
                    }
                    if (z && n < 5) {
                        if (n == 0) {
                            sb.append("MOOD DIARY:\n");
                        }
                        sb.append("- ").append(dayLabel(o.optLong("ts"))).append(": ").append(o.optString("mood")).append(' ').append(o.optString("note")).append('\n');
                        n++;
                    }
                }
                i--;
                toks2 = toks;
                arr2 = arr;
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        return string;
    }

    public final synchronized String moodPattern(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        JSONArray arr = readArr(c, KEY_DIARY);
        long now = System.currentTimeMillis();
        LinkedHashMap counts = new LinkedHashMap();
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = arr.optJSONObject(i);
            if (o != null && now - o.optLong("ts") <= 2592000000L) {
                String strOptString = o.optString("mood");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String lowerCase = strOptString.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String m = StringsKt.trim((CharSequence) lowerCase).toString();
                if (!StringsKt.isBlank(m)) {
                    LinkedHashMap linkedHashMap = counts;
                    Integer num = (Integer) counts.get(m);
                    linkedHashMap.put(m, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                }
            }
        }
        Collection collectionValues = counts.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (CollectionsKt.sumOfInt(collectionValues) < 4) {
            return "";
        }
        Iterable iterableEntrySet = counts.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
        Iterable $this$sortedByDescending$iv = iterableEntrySet;
        return CollectionsKt.joinToString$default(CollectionsKt.take(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.candy.assistant.CandyHeart$moodPattern$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Map.Entry it = (Map.Entry) t2;
                Integer num2 = (Integer) it.getValue();
                Map.Entry it2 = (Map.Entry) t;
                return ComparisonsKt.compareValues(num2, (Integer) it2.getValue());
            }
        }), 5), ", ", null, null, 0, null, new Function1() { // from class: com.candy.assistant.CandyHeart$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CandyHeart.moodPattern$lambda$2((Map.Entry) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence moodPattern$lambda$2(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + " " + it.getValue();
    }

    private final String dayLabel(long ts) {
        int days = (int) ((System.currentTimeMillis() - ts) / 86400000);
        if (days <= 0) {
            return "aaj";
        }
        return days == 1 ? "kal" : days + " din pehle";
    }

    public static /* synthetic */ String lastMood$default(CandyHeart candyHeart, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 36;
        }
        return candyHeart.lastMood(context, i);
    }

    public final String lastMood(Context c, int maxAgeH) {
        Intrinsics.checkNotNullParameter(c, "c");
        JSONArray arr = readArr(c, KEY_DIARY);
        JSONObject o = arr.optJSONObject(arr.length() - 1);
        String str = null;
        if (o == null || System.currentTimeMillis() - o.optLong("ts") > ((long) maxAgeH) * 3600000) {
            return null;
        }
        String strOptString = o.optString("mood");
        if (!StringsKt.isBlank(strOptString)) {
            str = strOptString;
        }
        return str;
    }

    public final synchronized String diaryBlock(Context c) {
        String string;
        Intrinsics.checkNotNullParameter(c, "c");
        long now = System.currentTimeMillis();
        JSONArray diary = readArr(c, KEY_DIARY);
        JSONArray follow = readArr(c, KEY_FOLLOW);
        StringBuilder sb = new StringBuilder();
        int lines = 0;
        boolean z = false;
        int length = diary.length();
        for (int i = Math.max(0, diary.length() - 6); i < length; i++) {
            JSONObject o = diary.optJSONObject(i);
            if (o != null && now - o.optLong("ts") <= 604800000) {
                if (lines == 0) {
                    sb.append("\n\nMOOD DIARY (how he seemed in earlier talks; private, use gently, never read it out like a report):\n");
                }
                sb.append("- ").append(dayLabel(o.optLong("ts"))).append(": ").append(o.optString("mood"));
                String n = o.optString("note");
                Intrinsics.checkNotNull(n);
                if (!StringsKt.isBlank(n)) {
                    sb.append(" (").append(n).append(")");
                }
                sb.append('\n');
                lines++;
            }
        }
        String pattern = moodPattern(c);
        if (!StringsKt.isBlank(pattern)) {
            if (lines == 0) {
                sb.append("\n\nMOOD DIARY (how he seemed in earlier talks; private, use gently, never read it out like a report):\n");
            }
            sb.append("- last 30 days overall: ").append(pattern).append(" (if one low mood keeps coming back, care gently; do not mention counts)\n");
            int i2 = lines + 1;
        }
        JSONArray keep = new JSONArray();
        int ask = 0;
        int i3 = 0;
        int length2 = follow.length();
        while (i3 < length2) {
            JSONObject o2 = follow.optJSONObject(i3);
            if (o2 != null && now - o2.optLong("ts") <= 432000000) {
                if (!o2.optBoolean("asked", z) && ask < 3) {
                    if (ask == 0) {
                        sb.append("\nFOLLOW-UPS (ask about ONE of these naturally, early in the talk and only if it fits his mood; never all at once, never twice):\n");
                    }
                    sb.append("- ").append(o2.optString("what")).append('\n');
                    o2.put("asked", true);
                    ask++;
                }
                keep.put(o2);
            }
            i3++;
            z = false;
        }
        if (follow.length() != keep.length() || ask > 0) {
            prefs(c).edit().putString(KEY_FOLLOW, keep.toString()).apply();
        }
        string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean isLowMood(String label) {
        String l = (label == null ? "" : label).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(l, "toLowerCase(...)");
        Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"udaas", "sad", "thak", "tired", "tension", "stress", "pareshan", "anxious", "gussa", "angry", "low", "akela", "lonely", "dukhi", "irritat", "chinta", "ghabra"});
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (StringsKt.contains$default((CharSequence) l, (CharSequence) it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
