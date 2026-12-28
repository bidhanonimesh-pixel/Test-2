package com.candy.assistant;

import android.app.Activity;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrainRecorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\"\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/candy/assistant/BrainRecordActivity;", "Landroid/app/Activity;", "<init>", "()V", "req", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainRecordActivity extends Activity {
    private final int req = 7302;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            Object systemService = getSystemService("media_projection");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
            MediaProjectionManager mpm = (MediaProjectionManager) systemService;
            startActivityForResult(mpm.createScreenCaptureIntent(), this.req);
        } catch (Throwable e) {
            RecordState.INSTANCE.setFailure("Screen recording ka popup khul nahi paya: " + e.getMessage());
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.req && resultCode == -1 && data != null) {
            try {
                BrainRecordService.INSTANCE.start(this, resultCode, data, RecordState.INSTANCE.getAudio());
            } catch (Throwable e) {
                RecordState.INSTANCE.setFailure("Recording shuru nahi ho paya: " + e.getMessage());
            }
        } else {
            RecordState.INSTANCE.setFailure("Screen recording allow nahi kiya gaya (popup me 'Start now' dabana padta hai).");
        }
        finish();
    }
}
