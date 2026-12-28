package com.candy.assistant;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: PickMediaActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\"\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0015J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002¨\u0006\u0011"}, d2 = {"Lcom/candy/assistant/PickMediaActivity;", "Landroid/app/Activity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "finishWith", "u", "Landroid/net/Uri;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class PickMediaActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Intent $this$onCreate_u24lambda_u240;
        super.onCreate(savedInstanceState);
        boolean video = getIntent().getBooleanExtra("video", false);
        String mime = video ? "video/*" : "image/*";
        if (Build.VERSION.SDK_INT >= 33) {
            $this$onCreate_u24lambda_u240 = new Intent("android.provider.action.PICK_IMAGES");
            $this$onCreate_u24lambda_u240.setType(mime);
        } else {
            $this$onCreate_u24lambda_u240 = new Intent("android.intent.action.GET_CONTENT");
            $this$onCreate_u24lambda_u240.setType(mime);
            $this$onCreate_u24lambda_u240.addCategory("android.intent.category.OPENABLE");
        }
        try {
            startActivityForResult($this$onCreate_u24lambda_u240, 77);
        } catch (Exception e) {
            finishWith(null);
        }
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Uri data2 = null;
        if (resultCode == -1 && data != null) {
            data2 = data.getData();
        }
        finishWith(data2);
    }

    private final void finishWith(Uri u) {
        PickResult.INSTANCE.setUri(u);
        CountDownLatch latch = PickResult.INSTANCE.getLatch();
        if (latch != null) {
            latch.countDown();
        }
        finish();
    }
}
