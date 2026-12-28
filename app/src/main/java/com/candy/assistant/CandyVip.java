package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AssistTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u0014\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u0015\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/candy/assistant/CandyVip;", "", "<init>", "()V", "PREFS", "", "KEY", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "norm", "s", "list", "", "add", "", "name", "remove", "isVip", "sender", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyVip {
    public static final CandyVip INSTANCE = new CandyVip();
    private static final String KEY = "names";
    private static final String PREFS = "mira_vip";

    private CandyVip() {
    }

    private final SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

    private final String norm(String s) {
        String lowerCase = StringsKt.trim((CharSequence) s).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new Regex("\\s+").replace(lowerCase, " ");
    }

    public final List<String> list(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Set<String> stringSet = prefs(c).getStringSet(KEY, SetsKt.emptySet());
        if (stringSet == null) {
            stringSet = SetsKt.emptySet();
        }
        return CollectionsKt.sorted(CollectionsKt.toList(stringSet));
    }

    public final boolean add(Context c, String name) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        String n = norm(name);
        if (n.length() < 2) {
            return false;
        }
        prefs(c).edit().putStringSet(KEY, CollectionsKt.toSet(CollectionsKt.plus((Collection<? extends String>) list(c), n))).apply();
        return true;
    }

    public final boolean remove(Context c, String name) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        String n = norm(name);
        List<String> list = list(c);
        List<String> $this$filterNot$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            String it = (String) element$iv$iv;
            if (!(Intrinsics.areEqual(it, n) || (n.length() >= 3 && StringsKt.contains$default((CharSequence) it, (CharSequence) n, false, 2, (Object) null)))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Set<String> set = CollectionsKt.toSet((List) destination$iv$iv);
        if (set.size() == list.size()) {
            return false;
        }
        prefs(c).edit().putStringSet(KEY, set).apply();
        return true;
    }

    public final boolean isVip(Context c, String sender) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(sender, "sender");
        String s = norm(sender);
        if (s.length() == 0) {
            return false;
        }
        Iterable $this$any$iv = list(c);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (Intrinsics.areEqual(it, s) || StringsKt.contains$default((CharSequence) s, (CharSequence) it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
