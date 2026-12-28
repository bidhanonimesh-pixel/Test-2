package com.candy.assistant;

import android.graphics.Color;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CodingKit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020$R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007¨\u0006&"}, d2 = {"Lcom/candy/assistant/CodeTheme;", "", "<init>", "()V", "BG", "", "getBG", "()I", "TITLE", "getTITLE", "TAB_BAR", "getTAB_BAR", "TAB", "getTAB", "INPUT", "getINPUT", "BORDER", "getBORDER", "ACCENT", "getACCENT", "BUSY", "getBUSY", "ERROR", "getERROR", "BUTTON", "getBUTTON", "BUTTON2", "getBUTTON2", "TEXT", "getTEXT", "MUTED", "getMUTED", "GREEN", "getGREEN", "extColor", "path", "", "language", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CodeTheme {
    public static final CodeTheme INSTANCE = new CodeTheme();
    private static final int BG = Color.parseColor("#1E1E1E");
    private static final int TITLE = Color.parseColor("#2D2D30");
    private static final int TAB_BAR = Color.parseColor("#252526");
    private static final int TAB = Color.parseColor("#2D2D2D");
    private static final int INPUT = Color.parseColor("#3C3C3C");
    private static final int BORDER = Color.parseColor("#474747");
    private static final int ACCENT = Color.parseColor("#007ACC");
    private static final int BUSY = Color.parseColor("#CA5100");
    private static final int ERROR = Color.parseColor("#A1260D");
    private static final int BUTTON = Color.parseColor("#0E639C");
    private static final int BUTTON2 = Color.parseColor("#3A3D41");
    private static final int TEXT = Color.parseColor("#D4D4D4");
    private static final int MUTED = Color.parseColor("#9DA5B4");
    private static final int GREEN = Color.parseColor("#4EC994");

    private CodeTheme() {
    }

    public final int getBG() {
        return BG;
    }

    public final int getTITLE() {
        return TITLE;
    }

    public final int getTAB_BAR() {
        return TAB_BAR;
    }

    public final int getTAB() {
        return TAB;
    }

    public final int getINPUT() {
        return INPUT;
    }

    public final int getBORDER() {
        return BORDER;
    }

    public final int getACCENT() {
        return ACCENT;
    }

    public final int getBUSY() {
        return BUSY;
    }

    public final int getERROR() {
        return ERROR;
    }

    public final int getBUTTON() {
        return BUTTON;
    }

    public final int getBUTTON2() {
        return BUTTON2;
    }

    public final int getTEXT() {
        return TEXT;
    }

    public final int getMUTED() {
        return MUTED;
    }

    public final int getGREEN() {
        return GREEN;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if (r0.equals("html") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        if (r0.equals("htm") == false) goto L32;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int extColor(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String lowerCase = StringsKt.substringAfterLast(path, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case 3401:
                if (lowerCase.equals("js")) {
                    return Color.parseColor("#CBCB41");
                }
                return Color.parseColor("#9DA5B4");
            case 3479:
                if (lowerCase.equals("md")) {
                    return Color.parseColor("#519ABA");
                }
                return Color.parseColor("#9DA5B4");
            case 98819:
                if (lowerCase.equals("css")) {
                    return Color.parseColor("#519ABA");
                }
                return Color.parseColor("#9DA5B4");
            case 103649:
                break;
            case 114276:
                if (lowerCase.equals("svg")) {
                    return Color.parseColor("#FFB13B");
                }
                return Color.parseColor("#9DA5B4");
            case 3213227:
                break;
            case 3271912:
                if (lowerCase.equals("json")) {
                    return Color.parseColor("#CBCB41");
                }
                return Color.parseColor("#9DA5B4");
            default:
                return Color.parseColor("#9DA5B4");
        }
        return Color.parseColor("#E37933");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x004a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0071 A[ORIG_RETURN, RETURN] */
    public final String language(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String lowerCase = StringsKt.substringAfterLast(path, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "js":
                return "JavaScript";
            case "md":
                return "Markdown";
            case "css":
                return "CSS";
            case "htm":
                return "HTML";
            case "svg":
                return "SVG";
            case "html":
                return "HTML";
            case "json":
                return "JSON";
            default:
                return "Plain Text";
        }
    }
}
