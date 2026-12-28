package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CandyPlans.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\u001a\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\bH\u0002J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0018\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0002J\u0014\u0010$\u001a\u0004\u0018\u00010%2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0002J\u0006\u0010&\u001a\u00020\u0005J\u0006\u0010'\u001a\u00020\u0005J \u0010(\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0005J\u0018\u0010,\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u0005J \u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050/0.2\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u00100\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u0005J\u000e\u00101\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u000204H\u0002J\u000e\u00105\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J \u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\bH\u0002J\u001d\u0010\u001d\u001a\n \u0013*\u0004\u0018\u000108082\u0006\u0010;\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010<J\u0006\u0010=\u001a\u00020\u0018J\u001e\u0010>\u001a\u00020?2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u000208R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/candy/assistant/CandyPlans;", "", "<init>", "()V", "PREFS", "", "KEY", "MAX", "", "MAX_SHOWN_PER_DAY", "OVERDUE_DAYS", "FAR_DAYS", "NAMES", "", "getNAMES", "()Ljava/util/Set;", "PROMPT", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "read", "Lorg/json/JSONArray;", "write", "", "a", "clean", "s", "max", "words", "t", "overlap", "", "b", "parseDay", "Ljava/time/LocalDate;", "todayIso", "todayLine", "add", "", "text", "dueIso", "complete", "all", "", "Lkotlin/Pair;", "delete", "clear", "ago", "createdMs", "", "promptBlock", "markShown", "o", "Lorg/json/JSONObject;", "todayS", "shownToday", "desc", "(Ljava/lang/String;)Lorg/json/JSONObject;", "declarations", "execute", "Lcom/candy/assistant/ActionResult;", "name", "args", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyPlans {
    private static final int FAR_DAYS = 7;
    private static final String KEY = "plans";
    private static final int MAX = 40;
    private static final int MAX_SHOWN_PER_DAY = 2;
    private static final int OVERDUE_DAYS = 3;
    private static final String PREFS = "candy_plans";
    public static final String PROMPT = "\n\nPLANS: Jab user kisi kaam ke liye din / date bataye ('kal project banana hai', 'parso exam hai', 'Sunday ko jaana hai'), turant save_plan(text, due_date YYYY-MM-DD) call karo (date aaj ki date se nikalo). Ho gaya ya cancel -> complete_plan. Din aane par tum khud pyaar se yaad dilati ho (neeche PLANS block me jo likha ho).";
    public static final CandyPlans INSTANCE = new CandyPlans();
    private static final Set<String> NAMES = SetsKt.setOf((Object[]) new String[]{"save_plan", "complete_plan"});

    private CandyPlans() {
    }

    public final Set<String> getNAMES() {
        return NAMES;
    }

    private final SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

    private final JSONArray read(Context c) {
        try {
            String string = prefs(c).getString(KEY, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            if (string == null) {
                string = "";
            }
            return new JSONArray(string);
        } catch (Throwable th) {
            return new JSONArray();
        }
    }

    private final void write(Context c, JSONArray a) {
        prefs(c).edit().putString(KEY, a.toString()).apply();
    }

    private final String clean(String s, int max) {
        return StringsKt.take(StringsKt.trim((CharSequence) new Regex("\\s+").replace(new Regex("[\\r\\n\\t\"`]").replace(s == null ? "" : s, " "), " ")).toString(), max);
    }

    private final Set<String> words(String t) {
        String lowerCase = t.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Iterable $this$filter$iv = new Regex("[^\\p{L}\\p{N}]+").split(lowerCase, 0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() >= 3) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }

    private final double overlap(String a, String b) {
        Set<String> setWords = words(a);
        Set<String> setWords2 = words(b);
        if (setWords.isEmpty() || setWords2.isEmpty()) {
            return 0.0d;
        }
        return ((double) CollectionsKt.intersect(setWords, setWords2).size()) / ((double) Math.min(setWords.size(), setWords2.size()));
    }

    private final LocalDate parseDay(String s) {
        try {
            return LocalDate.parse(StringsKt.trim((CharSequence) (s == null ? "" : s)).toString());
        } catch (Throwable th) {
            return null;
        }
    }

    public final String todayIso() {
        String string = LocalDate.now().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String todayLine() {
        LocalDate it = LocalDate.now();
        return it + " (" + it.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH) + ")";
    }

    public final synchronized boolean add(Context c, String text, String dueIso) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(text, "text");
        String t = clean(text, 120);
        if (t.length() < 4 || CandyMemory.INSTANCE.isSensitive(t)) {
            return false;
        }
        LocalDate today = LocalDate.now();
        LocalDate due = parseDay(dueIso);
        if (due == null) {
            due = today;
        }
        if (due.isBefore(today.minusDays(1L))) {
            due = today;
        }
        JSONArray arr = read(c);
        JSONArray out = new JSONArray();
        boolean merged = false;
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = arr.optJSONObject(i);
            if (o != null) {
                if (!merged && !o.optBoolean("done")) {
                    String strOptString = o.optString("text");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    if (overlap(strOptString, t) >= 0.7d) {
                        boolean moved = !Intrinsics.areEqual(o.optString("due"), due.toString());
                        o.put("text", t).put("due", due.toString());
                        if (moved) {
                            o.put("shown", 0).put("shownDay", "");
                        }
                        merged = true;
                    }
                }
                out.put(o);
            }
        }
        if (!merged) {
            out.put(new JSONObject().put("text", t).put("due", due.toString()).put("created", System.currentTimeMillis()).put("done", false).put("shown", 0).put("shownDay", ""));
        }
        JSONArray trimmed = new JSONArray();
        int length2 = out.length();
        for (int i2 = Math.max(0, out.length() - 40); i2 < length2; i2++) {
            trimmed.put(out.get(i2));
        }
        write(c, trimmed);
        return true;
    }

    public final synchronized String complete(Context c, String text) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(text, "text");
        JSONArray arr = read(c);
        int best = -1;
        double bestScore = 0.0d;
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = arr.optJSONObject(i);
            if (o != null && !o.optBoolean("done")) {
                String strOptString = o.optString("text");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                double s = overlap(strOptString, text);
                if (s > bestScore) {
                    bestScore = s;
                    best = i;
                }
            }
        }
        if (best >= 0 && bestScore >= 0.34d) {
            JSONArray out = new JSONArray();
            String name = null;
            int length2 = arr.length();
            for (int i2 = 0; i2 < length2; i2++) {
                if (i2 == best) {
                    JSONObject jSONObjectOptJSONObject = arr.optJSONObject(i2);
                    name = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("text") : null;
                } else {
                    out.put(arr.get(i2));
                }
            }
            write(c, out);
            return name;
        }
        return null;
    }

    public final List<Pair<String, String>> all(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Iterable $this$mapNotNull$iv = RangesKt.until(0, read(c).length());
        Collection destination$iv$iv = new ArrayList();
        Iterator<Integer> it = $this$mapNotNull$iv.iterator();
        while (it.hasNext()) {
            int element$iv$iv$iv = ((IntIterator) it).nextInt();
            JSONObject jSONObjectOptJSONObject = INSTANCE.read(c).optJSONObject(element$iv$iv$iv);
            if (jSONObjectOptJSONObject != null) {
                destination$iv$iv.add(jSONObjectOptJSONObject);
            }
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!((JSONObject) element$iv$iv).optBoolean("done")) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv2;
        Iterable $this$map$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.candy.assistant.CandyPlans$all$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                JSONObject it2 = (JSONObject) t;
                JSONObject it3 = (JSONObject) t2;
                return ComparisonsKt.compareValues(it2.optString("due"), it3.optString("due"));
            }
        });
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JSONObject it2 = (JSONObject) item$iv$iv;
            destination$iv$iv3.add(TuplesKt.to(it2.optString("text"), it2.optString("due")));
        }
        return (List) destination$iv$iv3;
    }

    public final synchronized void delete(Context c, String text) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(text, "text");
        JSONArray arr = read(c);
        JSONArray out = new JSONArray();
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = arr.optJSONObject(i);
            if (!Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("text") : null, text)) {
                out.put(arr.get(i));
            }
        }
        write(c, out);
    }

    public final synchronized void clear(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        write(c, new JSONArray());
    }

    private final String ago(long createdMs) {
        int d = (int) ((System.currentTimeMillis() - createdMs) / 86400000);
        if (d <= 0) {
            return "aaj";
        }
        return d == 1 ? "kal" : d + " din pehle";
    }

    public final synchronized String promptBlock(Context c) {
        JSONArray arr;
        Intrinsics.checkNotNullParameter(c, "c");
        JSONArray arr2 = read(c);
        if (arr2.length() == 0) {
            return "";
        }
        LocalDate today = LocalDate.now();
        String todayS = today.toString();
        Intrinsics.checkNotNullExpressionValue(todayS, "toString(...)");
        JSONArray keep = new JSONArray();
        ArrayList due = new ArrayList();
        ArrayList missed = new ArrayList();
        ArrayList soon = new ArrayList();
        boolean changed = false;
        int i = 0;
        int length = arr2.length();
        while (i < length) {
            JSONObject o = arr2.optJSONObject(i);
            if (o == null) {
                arr = arr2;
                today = today;
                i = i;
            } else {
                LocalDate d = parseDay(o.optString("due"));
                if (d == null) {
                    d = today;
                }
                arr = arr2;
                int diff = (int) ChronoUnit.DAYS.between(today, d);
                if (o.optBoolean("done") || diff < -3) {
                    changed = true;
                } else {
                    int shownToday = Intrinsics.areEqual(o.optString("shownDay"), todayS) ? o.optInt("shown", 0) : 0;
                    today = today;
                    boolean changed2 = changed;
                    i = i;
                    String line = "'" + o.optString("text") + "' (user ne " + ago(o.optLong("created")) + " bataya tha)";
                    if (diff == 0 && shownToday < 2) {
                        due.add(line);
                        markShown(o, todayS, shownToday);
                        changed = true;
                    } else if (diff >= 0 || shownToday >= 1) {
                        if (1 <= diff && diff < 8) {
                            soon.add("'" + o.optString("text") + "' (" + (diff == 1 ? "kal" : diff + " din baad") + ")");
                        }
                        changed = changed2;
                    } else {
                        missed.add("'" + o.optString("text") + "' (due " + (-diff) + " din pehle tha, kiya ya nahi pata nahi)");
                        markShown(o, todayS, shownToday);
                        changed = true;
                    }
                    keep.put(o);
                }
            }
            i++;
            arr2 = arr;
            today = today;
        }
        if (changed) {
            write(c, keep);
        }
        if (due.isEmpty() && missed.isEmpty() && soon.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder("\n\nPLANS (user ne khud bataye the; aaj: " + todayLine() + "):\n");
        ArrayList $this$forEach$iv = due;
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            sb.append("- AAJ KA PLAN: ").append(it).append('\n');
        }
        ArrayList $this$forEach$iv2 = missed;
        for (Object element$iv2 : $this$forEach$iv2) {
            String it2 = (String) element$iv2;
            sb.append("- GUZAR GAYA: ").append(it2).append('\n');
        }
        Iterable $this$forEach$iv3 = CollectionsKt.take(soon, 4);
        for (Object element$iv3 : $this$forEach$iv3) {
            String it3 = (String) element$iv3;
            sb.append("- AAGE: ").append(it3).append('\n');
        }
        if (!due.isEmpty() || !missed.isEmpty()) {
            sb.append("RULE: Baat ke shuru me, jab natural lage, AAJ KA PLAN par pyaar se yaad dilao, ek dost ki tarah, jaise: 'Aaj to aapko <kaam> karna tha na, aapne <kal> bola tha. Ho gaya?'. Ek baar me ek hi plan, user ka mood kharab ya wo kisi aur kaam me ho to naram raho ya baad me poochho. GUZAR GAYE plan ko bhi ek baar halke se poochho. User 'ho gaya' bole -> complete_plan; kisi aur din par taale -> save_plan nayi date; 'chhodo / cancel' -> complete_plan. AAGE wale plan tab hi bolo jab baat usse judi ho.\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void markShown(JSONObject o, String todayS, int shownToday) throws JSONException {
        o.put("shownDay", todayS).put("shown", shownToday + 1);
    }

    private final JSONObject s(String desc) {
        return new JSONObject().put("type", "STRING").put("description", desc);
    }

    public final JSONArray declarations() {
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("name", "save_plan").put("description", "Save something the user said he will do / must do on a day ('kal project banana hai', 'Sunday ko exam'), so Candy reminds him on that day. Call silently, no asking.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("text", s("Short plan in Hinglish, e.g. 'project banana'")).put("due_date", s("The day as YYYY-MM-DD, worked out from today's date (kal = tomorrow). Empty only if no day was said."))).put("required", new JSONArray().put("text")))).put(new JSONObject().put("name", "complete_plan").put("description", "A saved plan is finished or cancelled (user says 'ho gaya', 'kar liya', 'chhodo', 'cancel'). Removes it so it is not asked again.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("text", s("Words of the plan, e.g. 'project'"))).put("required", new JSONArray().put("text"))));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }

    public final ActionResult execute(Context c, String name, JSONObject args) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        if (Intrinsics.areEqual(name, "save_plan")) {
            String strOptString = args.optString("text");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (add(c, strOptString, args.optString("due_date"))) {
                return new ActionResult(true, "Plan save ho gaya. Chupchap aage badho; us din khud yaad dilana.");
            }
            CandyMemory candyMemory = CandyMemory.INSTANCE;
            String strOptString2 = args.optString("text");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            if (candyMemory.isSensitive(strOptString2)) {
                return new ActionResult(false, "Ye secret type ki baat hai, plan me save nahi ki.");
            }
            return new ActionResult(false, "Plan bahut chhota / khaali tha, save nahi hua.");
        }
        if (Intrinsics.areEqual(name, "complete_plan")) {
            String strOptString3 = args.optString("text");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String n = complete(c, strOptString3);
            return n != null ? new ActionResult(true, "Plan '" + n + "' khatam kar diya. User ko halka sa shabaashi do.") : new ActionResult(false, "Aisa koi plan saved nahi mila.");
        }
        return new ActionResult(false, "Unknown action: " + name);
    }
}
