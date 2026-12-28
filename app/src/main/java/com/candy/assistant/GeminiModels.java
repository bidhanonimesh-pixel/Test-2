package com.candy.assistant;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeminiModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0011\u001a\u00020\bJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0011\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/candy/assistant/GeminiModels;", "", "<init>", "()V", "http", "Lokhttp3/OkHttpClient;", "cache", "", "", "cacheAt", "", "goodCoding", "getGoodCoding", "()Ljava/lang/String;", "setGoodCoding", "(Ljava/lang/String;)V", "discover", "key", "codingCandidates", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class GeminiModels {
    private static volatile long cacheAt;
    private static volatile String goodCoding;
    public static final GeminiModels INSTANCE = new GeminiModels();
    private static final OkHttpClient http = new OkHttpClient.Builder().callTimeout(15, TimeUnit.SECONDS).build();
    private static volatile List<String> cache = CollectionsKt.emptyList();

    private GeminiModels() {
    }

    public final String getGoodCoding() {
        return goodCoding;
    }

    public final void setGoodCoding(String str) {
        goodCoding = str;
    }

    public final List<String> discover(String key) {
        Throwable th;
        Response r;
        Request req;
        Intrinsics.checkNotNullParameter(key, "key");
        long now = System.currentTimeMillis();
        if (!cache.isEmpty() && now - cacheAt < 21600000) {
            return cache;
        }
        try {
            Request req2 = new Request.Builder().url("https://generativelanguage.googleapis.com/v1beta/models?pageSize=200").header("x-goog-api-key", key).get().build();
            Response responseExecute = http.newCall(req2).execute();
            try {
                Response r2 = responseExecute;
                try {
                    if (!r2.isSuccessful()) {
                        List<String> listEmptyList = CollectionsKt.emptyList();
                        CloseableKt.closeFinally(responseExecute, null);
                        return listEmptyList;
                    }
                    ResponseBody responseBodyBody = r2.body();
                    String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                    if (strString == null) {
                        strString = "";
                    }
                    JSONArray arr = new JSONObject(strString).optJSONArray("models");
                    if (arr == null) {
                        List<String> listEmptyList2 = CollectionsKt.emptyList();
                        CloseableKt.closeFinally(responseExecute, null);
                        return listEmptyList2;
                    }
                    ArrayList out = new ArrayList();
                    int i = 0;
                    int length = arr.length();
                    while (i < length) {
                        JSONObject m = arr.optJSONObject(i);
                        if (m == null) {
                            r = r2;
                            req = req2;
                        } else {
                            String strOptString = m.optString("name");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            String name = StringsKt.removePrefix(strOptString, (CharSequence) "models/");
                            JSONArray methods = m.optJSONArray("supportedGenerationMethods");
                            if (methods == null) {
                                r = r2;
                                req = req2;
                            } else {
                                boolean ok = false;
                                int length2 = methods.length();
                                r = r2;
                                int j = 0;
                                while (j < length2) {
                                    Request req3 = req2;
                                    if (Intrinsics.areEqual(methods.optString(j), "generateContent")) {
                                        ok = true;
                                    }
                                    j++;
                                    req2 = req3;
                                }
                                req = req2;
                                if (ok && StringsKt.startsWith(name, "gemini", true) && !new Regex("(?i)live|tts|image|audio|embed|robotics|computer|learnlm|gemma").containsMatchIn(name)) {
                                    out.add(name);
                                }
                            }
                        }
                        try {
                            i++;
                            r2 = r;
                            req2 = req;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    final Comparator comparator = new Comparator() { // from class: com.candy.assistant.GeminiModels$discover$lambda$2$$inlined$compareBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(Object t, Object t2) {
                            String it = (String) t;
                            Integer num = (!StringsKt.contains((CharSequence) it, (CharSequence) "flash", true) || StringsKt.contains((CharSequence) it, (CharSequence) "lite", true)) ? (Comparable) 1 : (Comparable) 0;
                            String it2 = (String) t2;
                            return ComparisonsKt.compareValues(num, (!StringsKt.contains((CharSequence) it2, (CharSequence) "flash", true) || StringsKt.contains((CharSequence) it2, (CharSequence) "lite", true)) ? (Comparable) 1 : (Comparable) 0);
                        }
                    };
                    CollectionsKt.sortWith(out, new Comparator() { // from class: com.candy.assistant.GeminiModels$discover$lambda$2$$inlined$thenByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(Object t, Object t2) {
                            int previousCompare = comparator.compare(t, t2);
                            if (previousCompare != 0) {
                                return previousCompare;
                            }
                            String it = (String) t2;
                            String it2 = (String) t;
                            return ComparisonsKt.compareValues(it, it2);
                        }
                    });
                    cache = out;
                    cacheAt = now;
                    CloseableKt.closeFinally(responseExecute, null);
                    return out;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            try {
                throw th;
            } catch (Throwable th5) {
                CloseableKt.closeFinally(responseExecute, th);
                throw th5;
            }
        } catch (Exception e) {
            return CollectionsKt.emptyList();
        }
    }

    public final List<String> codingCandidates(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return CollectionsKt.take(CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{goodCoding, ApiConfig.CODING_MODEL, "gemini-4-hydrogen", ApiConfig.TEXT_LITE_MODEL}), (Iterable) CollectionsKt.take(discover(key), 6)), (Iterable) CollectionsKt.listOf(new String[]{"gemini-flash-latest", "gemini-2.5-flash"}))), 9);
    }
}
