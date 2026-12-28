package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioRecord;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;
import org.vosk.Recognizer;

/* JADX INFO: compiled from: VoiceLock.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010.\u001a\n 0*\u0004\u0018\u00010/0/2\u0006\u00101\u001a\u000202H\u0002¢\u0006\u0002\u00103J\u000e\u00104\u001a\u00020&2\u0006\u00101\u001a\u000202J\u0016\u00105\u001a\u0002062\u0006\u00101\u001a\u0002022\u0006\u00107\u001a\u00020&J\u000e\u00108\u001a\u00020\u00072\u0006\u00101\u001a\u000202J\u0016\u00109\u001a\u0002062\u0006\u00101\u001a\u0002022\u0006\u0010:\u001a\u00020\u0007J\u000e\u0010;\u001a\u00020\t2\u0006\u00101\u001a\u000202J\u0016\u0010D\u001a\b\u0012\u0004\u0012\u00020?0>2\u0006\u00101\u001a\u000202H\u0002J\u000e\u0010E\u001a\u00020&2\u0006\u00101\u001a\u000202J\u000e\u0010F\u001a\u00020&2\u0006\u00101\u001a\u000202J\u001c\u0010G\u001a\u0002062\u0006\u00101\u001a\u0002022\f\u0010H\u001a\b\u0012\u0004\u0012\u00020?0>J\u000e\u0010I\u001a\u0002062\u0006\u00101\u001a\u000202J\u0010\u0010J\u001a\u0004\u0018\u00010?2\u0006\u0010K\u001a\u00020LJ\u0010\u0010M\u001a\u00020?2\u0006\u0010N\u001a\u00020OH\u0002J\u0016\u0010P\u001a\u00020?2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020?0>H\u0002J\u0016\u0010Q\u001a\u00020\t2\u0006\u0010N\u001a\u00020?2\u0006\u0010R\u001a\u00020?J\u0018\u0010S\u001a\u00020\t2\u0006\u00101\u001a\u0002022\u0006\u0010T\u001a\u00020?H\u0002J \u0010U\u001a\u00020V2\u0006\u00101\u001a\u0002022\b\u0010W\u001a\u0004\u0018\u00010?2\u0006\u0010X\u001a\u00020\u0007J\u0010\u0010Y\u001a\u0002062\u0006\u0010T\u001a\u00020?H\u0002J\u0010\u0010Z\u001a\u00020&2\u0006\u0010[\u001a\u00020\u000bH\u0002J \u0010\\\u001a\u00020&2\u0006\u00101\u001a\u0002022\b\u0010W\u001a\u0004\u0018\u00010?2\u0006\u0010X\u001a\u00020\u0007J\u000e\u0010]\u001a\u00020&2\u0006\u00101\u001a\u000202J\u0006\u0010^\u001a\u000206J\u000e\u0010_\u001a\u00020&2\u0006\u00101\u001a\u000202J\u000e\u0010`\u001a\u0002062\u0006\u00101\u001a\u000202J(\u0010a\u001a\u00020b2\u0006\u00101\u001a\u0002022\b\u0010W\u001a\u0004\u0018\u00010?2\u0006\u0010X\u001a\u00020\u00072\u0006\u0010c\u001a\u00020\u0007J\u0010\u0010d\u001a\u00020&2\u0006\u0010[\u001a\u00020\u000bH\u0002J\u001e\u0010i\u001a\u0002062\u0006\u00101\u001a\u0002022\u0006\u0010j\u001a\u00020g2\u0006\u0010k\u001a\u00020\u0007J\u0006\u0010l\u001a\u000206J\u0010\u0010m\u001a\u0002062\u0006\u0010n\u001a\u000202H\u0002J \u0010o\u001a\u0002062\u0006\u0010n\u001a\u0002022\u0006\u0010W\u001a\u00020?2\u0006\u0010X\u001a\u00020\u0007H\u0002J2\u0010p\u001a\u0004\u0018\u00010\u00052\u0006\u00101\u001a\u0002022\u0006\u0010q\u001a\u00020\u00072\u0018\u0010r\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002060sR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u001e\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010'\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010A\u001a\u0012\u0012\u0004\u0012\u00020?0Bj\b\u0012\u0004\u0012\u00020?`CX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010e\u001a\b\u0012\u0004\u0012\u00020g0fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"Lcom/candy/assistant/VoiceLock;", "", "<init>", "()V", "PREF", "", "MIN_FRAMES", "", "GRAY", "", "CONTINUE_MS", "", "STRANGER_BLOCK_MS", "TOOL_FRESH_MS", "SHORT_REPLY_MS", "SHORT_CONTINUE_MS", "WAKE_SOFT_BAND", "CLEAR_STRANGER_MARGIN", "LEVELS", "", "LEVEL_NAMES", "", "getLEVEL_NAMES", "()[Ljava/lang/String;", "[Ljava/lang/String;", "value", "lastOwnerAt", "getLastOwnerAt", "()J", "lastStrangerAt", "getLastStrangerAt", "lastDistance", "getLastDistance", "()D", "lastNote", "getLastNote", "()Ljava/lang/String;", "inUtterance", "", "gateBusy", "getGateBusy", "()Z", "setGateBusy", "(Z)V", "wakeOwnerAt", "lastFinalAt", "p", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "enabled", "setEnabled", "", "on", "level", "setLevel", "l", "threshold", "cacheFor", "cache", "", "", "centroid", "session", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "samples", "enrolled", "active", "saveSamples", "list", "clear", "parseSpk", "j", "Lorg/json/JSONObject;", "toVec", "a", "Lorg/json/JSONArray;", "mean", "cosDist", "b", "distance", "v", "judge", "Lcom/candy/assistant/VoiceLock$Verdict;", "spk", "frames", "learnSession", "ownerRecently", "now", "allowWake", "wakeVerified", "markTyped", "allowTool", "ensureModel", "classifySegment", "Lcom/candy/assistant/SegResult;", "speechMs", "ownerFresh", "queue", "Ljava/util/concurrent/ArrayBlockingQueue;", "", "workerRunning", "feed", "buf", "n", "sessionStarted", "runGuard", AssistantState.OWNER_APP, "onSessionSentence", "enrol", "count", "say", "Lkotlin/Function2;", "Verdict", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class VoiceLock {
    private static final double CLEAR_STRANGER_MARGIN = 0.06d;
    private static final long CONTINUE_MS = 60000;
    private static final double GRAY = 0.12d;
    private static final int MIN_FRAMES = 40;
    private static final String PREF = "mira_voicelock";
    private static final long SHORT_CONTINUE_MS = 20000;
    private static final int SHORT_REPLY_MS = 1400;
    private static final long STRANGER_BLOCK_MS = 45000;
    private static final long TOOL_FRESH_MS = 45000;
    private static final double WAKE_SOFT_BAND = 0.05d;
    private static String cacheFor;
    private static float[] centroid;
    private static volatile boolean gateBusy;
    private static volatile boolean inUtterance;
    private static volatile long lastFinalAt;
    private static volatile long lastOwnerAt;
    private static volatile long lastStrangerAt;
    private static volatile long wakeOwnerAt;
    private static volatile boolean workerRunning;
    public static final VoiceLock INSTANCE = new VoiceLock();
    private static final double[] LEVELS = {0.4d, 0.55d, 0.7d};
    private static final String[] LEVEL_NAMES = {"Strict", "Normal", "Loose"};
    private static volatile double lastDistance = -1.0d;
    private static volatile String lastNote = "";
    private static List<float[]> cache = CollectionsKt.emptyList();
    private static final ArrayList<float[]> session = new ArrayList<>();
    private static final ArrayBlockingQueue<byte[]> queue = new ArrayBlockingQueue<>(60);

    /* JADX INFO: compiled from: VoiceLock.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Verdict.values().length];
            try {
                iArr[Verdict.OWNER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Verdict.GRAY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Verdict.STRANGER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Verdict.TOO_SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private VoiceLock() {
    }

    public final String[] getLEVEL_NAMES() {
        return LEVEL_NAMES;
    }

    /* JADX INFO: compiled from: VoiceLock.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/candy/assistant/VoiceLock$Verdict;", "", "<init>", "(Ljava/lang/String;I)V", "OWNER", "GRAY", "STRANGER", "TOO_SHORT", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public enum Verdict {
        OWNER,
        GRAY,
        STRANGER,
        TOO_SHORT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Verdict> getEntries() {
            return $ENTRIES;
        }
    }

    public final long getLastOwnerAt() {
        return lastOwnerAt;
    }

    public final long getLastStrangerAt() {
        return lastStrangerAt;
    }

    public final double getLastDistance() {
        return lastDistance;
    }

    public final String getLastNote() {
        return lastNote;
    }

    public final boolean getGateBusy() {
        return gateBusy;
    }

    public final void setGateBusy(boolean z) {
        gateBusy = z;
    }

    private final SharedPreferences p(Context c) {
        return c.getApplicationContext().getSharedPreferences(PREF, 0);
    }

    public final boolean enabled(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return p(c).getBoolean("on", true);
    }

    public final void setEnabled(Context c, boolean on) {
        Intrinsics.checkNotNullParameter(c, "c");
        p(c).edit().putBoolean("on", on).apply();
    }

    public final int level(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return RangesKt.coerceIn(p(c).getInt("level", 1), 0, 2);
    }

    public final void setLevel(Context c, int l) {
        Intrinsics.checkNotNullParameter(c, "c");
        p(c).edit().putInt("level", RangesKt.coerceIn(l, 0, 2)).apply();
    }

    public final double threshold(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return LEVELS[level(c)];
    }

    private final synchronized List<float[]> samples(Context c) {
        String raw = p(c).getString("samples", "");
        if (raw == null) {
            raw = "";
        }
        if (Intrinsics.areEqual(raw, cacheFor)) {
            return cache;
        }
        ArrayList out = new ArrayList();
        try {
            String str = raw;
            if (StringsKt.isBlank(str)) {
                str = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            }
            JSONArray arr = new JSONArray(str);
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONArray jSONArray = arr.getJSONArray(i);
                Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                out.add(toVec(jSONArray));
            }
        } catch (Exception e) {
        }
        cacheFor = raw;
        cache = out;
        centroid = out.isEmpty() ? null : mean(out);
        return out;
    }

    public final boolean enrolled(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return samples(c).size() >= 3;
    }

    public final boolean active(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return enabled(c) && enrolled(c);
    }

    public final synchronized void saveSamples(Context c, List<float[]> list) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(list, "list");
        JSONArray arr = new JSONArray();
        List<float[]> $this$forEach$iv = list;
        for (Object element$iv : $this$forEach$iv) {
            float[] v = (float[]) element$iv;
            JSONArray a = new JSONArray();
            int length = v.length;
            int i = 0;
            while (i < length) {
                float element$iv2 = v[i];
                a.put(element$iv2);
                i++;
                $this$forEach$iv = $this$forEach$iv;
            }
            arr.put(a);
            $this$forEach$iv = $this$forEach$iv;
        }
        p(c).edit().putString("samples", arr.toString()).putBoolean("on", true).apply();
        session.clear();
        lastOwnerAt = 0L;
        lastStrangerAt = 0L;
    }

    public final synchronized void clear(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        p(c).edit().remove("samples").apply();
        session.clear();
        lastOwnerAt = 0L;
        lastStrangerAt = 0L;
    }

    public final float[] parseSpk(JSONObject j) {
        Intrinsics.checkNotNullParameter(j, "j");
        JSONArray a = j.optJSONArray("spk");
        if (a == null) {
            return null;
        }
        return toVec(a);
    }

    private final float[] toVec(JSONArray a) {
        int length = a.length();
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = (float) a.optDouble(i, 0.0d);
        }
        return fArr;
    }

    private final float[] mean(List<float[]> l) {
        int n = l.get(0).length;
        float[] m = new float[n];
        for (float[] v : l) {
            for (int i = 0; i < n; i++) {
                m[i] = m[i] + (v[i] / l.size());
            }
        }
        return m;
    }

    public final double cosDist(float[] a, float[] b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.length == b.length) {
            if (!(a.length == 0)) {
                double d = 0.0d;
                double na = 0.0d;
                double nb = 0.0d;
                int length = a.length;
                for (int i = 0; i < length; i++) {
                    d += (double) (a[i] * b[i]);
                    na += (double) (a[i] * a[i]);
                    nb += (double) (b[i] * b[i]);
                }
                if (!(na == 0.0d)) {
                    if (!(nb == 0.0d)) {
                        return 1.0d - (d / (Math.sqrt(na) * Math.sqrt(nb)));
                    }
                }
                return 2.0d;
            }
        }
        return 2.0d;
    }

    private final synchronized double distance(Context c, float[] v) {
        List<float[]> listSamples = samples(c);
        if (listSamples.isEmpty()) {
            return 2.0d;
        }
        float[] it = centroid;
        double best = it != null ? INSTANCE.cosDist(v, it) : 2.0d;
        for (float[] x : listSamples) {
            best = Math.min(best, cosDist(v, x));
        }
        Iterator<float[]> it2 = session.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            float[] next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            float[] x2 = next;
            best = Math.min(best, cosDist(v, x2));
        }
        return best;
    }

    public final Verdict judge(Context c, float[] spk, int frames) {
        Verdict v;
        String str;
        Intrinsics.checkNotNullParameter(c, "c");
        if (spk == null || frames < 40) {
            lastNote = "Awaaz bahut chhoti thi (judge nahi hui)";
            return Verdict.TOO_SHORT;
        }
        double d = distance(c, spk);
        lastDistance = d;
        double t = threshold(c);
        if (d <= t) {
            v = Verdict.OWNER;
        } else {
            v = d <= 0.12d + t ? Verdict.GRAY : Verdict.STRANGER;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        Double dValueOf = Double.valueOf(d);
        Double dValueOf2 = Double.valueOf(t);
        switch (WhenMappings.$EnumSwitchMapping$0[v.ordinal()]) {
            case 1:
                str = "meri awaaz ✓";
                break;
            case 2:
                str = "pakki nahi";
                break;
            default:
                str = "dusri awaaz";
                break;
        }
        String str2 = String.format(locale, "Awaaz distance %.2f (limit %.2f) - %s", Arrays.copyOf(new Object[]{dValueOf, dValueOf2, str}, 3));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        lastNote = str2;
        return v;
    }

    private final synchronized void learnSession(float[] v) {
        if (session.size() < 12) {
            session.add(v);
        } else {
            session.remove(0);
            session.add(v);
        }
    }

    private final boolean ownerRecently(long now) {
        return now - lastOwnerAt < 60000 && lastStrangerAt <= lastOwnerAt;
    }

    public final boolean allowWake(Context c, float[] spk, int frames) {
        Intrinsics.checkNotNullParameter(c, "c");
        long now = System.currentTimeMillis();
        Verdict v = judge(c, spk, frames);
        double t = threshold(c);
        if (v == Verdict.OWNER) {
            lastOwnerAt = now;
            wakeOwnerAt = now;
            return true;
        }
        if (v == Verdict.STRANGER) {
            lastStrangerAt = now;
            return false;
        }
        if (v != Verdict.GRAY || lastDistance > WAKE_SOFT_BAND + t || lastStrangerAt > lastOwnerAt) {
            return ownerRecently(now);
        }
        return true;
    }

    public final boolean wakeVerified(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return !active(c) || System.currentTimeMillis() - wakeOwnerAt < 15000;
    }

    public final void markTyped() {
        lastOwnerAt = System.currentTimeMillis();
    }

    public final boolean allowTool(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (!active(c)) {
            return true;
        }
        if (VoskShared.INSTANCE.speakerReady(c)) {
            long end = System.currentTimeMillis() + ToolScheduler.DUPLICATE_WINDOW_MS;
            while (true) {
                if ((!gateBusy && !inUtterance) || System.currentTimeMillis() >= end) {
                    break;
                }
                try {
                    Thread.sleep(80L);
                } catch (InterruptedException e) {
                }
            }
            if (!gateBusy) {
                try {
                    Thread.sleep(120L);
                } catch (InterruptedException e2) {
                }
            }
        }
        long now = System.currentTimeMillis();
        if (lastStrangerAt <= lastOwnerAt || now - lastStrangerAt >= ConfirmationGate.TIMEOUT_MS) {
            return now - lastOwnerAt < ConfirmationGate.TIMEOUT_MS && lastStrangerAt <= lastOwnerAt;
        }
        return false;
    }

    public final void ensureModel(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (!active(c) || VoskShared.INSTANCE.speakerReady(c) || VoskShared.INSTANCE.getSpeakerBusy()) {
            return;
        }
        final Context app = c.getApplicationContext();
        try {
            new Thread(new Runnable() { // from class: com.candy.assistant.VoiceLock$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceLock.ensureModel$lambda$5(app);
                }
            }).start();
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensureModel$lambda$5(Context $app) {
        VoskShared voskShared = VoskShared.INSTANCE;
        Intrinsics.checkNotNull($app);
        voskShared.downloadSpeaker($app);
    }

    public final SegResult classifySegment(Context c, float[] spk, int frames, int speechMs) {
        Intrinsics.checkNotNullParameter(c, "c");
        long now = System.currentTimeMillis();
        double t = threshold(c);
        switch (WhenMappings.$EnumSwitchMapping$0[judge(c, spk, frames).ordinal()]) {
            case 1:
                lastOwnerAt = now;
                StrangerGuard.INSTANCE.onOwner(c);
                if (spk != null && lastDistance <= 0.85d * t) {
                    learnSession(spk);
                }
                return new SegResult(SpeakerState.OWNER_CONFIRMED, false, false, 6, null);
            case 2:
                if (spk != null && ownerFresh(now) && session.size() < 3 && lastDistance <= CLEAR_STRANGER_MARGIN + t) {
                    learnSession(spk);
                }
                return new SegResult(SpeakerState.UNCERTAIN_SPEAKER, false, lastStrangerAt <= lastOwnerAt || now - lastStrangerAt > 20000, 2, null);
            case 3:
                lastStrangerAt = now;
                if (frames >= 60 && lastDistance > 0.12d + t + CLEAR_STRANGER_MARGIN) {
                    StrangerGuard.INSTANCE.onStranger(c);
                }
                return new SegResult(SpeakerState.UNKNOWN_SPEAKER, false, false, 6, null);
            case 4:
                return (speechMs > SHORT_REPLY_MS || !ownerFresh(now)) ? new SegResult(SpeakerState.UNCERTAIN_SPEAKER, false, false, 6, null) : new SegResult(SpeakerState.OWNER_CONFIRMED, true, false, 4, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final boolean ownerFresh(long now) {
        return now - lastOwnerAt < 20000 && lastStrangerAt <= lastOwnerAt;
    }

    public final void feed(Context c, byte[] buf, int n) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (n <= 0 || !active(c) || !VoskShared.INSTANCE.speakerReady(c)) {
            return;
        }
        ArrayBlockingQueue<byte[]> arrayBlockingQueue = queue;
        byte[] bArrCopyOf = Arrays.copyOf(buf, n);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        if (!arrayBlockingQueue.offer(bArrCopyOf)) {
            queue.poll();
            ArrayBlockingQueue<byte[]> arrayBlockingQueue2 = queue;
            byte[] bArrCopyOf2 = Arrays.copyOf(buf, n);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
            arrayBlockingQueue2.offer(bArrCopyOf2);
        }
        if (!workerRunning) {
            workerRunning = true;
            final Context app = c.getApplicationContext();
            try {
                new Thread(new Runnable() { // from class: com.candy.assistant.VoiceLock$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        VoiceLock.feed$lambda$6(app);
                    }
                }).start();
            } catch (Throwable th) {
                workerRunning = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void feed$lambda$6(Context $app) {
        VoiceLock voiceLock = INSTANCE;
        Intrinsics.checkNotNull($app);
        voiceLock.runGuard($app);
    }

    public final void sessionStarted() {
        queue.clear();
        inUtterance = false;
    }

    private final void runGuard(Context app) {
        String partial;
        Recognizer rec = null;
        try {
            rec = new Recognizer(VoskShared.INSTANCE.model(app), 16000.0f);
            rec.setSpeakerModel(VoskShared.INSTANCE.speaker(app));
            long lastData = System.currentTimeMillis();
            while (true) {
                byte[] b = queue.poll(500L, TimeUnit.MILLISECONDS);
                if (b != null) {
                    lastData = System.currentTimeMillis();
                    if (rec.acceptWaveForm(b, b.length)) {
                        inUtterance = false;
                        JSONObject j = new JSONObject(rec.getResult());
                        lastFinalAt = System.currentTimeMillis();
                        float[] spk = parseSpk(j);
                        if (spk != null) {
                            onSessionSentence(app, spk, j.optInt("spk_frames", 0));
                        }
                    } else {
                        try {
                            partial = new JSONObject(rec.getPartialResult()).optString("partial");
                        } catch (Exception e) {
                            partial = "";
                        }
                        Intrinsics.checkNotNull(partial);
                        inUtterance = !StringsKt.isBlank(partial);
                    }
                } else if (System.currentTimeMillis() - lastData > 20000 || !active(app)) {
                    break;
                }
            }
            inUtterance = false;
            try {
                rec.close();
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
            try {
                lastNote = "Voice check chalu nahi ho paya";
            } finally {
                inUtterance = false;
                if (rec != null) {
                    try {
                        rec.close();
                    } catch (Throwable th3) {
                    }
                }
                queue.clear();
                workerRunning = false;
            }
        }
    }

    private final void onSessionSentence(Context app, float[] spk, int frames) {
        classifySegment(app, spk, frames, frames * 10);
    }

    public final String enrol(Context c, int count, Function2<? super Integer, ? super String, Unit> say) {
        float[] spk;
        float[] spk2;
        say = say;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(say, "say");
        Context app = c.getApplicationContext();
        Iterable got = new ArrayList();
        AudioRecord rec = null;
        Recognizer r = null;
        try {
            VoskShared voskShared = VoskShared.INSTANCE;
            Intrinsics.checkNotNull(app);
            r = new Recognizer(voskShared.model(app), 16000.0f);
            r.setSpeakerModel(VoskShared.INSTANCE.speaker(app));
            int min = AudioRecord.getMinBufferSize(16000, 16, 2);
            rec = new AudioRecord(6, 16000, 16, 2, Math.max(min, 6400) * 2);
            if (rec.getState() != 1) {
                try {
                    rec.stop();
                } catch (Exception e) {
                }
                try {
                    rec.release();
                } catch (Exception e2) {
                }
                try {
                    r.close();
                } catch (Throwable th) {
                }
                return "Mic nahi khula (koi aur app mic use kar raha hai?)";
            }
            rec.startRecording();
            byte[] buf = new byte[3200];
            AudioAgc agc = new AudioAgc();
            int fails = 0;
            int idx = 0;
            while (idx < count) {
                try {
                    say.invoke(Integer.valueOf(idx + 1), fails == 0 ? "Ab bolo: \"Hey Candy, aaj mausam kaisa hai\" (3-4 second, normal awaaz me)" : "Thoda lamba aur saaf bolo (3-4 second)");
                    r.reset();
                    long end = System.currentTimeMillis() + 9000;
                    float[] spk3 = null;
                    int frames = 0;
                    while (true) {
                        if (System.currentTimeMillis() >= end) {
                            spk = spk3;
                            break;
                        }
                        spk3 = spk3;
                        int n = rec.read(buf, 0, buf.length);
                        if (n > 0) {
                            agc.process(buf, n);
                            if (r.acceptWaveForm(buf, n)) {
                                JSONObject j = new JSONObject(r.getResult());
                                float[] spk4 = parseSpk(j);
                                spk = spk4;
                                frames = j.optInt("spk_frames", 0);
                                break;
                            }
                        }
                    }
                    if (spk == null) {
                        try {
                            JSONObject j2 = new JSONObject(r.getFinalResult());
                            spk = parseSpk(j2);
                            frames = j2.optInt("spk_frames", 0);
                        } catch (Exception e3) {
                        }
                        spk2 = spk;
                    } else {
                        spk2 = spk;
                    }
                    if (spk2 == null || frames < 60) {
                        fails++;
                        if (fails >= 4) {
                            try {
                                rec.stop();
                            } catch (Exception e4) {
                            }
                            try {
                                rec.release();
                            } catch (Exception e5) {
                            }
                            try {
                                r.close();
                            } catch (Throwable th2) {
                            }
                            return "Awaaz theek se record nahi hui. Shaant jagah par mic ke paas bolkar dobara koshish karo.";
                        }
                    } else {
                        ((Collection) got).add(spk2);
                        idx++;
                        fails = 0;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            try {
                rec.stop();
            } catch (Exception e6) {
            }
            try {
                rec.release();
            } catch (Exception e7) {
            }
            try {
                r.close();
            } catch (Throwable th4) {
            }
            List keep = (List) got;
            float[] m = mean((List) got);
            Iterable $this$filter$iv = got;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                List keep2 = keep;
                float[] it = (float[]) element$iv$iv;
                if (INSTANCE.cosDist(it, m) <= 0.5d) {
                    destination$iv$iv.add(element$iv$iv);
                }
                keep = keep2;
            }
            List keep3 = keep;
            List close = (List) destination$iv$iv;
            List keep4 = close.size() >= 4 ? close : keep3;
            if (keep4.size() < 4) {
                return "Samples ek jaise nahi aaye. Shaant jagah par, ek hi awaaz me dobara record karo.";
            }
            saveSamples(app, keep4);
            return null;
        } catch (Throwable th5) {
            th = th5;
        }
        Throwable e8 = th;
        try {
            String message = e8.getMessage();
            if (message == null) {
                message = e8.getClass().getSimpleName();
            }
            Intrinsics.checkNotNull(message);
            return "Record fail: " + StringsKt.take(message, 60);
        } finally {
            if (rec != null) {
                try {
                    rec.stop();
                } catch (Exception e9) {
                }
            }
            if (rec != null) {
                try {
                    rec.release();
                } catch (Exception e10) {
                }
            }
            if (r != null) {
                try {
                    r.close();
                } catch (Throwable th6) {
                }
            }
        }
    }
}
