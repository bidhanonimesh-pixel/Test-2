package com.candy.assistant;

import kotlin.Metadata;

/* JADX INFO: compiled from: CandyVoskWake.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/candy/assistant/WakeEngine;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "engineName", "", "getEngineName", "()Ljava/lang/String;", "lexical", "", "getLexical", "()Z", "note", "getNote", "feed", "", "chunk", "", "reset", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public interface WakeEngine extends AutoCloseable {
    float feed(short[] chunk);

    String getEngineName();

    boolean getLexical();

    String getNote();

    void reset();
}
