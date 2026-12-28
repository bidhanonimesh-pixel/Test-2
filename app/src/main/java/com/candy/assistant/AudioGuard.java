package com.candy.assistant;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AudioGuard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/candy/assistant/AudioGuard;", "", "<init>", "()V", "TAG", "", "ensureAudible", "", "ctx", "Landroid/content/Context;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AudioGuard {
    public static final AudioGuard INSTANCE = new AudioGuard();
    private static final String TAG = "CandyAudioGuard";

    private AudioGuard() {
    }

    public final void ensureAudible(final Context ctx) {
        boolean zIsStreamMute;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final ArrayList notes = new ArrayList();
        try {
            Object systemService = ctx.getApplicationContext().getSystemService(BrainRecordService.EXTRA_AUDIO);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager am = (AudioManager) systemService;
            int max = RangesKt.coerceAtLeast(am.getStreamMaxVolume(3), 1);
            try {
                zIsStreamMute = am.isStreamMute(3);
            } catch (Throwable th) {
                zIsStreamMute = false;
            }
            boolean muted = zIsStreamMute;
            if (muted) {
                try {
                    am.adjustStreamVolume(3, 100, 0);
                    notes.add("media unmute");
                } catch (Throwable th2) {
                }
            }
            int cur = am.getStreamVolume(3);
            if ((cur * 100) / max < 15) {
                int target = RangesKt.coerceAtLeast((max * 55) / 100, 1);
                try {
                    am.setStreamVolume(3, target, 0);
                    Boolean.valueOf(notes.add("media awaaz " + cur + " -> " + target));
                } catch (Throwable th3) {
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (am.isMicrophoneMute()) {
                try {
                    am.setMicrophoneMute(false);
                    notes.add("mic unmute");
                } catch (Throwable th4) {
                }
            }
            Log.d(TAG, "ringer=" + am.getRingerMode() + " musicVol=" + am.getStreamVolume(3) + "/" + max + " muted=" + muted + " -> " + CollectionsKt.joinToString$default(notes, null, null, null, 0, null, null, 63, null));
        } catch (Throwable t) {
            Log.w(TAG, "ensureAudible failed: " + t.getMessage());
        }
        if (!notes.isEmpty()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.candy.assistant.AudioGuard$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AudioGuard.ensureAudible$lambda$0(ctx, notes);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensureAudible$lambda$0(Context $ctx, ArrayList $notes) {
        try {
            Toast.makeText($ctx.getApplicationContext(), "Candy: phone silent tha, " + CollectionsKt.joinToString$default($notes, ", ", null, null, 0, null, null, 62, null) + " kar diya", 1).show();
        } catch (Throwable th) {
        }
    }
}
