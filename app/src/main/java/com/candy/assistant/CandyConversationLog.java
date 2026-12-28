package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CandyConversationLog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ&\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005J\u001a\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\bH\u0002J&\u0010\u001b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010!\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0005J\u0015\u0010\"\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010#J\u001f\u0010$\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010%\u001a\u00020\u001e¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u001eH\u0002J\u0018\u0010)\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010*\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/candy/assistant/CandyConversationLog;", "", "<init>", "()V", "PREFS", "", "KEY", "MAX_TURNS", "", "add", "", "c", "Landroid/content/Context;", "role", "text", "clear", "TOOL_KEY", "MAX_TOOLS", "PRIVATE_RESULT", "Lkotlin/text/Regex;", "addTool", "name", "ok", "", "result", "toolBlock", "maxItems", CandyConversationLog.KEY, "", "Lkotlin/Triple;", "", "isEmpty", "GREETING_WORD", "isGreeting", "lastTalkAgo", "(Landroid/content/Context;)Ljava/lang/Long;", "lastGreetingAgo", "withinMs", "(Landroid/content/Context;J)Ljava/lang/Long;", "ago", "ms", "recentBlock", "maxTurns", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyConversationLog {
    private static final String KEY = "turns";
    private static final int MAX_TOOLS = 30;
    private static final int MAX_TURNS = 700;
    private static final String PREFS = "candy_convo";
    private static final String TOOL_KEY = "tools";
    public static final CandyConversationLog INSTANCE = new CandyConversationLog();
    private static final Regex PRIVATE_RESULT = new Regex("^(read_|get_recent_messages|pin|password|unlock|candy_unlock|guard_)");
    private static final Regex GREETING_WORD = new Regex("^(h+[aeiy]+y*|h+e+l+o+|h+l+o+|h+y+|he+y+|namaste|namaskar|oye|oy|candy|darling|babu|baby|yaar|dost|sup|hai|good|morning|afternoon|evening|night)$", RegexOption.IGNORE_CASE);

    private CandyConversationLog() {
    }

    public final synchronized void add(Context c, String role, String text) {
        JSONArray old;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        String t = StringsKt.take(StringsKt.trim((CharSequence) StringsKt.replace$default(StringsKt.replace$default(text, "\n", " ", false, 4, (Object) null), "\r", " ", false, 4, (Object) null)).toString(), WhiteboardState.MAX_OPS);
        if (StringsKt.isBlank(t)) {
            return;
        }
        try {
            SharedPreferences p = c.getApplicationContext().getSharedPreferences(PREFS, 0);
            try {
                String string = p.getString(KEY, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                if (string == null) {
                    string = "";
                }
                old = new JSONArray(string);
            } catch (Exception e) {
                old = new JSONArray();
            }
            JSONObject last = old.optJSONObject(old.length() - 1);
            long now = System.currentTimeMillis();
            if (last != null && Intrinsics.areEqual(last.optString("role"), role) && Intrinsics.areEqual(last.optString("text"), t) && now - last.optLong("ts") < AssistantStateMachine.WAKE_TOKEN_TTL_MS) {
                return;
            }
            old.put(new JSONObject().put("role", role).put("text", t).put("ts", now));
            JSONArray out = new JSONArray();
            int length = old.length();
            for (int i = Math.max(0, old.length() - 700); i < length; i++) {
                out.put(old.get(i));
            }
            p.edit().putString(KEY, out.toString()).apply();
        } catch (Throwable th) {
        }
    }

    public final synchronized void clear(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            c.getApplicationContext().getSharedPreferences(PREFS, 0).edit().remove(KEY).remove(TOOL_KEY).apply();
        } catch (Throwable th) {
        }
    }

    public final synchronized void addTool(Context c, String name, boolean ok, String result) {
        JSONArray old;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            SharedPreferences p = c.getApplicationContext().getSharedPreferences(PREFS, 0);
            try {
                String string = p.getString(TOOL_KEY, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                if (string == null) {
                    string = "";
                }
                old = new JSONArray(string);
            } catch (Exception e) {
                old = new JSONArray();
            }
            String summary = PRIVATE_RESULT.containsMatchIn(name) ? "" : StringsKt.take(StringsKt.trim((CharSequence) StringsKt.replace$default(StringsKt.replace$default(result, "\n", " ", false, 4, (Object) null), "\r", " ", false, 4, (Object) null)).toString(), 100);
            long now = System.currentTimeMillis();
            JSONObject last = old.optJSONObject(old.length() - 1);
            if (last != null && Intrinsics.areEqual(last.optString("name"), name) && Intrinsics.areEqual(last.optString("sum"), summary) && now - last.optLong("ts") < 5000) {
                return;
            }
            try {
                old.put(new JSONObject().put("name", name).put("ok", ok).put("sum", summary).put("ts", now));
                JSONArray out = new JSONArray();
                int length = old.length();
                for (int i = Math.max(0, old.length() - 30); i < length; i++) {
                    out.put(old.get(i));
                }
                p.edit().putString(TOOL_KEY, out.toString()).apply();
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
        }
    }

    static /* synthetic */ String toolBlock$default(CandyConversationLog candyConversationLog, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 6;
        }
        return candyConversationLog.toolBlock(context, i);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private final synchronized String toolBlock(Context c, int maxItems) {
        String string;
        try {
            String string2 = c.getApplicationContext().getSharedPreferences(PREFS, 0).getString(TOOL_KEY, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            if (string2 == null) {
                string2 = "";
            }
            JSONArray arr = new JSONArray(string2);
            if (arr.length() == 0) {
                return "";
            }
            long now = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder("Recent phone actions you took (newest last; only for context, do not repeat them unless asked):\n");
            int n = 0;
            int length = arr.length();
            for (int i = Math.max(0, arr.length() - maxItems); i < length; i++) {
                JSONObject o = arr.optJSONObject(i);
                if (o != null && now - o.optLong("ts") <= 21600000) {
                    sb.append("[").append(ago(now - o.optLong("ts"))).append("] ").append(o.optString("name")).append(o.optBoolean("ok") ? " -> done" : " -> failed");
                    String sum = o.optString("sum");
                    Intrinsics.checkNotNull(sum);
                    if (!StringsKt.isBlank(sum)) {
                        sb.append(": ").append(sum);
                    }
                    sb.append('\n');
                    n++;
                }
            }
            if (n == 0) {
                string = "";
            } else {
                string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            return string;
        } catch (Throwable th) {
            return "";
        }
    }

    public final synchronized List<Triple<String, String, Long>> turns(Context c) {
        ArrayList out;
        Intrinsics.checkNotNullParameter(c, "c");
        out = new ArrayList();
        try {
            String string = c.getApplicationContext().getSharedPreferences(PREFS, 0).getString(KEY, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            if (string == null) {
                string = "";
            }
            JSONArray arr = new JSONArray(string);
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject o = arr.optJSONObject(i);
                if (o != null) {
                    out.add(new Triple(o.optString("role"), o.optString("text"), Long.valueOf(o.optLong("ts"))));
                }
            }
        } catch (Throwable th) {
        }
        return out;
    }

    public final boolean isEmpty(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return turns(c).isEmpty();
    }

    public final boolean isGreeting(String text) {
        boolean z;
        Intrinsics.checkNotNullParameter(text, "text");
        String lowerCase = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Iterable $this$filter$iv = new Regex("[^\\p{L}]+").split(lowerCase, 0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List words = (List) destination$iv$iv;
        if (words.isEmpty() || words.size() > 4) {
            return false;
        }
        List $this$all$iv = words;
        if (($this$all$iv instanceof Collection) && $this$all$iv.isEmpty()) {
            z = true;
        } else {
            for (Object element$iv : $this$all$iv) {
                String it2 = (String) element$iv;
                if (!GREETING_WORD.matches(it2)) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    public final Long lastTalkAgo(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Triple last = (Triple) CollectionsKt.lastOrNull((List) turns(c));
        if (last == null) {
            return null;
        }
        long d = System.currentTimeMillis() - ((Number) last.getThird()).longValue();
        if (d >= 0) {
            return Long.valueOf(d);
        }
        return 0L;
    }

    public static /* synthetic */ Long lastGreetingAgo$default(CandyConversationLog candyConversationLog, Context context, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 7200000;
        }
        return candyConversationLog.lastGreetingAgo(context, j);
    }

    public final Long lastGreetingAgo(Context c, long withinMs) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(c, "c");
        List<Triple<String, String, Long>> listTurns = turns(c);
        ListIterator<Triple<String, String, Long>> listIterator = listTurns.listIterator(listTurns.size());
        do {
            if (listIterator.hasPrevious()) {
                element$iv = listIterator.previous();
            } else {
                element$iv = null;
                break;
            }
        } while (!Intrinsics.areEqual(((Triple) element$iv).getFirst(), "user"));
        Triple<String, String, Long> triple = (Triple) element$iv;
        if (triple == null) {
            return null;
        }
        long d = System.currentTimeMillis() - triple.getThird().longValue();
        boolean z = false;
        if (0 <= d && d <= withinMs) {
            z = true;
        }
        if (z && isGreeting(triple.getSecond())) {
            return Long.valueOf(d);
        }
        return null;
    }

    private final String ago(long ms) {
        long s = ms / ((long) 1000);
        if (s < 5) {
            return "abhi abhi";
        }
        if (s < 60) {
            return s + " second pehle";
        }
        if (s < 3600) {
            return (s / ((long) 60)) + " minute pehle";
        }
        if (s < 86400) {
            return (s / ((long) 3600)) + " ghante pehle";
        }
        return (s / ((long) 86400)) + " din pehle";
    }

    public static /* synthetic */ String recentBlock$default(CandyConversationLog candyConversationLog, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 40;
        }
        return candyConversationLog.recentBlock(context, i);
    }

    public final String recentBlock(Context c, int maxTurns) {
        Object element$iv;
        Object element$iv2;
        Intrinsics.checkNotNullParameter(c, "c");
        List<Triple<String, String, Long>> listTurns = turns(c);
        if (listTurns.isEmpty()) {
            return "";
        }
        long now = System.currentTimeMillis();
        List<Triple> last = CollectionsKt.takeLast(listTurns, maxTurns);
        StringBuilder sb = new StringBuilder();
        sb.append("Recent conversation (newest last; the time in [] is how long ago it was said):\n");
        for (Triple triple : last) {
            String role = (String) triple.component1();
            String text = (String) triple.component2();
            long ts = ((Number) triple.component3()).longValue();
            String who = Intrinsics.areEqual(role, "user") ? "User" : "Candy";
            sb.append("[").append(ago(now - ts)).append("] ").append(who).append(": ").append(StringsKt.take(text, 300)).append('\n');
            last = last;
        }
        long lastTs = ((Number) ((Triple) CollectionsKt.last((List) listTurns)).getThird()).longValue();
        sb.append("Last talk with the user ended: ").append(ago(now - lastTs)).append(".\n");
        ListIterator<Triple<String, String, Long>> listIterator = listTurns.listIterator(listTurns.size());
        do {
            if (listIterator.hasPrevious()) {
                element$iv = listIterator.previous();
            } else {
                element$iv = null;
                break;
            }
        } while (Intrinsics.areEqual(((Triple) element$iv).getFirst(), "user"));
        Triple<String, String, Long> triple2 = (Triple) element$iv;
        if (triple2 != null) {
            sb.append("Your last reply was: \"").append(StringsKt.replace$default(StringsKt.take(triple2.getSecond(), 160), Typography.quote, ' ', false, 4, (Object) null)).append("\" -> do not say the same thing again.\n");
        }
        ListIterator<Triple<String, String, Long>> listIterator2 = listTurns.listIterator(listTurns.size());
        while (true) {
            if (!listIterator2.hasPrevious()) {
                element$iv2 = null;
                break;
            }
            element$iv2 = listIterator2.previous();
            List<Triple<String, String, Long>> list = listTurns;
            if (Intrinsics.areEqual(((Triple) element$iv2).getFirst(), "user")) {
                break;
            }
            listTurns = list;
        }
        Triple<String, String, Long> triple3 = (Triple) element$iv2;
        if (triple3 != null && now - triple3.getThird().longValue() < 7200000 && isGreeting(triple3.getSecond())) {
            sb.append("GREETING GUARD: user ne ").append(ago(now - triple3.getThird().longValue())).append(" sirf greeting bola tha (").append(StringsKt.replace$default(StringsKt.take(triple3.getSecond(), 30), Typography.quote, ' ', false, 4, (Object) null)).append("). Agar wo phir hi/hello/hey bole to wahi purana jawab bilkul mat dohrao: chhota, naye shabdon me, jaise 'haan haan, sun rahi hu... bolo na kya karna hai?', aur seedha kaam ki taraf jao.\n");
        }
        sb.append(toolBlock$default(this, c, 0, 2, null));
        sb.append("CONTINUITY RULE: you are CONTINUING one relationship, not starting fresh. If the user talked to you within the last few minutes (even only a \"hello\"), never answer with the same greeting again: acknowledge it naturally (for example \"arre abhi toh bola tha na... haan bolo\") and go straight to what he wants. Continue unfinished topics from the conversation above instead of asking everything again.\n");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
