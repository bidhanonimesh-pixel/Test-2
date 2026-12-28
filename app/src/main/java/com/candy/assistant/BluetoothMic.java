package com.candy.assistant;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.vosk.BuildConfig;

/* JADX INFO: compiled from: BluetoothMic.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/candy/assistant/BluetoothMic;", "", "<init>", "()V", "PREF_KEY", "", "acquired", "", "modern", "enabled", "ctx", "Landroid/content/Context;", "setEnabled", "", "on", "needsPermission", "acquire", BuildConfig.BUILD_TYPE, "subText", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BluetoothMic {
    public static final BluetoothMic INSTANCE = new BluetoothMic();
    private static final String PREF_KEY = "bt_mic";
    private static boolean acquired;
    private static boolean modern;

    private BluetoothMic() {
    }

    public final boolean enabled(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getApplicationContext().getSharedPreferences("mira_settings", 0).getBoolean(PREF_KEY, false);
    }

    public final void setEnabled(Context ctx, boolean on) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.getApplicationContext().getSharedPreferences("mira_settings", 0).edit().putBoolean(PREF_KEY, on).apply();
    }

    public final boolean needsPermission(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return Build.VERSION.SDK_INT >= 31 && ctx.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") != 0;
    }

    public final synchronized boolean acquire(Context ctx) {
        Object element$iv;
        AudioDeviceInfo it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        boolean z = true;
        if (acquired) {
            return true;
        }
        if (!enabled(ctx) || needsPermission(ctx)) {
            return false;
        }
        try {
            Object systemService = ctx.getApplicationContext().getSystemService(BrainRecordService.EXTRA_AUDIO);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager am = (AudioManager) systemService;
            if (Build.VERSION.SDK_INT >= 31) {
                Iterable availableCommunicationDevices = am.getAvailableCommunicationDevices();
                Intrinsics.checkNotNullExpressionValue(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
                Iterable $this$firstOrNull$iv = availableCommunicationDevices;
                Iterator it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it2.next();
                    it = (AudioDeviceInfo) element$iv;
                } while (!(it.getType() == 7 || it.getType() == 26));
                AudioDeviceInfo dev = (AudioDeviceInfo) element$iv;
                if (dev == null) {
                    return false;
                }
                if (!am.setCommunicationDevice(dev)) {
                    return false;
                }
                modern = true;
            } else {
                if (!am.isBluetoothScoAvailableOffCall()) {
                    return false;
                }
                am.startBluetoothSco();
                am.setBluetoothScoOn(true);
                modern = false;
            }
            acquired = true;
            try {
                Thread.sleep(700L);
            } catch (InterruptedException e) {
            }
        } catch (Throwable th) {
            z = false;
        }
        return z;
    }

    public final synchronized void release(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (acquired) {
            acquired = false;
            try {
                Object systemService = ctx.getApplicationContext().getSystemService(BrainRecordService.EXTRA_AUDIO);
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                AudioManager am = (AudioManager) systemService;
                if (modern && Build.VERSION.SDK_INT >= 31) {
                    am.clearCommunicationDevice();
                } else {
                    am.stopBluetoothSco();
                    am.setBluetoothScoOn(false);
                }
            } catch (Throwable th) {
            }
        }
    }

    public final String subText(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (enabled(ctx)) {
            return needsPermission(ctx) ? "ON • Nearby devices permission chahiye" : "ON ✓ • Candy session me earphone ka mic use hoga";
        }
        return "OFF • tap = AirPods / earphone mic chalu karo";
    }
}
