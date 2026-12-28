package com.candy.assistant;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LiveContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t¨\u0006\u0010"}, d2 = {"Lcom/candy/assistant/LiveContext;", "", "<init>", "()V", "battery", "Lkotlin/Pair;", "", "", "c", "Landroid/content/Context;", "network", "", "partOfDay", "hour", "hourNow", "prompt", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class LiveContext {
    public static final LiveContext INSTANCE = new LiveContext();

    private LiveContext() {
    }

    public final Pair<Integer, Boolean> battery(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            Intent i = c.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int level = i != null ? i.getIntExtra("level", -1) : -1;
            int scale = i != null ? i.getIntExtra("scale", -1) : -1;
            int status = i != null ? i.getIntExtra("status", -1) : -1;
            if (level >= 0 && scale > 0) {
                return new Pair<>(Integer.valueOf((level * 100) / scale), Boolean.valueOf(status == 2 || status == 5));
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private final String network(Context c) {
        try {
            Object systemService = c.getApplicationContext().getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager cm = (ConnectivityManager) systemService;
            NetworkCapabilities caps = cm.getNetworkCapabilities(cm.getActiveNetwork());
            if (caps == null) {
                return "offline";
            }
            if (caps.hasTransport(1)) {
                return "WiFi";
            }
            return caps.hasTransport(0) ? "mobile data" : "connected";
        } catch (Throwable th) {
            return "unknown";
        }
    }

    public final String partOfDay(int hour) {
        if (5 <= hour && hour < 12) {
            return "subah";
        }
        if (12 <= hour && hour < 17) {
            return "dopahar";
        }
        if (17 <= hour && hour < 21) {
            return "shaam";
        }
        return 21 <= hour && hour < 24 ? "raat" : "der raat";
    }

    public final int hourNow() {
        return Calendar.getInstance().get(11);
    }

    public final String prompt(Context c) {
        String bat;
        Intrinsics.checkNotNullParameter(c, "c");
        Pair<Integer, Boolean> pairBattery = battery(c);
        if (pairBattery == null) {
            bat = "unknown";
        } else {
            bat = pairBattery.getFirst() + "% (" + (pairBattery.getSecond().booleanValue() ? "charging" : "not charging") + ")";
        }
        return "\n\nLIVE PHONE STATE (abhi ki asli sthiti, sirf tab zikr karo jab baat me fit ho, jaise koi apna karta hai): waqt ka hissa = " + partOfDay(hourNow()) + "; battery = " + bat + "; internet = " + network(c) + ". Is sthiti ko dhyan me rakho: der raat ho to pyaar se so jaane ko bolo, battery kam ho aur charge na ho raha ho to fikar karo, subah ho to good morning aur naashta poochho. Kabhi license, free minutes, paise, subscription ya plan ki baat apni taraf se mat uthao.";
    }
}
