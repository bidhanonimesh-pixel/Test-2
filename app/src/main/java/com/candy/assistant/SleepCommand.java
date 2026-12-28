package com.candy.assistant;

import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SleepCommand.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/candy/assistant/SleepCommand;", "", "<init>", "()V", "PHRASE", "Lkotlin/text/Regex;", "BLOCK", "", "", "MAX_WORDS", "", "normalize", "text", "matches", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class SleepCommand {
    private static final int MAX_WORDS = 6;
    public static final SleepCommand INSTANCE = new SleepCommand();
    private static final Regex PHRASE = new Regex("(^| )(so ?jao|so ?jaao|so ?jaa|so ?ja|so ?jaiye|so ?jayiye|so ?jaaiye|सो ?जाओ|सो ?जा|सो ?जाइए)( |$)");
    private static final Set<String> BLOCK = SetsKt.setOf((Object[]) new String[]{"main", "mai", "mujhe", "mera", "meri", "hum", "hu", "hun", "hoon", "raha", "rahi", "rahe", "jaunga", "jaungi", "chahta", "chahti", "kab", "kya", "kyu", "kyun", "kaise", "mat", "nahi", "nahin", "dont", "not", "i", "im", "going", "मैं", "मुझे", "मत", "नहीं", "क्या", "हूँ", "हूं"});

    private SleepCommand() {
    }

    public final String normalize(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = text.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.trim((CharSequence) new Regex("\\s+").replace(new Regex("[^\\p{L}\\p{N}\\p{M} ]").replace(lowerCase, " "), " ")).toString();
    }

    public final boolean matches(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String t = normalize(text);
        boolean z = true;
        if (t.length() == 0) {
            return false;
        }
        List words = StringsKt.split$default((CharSequence) t, new String[]{" "}, false, 0, 6, (Object) null);
        if (words.size() > 6) {
            return false;
        }
        List $this$any$iv = words;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (BLOCK.contains(it)) {
                }
            }
            z = false;
        }
        if (z) {
            return false;
        }
        return PHRASE.containsMatchIn(t);
    }
}
