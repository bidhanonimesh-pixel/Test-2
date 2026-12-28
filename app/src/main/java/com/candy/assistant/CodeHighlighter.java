package com.candy.assistant;

import android.graphics.Color;
import android.text.Editable;
import android.text.style.ForegroundColorSpan;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CodingKit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J \u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/candy/assistant/CodeHighlighter;", "", "<init>", "()V", "MAX_CHARS", "", "cComment", "cString", "cKeyword", "cNumber", "cTag", "cProp", "html", "Lkotlin/text/Regex;", "css", "js", "apply", "", "e", "Landroid/text/Editable;", "fileName", "", "paint", "m", "Lkotlin/text/MatchResult;", "colors", "", "HlSpan", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CodeHighlighter {
    private static final int MAX_CHARS = 80000;
    public static final CodeHighlighter INSTANCE = new CodeHighlighter();
    private static final int cComment = Color.parseColor("#6A9955");
    private static final int cString = Color.parseColor("#CE9178");
    private static final int cKeyword = Color.parseColor("#C586C0");
    private static final int cNumber = Color.parseColor("#B5CEA8");
    private static final int cTag = Color.parseColor("#569CD6");
    private static final int cProp = Color.parseColor("#9CDCFE");
    private static final Regex html = new Regex("(<!--[\\s\\S]*?-->)|(\"[^\"\\n]*\"|'[^'\\n]*')|(</?[A-Za-z][\\w-]*|/?>)|(\\b[A-Za-z-]+(?==))");
    private static final Regex css = new Regex("(/\\*[\\s\\S]*?\\*/)|(\"[^\"\\n]*\"|'[^'\\n]*')|(#[0-9a-fA-F]{3,8}\\b|\\b\\d+(?:\\.\\d+)?(?:px|em|rem|%|vh|vw|s|ms|deg)?\\b)|(@[a-z-]+)|([a-z-]+(?=\\s*:))");
    private static final Regex js = new Regex("(//[^\\n]*|/\\*[\\s\\S]*?\\*/)|(\"(?:\\\\.|[^\"\\\\\\n])*\"|'(?:\\\\.|[^'\\\\\\n])*'|`(?:\\\\.|[^`\\\\])*`)|(\\b(?:const|let|var|function|return|if|else|for|while|do|class|extends|new|this|true|false|null|undefined|async|await|import|export|switch|case|break|continue|default|try|catch|finally|throw|of|in|typeof|instanceof)\\b)|(\\b\\d+(?:\\.\\d+)?\\b)");

    private CodeHighlighter() {
    }

    /* JADX INFO: compiled from: CodingKit.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/candy/assistant/CodeHighlighter$HlSpan;", "Landroid/text/style/ForegroundColorSpan;", "color", "", "<init>", "(I)V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class HlSpan extends ForegroundColorSpan {
        public HlSpan(int color) {
            super(color);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008c A[LOOP:2: B:25:0x0086->B:27:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f4 A[LOOP:1: B:39:0x00ee->B:41:0x00f4, LOOP_END] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void apply(Editable e, String fileName) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Iterator it = ArrayIteratorKt.iterator(e.getSpans(0, e.length(), HlSpan.class));
        while (it.hasNext()) {
            HlSpan s = (HlSpan) it.next();
            e.removeSpan(s);
        }
        if (e.length() > MAX_CHARS) {
        }
        String ext = StringsKt.substringAfterLast(fileName, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        String text = e.toString();
        switch (ext.hashCode()) {
            case 3401:
                if (!ext.equals("js")) {
                }
                for (MatchResult m : kotlin.sequences.SequencesKt.asIterable(KtCompat.findAll$default(js, text, 0, 2, null))) {
                    paint(e, m, new int[]{0, cComment, cString, cKeyword, cNumber});
                }
                break;
            case 98819:
                if (ext.equals("css")) {
                    for (MatchResult m2 : kotlin.sequences.SequencesKt.asIterable(KtCompat.findAll$default(css, text, 0, 2, null))) {
                        paint(e, m2, new int[]{0, cComment, cString, cNumber, cKeyword, cProp});
                    }
                    break;
                }
                break;
            case 103649:
                if (!ext.equals("htm")) {
                }
                for (MatchResult m3 : kotlin.sequences.SequencesKt.asIterable(KtCompat.findAll$default(html, text, 0, 2, null))) {
                    paint(e, m3, new int[]{0, cComment, cString, cTag, cProp});
                }
                break;
            case 114276:
                if (!ext.equals("svg")) {
                    break;
                }
                for (MatchResult m3 : kotlin.sequences.SequencesKt.asIterable(KtCompat.findAll$default(html, text, 0, 2, null))) {
                    paint(e, m3, new int[]{0, cComment, cString, cTag, cProp});
                }
                break;
            case 3213227:
                if (!ext.equals("html")) {
                    break;
                }
                for (MatchResult m3 : kotlin.sequences.SequencesKt.asIterable(KtCompat.findAll$default(html, text, 0, 2, null))) {
                    paint(e, m3, new int[]{0, cComment, cString, cTag, cProp});
                }
                break;
            case 3271912:
                if (!ext.equals("json")) {
                    break;
                }
                for (MatchResult m : kotlin.sequences.SequencesKt.asIterable(KtCompat.findAll$default(js, text, 0, 2, null))) {
                    paint(e, m, new int[]{0, cComment, cString, cKeyword, cNumber});
                }
                break;
        }
    }

    private final void paint(Editable e, MatchResult m, int[] colors) {
        IntRange r;
        int length = colors.length;
        for (int g = 1; g < length; g++) {
            MatchGroup matchGroup = m.getGroups().get(g);
            if (matchGroup != null && (r = matchGroup.getRange()) != null) {
                e.setSpan(new HlSpan(colors[g]), r.getFirst(), r.getLast() + 1, 33);
                return;
            }
        }
    }
}
