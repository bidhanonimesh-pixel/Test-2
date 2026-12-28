package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PublishTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0005J\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005J\u0016\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/candy/assistant/PublishConfig;", "", "<init>", "()V", "PREFS", "", "TG_TOKEN", "TG_CHAT", "FB_PAGE_ID", "FB_TOKEN", "IG_USER_ID", "YT_CLIENT_ID", "YT_CLIENT_SECRET", "YT_REFRESH", "sp", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "get", "k", "put", "", "v", "remove", "summary", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class PublishConfig {
    public static final String FB_PAGE_ID = "fb_page_id";
    public static final String FB_TOKEN = "fb_token";
    public static final String IG_USER_ID = "ig_user_id";
    public static final PublishConfig INSTANCE = new PublishConfig();
    private static final String PREFS = "mira_publish";
    public static final String TG_CHAT = "tg_chat";
    public static final String TG_TOKEN = "tg_token";
    public static final String YT_CLIENT_ID = "yt_client_id";
    public static final String YT_CLIENT_SECRET = "yt_client_secret";
    public static final String YT_REFRESH = "yt_refresh";

    private PublishConfig() {
    }

    private final SharedPreferences sp(Context c) {
        return c.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

    public final String get(Context c, String k) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(k, "k");
        String string = sp(c).getString(k, "");
        return StringsKt.trim((CharSequence) (string != null ? string : "")).toString();
    }

    public final void put(Context c, String k, String v) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        sp(c).edit().putString(k, StringsKt.trim((CharSequence) v).toString()).apply();
    }

    public final void remove(Context c, String k) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(k, "k");
        sp(c).edit().remove(k).apply();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9  */
    public final String summary(Context c) {
        boolean tg;
        boolean fb;
        boolean ig;
        boolean ytKeys;
        String str;
        Intrinsics.checkNotNullParameter(c, "c");
        if (get(c, TG_TOKEN).length() > 0) {
            if (get(c, TG_CHAT).length() > 0) {
                tg = true;
            } else {
                tg = false;
            }
        } else {
            tg = false;
        }
        if (get(c, FB_PAGE_ID).length() > 0) {
            if (get(c, FB_TOKEN).length() > 0) {
                fb = true;
            } else {
                fb = false;
            }
        } else {
            fb = false;
        }
        if (fb) {
            if (get(c, IG_USER_ID).length() > 0) {
                ig = true;
            } else {
                ig = false;
            }
        } else {
            ig = false;
        }
        boolean yt = get(c, YT_REFRESH).length() > 0;
        if (get(c, YT_CLIENT_ID).length() > 0) {
            ytKeys = get(c, YT_CLIENT_SECRET).length() > 0;
        }
        String strSummary$f = summary$f(tg);
        String strSummary$f2 = summary$f(fb);
        String strSummary$f3 = summary$f(ig);
        if (yt) {
            str = "ready";
        } else {
            str = ytKeys ? "keys saved, connect baaki" : "NOT set up";
        }
        return "Telegram: " + strSummary$f + " | Facebook Page: " + strSummary$f2 + " | Instagram: " + strSummary$f3 + " | YouTube: " + str;
    }

    private static final String summary$f(boolean b) {
        return b ? "ready" : "NOT set up";
    }
}
