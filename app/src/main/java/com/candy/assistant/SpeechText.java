package com.candy.assistant;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SpeechText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0018\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001c\u001a\u00020\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/candy/assistant/SpeechText;", "", "<init>", "()V", "ANGLE_CUE", "Lkotlin/text/Regex;", "ANGLE_PARTIAL_AT_END", "BRACKET_CUE", "MANY_SPACES", "forDisplay", "", "raw", "LINK", "URL", "CODE_FENCE", "INLINE_CODE", "BOLD_ITALIC", "FILE_PATH", "LINE_MARKER", "TABLE_BAR", "EMOJI", "EMPTY_PAIRS", "SPACE_BEFORE_PUNCT", "ANY_WS", "MATH_WORDS", "", "Lkotlin/Pair;", "forSpeech", "maxChars", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class SpeechText {
    public static final SpeechText INSTANCE = new SpeechText();
    private static final Regex ANGLE_CUE = new Regex("<\\s*/?\\s*[A-Za-z_ ,\\-]{2,32}\\s*/?\\s*>");
    private static final Regex ANGLE_PARTIAL_AT_END = new Regex("<\\s*/?\\s*[A-Za-z_ ,\\-]{0,32}$");
    private static final Regex BRACKET_CUE = new Regex("\\[\\s*(?:(?:slightly|very|a bit|a little|quietly|softly|gently|deeply)\\s+)?(?:laughing|laughs|chuckling|giggling|sighing|gasping|sobbing|whispering|breathing|clears? throat|happy|excited|sad|calm|serious|gentle|warm|playful|teasing|curious|caring|concerned|confident|soothing|soft tone|pause|break|long[- ]break|emphasis|sigh|laugh|giggle|chuckle)\\s*\\]", RegexOption.IGNORE_CASE);
    private static final Regex MANY_SPACES = new Regex("[ \\t]{2,}");
    private static final Regex LINK = new Regex("\\[([^\\]]*)]\\((?:https?:|mailto:)[^)]*\\)");
    private static final Regex URL = new Regex("<?\\b(?:https?://|www\\.)\\S+", RegexOption.IGNORE_CASE);
    private static final Regex CODE_FENCE = new Regex("```[\\s\\S]*?(?:```|$)");
    private static final Regex INLINE_CODE = new Regex("`([^`]*)`");
    private static final Regex BOLD_ITALIC = new Regex("(\\*\\*|__|\\*|~~)(?=\\S)([^*~_\\n]*?\\S)\\1");
    private static final Regex FILE_PATH = new Regex("(?:^|\\s)(?:~|/)?(?:[\\w.\\-]+/){2,}[\\w\\-]*(?:\\.\\w+)*");
    private static final Regex LINE_MARKER = new Regex("(?m)^\\s*(?:[-*\\u2022+]\\s+|\\d{1,2}[.)]\\s+|#{1,6}\\s+|>\\s?)");
    private static final Regex TABLE_BAR = new Regex("\\s*\\|\\s*");
    private static final Regex EMOJI = new Regex("[\\p{So}\\p{Cs}\\u200D\\uFE0F\\u20E3]");
    private static final Regex EMPTY_PAIRS = new Regex("\\(\\s*\\)|\\[\\s*]");
    private static final Regex SPACE_BEFORE_PUNCT = new Regex("\\s+([,.!?;:])");
    private static final Regex ANY_WS = new Regex("\\s+");
    private static final List<Pair<Regex, String>> MATH_WORDS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(new Regex("(?<=\\d)\\s*°\\s*C\\b"), " degrees Celsius"), TuplesKt.to(new Regex("(?<=\\d)\\s*°\\s*F\\b"), " degrees Fahrenheit"), TuplesKt.to(new Regex("°"), " degrees"), TuplesKt.to(new Regex("÷"), " divided by "), TuplesKt.to(new Regex("[×✕]"), " times "), TuplesKt.to(new Regex("(?<=\\d)\\s*[*·⋅]\\s*(?=\\d)"), " times "), TuplesKt.to(new Regex("−"), " minus "), TuplesKt.to(new Regex("±"), " plus or minus "), TuplesKt.to(new Regex("√"), " the square root of "), TuplesKt.to(new Regex("≈"), " is about "), TuplesKt.to(new Regex("≠"), " is not equal to "), TuplesKt.to(new Regex("≤"), " is less than or equal to "), TuplesKt.to(new Regex("≥"), " is greater than or equal to "), TuplesKt.to(new Regex("π"), " pi "), TuplesKt.to(new Regex("∞"), " infinity "), TuplesKt.to(new Regex("²"), " squared "), TuplesKt.to(new Regex("³"), " cubed "), TuplesKt.to(new Regex("½"), " one half "), TuplesKt.to(new Regex("¼"), " one quarter "), TuplesKt.to(new Regex("¾"), " three quarters ")});

    private SpeechText() {
    }

    public final String forDisplay(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (raw.length() == 0) {
            return raw;
        }
        String s = ANGLE_CUE.replace(raw, "");
        return StringsKt.trim((CharSequence) MANY_SPACES.replace(ANGLE_PARTIAL_AT_END.replace(BRACKET_CUE.replace(s, ""), ""), " ")).toString();
    }

    public static /* synthetic */ String forSpeech$default(SpeechText speechText, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 500;
        }
        return speechText.forSpeech(str, i);
    }

    public final String forSpeech(String raw, int maxChars) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String s = forDisplay(raw);
        boolean z = true;
        if (s.length() == 0) {
            return "";
        }
        String s2 = TABLE_BAR.replace(LINE_MARKER.replace(FILE_PATH.replace(BOLD_ITALIC.replace(INLINE_CODE.replace(URL.replace(LINK.replace(CODE_FENCE.replace(s, " "), new Function1() { // from class: com.candy.assistant.SpeechText$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeechText.forSpeech$lambda$0((MatchResult) obj);
            }
        }), " "), new Function1() { // from class: com.candy.assistant.SpeechText$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeechText.forSpeech$lambda$1((MatchResult) obj);
            }
        }), new Function1() { // from class: com.candy.assistant.SpeechText$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeechText.forSpeech$lambda$2((MatchResult) obj);
            }
        }), " "), ""), ", ");
        for (Pair<Regex, String> pair : MATH_WORDS) {
            Regex re = pair.component1();
            String word = pair.component2();
            s2 = re.replace(s2, word);
        }
        String s3 = StringsKt.trim((CharSequence) SPACE_BEFORE_PUNCT.replace(ANY_WS.replace(StringsKt.replace$default(EMPTY_PAIRS.replace(EMOJI.replace(s2, ""), ""), '\n', ' ', false, 4, (Object) null), " "), "$1")).toString();
        String $this$none$iv = s3;
        for (int i = 0; i < $this$none$iv.length(); i++) {
            char element$iv = $this$none$iv.charAt(i);
            if (Character.isLetterOrDigit(element$iv)) {
                z = false;
                break;
            }
        }
        if (z) {
            return "";
        }
        if (s3.length() <= maxChars) {
            return s3;
        }
        String cut = s3.substring(0, maxChars);
        Intrinsics.checkNotNullExpressionValue(cut, "substring(...)");
        int end = Math.max(StringsKt.lastIndexOf$default((CharSequence) cut, ". ", 0, false, 6, (Object) null), Math.max(StringsKt.lastIndexOf$default((CharSequence) cut, "! ", 0, false, 6, (Object) null), StringsKt.lastIndexOf$default((CharSequence) cut, "? ", 0, false, 6, (Object) null)));
        if (end <= maxChars / 2) {
            return StringsKt.trimEnd(StringsKt.substringBeforeLast(cut, ' ', cut), ',', ';', ':') + ".";
        }
        String strSubstring = cut.substring(0, end + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence forSpeech$lambda$0(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence forSpeech$lambda$1(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        String c = m.getGroupValues().get(1);
        return (c.length() > 24 || new Regex("[/\\\\{}();=<>]").containsMatchIn(c)) ? "" : c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence forSpeech$lambda$2(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(2);
    }
}
