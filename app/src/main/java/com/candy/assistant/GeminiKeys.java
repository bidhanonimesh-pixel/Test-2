package com.candy.assistant;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GeminiModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0006J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\u0006\u0010\u0014\u001a\u00020\u0015J&\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/candy/assistant/GeminiKeys;", "", "<init>", "()V", "parse", "", "", "raw", "all", "ctx", "Landroid/content/Context;", "blocked", "Ljava/util/concurrent/ConcurrentHashMap;", "", "now", "kid", "key", "isBlocked", "", "model", "clearBlocks", "", "noteError", "code", "", "msg", "short", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class GeminiKeys {
    public static final GeminiKeys INSTANCE = new GeminiKeys();
    private static final ConcurrentHashMap<String, Long> blocked = new ConcurrentHashMap<>();

    private GeminiKeys() {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8 A[SYNTHETIC] */
    public final List<String> parse(String raw) {
        boolean z;
        boolean z2;
        Iterable $this$map$iv;
        boolean z3;
        Intrinsics.checkNotNullParameter(raw, "raw");
        int i = 0;
        Iterable $this$map$iv2 = new Regex("[,;|\\r\\n]+").split(raw, 0);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv : $this$map$iv2) {
            CharSequence t = (String) item$iv$iv;
            CharSequence $this$filterNotTo$iv$iv = t;
            StringBuilder destination$iv$iv2 = new StringBuilder();
            while (i < $this$filterNotTo$iv$iv.length()) {
                char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
                if (CharsKt.isWhitespace(element$iv$iv)) {
                    $this$map$iv = $this$map$iv2;
                } else {
                    $this$map$iv = $this$map$iv2;
                    if (element$iv$iv != '\"' && element$iv$iv != '\'' && element$iv$iv != '`') {
                        z3 = false;
                    }
                    if (!z3) {
                        destination$iv$iv2.append(element$iv$iv);
                    }
                    i++;
                    $this$map$iv2 = $this$map$iv;
                }
                z3 = true;
                if (!z3) {
                    destination$iv$iv2.append(element$iv$iv);
                }
                i++;
                $this$map$iv2 = $this$map$iv;
            }
            Iterable $this$map$iv3 = $this$map$iv2;
            String it = ((StringBuilder) destination$iv$iv2).toString();
            Intrinsics.checkNotNullExpressionValue(it, "toString(...)");
            if (StringsKt.startsWith(it, "key=", true)) {
                String strSubstring = it.substring(4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                it = strSubstring;
            }
            destination$iv$iv.add(it);
            $this$map$iv2 = $this$map$iv3;
            i = 0;
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv) {
            String it2 = (String) element$iv$iv2;
            if (it2.length() >= 20) {
                z = false;
                if (!KtCompat.startsWith$default(it2, "PASTE_", false, 2, (Object) null)) {
                    z2 = true;
                }
                if (z2) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            } else {
                z = false;
            }
            z2 = z;
            if (z2) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        return CollectionsKt.distinct((List) destination$iv$iv3);
    }

    public final List<String> all(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String saved = ctx.getApplicationContext().getSharedPreferences("mira_settings", 0).getString("gemini_api_key", "");
        if (saved == null) {
            saved = "";
        }
        List<String> list = parse(saved);
        return !list.isEmpty() ? list : parse("");
    }

    private final long now() {
        return System.currentTimeMillis();
    }

    private final String kid(String key) {
        return StringsKt.takeLast(key, 8);
    }

    public final boolean isBlocked(String key, String model) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(model, "model");
        long t = now();
        Long l = blocked.get(kid(key) + "|" + model);
        if (t >= (l != null ? l.longValue() : 0L)) {
            Long l2 = blocked.get(kid(key) + "|*");
            if (t >= (l2 != null ? l2.longValue() : 0L)) {
                Long l3 = blocked.get("*|" + model);
                if (t >= (l3 != null ? l3.longValue() : 0L)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void clearBlocks() {
        blocked.clear();
    }

    public final void noteError(String key, String model, int code, String msg) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(msg, "msg");
        long t = now();
        if (code != 429) {
            if (code == 401 || code == 403 || StringsKt.contains((CharSequence) msg, (CharSequence) "api key", true)) {
                blocked.put(kid(key) + "|*", Long.valueOf(600000 + t));
                return;
            } else {
                if (code == 404 || (code == 400 && new Regex("(?i)model|not found|not supported").containsMatchIn(msg))) {
                    blocked.put("*|" + model, Long.valueOf(21600000 + t));
                    return;
                }
                return;
            }
        }
        blocked.put(kid(key) + "|" + model, Long.valueOf(((StringsKt.contains((CharSequence) msg, (CharSequence) "per day", true) || StringsKt.contains((CharSequence) msg, (CharSequence) "PerDay", true)) ? 1200000L : AssistantStateMachine.WAKE_TOKEN_TTL_MS) + t));
    }

    /* JADX INFO: renamed from: short, reason: not valid java name */
    public final String m130short(String model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return StringsKt.removePrefix(model, (CharSequence) "gemini-");
    }
}
