package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainMemory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0017\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0002¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0006H\u0002J\u001e\u0010#\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006J \u0010'\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00062\b\b\u0002\u0010(\u001a\u00020\u0010J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020+H\u0002J\u001e\u0010,\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020!J&\u00100\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205J\u000e\u00106\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u00107\u001a\u00020\u001eJ\u001e\u00108\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u000203J \u00109\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u0006H\u0002J\u001a\u0010<\u001a\u0004\u0018\u00010\u00062\u0006\u0010=\u001a\u0002032\u0006\u0010>\u001a\u00020\u0006H\u0002J\u0018\u0010?\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u0006H\u0002J\u0010\u0010@\u001a\u00020\u00062\u0006\u0010=\u001a\u000203H\u0002J\u0010\u0010A\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J \u0010B\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u00062\u0006\u0010D\u001a\u00020!H\u0002J\u0018\u0010E\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u0006H\u0002J\u0018\u0010F\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020\u0010H\u0002J\u0018\u0010H\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010I\u001a\u00020\u0006H\u0002R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/candy/assistant/BrainMemory;", "", "<init>", "()V", "CATEGORIES", "", "", "", "getCATEGORIES", "()Ljava/util/Map;", "PROMPT", "K_DETAILS", "K_LESSONS", "K_USAGE", "K_LESSON_DAY", "MAX_DETAILS", "", "MAX_LESSONS", "MAX_PER_AREA", "USAGE_DAYS", "lock", "SECRET", "Lkotlin/text/Regex;", "cm", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "readCm", "Lorg/json/JSONArray;", "key", "isSecretKey", "", "k", "addLesson", "", "area", "lesson", "lessonsFor", "max", "bucketKey", "ts", "", "logUsage", "tool", "ok", "TRIVIAL_FAIL", "onToolExecuted", "name", "args", "Lorg/json/JSONObject;", "result", "Lcom/candy/assistant/ActionResult;", "promptBlock", "declarations", "execute", "rememberDetail", "keyRaw", "valueRaw", "matchKey", "d", "wanted", "recallDetail", "keyList", "listMemory", "forget", "queryRaw", "confirm", "search", "transcript", "countRaw", "analytics", "periodRaw", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainMemory {
    private static final String K_DETAILS = "mem_details";
    private static final String K_LESSONS = "mem_lessons";
    private static final String K_LESSON_DAY = "mem_lesson_day";
    private static final String K_USAGE = "mem_usage";
    private static final int MAX_DETAILS = 120;
    private static final int MAX_LESSONS = 200;
    private static final int MAX_PER_AREA = 25;
    public static final String PROMPT = "\n\nBRAIN MEMORY: Keyed cheez (passport number, mummy ka birthday, wifi naam) -> remember_detail(key, value); puchhe to recall_detail. 'Kya yaad hai mere baare me' -> list_memory / search_memory. 'Bhool jao ...' -> forget_memory. 'Pichli baat kya thi' -> session_transcript. Koi tool baar baar fail ho ya user kuch sikhaye ('aise mat karna') -> lesson_save. 'Meri aadat / maine kitna use kiya' -> behaviour_analytics. Secret details (password, PIN, card) sirf fingerprint ke baad bolo.";
    private static final int USAGE_DAYS = 35;
    public static final BrainMemory INSTANCE = new BrainMemory();
    private static final Map<String, Set<String>> CATEGORIES = MapsKt.mapOf(TuplesKt.to("memory", SetsKt.setOf((Object[]) new String[]{"remember_detail", "recall_detail", "list_memory", "forget_memory", "search_memory", "session_transcript", "lesson_save", "behaviour_analytics"})));
    private static final Object lock = new Object();
    private static final Regex SECRET = new Regex("(?i)password|passwd|pass_?word|pin|otp|cvv|card|aadhaar|aadhar|passport|secret|puk|upi_?pin");
    private static final Regex TRIVIAL_FAIL = new Regex("(?i)VOICE_LOCK|GUARD:|LOCKED|Fingerprint|PIN verify|CONFIRMATION_REQUIRED|Unknown |IGNORED|Cancel");

    private BrainMemory() {
    }

    public final Map<String, Set<String>> getCATEGORIES() {
        return CATEGORIES;
    }

    private final SharedPreferences cm(Context c) {
        return c.getApplicationContext().getSharedPreferences("candy_memory", 0);
    }

    private final JSONArray readCm(Context c, String key) {
        try {
            String string = cm(c).getString(key, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            if (string == null) {
                string = "";
            }
            return new JSONArray(string);
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    private final boolean isSecretKey(String k) {
        return SECRET.containsMatchIn(k);
    }

    public final void addLesson(Context c, String area, String lesson) {
        int i;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(lesson, "lesson");
        String a = BrainCore.INSTANCE.slug(area, 30);
        String t = BrainCore.INSTANCE.clean(lesson, 220);
        if (StringsKt.isBlank(t)) {
            return;
        }
        synchronized (lock) {
            int i2 = 0;
            JSONArray old = BrainCore.INSTANCE.readArr(c, K_LESSONS);
            JSONArray out = new JSONArray();
            int inArea = 0;
            int length = old.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject o = old.optJSONObject(i3);
                if (o != null && (!Intrinsics.areEqual(o.optString("area"), a) || !StringsKt.equals(o.optString("text"), t, true))) {
                    out.put(o);
                }
            }
            out.put(new JSONObject().put("area", a).put("text", t).put("ts", System.currentTimeMillis()));
            int length2 = out.length();
            for (int i4 = 0; i4 < length2; i4++) {
                JSONObject jSONObjectOptJSONObject = out.optJSONObject(i4);
                if (Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("area") : null, a)) {
                    inArea++;
                }
            }
            JSONArray res = out;
            if (inArea > 25) {
                int toDrop = inArea - 25;
                JSONArray trimmed = new JSONArray();
                int i5 = 0;
                int length3 = out.length();
                while (i5 < length3) {
                    JSONObject o2 = out.optJSONObject(i5);
                    if (o2 == null) {
                        i = i2;
                    } else {
                        if (toDrop > 0) {
                            i = i2;
                            if (Intrinsics.areEqual(o2.optString("area"), a)) {
                                toDrop--;
                            }
                        } else {
                            i = i2;
                        }
                        trimmed.put(o2);
                    }
                    i5++;
                    i2 = i;
                }
                res = trimmed;
            }
            BrainCore.INSTANCE.writeArr(c, K_LESSONS, BrainCore.INSTANCE.tail(res, MAX_LESSONS));
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ String lessonsFor$default(BrainMemory brainMemory, Context context, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 6;
        }
        return brainMemory.lessonsFor(context, str, i);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0061  */
    public final String lessonsFor(Context c, String area, int max) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(area, "area");
        String a = BrainCore.INSTANCE.slug(area, 30);
        JSONArray arr = BrainCore.INSTANCE.readArr(c, K_LESSONS);
        ArrayList lines = new ArrayList();
        for (int i = arr.length() - 1; i >= 0 && lines.size() < max; i--) {
            JSONObject o = arr.optJSONObject(i);
            if (o != null) {
                String oa = o.optString("area");
                if (Intrinsics.areEqual(oa, a)) {
                    lines.add("- " + o.optString("text"));
                } else {
                    Intrinsics.checkNotNull(oa);
                    if (StringsKt.contains$default((CharSequence) oa, (CharSequence) a, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) a, (CharSequence) oa, false, 2, (Object) null)) {
                        lines.add("- " + o.optString("text"));
                    }
                }
            }
        }
        if (lines.isEmpty()) {
            return "";
        }
        return "LESSONS LEARNED (" + area + "):\n" + CollectionsKt.joinToString$default(lines, "\n", null, null, 0, null, null, 62, null);
    }

    private final String bucketKey(long ts) {
        String str = new SimpleDateFormat("yyyyMMddHH", Locale.US).format(new Date(ts));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void logUsage(Context c, String tool, boolean ok) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(tool, "tool");
        if (StringsKt.isBlank(tool)) {
            return;
        }
        synchronized (lock) {
            JSONObject usage = BrainCore.INSTANCE.readObj(c, K_USAGE);
            long now = System.currentTimeMillis();
            String key = INSTANCE.bucketKey(now);
            boolean isNew = !usage.has(key);
            JSONObject b = usage.optJSONObject(key);
            if (b == null) {
                b = new JSONObject();
            }
            JSONArray cur = b.optJSONArray(tool);
            int calls = (cur != null ? cur.optInt(0, 0) : 0) + 1;
            int fails = (cur != null ? cur.optInt(1, 0) : 0) + (ok ? 0 : 1);
            b.put(tool, new JSONArray().put(calls).put(fails));
            usage.put(key, b);
            if (isNew) {
                String cutoff = INSTANCE.bucketKey(now - 3024000000L);
                ArrayList dead = new ArrayList();
                Iterator<String> itKeys = usage.keys();
                while (itKeys.hasNext()) {
                    String k = itKeys.next();
                    if (k.compareTo(cutoff) < 0) {
                        dead.add(k);
                    }
                }
                Iterator it = dead.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    usage.remove((String) next);
                }
            }
            BrainCore.INSTANCE.writeObj(c, K_USAGE, usage);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onToolExecuted(Context c, String name, JSONObject args, ActionResult result) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            logUsage(c, name, result.getOk());
            if (result.getOk() || Intrinsics.areEqual(name, "confirm_action") || Intrinsics.areEqual(name, "end_session") || StringsKt.startsWith$default(name, "lesson_", false, 2, (Object) null) || StringsKt.startsWith$default(name, "guard_", false, 2, (Object) null) || TRIVIAL_FAIL.containsMatchIn(result.getMessage())) {
                return;
            }
            String today = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
            boolean allow = false;
            synchronized (lock) {
                JSONObject days = BrainCore.INSTANCE.readObj(c, K_LESSON_DAY);
                if (!Intrinsics.areEqual(days.optString(name), today)) {
                    days.put(name, today);
                    if (days.length() > 150) {
                        ArrayList ks = new ArrayList();
                        Iterator<String> itKeys = days.keys();
                        while (itKeys.hasNext()) {
                            ks.add(itKeys.next());
                        }
                        for (String k : CollectionsKt.take(ks, 50)) {
                            if (!Intrinsics.areEqual(k, name)) {
                                days.remove(k);
                            }
                        }
                    }
                    BrainCore.INSTANCE.writeObj(c, K_LESSON_DAY, days);
                    allow = true;
                }
                Unit unit = Unit.INSTANCE;
            }
            if (allow) {
                addLesson(c, name, name + " fail hua: " + BrainCore.INSTANCE.clean(result.getMessage(), 130));
            }
        } catch (Throwable th) {
        }
    }

    public final String promptBlock(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        StringBuilder sb = new StringBuilder();
        JSONObject details = BrainCore.INSTANCE.readObj(c, K_DETAILS);
        ArrayList keys = new ArrayList();
        Iterator<String> itKeys = details.keys();
        while (itKeys.hasNext()) {
            keys.add(itKeys.next());
        }
        if (!keys.isEmpty()) {
            sb.append("\n\nKEYED DETAILS (values yaad hain, recall_detail se lo): ").append(CollectionsKt.joinToString$default(CollectionsKt.take(keys, 40), ", ", null, null, 0, null, null, 62, null));
        }
        JSONArray arr = BrainCore.INSTANCE.readArr(c, K_LESSONS);
        ArrayList lines = new ArrayList();
        for (int i = arr.length() - 1; i >= 0 && lines.size() < 6; i--) {
            JSONObject it = arr.optJSONObject(i);
            if (it != null) {
                String strOptString = it.optString("text");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                lines.add("- " + StringsKt.take(strOptString, 110));
            }
        }
        if (!lines.isEmpty()) {
            sb.append("\nLESSONS LEARNED (pichhli galtiyon se, dobara mat karna):\n").append(CollectionsKt.joinToString$default(lines, "\n", null, null, 0, null, null, 62, null));
        }
        String s = sb.toString();
        Intrinsics.checkNotNullExpressionValue(s, "toString(...)");
        return s.length() > 900 ? StringsKt.take(s, 900) : s;
    }

    public final JSONArray declarations() {
        return BrainCore.INSTANCE.declList(BrainCore.INSTANCE.decl("remember_detail", "Save one keyed personal detail (e.g. key 'mom_birthday', value '12 March').", new JSONObject().put("key", BrainCore.INSTANCE.str("Short name of the detail")).put("value", BrainCore.INSTANCE.str("The value")), CollectionsKt.listOf((Object[]) new String[]{"key", "value"})), BrainCore.INSTANCE.decl("recall_detail", "Get a saved keyed detail by (approximate) key.", new JSONObject().put("key", BrainCore.INSTANCE.str("Name of the detail")), CollectionsKt.listOf("key")), BrainCore.decl$default(BrainCore.INSTANCE, "list_memory", "Summarise what Candy remembers: facts, detail keys, project and lesson counts.", null, null, 8, null), BrainCore.INSTANCE.decl("forget_memory", "Delete remembered things containing the query; query 'all' + confirm=true wipes everything.", new JSONObject().put("query", BrainCore.INSTANCE.str("Word/phrase to forget, or 'all'")).put("confirm", BrainCore.INSTANCE.bool("true only if user clearly confirmed wiping all")), CollectionsKt.listOf("query")), BrainCore.INSTANCE.decl("search_memory", "Search facts, details, projects, past talks and lessons.", new JSONObject().put("query", BrainCore.INSTANCE.str("What to look for")), CollectionsKt.listOf("query")), BrainCore.decl$default(BrainCore.INSTANCE, "session_transcript", "Read the last N turns of the saved conversation.", new JSONObject().put("count", BrainCore.INSTANCE.m46int("How many turns, default 20")), null, 8, null), BrainCore.INSTANCE.decl("lesson_save", "Save a lesson learned so the same mistake is not repeated.", new JSONObject().put("area", BrainCore.INSTANCE.str("Topic or tool name")).put("lesson", BrainCore.INSTANCE.str("One short sentence")), CollectionsKt.listOf((Object[]) new String[]{"area", "lesson"})), BrainCore.decl$default(BrainCore.INSTANCE, "behaviour_analytics", "Usage stats: top tools, success rate, busiest hours. period: today, week or month.", new JSONObject().put("period", BrainCore.INSTANCE.strEnum("Period", "today", "week", "month")), null, 8, null));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        ActionResult actionResultFail;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            switch (name.hashCode()) {
                case -1280104893:
                    if (name.equals("remember_detail")) {
                        String strOptString = args.optString("key");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        String strOptString2 = args.optString("value");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        actionResultFail = rememberDetail(c, strOptString, strOptString2);
                    }
                    break;
                case -405126253:
                    if (name.equals("forget_memory")) {
                        String strOptString3 = args.optString("query");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        actionResultFail = forget(c, strOptString3, args.optBoolean("confirm", false));
                    }
                    break;
                case 159740159:
                    actionResultFail = !name.equals("session_transcript") ? BrainCore.INSTANCE.fail("Unknown memory action: " + name) : transcript(c, args.optInt("count", 20));
                    break;
                case 278117314:
                    if (name.equals("list_memory")) {
                        actionResultFail = listMemory(c);
                    }
                    break;
                case 341386884:
                    if (name.equals("behaviour_analytics")) {
                        String strOptString4 = args.optString("period", "today");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        actionResultFail = analytics(c, strOptString4);
                    }
                    break;
                case 359397695:
                    if (name.equals("recall_detail")) {
                        String strOptString5 = args.optString("key");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        actionResultFail = recallDetail(c, strOptString5);
                    }
                    break;
                case 659771428:
                    if (name.equals("lesson_save")) {
                        if (!StringsKt.isBlank(BrainCore.INSTANCE.clean(args.optString("lesson"), 220))) {
                            String strOptString6 = args.optString("area");
                            if (StringsKt.isBlank(strOptString6)) {
                                strOptString6 = "general";
                            }
                            Intrinsics.checkNotNullExpressionValue(strOptString6, "ifBlank(...)");
                            String strOptString7 = args.optString("lesson");
                            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                            addLesson(c, strOptString6, strOptString7);
                            actionResultFail = BrainCore.INSTANCE.ok("Lesson save ho gaya. Chupchap aage badho.");
                        } else {
                            actionResultFail = BrainCore.INSTANCE.fail("Lesson khaali tha.");
                        }
                    }
                    break;
                case 1282549624:
                    if (name.equals("search_memory")) {
                        String strOptString8 = args.optString("query");
                        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                        actionResultFail = search(c, strOptString8);
                    }
                    break;
                default:
                    break;
            }
            return actionResultFail;
        } catch (Throwable e) {
            return BrainCore.INSTANCE.fail("Memory ka kaam nahi hua (" + e.getClass().getSimpleName() + "). User ko batao.");
        }
    }

    private final ActionResult rememberDetail(Context c, String keyRaw, String valueRaw) {
        String k = BrainCore.INSTANCE.slug(keyRaw, 40);
        String v = BrainCore.INSTANCE.clean(valueRaw, 300);
        if (StringsKt.isBlank(keyRaw) || StringsKt.isBlank(v)) {
            return BrainCore.INSTANCE.fail("Key aur value dono chahiye. User se poochho.");
        }
        synchronized (lock) {
            JSONObject d = BrainCore.INSTANCE.readObj(c, K_DETAILS);
            d.put(k, new JSONObject().put("value", v).put("ts", System.currentTimeMillis()));
            if (d.length() > MAX_DETAILS) {
                String oldestKey = "";
                long oldest = LongCompanionObject.MAX_VALUE;
                Iterator<String> itKeys = d.keys();
                while (itKeys.hasNext()) {
                    String kk = itKeys.next();
                    JSONObject jSONObjectOptJSONObject = d.optJSONObject(kk);
                    long ts = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("ts") : 0L;
                    if (!Intrinsics.areEqual(kk, k) && ts < oldest) {
                        oldest = ts;
                        oldestKey = kk;
                    }
                }
                if (oldestKey.length() > 0) {
                    d.remove(oldestKey);
                }
            }
            BrainCore.INSTANCE.writeObj(c, K_DETAILS, d);
            Unit unit = Unit.INSTANCE;
        }
        return BrainCore.INSTANCE.ok("Detail save ho gaya (" + k + ")." + (isSecretKey(k) ? " Ye secret type ka hai, sirf fingerprint ke baad bataungi." : "") + " Chupchap aage badho.");
    }

    private final String matchKey(JSONObject d, String wanted) {
        Object element$iv;
        int count$iv;
        String it;
        String w = BrainCore.INSTANCE.slug(wanted, 40);
        if (d.has(w)) {
            return w;
        }
        ArrayList keys = new ArrayList();
        Iterator<String> itKeys = d.keys();
        while (itKeys.hasNext()) {
            keys.add(itKeys.next());
        }
        ArrayList $this$firstOrNull$iv = keys;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (String) element$iv;
        } while (!(StringsKt.contains$default((CharSequence) it, (CharSequence) w, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) w, (CharSequence) it, false, 2, (Object) null)));
        String it3 = (String) element$iv;
        if (it3 != null) {
            return it3;
        }
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) w, new char[]{'_'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((String) element$iv$iv).length() >= 3) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List wt = (List) destination$iv$iv;
        if (wt.isEmpty()) {
            return null;
        }
        String best = null;
        int bestScore = 0;
        Iterator it4 = keys.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            Object next = it4.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String k = (String) next;
            List $this$count$iv = wt;
            if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                w = w;
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv2 : $this$count$iv) {
                    w = w;
                    if (StringsKt.contains$default((CharSequence) k, (CharSequence) element$iv2, false, 2, (Object) null)) {
                        count$iv++;
                        if (count$iv < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                w = w;
            }
            int sc = count$iv;
            if (sc > bestScore) {
                bestScore = sc;
                best = k;
            }
        }
        return best;
    }

    private final ActionResult recallDetail(Context c, String keyRaw) {
        if (StringsKt.isBlank(keyRaw)) {
            return BrainCore.INSTANCE.fail("Kaunsi detail chahiye? User se poochho.");
        }
        JSONObject d = BrainCore.INSTANCE.readObj(c, K_DETAILS);
        String k = matchKey(d, keyRaw);
        if (k == null) {
            BrainCore brainCore = BrainCore.INSTANCE;
            String strKeyList = keyList(d);
            if (StringsKt.isBlank(strKeyList)) {
                strKeyList = "koi nahi";
            }
            return brainCore.ok("Is naam ki koi detail saved nahi hai. Saved keys: " + ((Object) strKeyList));
        }
        JSONObject jSONObjectOptJSONObject = d.optJSONObject(k);
        String v = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("value") : null;
        if (v == null) {
            v = "";
        }
        if (isSecretKey(k) && !AuthGate.INSTANCE.require(c, "Secret detail batana")) {
            return BrainCore.INSTANCE.fail("Fingerprint/PIN verify nahi hua, secret detail NAHI batayi. User ko batao.");
        }
        return BrainCore.INSTANCE.ok(k + " = " + v + ". Chhote vakya me user ko batao.");
    }

    private final String keyList(JSONObject d) {
        ArrayList ks = new ArrayList();
        Iterator<String> itKeys = d.keys();
        while (itKeys.hasNext()) {
            ks.add(itKeys.next());
        }
        return CollectionsKt.joinToString$default(CollectionsKt.sorted(ks), ", ", null, null, 0, null, null, 62, null);
    }

    private final ActionResult listMemory(Context c) {
        JSONArray facts = readCm(c, "facts");
        JSONArray projects = readCm(c, "projects");
        JSONArray summaries = readCm(c, "summaries");
        JSONObject d = BrainCore.INSTANCE.readObj(c, K_DETAILS);
        JSONArray lessons = BrainCore.INSTANCE.readArr(c, K_LESSONS);
        StringBuilder sb = new StringBuilder();
        sb.append("Facts (" + facts.length() + "):\n");
        int length = facts.length();
        for (int i = Math.max(0, facts.length() - 25); i < length; i++) {
            StringBuilder sbAppend = sb.append("- ");
            JSONObject jSONObjectOptJSONObject = facts.optJSONObject(i);
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("text") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            sbAppend.append(strOptString).append('\n');
        }
        int i2 = d.length();
        StringBuilder sbAppend2 = sb.append("Keyed details (" + i2 + "), sirf keys: ");
        String strKeyList = keyList(d);
        if (StringsKt.isBlank(strKeyList)) {
            strKeyList = "koi nahi";
        }
        sbAppend2.append(strKeyList).append('\n');
        sb.append("Projects: " + projects.length() + ", past talk summaries: " + summaries.length() + ", lessons: " + lessons.length());
        BrainCore brainCore = BrainCore.INSTANCE;
        BrainCore brainCore2 = BrainCore.INSTANCE;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return brainCore.ok(brainCore2.untrusted("saved memory", string, 3500) + "\nChhote me user ko batao, sab mat padho.");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if (r0.equals("everything") != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r0.equals("sab") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r0.equals("all") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if (r29 != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        return com.candy.assistant.BrainCore.INSTANCE.fail("Sab kuch mitane se pehle user se saaf 'haan' lo, phir forget_memory(query='all', confirm=true) call karo.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (com.candy.assistant.AuthGate.INSTANCE.require(r27, "Poori memory mitana") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        return com.candy.assistant.BrainCore.INSTANCE.fail("Fingerprint/PIN verify nahi hua, memory NAHI mitayi.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
    
        r1 = com.candy.assistant.BrainMemory.lock;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        com.candy.assistant.BrainMemory.INSTANCE.cm(r27).edit().remove("facts").remove("projects").remove("summaries").apply();
        com.candy.assistant.BrainCore.INSTANCE.prefs(r27).edit().remove(com.candy.assistant.BrainMemory.K_DETAILS).remove(com.candy.assistant.BrainMemory.K_LESSONS).remove(com.candy.assistant.BrainMemory.K_LESSON_DAY).apply();
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b1, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ba, code lost:
    
        return com.candy.assistant.BrainCore.INSTANCE.ok("Poori memory mita di (facts, projects, details, lessons, past talks). Chhote vakya me confirm karo.");
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ActionResult forget(Context c, String queryRaw, boolean confirm) throws Throwable {
        JSONArray lo;
        JSONObject d;
        ArrayList dead;
        String q = BrainCore.INSTANCE.clean(queryRaw, 80).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        if (!StringsKt.isBlank(q)) {
            switch (q.hashCode()) {
                case 96673:
                    break;
                case 113620:
                    break;
                case 401590963:
                    break;
                default:
                    int nLes = 0;
                    synchronized (lock) {
                        int i = 0;
                        try {
                            Pair f = forget$lambda$13$filterArr$default(c, q, "facts", "text", null, 16, null);
                            Pair p = forget$lambda$13$filterArr$default(c, q, "projects", "name", null, 16, null);
                            Pair s = forget$lambda$13$filterArr$default(c, q, "summaries", "text", null, 16, null);
                            int nFacts = ((Number) f.getSecond()).intValue();
                            int nProj = ((Number) p.getSecond()).intValue();
                            int nSum = ((Number) s.getSecond()).intValue();
                            SharedPreferences.Editor e = INSTANCE.cm(c).edit();
                            if (nFacts > 0) {
                                e.putString("facts", ((JSONArray) f.getFirst()).toString());
                            }
                            if (nProj > 0) {
                                e.putString("projects", ((JSONArray) p.getFirst()).toString());
                            }
                            if (nSum > 0) {
                                e.putString("summaries", ((JSONArray) s.getFirst()).toString());
                            }
                            e.apply();
                            JSONObject d2 = BrainCore.INSTANCE.readObj(c, K_DETAILS);
                            ArrayList dead2 = new ArrayList();
                            Iterator<String> itKeys = d2.keys();
                            while (itKeys.hasNext()) {
                                String k = itKeys.next();
                                JSONObject jSONObjectOptJSONObject = d2.optJSONObject(k);
                                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("value") : null;
                                if (strOptString == null) {
                                    strOptString = "";
                                }
                                String v = strOptString.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(v, "toLowerCase(...)");
                                Intrinsics.checkNotNull(k);
                                Pair s2 = s;
                                SharedPreferences.Editor e2 = e;
                                Iterator<String> it = itKeys;
                                if (StringsKt.contains$default((CharSequence) k, (CharSequence) BrainCore.INSTANCE.slug(q, 40), false, 2, (Object) null) || StringsKt.contains$default((CharSequence) v, (CharSequence) q, false, 2, (Object) null)) {
                                    dead2.add(k);
                                }
                                i = i;
                                s = s2;
                                e = e2;
                                itKeys = it;
                            }
                            Iterator it2 = dead2.iterator();
                            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                d2.remove((String) next);
                            }
                            int nDet = dead2.size();
                            if (nDet > 0) {
                                BrainCore.INSTANCE.writeObj(c, K_DETAILS, d2);
                            }
                            JSONArray lo2 = BrainCore.INSTANCE.readArr(c, K_LESSONS);
                            JSONArray lout = new JSONArray();
                            int i2 = 0;
                            int length = lo2.length();
                            while (i2 < length) {
                                JSONObject o = lo2.optJSONObject(i2);
                                if (o == null) {
                                    lo = lo2;
                                    d = d2;
                                    dead = dead2;
                                } else {
                                    lo = lo2;
                                    String lowerCase = (o.optString("text") + " " + o.optString("area")).toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    d = d2;
                                    dead = dead2;
                                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) q, false, 2, (Object) null)) {
                                        int nLes2 = nLes + 1;
                                        try {
                                            Integer.valueOf(nLes);
                                            nLes = nLes2;
                                        } catch (Throwable th) {
                                            th = th;
                                            throw th;
                                        }
                                    } else {
                                        lout.put(o);
                                    }
                                }
                                i2++;
                                d2 = d;
                                dead2 = dead;
                                lo2 = lo;
                            }
                            if (nLes > 0) {
                                BrainCore.INSTANCE.writeArr(c, K_LESSONS, lout);
                            }
                            Unit unit = Unit.INSTANCE;
                            int total = nFacts + nProj + nSum + nDet + nLes;
                            return total == 0 ? BrainCore.INSTANCE.ok("'" + q + "' se juda kuch yaad nahi mila, kuch mitaya nahi.") : BrainCore.INSTANCE.ok("Bhula diya: " + nFacts + " facts, " + nDet + " details, " + nProj + " projects, " + nSum + " past talks, " + nLes + " lessons. Chhote vakya me confirm karo.");
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    break;
            }
        } else {
            return BrainCore.INSTANCE.fail("Kya bhoolna hai? User se poochho.");
        }
    }

    static /* synthetic */ Pair forget$lambda$13$filterArr$default(Context context, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        return forget$lambda$13$filterArr(context, str, str2, str3, str4);
    }

    private static final Pair<JSONArray, Integer> forget$lambda$13$filterArr(Context $c, String q, String key, String field, String nameField) {
        JSONArray old = INSTANCE.readCm($c, key);
        JSONArray out = new JSONArray();
        int removed = 0;
        int length = old.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = old.optJSONObject(i);
            if (o != null) {
                String txt = (o.optString(field) + " " + (nameField != null ? o.optString(nameField) : "")).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(txt, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) txt, (CharSequence) q, false, 2, (Object) null)) {
                    Integer.valueOf(removed);
                    removed++;
                } else {
                    out.put(o);
                }
            }
        }
        return new Pair<>(out, Integer.valueOf(removed));
    }

    private final ActionResult search(Context c, String queryRaw) {
        String str;
        JSONArray pr;
        JSONObject d;
        Iterator<String> it;
        String q = BrainCore.INSTANCE.clean(queryRaw, 80).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        if (StringsKt.isBlank(q)) {
            return BrainCore.INSTANCE.fail("Kya dhoondhna hai? User se poochho.");
        }
        ArrayList hits = new ArrayList();
        JSONArray facts = readCm(c, "facts");
        int i = 0;
        int length = facts.length();
        while (true) {
            str = null;
            if (i >= length) {
                break;
            }
            JSONObject jSONObjectOptJSONObject = facts.optJSONObject(i);
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("text") : null;
            String t = strOptString != null ? strOptString : "";
            String lowerCase = t.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) q, false, 2, (Object) null)) {
                hits.add("fact: " + t);
            }
            i++;
        }
        JSONObject d2 = BrainCore.INSTANCE.readObj(c, K_DETAILS);
        Iterator<String> itKeys = d2.keys();
        while (itKeys.hasNext()) {
            String k = itKeys.next();
            JSONObject jSONObjectOptJSONObject2 = d2.optJSONObject(k);
            String v = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("value") : str;
            if (v == null) {
                v = "";
            }
            Intrinsics.checkNotNull(k);
            facts = facts;
            if (!StringsKt.contains$default((CharSequence) k, (CharSequence) BrainCore.INSTANCE.slug(q, 40), false, 2, (Object) null)) {
                if (!isSecretKey(k)) {
                    String lowerCase2 = v.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) q, false, 2, (Object) null)) {
                    }
                }
                str = null;
            }
            hits.add((isSecretKey(k) ? new StringBuilder().append("detail: ").append(k).append(" (secret, recall_detail se lo)") : new StringBuilder().append("detail: ").append(k).append(" = ").append(v)).toString());
            str = null;
        }
        JSONArray pr2 = readCm(c, "projects");
        int i2 = 0;
        int length2 = pr2.length();
        while (i2 < length2) {
            JSONObject o = pr2.optJSONObject(i2);
            if (o == null) {
                pr = pr2;
                d = d2;
                it = itKeys;
            } else {
                pr = pr2;
                String line = o.optString("name") + " | done: " + o.optString("done") + " | next: " + o.optString("next");
                String lowerCase3 = line.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                d = d2;
                it = itKeys;
                if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) q, false, 2, (Object) null)) {
                    hits.add("project: " + line);
                }
            }
            i2++;
            pr2 = pr;
            d2 = d;
            itKeys = it;
        }
        JSONArray su = readCm(c, "summaries");
        int length3 = su.length();
        for (int i3 = 0; i3 < length3; i3++) {
            JSONObject jSONObjectOptJSONObject3 = su.optJSONObject(i3);
            String t2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("text") : null;
            if (t2 == null) {
                t2 = "";
            }
            String lowerCase4 = t2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase4, (CharSequence) q, false, 2, (Object) null)) {
                hits.add("past talk: " + t2);
            }
        }
        JSONArray le = BrainCore.INSTANCE.readArr(c, K_LESSONS);
        int length4 = le.length();
        for (int i4 = 0; i4 < length4; i4++) {
            JSONObject jSONObjectOptJSONObject4 = le.optJSONObject(i4);
            String t3 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("text") : null;
            if (t3 == null) {
                t3 = "";
            }
            String lowerCase5 = t3.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase5, (CharSequence) q, false, 2, (Object) null)) {
                hits.add("lesson: " + t3);
            }
        }
        if (hits.isEmpty()) {
            return BrainCore.INSTANCE.ok("'" + q + "' ke baare me kuch yaad nahi hai.");
        }
        return BrainCore.INSTANCE.ok(BrainCore.INSTANCE.untrusted("memory search", CollectionsKt.joinToString$default(CollectionsKt.take(hits, 20), "\n", null, null, 0, null, null, 62, null), 3000) + "\nChhote vakya me batao.");
    }

    private final ActionResult transcript(Context c, int countRaw) {
        int n = RangesKt.coerceIn(countRaw, 1, 60);
        List<Triple<String, String, Long>> listTurns = CandyConversationLog.INSTANCE.turns(c);
        if (listTurns.isEmpty()) {
            return BrainCore.INSTANCE.ok("Abhi koi saved baatcheet nahi hai.");
        }
        SimpleDateFormat fmt = new SimpleDateFormat("d MMM HH:mm", Locale.ENGLISH);
        StringBuilder sb = new StringBuilder();
        for (Triple triple : CollectionsKt.takeLast(listTurns, n)) {
            String role = (String) triple.component1();
            String text = (String) triple.component2();
            long ts = ((Number) triple.component3()).longValue();
            sb.append('[').append(fmt.format(new Date(ts))).append("] ").append(Intrinsics.areEqual(role, "user") ? "User" : "Candy").append(": ").append(StringsKt.take(text, 250)).append('\n');
        }
        BrainCore brainCore = BrainCore.INSTANCE;
        BrainCore brainCore2 = BrainCore.INSTANCE;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return brainCore.ok(brainCore2.untrusted("past conversation", string, 5000) + "\nIska saar chhote me batao.");
    }

    private final ActionResult analytics(Context c, String periodRaw) {
        String label;
        JSONObject obj;
        int count$iv;
        JSONObject jSONObjectOptJSONObject;
        Calendar cal = Calendar.getInstance();
        String period = periodRaw.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(period, "toLowerCase(...)");
        int i = 0;
        int i2 = 2;
        if (StringsKt.startsWith$default(period, "w", false, 2, (Object) null)) {
            cal.add(6, -7);
            label = "pichhle 7 din";
        } else if (StringsKt.startsWith$default(period, "m", false, 2, (Object) null)) {
            cal.add(6, -30);
            label = "pichhle 30 din";
        } else {
            cal.set(11, 0);
            cal.set(12, 0);
            cal.set(13, 0);
            label = "aaj";
        }
        long fromMs = cal.getTimeInMillis();
        String cutoff = bucketKey(fromMs);
        synchronized (lock) {
            obj = BrainCore.INSTANCE.readObj(c, K_USAGE);
        }
        JSONObject usage = obj;
        HashMap calls = new HashMap();
        HashMap fails = new HashMap();
        int[] hours = new int[24];
        int failTotal = 0;
        Iterator<String> itKeys = usage.keys();
        int total = 0;
        while (itKeys.hasNext()) {
            String k = itKeys.next();
            if (k.compareTo(cutoff) < 0 || (jSONObjectOptJSONObject = usage.optJSONObject(k)) == null) {
                usage = usage;
                cal = cal;
                i = 0;
                i2 = 2;
            } else {
                JSONObject b = jSONObjectOptJSONObject;
                Intrinsics.checkNotNull(k);
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.takeLast(k, i2));
                int h = intOrNull != null ? intOrNull.intValue() : i;
                Iterator<String> itKeys2 = b.keys();
                while (itKeys2.hasNext()) {
                    String t = itKeys2.next();
                    b = b;
                    JSONArray a = b.optJSONArray(t);
                    if (a != null) {
                        JSONObject usage2 = usage;
                        Calendar cal2 = cal;
                        int cn = a.optInt(0, 0);
                        int fl = a.optInt(1, 0);
                        HashMap map = calls;
                        Integer num = (Integer) calls.get(t);
                        map.put(t, Integer.valueOf((num != null ? num.intValue() : 0) + cn));
                        HashMap map2 = fails;
                        Integer num2 = (Integer) fails.get(t);
                        map2.put(t, Integer.valueOf((num2 != null ? num2.intValue() : 0) + fl));
                        int h2 = h;
                        if (h2 >= 0 && h2 < 24) {
                            hours[h2] = hours[h2] + cn;
                        }
                        total += cn;
                        failTotal += fl;
                        h = h2;
                        usage = usage2;
                        cal = cal2;
                    }
                }
                cal = cal;
                i = 0;
                i2 = 2;
            }
        }
        Iterable $this$filter$iv = CandyConversationLog.INSTANCE.turns(c);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Iterable $this$filter$iv2 = $this$filter$iv;
            Triple it = (Triple) element$iv$iv;
            if (((Number) it.getThird()).longValue() >= fromMs) {
                destination$iv$iv.add(element$iv$iv);
            }
            $this$filter$iv = $this$filter$iv2;
        }
        List turns = (List) destination$iv$iv;
        List $this$count$iv = turns;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Triple it2 = (Triple) element$iv;
                $this$count$iv = $this$count$iv;
                if (Intrinsics.areEqual(it2.getFirst(), "user")) {
                    count$iv++;
                    if (count$iv < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        int userTurns = count$iv;
        int total2 = total;
        if (total2 == 0 && turns.isEmpty()) {
            return BrainCore.INSTANCE.ok(label + " ka koi usage record nahi hai.");
        }
        StringBuilder sb = new StringBuilder("Usage (" + label + "): " + total2 + " tool calls, " + (total2 > 0 ? ((total2 - failTotal) * 100) / total2 : 0) + "% successful. ");
        sb.append("User ne " + userTurns + " baar baat ki (saved turns " + turns.size() + ").\n");
        Iterable iterableEntrySet = calls.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
        Iterable $this$sortedByDescending$iv = iterableEntrySet;
        List top = CollectionsKt.take(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.candy.assistant.BrainMemory$analytics$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                Map.Entry it3 = (Map.Entry) t3;
                Integer num3 = (Integer) it3.getValue();
                Map.Entry it4 = (Map.Entry) t2;
                return ComparisonsKt.compareValues(num3, (Integer) it4.getValue());
            }
        }), 5);
        if (!top.isEmpty()) {
            sb.append("Top tools: ").append(CollectionsKt.joinToString$default(top, ", ", null, null, 0, null, new Function1() { // from class: com.candy.assistant.BrainMemory$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BrainMemory.analytics$lambda$18((Map.Entry) obj2);
                }
            }, 30, null)).append('\n');
        }
        Iterable iterableEntrySet2 = fails.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet2, "<get-entries>(...)");
        Iterable $this$filter$iv3 = iterableEntrySet2;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv3) {
            Iterable $this$filter$iv4 = $this$filter$iv3;
            Map.Entry it3 = (Map.Entry) element$iv$iv2;
            if (((Number) it3.getValue()).intValue() > 0) {
                destination$iv$iv2.add(element$iv$iv2);
            }
            $this$filter$iv3 = $this$filter$iv4;
        }
        Iterable $this$sortedByDescending$iv2 = (List) destination$iv$iv2;
        List failing = CollectionsKt.take(CollectionsKt.sortedWith($this$sortedByDescending$iv2, new Comparator() { // from class: com.candy.assistant.BrainMemory$analytics$$inlined$sortedByDescending$2
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                Map.Entry it4 = (Map.Entry) t3;
                Integer num3 = (Integer) it4.getValue();
                Map.Entry it5 = (Map.Entry) t2;
                return ComparisonsKt.compareValues(num3, (Integer) it5.getValue());
            }
        }), 4);
        if (!failing.isEmpty()) {
            sb.append("Jo tools fail hue: ").append(CollectionsKt.joinToString$default(failing, ", ", null, null, 0, null, new Function1() { // from class: com.candy.assistant.BrainMemory$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BrainMemory.analytics$lambda$21((Map.Entry) obj2);
                }
            }, 30, null)).append('\n');
        }
        int bestH = -1;
        int bestV = 0;
        int h3 = 0;
        while (true) {
            int userTurns2 = userTurns;
            if (h3 >= 24) {
                break;
            }
            if (hours[h3] > bestV) {
                int bestV2 = hours[h3];
                bestH = h3;
                bestV = bestV2;
            }
            h3++;
            userTurns = userTurns2;
        }
        if (bestH >= 0) {
            sb.append("Sabse busy ghanta: ").append(bestH).append(":00 - ").append((bestH + 1) % 24).append(":00 (").append(bestV).append(" calls)\n");
        }
        sb.append("Ye sab plain bhasha me 3-4 vakyon me batao.");
        BrainCore brainCore = BrainCore.INSTANCE;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return brainCore.ok(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence analytics$lambda$18(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + " x" + it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence analytics$lambda$21(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + " (" + it.getValue() + " baar)";
    }
}
