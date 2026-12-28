package com.candy.assistant;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CandyEmoji.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007R&\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/candy/assistant/CandyEmoji;", "", "<init>", "()V", "RULES", "", "Lkotlin/Pair;", "", "SENTENCE", "Lkotlin/text/Regex;", "HAS_EMOJI", "decorate", "text", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyEmoji {
    public static final CandyEmoji INSTANCE = new CandyEmoji();
    private static final List<Pair<List<String>, String>> RULES = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"oonh", "bura lag", "udaas", "sad", "sorry", "maaf", "miss", "rona", "dukh"}), "🥺"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"pyaar", "pyaari", "love", "jaan", "babu", "shona", "dil se"}), "🥰"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"hehe", "hihi", "haha", "hasi", "mazaak", "funny"}), "😄"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"shararat", "dungi", "chhed", "naraaz", "hmph"}), "😉"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"wah", "yaay", "badhai", "mast", "congrat", "great", "ho gaya", "kar diya"}), "😊"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"khana", "thak", "aaram", "dhyan", "tabiyat", "pani pi"}), "🤗")});
    private static final Regex SENTENCE = new Regex("([^.!?…\\n]+)([.!?…]+)");
    private static final Regex HAS_EMOJI = new Regex("[\\u2600-\\u27BF\\uD83C-\\uDBFF\\uDC00-\\uDFFF]");

    private CandyEmoji() {
    }

    public final String decorate(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text) || HAS_EMOJI.containsMatchIn(text)) {
            return text;
        }
        final Ref.IntRef used = new Ref.IntRef();
        return SENTENCE.replace(text, new Function1() { // from class: com.candy.assistant.CandyEmoji$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CandyEmoji.decorate$lambda$2(used, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence decorate$lambda$2(Ref.IntRef $used, MatchResult m) {
        String value;
        Object element$iv;
        String low;
        Intrinsics.checkNotNullParameter(m, "m");
        String body = m.getGroupValues().get(1);
        String low2 = body.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(low2, "toLowerCase(...)");
        String str = null;
        if ($used.element < 2) {
            Iterable $this$firstOrNull$iv = RULES;
            Iterator it = $this$firstOrNull$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
                Iterable keys = (List) ((Pair) element$iv).component1();
                Iterable $this$any$iv = keys;
                boolean z = false;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it2 = $this$any$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            low = low2;
                            break;
                        }
                        Object element$iv2 = it2.next();
                        String it3 = (String) element$iv2;
                        low = low2;
                        if (StringsKt.contains$default((CharSequence) low2, (CharSequence) it3, false, 2, (Object) null)) {
                            z = true;
                            break;
                        }
                        low2 = low;
                    }
                } else {
                    low = low2;
                }
                if (z) {
                    break;
                }
                low2 = low;
            }
            Pair pair = (Pair) element$iv;
            if (pair != null) {
                str = (String) pair.getSecond();
            }
        }
        String emoji = str;
        if (emoji == null) {
            value = m.getValue();
        } else {
            $used.element++;
            value = StringsKt.trimEnd((CharSequence) body).toString() + " " + emoji + ((Object) m.getGroupValues().get(2));
        }
        return value;
    }
}
