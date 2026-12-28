package com.candy.assistant;

import android.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: compiled from: CodingKit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/candy/assistant/Ocean;", "", "<init>", "()V", "NAVY", "", "getNAVY", "()I", "MIDNIGHT", "getMIDNIGHT", "DEEP", "getDEEP", "CYAN", "getCYAN", "BLUE", "getBLUE", "VIOLET", "getVIOLET", "TEXT", "getTEXT", "MUTED", "getMUTED", "DANGER", "getDANGER", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class Ocean {
    public static final Ocean INSTANCE = new Ocean();
    private static final int NAVY = Color.parseColor("#050B1F");
    private static final int MIDNIGHT = Color.parseColor("#0A1633");
    private static final int DEEP = Color.parseColor("#0D1F44");
    private static final int CYAN = Color.parseColor("#4CE0F5");
    private static final int BLUE = Color.parseColor("#4D7CFF");
    private static final int VIOLET = Color.parseColor("#9B6CFF");
    private static final int TEXT = Color.parseColor("#E6F3FF");
    private static final int MUTED = Color.parseColor("#8FB3D9");
    private static final int DANGER = Color.parseColor("#FF8A9B");

    private Ocean() {
    }

    public final int getNAVY() {
        return NAVY;
    }

    public final int getMIDNIGHT() {
        return MIDNIGHT;
    }

    public final int getDEEP() {
        return DEEP;
    }

    public final int getCYAN() {
        return CYAN;
    }

    public final int getBLUE() {
        return BLUE;
    }

    public final int getVIOLET() {
        return VIOLET;
    }

    public final int getTEXT() {
        return TEXT;
    }

    public final int getMUTED() {
        return MUTED;
    }

    public final int getDANGER() {
        return DANGER;
    }
}
