package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CandyBackup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J%\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0016J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000eH\u0002J\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J \u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001f2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010 \u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u0014J\u001a\u0010$\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0012\u0010'\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0002J\u0016\u0010)\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010*\u001a\u00020!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/candy/assistant/CandyBackup;", "", "<init>", "()V", "FORMAT", "", "MAX_BYTES", "", "FULL", "", "FILTERED", "BLOCK", "Lkotlin/text/Regex;", "blocked", "", "k", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "n", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;", "dump", "Lorg/json/JSONObject;", "name", "filter", "build", "countItems", "s", "counts", "Lkotlin/Triple;", "toBytes", "", "shareCopy", "Ljava/io/File;", "mergeList", "current", "incoming", "idOf", "o", "restore", "bytes", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyBackup {
    private static final String FILTERED = "mira_settings";
    private static final String FORMAT = "candy-backup-v1";
    private static final int MAX_BYTES = 5242880;
    public static final CandyBackup INSTANCE = new CandyBackup();
    private static final List<String> FULL = CollectionsKt.listOf((Object[]) new String[]{"candy_memory", "candy_heart", "candy_convo", "mira_places", "mira_contact_rules"});
    private static final Regex BLOCK = new Regex("key|licen[cs]e|token|secret|pin|pass|voice_?print|vp_|enc|cipher|sig|trial|minutes|plan|subscri|auth|lock|stranger|owner_voice|guard", RegexOption.IGNORE_CASE);

    private CandyBackup() {
    }

    private final boolean blocked(String k) {
        return BLOCK.containsMatchIn(k);
    }

    private final SharedPreferences prefs(Context c, String n) {
        return c.getApplicationContext().getSharedPreferences(n, 0);
    }

    private final JSONObject dump(Context c, String name, boolean filter) throws JSONException {
        JSONObject o = new JSONObject();
        Map<String, ?> all = prefs(c, name).getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String k = entry.getKey();
            Object v = entry.getValue();
            if (filter) {
                Intrinsics.checkNotNull(k);
                if (!blocked(k)) {
                }
            }
            if (v instanceof String) {
                o.put(k, new JSONObject().put("t", "s").put("v", v));
            } else if (v instanceof Boolean) {
                o.put(k, new JSONObject().put("t", "b").put("v", ((Boolean) v).booleanValue()));
            } else if (v instanceof Integer) {
                o.put(k, new JSONObject().put("t", "i").put("v", ((Number) v).intValue()));
            } else if (v instanceof Long) {
                o.put(k, new JSONObject().put("t", "l").put("v", ((Number) v).longValue()));
            } else if (v instanceof Float) {
                o.put(k, new JSONObject().put("t", "f").put("v", ((Number) v).floatValue()));
            } else {
                Unit unit = Unit.INSTANCE;
            }
        }
        return o;
    }

    public final JSONObject build(Context c) throws JSONException {
        Intrinsics.checkNotNullParameter(c, "c");
        JSONObject stores = new JSONObject();
        for (String n : FULL) {
            stores.put(n, dump(c, n, false));
        }
        stores.put(FILTERED, dump(c, FILTERED, true));
        JSONObject jSONObjectPut = new JSONObject().put("format", FORMAT).put("created", System.currentTimeMillis()).put("stores", stores);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final int countItems(String s) {
        String t = StringsKt.trim((CharSequence) s).toString();
        int count$iv = 0;
        if (t.length() == 0) {
            return 0;
        }
        if (StringsKt.startsWith$default(t, "[", false, 2, (Object) null)) {
            try {
                return new JSONArray(t).length();
            } catch (Exception e) {
                return 0;
            }
        }
        Iterable $this$count$iv = StringsKt.split$default((CharSequence) t, new char[]{'|', ',', '\n'}, false, 0, 6, (Object) null);
        if (!($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                String it = (String) element$iv;
                if (!StringsKt.isBlank(it) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return count$iv;
    }

    public final Triple<Integer, Integer, Integer> counts(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        int mem = 0;
        Map<String, ?> all = prefs(c, "candy_memory").getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (it.hasNext()) {
            Object v = it.next().getValue();
            if (v instanceof String) {
                mem += countItems((String) v);
            }
        }
        String string = prefs(c, "candy_convo").getString("turns", "");
        int convo = countItems(string != null ? string : "");
        int fav = 0;
        Map<String, ?> all2 = prefs(c, "mira_places").getAll();
        Intrinsics.checkNotNullExpressionValue(all2, "getAll(...)");
        Iterator<Map.Entry<String, ?>> it2 = all2.entrySet().iterator();
        while (it2.hasNext()) {
            Object v2 = it2.next().getValue();
            if ((v2 instanceof String) && StringsKt.contains$default((CharSequence) v2, (CharSequence) "|", false, 2, (Object) null)) {
                fav += countItems((String) v2);
            }
        }
        Map<String, ?> all3 = prefs(c, "mira_contact_rules").getAll();
        Intrinsics.checkNotNullExpressionValue(all3, "getAll(...)");
        for (Map.Entry<String, ?> entry : all3.entrySet()) {
            String k = entry.getKey();
            Object v3 = entry.getValue();
            if (v3 instanceof String) {
                Intrinsics.checkNotNull(k);
                if (StringsKt.contains((CharSequence) k, (CharSequence) "vip", true)) {
                    fav += countItems((String) v3);
                }
            }
        }
        return new Triple<>(Integer.valueOf(mem), Integer.valueOf(convo), Integer.valueOf(fav));
    }

    public final byte[] toBytes(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        String string = build(c).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public final File shareCopy(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        File it = new File(c.getApplicationContext().getFilesDir(), "brain/share");
        it.mkdirs();
        File f = new File(it, "candy-backup.candybackup");
        FilesKt.writeBytes(f, toBytes(c));
        return f;
    }

    private final String mergeList(String current, String incoming) {
        String a = current != null ? StringsKt.trim((CharSequence) current).toString() : null;
        if (a == null) {
            a = "";
        }
        String b = StringsKt.trim((CharSequence) incoming).toString();
        if (!StringsKt.startsWith$default(a, "[", false, 2, (Object) null) || !StringsKt.startsWith$default(b, "[", false, 2, (Object) null)) {
            return incoming;
        }
        try {
            JSONArray have = new JSONArray(a);
            JSONArray add = new JSONArray(b);
            HashSet seen = new HashSet();
            int length = have.length();
            for (int i = 0; i < length; i++) {
                seen.add(idOf(have.opt(i)));
            }
            JSONArray out = new JSONArray();
            int length2 = have.length();
            for (int i2 = 0; i2 < length2; i2++) {
                out.put(have.get(i2));
            }
            int length3 = add.length();
            for (int i3 = 0; i3 < length3; i3++) {
                if (seen.add(idOf(add.opt(i3)))) {
                    out.put(add.get(i3));
                }
            }
            int i4 = out.length();
            Iterable $this$map$iv = RangesKt.until(0, i4);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                destination$iv$iv.add(out.get(item$iv$iv));
                have = have;
            }
            Iterable $this$sortedBy$iv = (List) destination$iv$iv;
            List list = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.candy.assistant.CandyBackup$mergeList$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    JSONObject jSONObject = t instanceof JSONObject ? (JSONObject) t : null;
                    Object it2 = Long.valueOf(jSONObject != null ? jSONObject.optLong("ts") : 0L);
                    Long l = (Comparable) it2;
                    JSONObject jSONObject2 = t2 instanceof JSONObject ? (JSONObject) t2 : null;
                    Object it3 = Long.valueOf(jSONObject2 != null ? jSONObject2.optLong("ts") : 0L);
                    return ComparisonsKt.compareValues(l, (Comparable) it3);
                }
            });
            JSONArray res = new JSONArray();
            for (Object x : list) {
                res.put(x);
            }
            return res.toString();
        } catch (Throwable th) {
            return incoming;
        }
    }

    private final String idOf(Object o) {
        if (!(o instanceof JSONObject)) {
            return String.valueOf(o);
        }
        for (String k : CollectionsKt.listOf((Object[]) new String[]{"text", "name", "what"})) {
            if (((JSONObject) o).has(k)) {
                String strOptString = ((JSONObject) o).optString(k);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String lowerCase = strOptString.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                return k + ":" + StringsKt.trim((CharSequence) lowerCase).toString();
            }
        }
        String string = ((JSONObject) o).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009d A[Catch: all -> 0x0143, TryCatch #0 {all -> 0x0143, blocks: (B:12:0x0023, B:15:0x003e, B:18:0x0047, B:19:0x0054, B:21:0x005a, B:24:0x0067, B:25:0x0073, B:27:0x0079, B:29:0x0085, B:33:0x0093, B:36:0x009d, B:38:0x00a5, B:43:0x00b2, B:46:0x00bb, B:63:0x0121, B:47:0x00d5, B:50:0x00e0, B:51:0x00e8, B:54:0x00f3, B:55:0x00fb, B:58:0x0106, B:59:0x010f, B:62:0x011a, B:67:0x0135), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5 A[Catch: all -> 0x0143, TRY_LEAVE, TryCatch #0 {all -> 0x0143, blocks: (B:12:0x0023, B:15:0x003e, B:18:0x0047, B:19:0x0054, B:21:0x005a, B:24:0x0067, B:25:0x0073, B:27:0x0079, B:29:0x0085, B:33:0x0093, B:36:0x009d, B:38:0x00a5, B:43:0x00b2, B:46:0x00bb, B:63:0x0121, B:47:0x00d5, B:50:0x00e0, B:51:0x00e8, B:54:0x00f3, B:55:0x00fb, B:58:0x0106, B:59:0x010f, B:62:0x011a, B:67:0x0135), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5 A[Catch: all -> 0x0143, TryCatch #0 {all -> 0x0143, blocks: (B:12:0x0023, B:15:0x003e, B:18:0x0047, B:19:0x0054, B:21:0x005a, B:24:0x0067, B:25:0x0073, B:27:0x0079, B:29:0x0085, B:33:0x0093, B:36:0x009d, B:38:0x00a5, B:43:0x00b2, B:46:0x00bb, B:63:0x0121, B:47:0x00d5, B:50:0x00e0, B:51:0x00e8, B:54:0x00f3, B:55:0x00fb, B:58:0x0106, B:59:0x010f, B:62:0x011a, B:67:0x0135), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8 A[Catch: all -> 0x0143, TryCatch #0 {all -> 0x0143, blocks: (B:12:0x0023, B:15:0x003e, B:18:0x0047, B:19:0x0054, B:21:0x005a, B:24:0x0067, B:25:0x0073, B:27:0x0079, B:29:0x0085, B:33:0x0093, B:36:0x009d, B:38:0x00a5, B:43:0x00b2, B:46:0x00bb, B:63:0x0121, B:47:0x00d5, B:50:0x00e0, B:51:0x00e8, B:54:0x00f3, B:55:0x00fb, B:58:0x0106, B:59:0x010f, B:62:0x011a, B:67:0x0135), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb A[Catch: all -> 0x0143, TryCatch #0 {all -> 0x0143, blocks: (B:12:0x0023, B:15:0x003e, B:18:0x0047, B:19:0x0054, B:21:0x005a, B:24:0x0067, B:25:0x0073, B:27:0x0079, B:29:0x0085, B:33:0x0093, B:36:0x009d, B:38:0x00a5, B:43:0x00b2, B:46:0x00bb, B:63:0x0121, B:47:0x00d5, B:50:0x00e0, B:51:0x00e8, B:54:0x00f3, B:55:0x00fb, B:58:0x0106, B:59:0x010f, B:62:0x011a, B:67:0x0135), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x010f A[Catch: all -> 0x0143, TryCatch #0 {all -> 0x0143, blocks: (B:12:0x0023, B:15:0x003e, B:18:0x0047, B:19:0x0054, B:21:0x005a, B:24:0x0067, B:25:0x0073, B:27:0x0079, B:29:0x0085, B:33:0x0093, B:36:0x009d, B:38:0x00a5, B:43:0x00b2, B:46:0x00bb, B:63:0x0121, B:47:0x00d5, B:50:0x00e0, B:51:0x00e8, B:54:0x00f3, B:55:0x00fb, B:58:0x0106, B:59:0x010f, B:62:0x011a, B:67:0x0135), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:40:0x00ab. Please report as an issue. */
    public final int restore(Context c, byte[] bytes) {
        JSONObject stores;
        JSONObject e;
        String str;
        String strOptString;
        this = this;
        String str2 = FILTERED;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if ((bytes.length == 0) || bytes.length > MAX_BYTES) {
            return -1;
        }
        try {
            JSONObject root = new JSONObject(new String(bytes, Charsets.UTF_8));
            if (!Intrinsics.areEqual(root.optString("format"), FORMAT) || (stores = root.optJSONObject("stores")) == null) {
                return -1;
            }
            int n = 0;
            for (String name : CollectionsKt.plus((Collection<? extends String>) FULL, FILTERED)) {
                JSONObject o = stores.optJSONObject(name);
                if (o != null) {
                    SharedPreferences.Editor ed = this.prefs(c, name).edit();
                    Iterator<String> itKeys = o.keys();
                    while (itKeys.hasNext()) {
                        String k = itKeys.next();
                        if (Intrinsics.areEqual(name, str2)) {
                            Intrinsics.checkNotNull(k);
                            if (this.blocked(k)) {
                                str = str2;
                            } else {
                                e = o.optJSONObject(k);
                                if (e == null) {
                                    str = str2;
                                } else {
                                    strOptString = e.optString("t");
                                    if (strOptString != null) {
                                        switch (strOptString.hashCode()) {
                                            case 98:
                                                str = str2;
                                                if (!strOptString.equals("b")) {
                                                    ed.putBoolean(k, e.optBoolean("v"));
                                                    n++;
                                                    str2 = str;
                                                }
                                                break;
                                            case 102:
                                                str = str2;
                                                if (!strOptString.equals("f")) {
                                                    ed.putFloat(k, (float) e.optDouble("v"));
                                                    n++;
                                                    str2 = str;
                                                }
                                                break;
                                            case 105:
                                                str = str2;
                                                if (!strOptString.equals("i")) {
                                                    ed.putInt(k, e.optInt("v"));
                                                    n++;
                                                    str2 = str;
                                                }
                                                break;
                                            case 108:
                                                str = str2;
                                                if (!strOptString.equals("l")) {
                                                    ed.putLong(k, e.optLong("v"));
                                                    n++;
                                                    str2 = str;
                                                }
                                                break;
                                            case 115:
                                                str = str2;
                                                if (!strOptString.equals("s")) {
                                                    String string = this.prefs(c, name).getString(k, null);
                                                    String strOptString2 = e.optString("v");
                                                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                                    ed.putString(k, this.mergeList(string, strOptString2));
                                                    n++;
                                                    str2 = str;
                                                }
                                                break;
                                            default:
                                                break;
                                        }
                                    }
                                    str = str2;
                                }
                            }
                            str2 = str;
                        } else {
                            e = o.optJSONObject(k);
                            if (e == null) {
                                str = str2;
                            } else {
                                strOptString = e.optString("t");
                                if (strOptString != null) {
                                    switch (strOptString.hashCode()) {
                                        case 98:
                                            str = str2;
                                            if (!strOptString.equals("b")) {
                                                ed.putBoolean(k, e.optBoolean("v"));
                                                n++;
                                                str2 = str;
                                            }
                                            break;
                                        case 102:
                                            str = str2;
                                            if (!strOptString.equals("f")) {
                                                ed.putFloat(k, (float) e.optDouble("v"));
                                                n++;
                                                str2 = str;
                                            }
                                            break;
                                        case 105:
                                            str = str2;
                                            if (!strOptString.equals("i")) {
                                                ed.putInt(k, e.optInt("v"));
                                                n++;
                                                str2 = str;
                                            }
                                            break;
                                        case 108:
                                            str = str2;
                                            if (!strOptString.equals("l")) {
                                                ed.putLong(k, e.optLong("v"));
                                                n++;
                                                str2 = str;
                                            }
                                            break;
                                        case 115:
                                            str = str2;
                                            if (!strOptString.equals("s")) {
                                                String string2 = this.prefs(c, name).getString(k, null);
                                                String strOptString3 = e.optString("v");
                                                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                                ed.putString(k, this.mergeList(string2, strOptString3));
                                                n++;
                                                str2 = str;
                                            }
                                            break;
                                        default:
                                            break;
                                    }
                                }
                                str = str2;
                            }
                            str2 = str;
                        }
                    }
                    String str3 = str2;
                    ed.apply();
                    this = this;
                    str2 = str3;
                }
            }
            return n;
        } catch (Throwable th) {
            return -1;
        }
    }
}
