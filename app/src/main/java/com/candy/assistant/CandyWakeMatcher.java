package com.candy.assistant;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CandyVoskWake.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rJ\u001a\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/candy/assistant/CandyWakeMatcher;", "", "<init>", "()V", "CANDY", "Lkotlin/text/Regex;", "FILLERS", "", "", "match", "", "heard", "words", "Lorg/json/JSONArray;", "explain", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyWakeMatcher {
    public static final CandyWakeMatcher INSTANCE = new CandyWakeMatcher();
    private static final Regex CANDY = new Regex("(?<![\\p{L}])(candy|kandy|candi|kandi|kendi|candie|kaindi|candee|kandee|kenddy|cundy|कैंडी|केंडी|कैन्डी|कैंडि)(?![\\p{L}])", RegexOption.IGNORE_CASE);
    private static final Set<String> FILLERS = SetsKt.setOf((Object[]) new String[]{"hey", "hay", "hi", "hello", "helo", "hlo", "hallo", "ok", "okay", "oye", "sun", "suno", "sunno", "he", "हे", "हाय", "हेलो", "हैलो", "ओके", "सुनो", "सुन"});

    private CandyWakeMatcher() {
    }

    public static /* synthetic */ boolean match$default(CandyWakeMatcher candyWakeMatcher, String str, JSONArray jSONArray, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONArray = null;
        }
        return candyWakeMatcher.match(str, jSONArray);
    }

    public final boolean match(String heard, JSONArray words) {
        Intrinsics.checkNotNullParameter(heard, "heard");
        return Intrinsics.areEqual(explain(heard, words), "ok");
    }

    public static /* synthetic */ String explain$default(CandyWakeMatcher candyWakeMatcher, String str, JSONArray jSONArray, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONArray = null;
        }
        return candyWakeMatcher.explain(str, jSONArray);
    }

    public final String explain(String heard, JSONArray words) {
        Intrinsics.checkNotNullParameter(heard, "heard");
        Iterable $this$filter$iv = new Regex("[\\s,.!?;:\\-]+").split(StringsKt.trim((CharSequence) heard).toString(), 0);
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List toks = (List) destination$iv$iv;
        if (toks.size() < 2) {
            return "1 shabd";
        }
        if (toks.size() > 8) {
            return "lamba vaakya";
        }
        int i = 0;
        while (i < toks.size() && i < 2) {
            Set<String> set = FILLERS;
            String lowerCase = ((String) toks.get(i)).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!set.contains(lowerCase)) {
                break;
            }
            i++;
        }
        if (i == 0) {
            return "hey/hello nahi";
        }
        if (i >= toks.size()) {
            return "candy nahi";
        }
        String tok = (String) toks.get(i);
        if (!CANDY.matches(tok)) {
            return "candy nahi";
        }
        if (words != null && words.length() > 0) {
            int length = words.length();
            for (int k = 0; k < length; k++) {
                JSONObject w = words.optJSONObject(k);
                if (w != null && StringsKt.equals(w.optString("word"), tok, true)) {
                    double dur = w.optDouble("end", 0.0d) - w.optDouble("start", 0.0d);
                    if (dur < 0.04d || dur > 2.5d) {
                        return "awaaz ajeeb";
                    }
                    return "ok";
                }
            }
            return "ok";
        }
        return "ok";
    }
}
