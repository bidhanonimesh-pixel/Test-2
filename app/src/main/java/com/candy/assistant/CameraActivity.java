package com.candy.assistant;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: compiled from: CameraActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0002W[\u0018\u0000 }2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001}B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\r\u0010/\u001a\u000200H\u0000¢\u0006\u0002\b1J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000203H\u0002J\u0012\u00105\u001a\u0002002\b\u00106\u001a\u0004\u0018\u000107H\u0014J\u0012\u00108\u001a\u0002002\b\u00109\u001a\u0004\u0018\u00010:H\u0014J\b\u0010;\u001a\u000200H\u0014J\b\u0010<\u001a\u000200H\u0014J\b\u0010=\u001a\u000200H\u0014J\b\u0010>\u001a\u000200H\u0014J-\u0010?\u001a\u0002002\u0006\u0010@\u001a\u0002032\u000e\u0010A\u001a\n\u0012\u0006\b\u0001\u0012\u00020C0B2\u0006\u0010D\u001a\u00020EH\u0016¢\u0006\u0002\u0010FJ,\u0010G\u001a\u0002002\u0006\u00104\u001a\u00020H2\u0006\u0010I\u001a\u0002032\b\b\u0002\u0010J\u001a\u0002032\b\b\u0002\u0010K\u001a\u000203H\u0002J\b\u0010L\u001a\u000200H\u0002J\u0010\u0010M\u001a\u00020\u00172\u0006\u0010N\u001a\u00020CH\u0002J\u0010\u0010O\u001a\u0002002\u0006\u0010P\u001a\u00020CH\u0002J\u0018\u0010Q\u001a\u0002002\u0006\u0010R\u001a\u00020C2\u0006\u0010S\u001a\u00020CH\u0002J\b\u0010T\u001a\u000200H\u0002J\b\u0010U\u001a\u000200H\u0002J\b\u0010Y\u001a\u000200H\u0002J\n\u0010]\u001a\u0004\u0018\u00010^H\u0002J\u0018\u0010_\u001a\u0002002\u0006\u0010S\u001a\u00020C2\u0006\u0010`\u001a\u00020\rH\u0016J\u0010\u0010a\u001a\u0002002\u0006\u0010S\u001a\u00020CH\u0016J\u0010\u0010b\u001a\u0002002\u0006\u0010S\u001a\u00020CH\u0016J\u0010\u0010c\u001a\u0002002\u0006\u0010S\u001a\u00020CH\u0016J\b\u0010d\u001a\u000200H\u0016J\b\u0010e\u001a\u000200H\u0016J\b\u0010f\u001a\u00020\rH\u0002J\b\u0010g\u001a\u000200H\u0002J\b\u0010h\u001a\u000200H\u0002J\b\u0010i\u001a\u000200H\u0002J\u001c\u0010j\u001a\u0004\u0018\u00010C2\u0006\u0010k\u001a\u00020l2\b\b\u0002\u0010m\u001a\u00020\rH\u0002J\u0018\u0010n\u001a\u00020\"2\u0006\u0010k\u001a\u00020l2\u0006\u0010o\u001a\u00020CH\u0002J\b\u0010p\u001a\u000200H\u0002J\u0010\u0010q\u001a\u0002002\u0006\u0010r\u001a\u00020\u001eH\u0002J\b\u0010s\u001a\u000200H\u0002J\b\u0010t\u001a\u000200H\u0002J \u0010u\u001a\u0002002\u0006\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u0002032\u0006\u0010y\u001a\u000203H\u0016J \u0010z\u001a\u0002002\u0006\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u0002032\u0006\u0010y\u001a\u000203H\u0016J\u0010\u0010{\u001a\u00020\r2\u0006\u0010v\u001a\u00020wH\u0016J\u0010\u0010|\u001a\u0002002\u0006\u0010v\u001a\u00020wH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u00020WX\u0082\u0004¢\u0006\u0004\n\u0002\u0010XR\u0010\u0010Z\u001a\u00020[X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\\¨\u0006~"}, d2 = {"Lcom/candy/assistant/CameraActivity;", "Landroid/app/Activity;", "Lcom/candy/assistant/CandyLiveClient$Listener;", "Landroid/view/TextureView$SurfaceTextureListener;", "<init>", "()V", "context", "Landroid/content/Context;", "ui", "Landroid/os/Handler;", "client", "Lcom/candy/assistant/CandyLiveClient;", "ownClient", "", "prevListener", "forwardTo", "ownsSession", "attached", "host", "Landroid/widget/FrameLayout;", "texture", "Landroid/view/TextureView;", "statusText", "Landroid/widget/TextView;", "captionText", "describeButton", "camThread", "Landroid/os/HandlerThread;", "camHandler", "cameraDevice", "Landroid/hardware/camera2/CameraDevice;", "session", "Landroid/hardware/camera2/CameraCaptureSession;", "previewSize", "Landroid/util/Size;", "useFront", "opening", "switching", "pendingDescribe", "describeWaitMs", "", "autoMode", "injected", "awaitingAnswer", "spoke", "goHome", "Ljava/lang/Runnable;", "returnHome", "", "returnHome$app_debug", "dp", "", "v", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onResume", "onPause", "onStop", "onDestroy", "onRequestPermissionsResult", "requestCode", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", CandyStyle.GLASS, "Landroid/view/View;", "radiusDp", "fill", "stroke", "buildUi", "pill", "label", "setStatus", "s", "showCaption", "prefix", "text", "attachSession", "detachSession", "frameLoop", "com/candy/assistant/CameraActivity$frameLoop$1", "Lcom/candy/assistant/CameraActivity$frameLoop$1;", "describeNow", "describeLoop", "com/candy/assistant/CameraActivity$describeLoop$1", "Lcom/candy/assistant/CameraActivity$describeLoop$1;", "grabFrame", "", "onStatus", "connected", "onUserTranscript", "onCandyTranscript", "onError", "onSleepCommand", "onStopped", "hasCamera", "startCameraThread", "stopCameraThread", "switchCamera", "pickCameraId", "mgr", "Landroid/hardware/camera2/CameraManager;", "front", "choosePreviewSize", "id", "openCamera", "startPreview", "device", "closeCamera", "fitPreview", "onSurfaceTextureAvailable", "st", "Landroid/graphics/SurfaceTexture;", "width", "height", "onSurfaceTextureSizeChanged", "onSurfaceTextureDestroyed", "onSurfaceTextureUpdated", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CameraActivity extends Activity implements CandyLiveClient.Listener, TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_AUTO = "mira_camera_auto";
    public static final long FRAME_INTERVAL_MS = 1000;
    public static final int FRAME_MAX_SIDE = 640;
    public static final int REQ_CAMERA = 92;
    public static final int REQ_MIC = 93;
    private static volatile WeakReference<CameraActivity> current;
    private boolean attached;
    private boolean autoMode;
    private boolean awaitingAnswer;
    private Handler camHandler;
    private HandlerThread camThread;
    private CameraDevice cameraDevice;
    private TextView captionText;
    private CandyLiveClient client;
    private TextView describeButton;
    private long describeWaitMs;
    private CandyLiveClient.Listener forwardTo;
    private FrameLayout host;
    private boolean injected;
    private boolean opening;
    private boolean ownClient;
    private boolean ownsSession;
    private boolean pendingDescribe;
    private CandyLiveClient.Listener prevListener;
    private Size previewSize;
    private CameraCaptureSession session;
    private boolean spoke;
    private TextView statusText;
    private boolean switching;
    private TextureView texture;
    private boolean useFront;
    private final Handler ui = new Handler(Looper.getMainLooper());
    private final Runnable goHome = new Runnable() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda6
        @Override // java.lang.Runnable
        public final void run() {
            CameraActivity.this.returnHome$app_debug();
        }
    };
    private final Runnable frameLoop = new Runnable() { // from class: com.candy.assistant.CameraActivity$frameLoop$1
        @Override // java.lang.Runnable
        public void run() {
                try {
            byte[] frame;
            if (CameraActivity.this.attached) {
                CandyLiveClient c = CameraActivity.this.client;
                if (c != null && c.isReady() && (frame = CameraActivity.this.grabFrame()) != null) {
                    c.sendVideoFrame(frame);
                    if (CameraActivity.this.autoMode && !CameraActivity.this.injected) {
                        CameraActivity.this.injected = true;
                        CameraActivity.this.awaitingAnswer = true;
                        CameraActivity.this.spoke = false;
                        CandyLiveClient.sendText$default(c, "Candy ka camera ab on hai aur frames aa rahe hain. User ne jo camera ke baare me kaha ya poocha (jaise 'ye dekho', 'ye kya hai') uska jawab ab jo dikh raha hai use dekh kar short me do. Agar kuch specific nahi poocha to short me batao kya dikh raha hai. Camera on hi rahega; user 'camera band karo' bole tab close_camera call karna.", false, 2, null);
                    }
                }
                CameraActivity.this.ui.postDelayed(this, 1000L);
            }
                        } catch (Exception _e) {
                    throw (_e instanceof RuntimeException) ? (RuntimeException) _e : new RuntimeException(_e);
                }
            }
    };
    private final Runnable describeLoop = new Runnable() { // from class: com.candy.assistant.CameraActivity$describeLoop$1
        @Override // java.lang.Runnable
        public void run() {
                try {
            byte[] jpg;
            if (CameraActivity.this.pendingDescribe) {
                CandyLiveClient c = CameraActivity.this.client;
                if (c == null || !c.isReady() || (jpg = CameraActivity.this.grabFrame()) == null) {
                    CameraActivity.this.describeWaitMs += 400;
                    if (CameraActivity.this.describeWaitMs > 15000) {
                        CameraActivity.this.pendingDescribe = false;
                        CameraActivity.this.showCaption("Candy", "Connect nahi ho paya. API key / internet check karo.");
                        return;
                    } else {
                        CameraActivity.this.ui.postDelayed(this, 400L);
                        return;
                    }
                }
                c.sendVideoFrame(jpg);
                CandyLiveClient.sendText$default(c, "Meri camera me abhi jo dikh raha hai use short me describe karo.", false, 2, null);
                CameraActivity.this.pendingDescribe = false;
            }
                        } catch (Exception _e) {
                    throw (_e instanceof RuntimeException) ? (RuntimeException) _e : new RuntimeException(_e);
                }
            }
    };

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onCandyCue(String cue) {
        CandyLiveClient.Listener.DefaultImpls.onCandyCue(this, cue);
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public Context context() {
        return this;
    }

    /* JADX INFO: compiled from: CameraActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/candy/assistant/CameraActivity$Companion;", "", "<init>", "()V", "EXTRA_AUTO", "", "REQ_CAMERA", "", "REQ_MIC", "FRAME_INTERVAL_MS", "", "FRAME_MAX_SIDE", "current", "Ljava/lang/ref/WeakReference;", "Lcom/candy/assistant/CameraActivity;", "closeFromVoice", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean closeFromVoice() {
            final CameraActivity a;
            WeakReference weakReference = CameraActivity.current;
            if (weakReference == null || (a = (CameraActivity) weakReference.get()) == null || a.isFinishing() || a.isDestroyed()) {
                return false;
            }
            a.runOnUiThread(new Runnable() { // from class: com.candy.assistant.CameraActivity$Companion$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    a.returnHome$app_debug();
                }
            });
            return true;
        }
    }

    public final void returnHome$app_debug() {
        if (isFinishing()) {
            return;
        }
        this.ui.removeCallbacks(this.goHome);
        finish();
        try {
            startActivity(new Intent(this, (Class<?>) MainActivity.class).addFlags(805437440));
        } catch (Exception e) {
        }
    }

    private final int dp(int v) {
        return MathKt.roundToInt(v * getResources().getDisplayMetrics().density);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(128);
        boolean z = false;
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(1792);
        }
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra(EXTRA_AUTO, false)) {
            z = true;
        }
        this.autoMode = z;
        current = new WeakReference<>(this);
        buildUi();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        current = new WeakReference<>(this);
        if (intent != null && intent.getBooleanExtra(EXTRA_AUTO, false)) {
            this.autoMode = true;
            this.injected = false;
            this.awaitingAnswer = false;
            this.spoke = false;
            startCameraThread();
            if (hasCamera()) {
                if (this.cameraDevice == null) {
                    TextureView textureView = this.texture;
                    if (textureView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("texture");
                        textureView = null;
                    }
                    if (textureView.isAvailable()) {
                        openCamera();
                    }
                }
                attachSession();
            }
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        startCameraThread();
        if (hasCamera()) {
            TextureView textureView = this.texture;
            if (textureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("texture");
                textureView = null;
            }
            if (textureView.isAvailable()) {
                openCamera();
            }
            attachSession();
            return;
        }
        setStatus("Camera permission chahiye");
        requestPermissions(new String[]{"android.permission.CAMERA"}, 92);
    }

    @Override // android.app.Activity
    protected void onPause() {
        closeCamera();
        stopCameraThread();
        if (isFinishing()) {
            detachSession();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onStop() {
        detachSession();
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        WeakReference<CameraActivity> weakReference = current;
        if ((weakReference != null ? weakReference.get() : null) == this) {
            current = null;
        }
        this.ui.removeCallbacksAndMessages(null);
        detachSession();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        boolean z = false;
        if (!(grantResults.length == 0) && grantResults[0] == 0) {
            z = true;
        }
        boolean granted = z;
        switch (requestCode) {
            case REQ_CAMERA /* 92 */:
                if (granted) {
                    startCameraThread();
                    TextureView textureView = this.texture;
                    if (textureView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("texture");
                        textureView = null;
                    }
                    if (textureView.isAvailable()) {
                        openCamera();
                    }
                    attachSession();
                } else {
                    setStatus("Camera permission chahiye");
                    Toast.makeText(this, "Camera permission ON karo", 1).show();
                }
                break;
            case REQ_MIC /* 93 */:
                if (!granted) {
                    setStatus("Mic permission chahiye (Candy se baat karne ke liye)");
                    Toast.makeText(this, "Mic permission chahiye", 1).show();
                } else {
                    attachSession();
                }
                break;
        }
    }

    static /* synthetic */ void glass$default(CameraActivity cameraActivity, View view, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 1712330294;
        }
        if ((i4 & 8) != 0) {
            i3 = -2009668353;
        }
        cameraActivity.glass(view, i, i2, i3);
    }

    private final void glass(View v, int radiusDp, int fill, int stroke) {
        GradientDrawable $this$glass_u24lambda_u241 = new GradientDrawable();
        $this$glass_u24lambda_u241.setCornerRadius(dp(radiusDp));
        $this$glass_u24lambda_u241.setColor(fill);
        $this$glass_u24lambda_u241.setStroke(dp(1), stroke);
        v.setBackground($this$glass_u24lambda_u241);
    }

    private final void buildUi() {
        final FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(-16644583);
        FrameLayout $this$buildUi_u24lambda_u242 = new FrameLayout(this);
        $this$buildUi_u24lambda_u242.setClipChildren(true);
        this.host = $this$buildUi_u24lambda_u242;
        TextureView $this$buildUi_u24lambda_u243 = new TextureView(this);
        $this$buildUi_u24lambda_u243.setSurfaceTextureListener(this);
        this.texture = $this$buildUi_u24lambda_u243;
        FrameLayout frameLayout = this.host;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
            frameLayout = null;
        }
        TextureView textureView = this.texture;
        if (textureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("texture");
            textureView = null;
        }
        frameLayout.addView(textureView, new FrameLayout.LayoutParams(-1, -1, 17));
        FrameLayout frameLayout2 = this.host;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
            frameLayout2 = null;
        }
        frameLayout2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                CameraActivity.this.fitPreview();
            }
        });
        FrameLayout frameLayout3 = this.host;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
            frameLayout3 = null;
        }
        root.addView(frameLayout3, new FrameLayout.LayoutParams(-1, -1));
        final LinearLayout $this$buildUi_u24lambda_u245 = new LinearLayout(this);
        $this$buildUi_u24lambda_u245.setGravity(16);
        $this$buildUi_u24lambda_u245.setPadding(dp(14), dp(8), dp(14), dp(8));
        FrameLayout back = new FrameLayout(this);
        glass$default(this, back, 22, 0, 0, 12, null);
        back.addView(new IconView(this, 6, -1), new FrameLayout.LayoutParams(dp(22), dp(22), 17));
        back.setOnClickListener(new View.OnClickListener() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraActivity.this.finish();
            }
        });
        $this$buildUi_u24lambda_u245.addView(back, new LinearLayout.LayoutParams(dp(44), dp(44)));
        LinearLayout $this$buildUi_u24lambda_u247 = new LinearLayout(this);
        $this$buildUi_u24lambda_u247.setOrientation(1);
        $this$buildUi_u24lambda_u247.setPadding(dp(12), 0, 0, 0);
        TextView $this$buildUi_u24lambda_u248 = new TextView(this);
        $this$buildUi_u24lambda_u248.setText("Candy Camera");
        $this$buildUi_u24lambda_u248.setTextSize(18.0f);
        $this$buildUi_u24lambda_u248.setTextColor(-1);
        $this$buildUi_u24lambda_u248.setTypeface(Typeface.create("sans-serif-medium", 1));
        $this$buildUi_u24lambda_u248.setShadowLayer(dp(4), 0.0f, 0.0f, -16777216);
        $this$buildUi_u24lambda_u247.addView($this$buildUi_u24lambda_u248);
        TextView $this$buildUi_u24lambda_u249 = new TextView(this);
        $this$buildUi_u24lambda_u249.setText("Starting camera…");
        $this$buildUi_u24lambda_u249.setTextSize(11.5f);
        $this$buildUi_u24lambda_u249.setTextColor(-4602113);
        $this$buildUi_u24lambda_u249.setShadowLayer(dp(4), 0.0f, 0.0f, -16777216);
        this.statusText = $this$buildUi_u24lambda_u249;
        TextView textView = this.statusText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusText");
            textView = null;
        }
        $this$buildUi_u24lambda_u247.addView(textView);
        $this$buildUi_u24lambda_u245.addView($this$buildUi_u24lambda_u247, new LinearLayout.LayoutParams(0, -2, 1.0f));
        root.addView($this$buildUi_u24lambda_u245, new FrameLayout.LayoutParams(-1, -2, 48));
        final LinearLayout $this$buildUi_u24lambda_u2410 = new LinearLayout(this);
        $this$buildUi_u24lambda_u2410.setOrientation(1);
        $this$buildUi_u24lambda_u2410.setPadding(dp(16), 0, dp(16), dp(22));
        TextView $this$buildUi_u24lambda_u2411 = new TextView(this);
        $this$buildUi_u24lambda_u2411.setTextSize(13.5f);
        $this$buildUi_u24lambda_u2411.setTextColor(-1);
        $this$buildUi_u24lambda_u2411.setMaxLines(4);
        $this$buildUi_u24lambda_u2411.setPadding(dp(14), dp(10), dp(14), dp(10));
        $this$buildUi_u24lambda_u2411.setVisibility(8);
        this.captionText = $this$buildUi_u24lambda_u2411;
        TextView textView2 = this.captionText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("captionText");
            textView2 = null;
        }
        glass$default(this, textView2, 18, -1727525850, 0, 8, null);
        TextView textView3 = this.captionText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("captionText");
            textView3 = null;
        }
        LinearLayout.LayoutParams $this$buildUi_u24lambda_u2412 = new LinearLayout.LayoutParams(-1, -2);
        $this$buildUi_u24lambda_u2412.bottomMargin = dp(12);
        Unit unit = Unit.INSTANCE;
        $this$buildUi_u24lambda_u2410.addView(textView3, $this$buildUi_u24lambda_u2412);
        LinearLayout $this$buildUi_u24lambda_u2413 = new LinearLayout(this);
        $this$buildUi_u24lambda_u2413.setGravity(16);
        FrameLayout flip = new FrameLayout(this);
        glass$default(this, flip, 28, 0, 0, 12, null);
        flip.addView(new IconView(this, 21, -1), new FrameLayout.LayoutParams(dp(26), dp(26), 17));
        flip.setOnClickListener(new View.OnClickListener() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraActivity.this.switchCamera();
            }
        });
        $this$buildUi_u24lambda_u2413.addView(flip, new LinearLayout.LayoutParams(dp(56), dp(56)));
        this.describeButton = pill("Describe what you see");
        TextView textView4 = this.describeButton;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("describeButton");
            textView4 = null;
        }
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraActivity.this.describeNow();
            }
        });
        TextView textView5 = this.describeButton;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("describeButton");
            textView5 = null;
        }
        LinearLayout.LayoutParams $this$buildUi_u24lambda_u2416 = new LinearLayout.LayoutParams(0, dp(56), 1.0f);
        $this$buildUi_u24lambda_u2416.leftMargin = dp(12);
        Unit unit2 = Unit.INSTANCE;
        $this$buildUi_u24lambda_u2413.addView(textView5, $this$buildUi_u24lambda_u2416);
        $this$buildUi_u24lambda_u2410.addView($this$buildUi_u24lambda_u2413);
        root.addView($this$buildUi_u24lambda_u2410, new FrameLayout.LayoutParams(-1, -2, 80));
        root.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return CameraActivity.buildUi$lambda$17($this$buildUi_u24lambda_u245, CameraActivity.this, $this$buildUi_u24lambda_u2410, view, windowInsets);
            }
        });
        setContentView(root);
        root.post(new Runnable() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                root.requestApplyInsets();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets buildUi$lambda$17(LinearLayout $top, CameraActivity this$0, LinearLayout $bottom, View view, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        int t = insets.getSystemWindowInsetTop();
        int b = insets.getSystemWindowInsetBottom();
        $top.setPadding(this$0.dp(14), this$0.dp(8) + t, this$0.dp(14), this$0.dp(8));
        $bottom.setPadding(this$0.dp(16), 0, this$0.dp(16), this$0.dp(22) + b);
        return insets;
    }

    private final TextView pill(String label) {
        TextView t = new TextView(this);
        t.setText(label);
        t.setTextSize(14.0f);
        t.setTextColor(-1);
        t.setGravity(17);
        t.setTypeface(Typeface.create("sans-serif-medium", 1));
        t.setCompoundDrawablePadding(dp(8));
        glass$default(this, t, 28, 0, 0, 12, null);
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatus(String s) {
        TextView textView = this.statusText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusText");
            textView = null;
        }
        textView.setText(s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCaption(String prefix, String text) {
        if (StringsKt.isBlank(text)) {
            return;
        }
        TextView textView = this.captionText;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("captionText");
            textView = null;
        }
        textView.setText(prefix + ": " + text);
        TextView textView3 = this.captionText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("captionText");
        } else {
            textView2 = textView3;
        }
        textView2.setVisibility(0);
    }

    private final void attachSession() {
        CandyLiveClient c;
        if (this.attached) {
            return;
        }
        CandyLiveClient shared = CandyLiveClient.INSTANCE.getShared();
        if (shared == null) {
            c = new CandyLiveClient(this);
            this.ownClient = true;
        } else {
            c = shared;
        }
        if (c.getUserWantsRunning()) {
            this.client = c;
            this.ownsSession = false;
            this.prevListener = c.swapListener(this);
            this.forwardTo = this.ownClient ? null : this.prevListener;
            this.attached = true;
            setStatus("Live vision • connected");
        } else {
            if (checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                if (this.ownClient) {
                    c.destroy();
                    this.ownClient = false;
                }
                setStatus("Mic permission chahiye");
                requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 93);
                return;
            }
            if (!AssistantState.INSTANCE.tryBegin(this, StartSource.USER_APP, AssistantState.OWNER_CAMERA).getOk()) {
                if (this.ownClient) {
                    c.destroy();
                    this.ownClient = false;
                }
                setStatus("Candy abhi busy hai, thodi der baad");
                return;
            }
            if (this.ownClient) {
                CandyLiveClient.INSTANCE.setShared(c);
            }
            this.client = c;
            this.ownsSession = true;
            this.prevListener = c.swapListener(this);
            this.forwardTo = null;
            this.attached = true;
            setStatus("Connecting…");
            c.connectAndStart();
        }
        this.ui.removeCallbacks(this.frameLoop);
        this.ui.postDelayed(this.frameLoop, 1000L);
    }

    private final void detachSession() {
        this.ui.removeCallbacks(this.frameLoop);
        this.ui.removeCallbacks(this.describeLoop);
        this.pendingDescribe = false;
        if (this.attached) {
            this.attached = false;
            CandyLiveClient c = this.client;
            this.client = null;
            if (c != null) {
                if (this.ownsSession && c.getUserWantsRunning()) {
                    c.stop();
                }
                if (this.ownsSession) {
                    AssistantState.endSession$default(AssistantState.INSTANCE, this, AssistantState.OWNER_CAMERA, StopReason.USER, false, 8, null);
                }
                CandyLiveClient.Listener it = this.prevListener;
                if (it != null) {
                    c.swapListener(it);
                }
                if (this.ownClient) {
                    if (CandyLiveClient.INSTANCE.getShared() == c) {
                        CandyLiveClient.INSTANCE.setShared(null);
                    }
                    c.destroy();
                }
            }
            this.ownClient = false;
            this.ownsSession = false;
            this.forwardTo = null;
            this.prevListener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void describeNow() {
        if (!this.attached) {
            attachSession();
        }
        if (this.attached) {
            this.pendingDescribe = true;
            this.describeWaitMs = 0L;
            showCaption("Candy", "Dekh rahi hoon…");
            this.ui.removeCallbacks(this.describeLoop);
            this.ui.post(this.describeLoop);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] grabFrame() {
        TextureView textureView = this.texture;
        if (textureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("texture");
            textureView = null;
        }
        if (textureView.isAvailable()) {
            TextureView textureView2 = this.texture;
            if (textureView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("texture");
                textureView2 = null;
            }
            if (textureView2.getWidth() > 0) {
                TextureView textureView3 = this.texture;
                if (textureView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("texture");
                    textureView3 = null;
                }
                if (textureView3.getHeight() > 0) {
                    TextureView textureView4 = this.texture;
                    if (textureView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("texture");
                        textureView4 = null;
                    }
                    int width = textureView4.getWidth();
                    TextureView textureView5 = this.texture;
                    if (textureView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("texture");
                        textureView5 = null;
                    }
                    float scale = 640.0f / Math.max(width, textureView5.getHeight());
                    TextureView textureView6 = this.texture;
                    if (textureView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("texture");
                        textureView6 = null;
                    }
                    int w = Math.max(2, MathKt.roundToInt(textureView6.getWidth() * scale));
                    TextureView textureView7 = this.texture;
                    if (textureView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("texture");
                        textureView7 = null;
                    }
                    int h = Math.max(2, MathKt.roundToInt(textureView7.getHeight() * scale));
                    try {
                        TextureView textureView8 = this.texture;
                        if (textureView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("texture");
                            textureView8 = null;
                        }
                        Bitmap bmp = textureView8.getBitmap(w, h);
                        if (bmp == null) {
                            return null;
                        }
                        ByteArrayOutputStream out = new ByteArrayOutputStream();
                        bmp.compress(Bitmap.CompressFormat.JPEG, 70, out);
                        bmp.recycle();
                        byte[] it = out.toByteArray();
                        BrainCameraFrames.INSTANCE.setLatest(it);
                        BrainCameraFrames.INSTANCE.setLatestAt(System.currentTimeMillis());
                        BrainCameraFrames.INSTANCE.setLatestIsFront(this.useFront);
                        return it;
                    } catch (Throwable th) {
                        return null;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onStatus(final String text, final boolean connected) {
        Intrinsics.checkNotNullParameter(text, "text");
        CandyLiveClient.Listener listener = this.forwardTo;
        if (listener != null) {
            listener.onStatus(text, connected);
        }
        runOnUiThread(new Runnable() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                CameraActivity.onStatus$lambda$23(CameraActivity.this, connected, text);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStatus$lambda$23(CameraActivity this$0, boolean $connected, String $text) {
        if (this$0.attached) {
            this$0.setStatus($connected ? "Live vision • " + $text : $text);
        }
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onUserTranscript(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        CandyLiveClient.Listener listener = this.forwardTo;
        if (listener != null) {
            listener.onUserTranscript(text);
        }
        runOnUiThread(new Runnable() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                CameraActivity.this.showCaption("You", text);
            }
        });
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onCandyTranscript(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        CandyLiveClient.Listener listener = this.forwardTo;
        if (listener != null) {
            listener.onCandyTranscript(text);
        }
        runOnUiThread(new Runnable() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                CameraActivity.this.showCaption("Candy", text);
            }
        });
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onError(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        CandyLiveClient.Listener listener = this.forwardTo;
        if (listener != null) {
            listener.onError(text);
        }
        runOnUiThread(new Runnable() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CameraActivity.onError$lambda$26(CameraActivity.this, text);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onError$lambda$26(CameraActivity this$0, String $text) {
        if (this$0.isFinishing()) {
            return;
        }
        this$0.showCaption("Candy", $text);
        this$0.setStatus("Needs attention");
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onSleepCommand() {
        CandyLiveClient.Listener listener = this.forwardTo;
        if (listener != null) {
            listener.onSleepCommand();
        }
        runOnUiThread(new Runnable() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                CameraActivity.onSleepCommand$lambda$27(CameraActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSleepCommand$lambda$27(CameraActivity this$0) {
        if (this$0.isFinishing()) {
            return;
        }
        this$0.finish();
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onStopped() {
        CandyLiveClient.Listener listener = this.forwardTo;
        if (listener != null) {
            listener.onStopped();
        }
        if (this.ownsSession) {
            AssistantState.endSession$default(AssistantState.INSTANCE, this, AssistantState.OWNER_CAMERA, StopReason.ERROR, false, 8, null);
        }
        runOnUiThread(new Runnable() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                CameraActivity.this.setStatus("Live vision stopped");
            }
        });
    }

    private final boolean hasCamera() {
        return checkSelfPermission("android.permission.CAMERA") == 0;
    }

    private final void startCameraThread() {
        if (this.camThread != null) {
            return;
        }
        HandlerThread it = new HandlerThread("CandyCamera");
        it.start();
        this.camHandler = new Handler(it.getLooper());
        this.camThread = it;
    }

    private final void stopCameraThread() {
        HandlerThread handlerThread = this.camThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.camThread = null;
        this.camHandler = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchCamera() {
        String target;
        if (this.switching || this.opening || !hasCamera()) {
            return;
        }
        Object systemService = getSystemService(AssistantState.OWNER_CAMERA);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraManager mgr = (CameraManager) systemService;
        TextureView textureView = null;
        try {
            target = pickCameraId(mgr, !this.useFront);
        } catch (Exception e) {
            target = null;
        }
        if (target == null) {
            Toast.makeText(this, this.useFront ? "Back camera nahi mila" : "Front camera nahi mila", 0).show();
            return;
        }
        this.switching = true;
        this.useFront = !this.useFront;
        TextureView textureView2 = this.texture;
        if (textureView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("texture");
        } else {
            textureView = textureView2;
        }
        textureView.animate().alpha(0.15f).setDuration(120L).start();
        closeCamera();
        this.ui.postDelayed(new Runnable() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                CameraActivity.switchCamera$lambda$30(CameraActivity.this);
            }
        }, 180L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void switchCamera$lambda$30(CameraActivity this$0) {
        if (!this$0.isFinishing()) {
            TextureView textureView = this$0.texture;
            if (textureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("texture");
                textureView = null;
            }
            if (textureView.isAvailable()) {
                this$0.openCamera();
                return;
            } else {
                this$0.switching = false;
                return;
            }
        }
        this$0.switching = false;
    }

    static /* synthetic */ String pickCameraId$default(CameraActivity cameraActivity, CameraManager cameraManager, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = cameraActivity.useFront;
        }
        return cameraActivity.pickCameraId(cameraManager, z);
    }

    private final String pickCameraId(CameraManager mgr, boolean front) throws CameraAccessException {
        boolean z = !front;
        for (String id : mgr.getCameraIdList()) {
            Integer num = (Integer) mgr.getCameraCharacteristics(id).get(CameraCharacteristics.LENS_FACING);
            if (num != null && num.intValue() == (z ? 1 : 0)) {
                return id;
            }
        }
        return null;
    }

    private final Size choosePreviewSize(CameraManager mgr, String id) {
        Size[] sizes;
        Object minElem$iv;
        Size size;
        StreamConfigurationMap map = (StreamConfigurationMap) mgr.getCameraCharacteristics(id).get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (map == null || (sizes = map.getOutputSizes(SurfaceTexture.class)) == null) {
            return new Size(VoskWakeEngine.CHUNK, 960);
        }
        Collection destination$iv$iv = new ArrayList();
        for (Size size2 : sizes) {
            if (size2.getWidth() <= 1280) {
                destination$iv$iv.add(size2);
            }
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Size it = (Size) minElem$iv;
                float minValue$iv = (Math.abs((it.getWidth() / it.getHeight()) - 1.3333334f) * 10.0f) + ((1280 - it.getWidth()) / 1280.0f);
                do {
                    Object e$iv = iterator$iv.next();
                    Size it2 = (Size) e$iv;
                    float v$iv = (Math.abs((it2.getWidth() / it2.getHeight()) - 1.3333334f) * 10.0f) + ((1280 - it2.getWidth()) / 1280.0f);
                    if (Float.compare(minValue$iv, v$iv) > 0) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        Size size3 = (Size) minElem$iv;
        if (size3 != null) {
            return size3;
        }
        if (!(sizes.length == 0)) {
            size = sizes[0];
            int lastIndex$iv = ArraysKt.getLastIndex(sizes);
            if (lastIndex$iv != 0) {
                int minValue$iv2 = size.getWidth();
                int i$iv = 1;
                if (1 <= lastIndex$iv) {
                    while (true) {
                        Size size4 = sizes[i$iv];
                        int v$iv2 = size4.getWidth();
                        if (minValue$iv2 > v$iv2) {
                            size = size4;
                            minValue$iv2 = v$iv2;
                        }
                        if (i$iv == lastIndex$iv) {
                            break;
                        }
                        i$iv++;
                    }
                }
            }
        } else {
            size = null;
        }
        Intrinsics.checkNotNull(size);
        return size;
    }

    private final void openCamera() {
        Handler handler;
        if (this.opening || this.cameraDevice != null || !hasCamera() || (handler = this.camHandler) == null) {
            return;
        }
        Object systemService = getSystemService(AssistantState.OWNER_CAMERA);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraManager mgr = (CameraManager) systemService;
        TextureView textureView = null;
        try {
            String id = pickCameraId$default(this, mgr, false, 2, null);
            if (id == null) {
                setStatus(this.useFront ? "Front camera nahi mila" : "Back camera nahi mila");
                TextureView textureView2 = this.texture;
                if (textureView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("texture");
                    textureView2 = null;
                }
                textureView2.setAlpha(1.0f);
                this.switching = false;
                return;
            }
            this.previewSize = choosePreviewSize(mgr, id);
            runOnUiThread(new Runnable() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    CameraActivity.openCamera$lambda$34(CameraActivity.this);
                }
            });
            this.opening = true;
            mgr.openCamera(id, new AnonymousClass2(), handler);
        } catch (CameraAccessException e) {
            this.opening = false;
            TextureView textureView3 = this.texture;
            if (textureView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("texture");
            } else {
                textureView = textureView3;
            }
            textureView.setAlpha(1.0f);
            this.switching = false;
            setStatus("Camera access error");
        } catch (SecurityException e2) {
            this.opening = false;
            TextureView textureView4 = this.texture;
            if (textureView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("texture");
            } else {
                textureView = textureView4;
            }
            textureView.setAlpha(1.0f);
            this.switching = false;
        } catch (Exception e3) {
            this.opening = false;
            TextureView textureView5 = this.texture;
            if (textureView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("texture");
            } else {
                textureView = textureView5;
            }
            textureView.setAlpha(1.0f);
            this.switching = false;
            setStatus("Camera error");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openCamera$lambda$34(CameraActivity this$0) {
        TextureView textureView = this$0.texture;
        if (textureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("texture");
            textureView = null;
        }
        textureView.setScaleX(this$0.useFront ? -1.0f : 1.0f);
        this$0.fitPreview();
    }

    /* JADX INFO: renamed from: com.candy.assistant.CameraActivity$openCamera$2, reason: invalid class name */
    /* JADX INFO: compiled from: CameraActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/candy/assistant/CameraActivity$openCamera$2", "Landroid/hardware/camera2/CameraDevice$StateCallback;", "onOpened", "", "device", "Landroid/hardware/camera2/CameraDevice;", "onDisconnected", "onError", "error", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public final class AnonymousClass2 extends CameraDevice.StateCallback {
        AnonymousClass2() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice device) {
            Intrinsics.checkNotNullParameter(device, "device");
            CameraActivity.this.opening = false;
            CameraActivity.this.cameraDevice = device;
            CameraActivity.this.startPreview(device);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice device) {
            Intrinsics.checkNotNullParameter(device, "device");
            CameraActivity.this.opening = false;
            device.close();
            CameraActivity.this.cameraDevice = null;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice device, final int error) {
            Intrinsics.checkNotNullParameter(device, "device");
            CameraActivity.this.opening = false;
            device.close();
            CameraActivity.this.cameraDevice = null;
            CameraActivity cameraActivity = CameraActivity.this;
            final CameraActivity cameraActivity2 = CameraActivity.this;
            cameraActivity.runOnUiThread(new Runnable() { // from class: com.candy.assistant.CameraActivity$openCamera$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CameraActivity.AnonymousClass2.onError$lambda$0(cameraActivity2, error);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onError$lambda$0(CameraActivity this$0, int $error) {
            this$0.setStatus("Camera open nahi ho paya (" + $error + ")");
            TextureView textureView = this$0.texture;
            if (textureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("texture");
                textureView = null;
            }
            textureView.setAlpha(1.0f);
            this$0.switching = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPreview(CameraDevice device) {
        Size size = this.previewSize;
        if (size == null) {
            return;
        }
        TextureView textureView = this.texture;
        if (textureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("texture");
            textureView = null;
        }
        SurfaceTexture st = textureView.getSurfaceTexture();
        if (st == null) {
            return;
        }
        st.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(st);
        try {
            CaptureRequest.Builder $this$startPreview_u24lambda_u2435 = device.createCaptureRequest(1);
            $this$startPreview_u24lambda_u2435.addTarget(surface);
            $this$startPreview_u24lambda_u2435.set(CaptureRequest.CONTROL_AF_MODE, 4);
            Intrinsics.checkNotNullExpressionValue($this$startPreview_u24lambda_u2435, "apply(...)");
            device.createCaptureSession(CollectionsKt.listOf(surface), new AnonymousClass1($this$startPreview_u24lambda_u2435), this.camHandler);
        } catch (Exception e) {
            runOnUiThread(new Runnable() { // from class: com.candy.assistant.CameraActivity$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    CameraActivity.this.setStatus("Preview start nahi hua");
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.candy.assistant.CameraActivity$startPreview$1, reason: invalid class name */
    /* JADX INFO: compiled from: CameraActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/candy/assistant/CameraActivity$startPreview$1", "Landroid/hardware/camera2/CameraCaptureSession$StateCallback;", "onConfigured", "", "s", "Landroid/hardware/camera2/CameraCaptureSession;", "onConfigureFailed", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public final class AnonymousClass1 extends CameraCaptureSession.StateCallback {
        final /* synthetic */ CaptureRequest.Builder $req;

        AnonymousClass1(CaptureRequest.Builder $req) {
            this.$req = $req;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession s) {
            Intrinsics.checkNotNullParameter(s, "s");
            if (CameraActivity.this.cameraDevice == null) {
                s.close();
                return;
            }
            CameraActivity.this.session = s;
            try {
                s.setRepeatingRequest(this.$req.build(), null, CameraActivity.this.camHandler);
            } catch (Exception e) {
            }
            CameraActivity cameraActivity = CameraActivity.this;
            final CameraActivity cameraActivity2 = CameraActivity.this;
            cameraActivity.runOnUiThread(new Runnable() { // from class: com.candy.assistant.CameraActivity$startPreview$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CameraActivity.AnonymousClass1.onConfigured$lambda$0(cameraActivity2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onConfigured$lambda$0(CameraActivity this$0) {
            TextureView textureView = this$0.texture;
            if (textureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("texture");
                textureView = null;
            }
            textureView.animate().alpha(1.0f).setDuration(240L).start();
            this$0.switching = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onConfigureFailed$lambda$1(CameraActivity this$0) {
            this$0.setStatus("Preview start nahi hua");
            TextureView textureView = this$0.texture;
            if (textureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("texture");
                textureView = null;
            }
            textureView.setAlpha(1.0f);
            this$0.switching = false;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession s) {
            Intrinsics.checkNotNullParameter(s, "s");
            CameraActivity cameraActivity = CameraActivity.this;
            final CameraActivity cameraActivity2 = CameraActivity.this;
            cameraActivity.runOnUiThread(new Runnable() { // from class: com.candy.assistant.CameraActivity$startPreview$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    CameraActivity.AnonymousClass1.onConfigureFailed$lambda$1(cameraActivity2);
                }
            });
        }
    }

    private final void closeCamera() {
        try {
            CameraCaptureSession cameraCaptureSession = this.session;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.close();
            }
        } catch (Exception e) {
        }
        this.session = null;
        try {
            CameraDevice cameraDevice = this.cameraDevice;
            if (cameraDevice != null) {
                cameraDevice.close();
            }
        } catch (Exception e2) {
        }
        this.cameraDevice = null;
        this.opening = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fitPreview() {
        Size size = this.previewSize;
        if (size == null) {
            return;
        }
        FrameLayout frameLayout = this.host;
        TextureView textureView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
            frameLayout = null;
        }
        int hw = frameLayout.getWidth();
        FrameLayout frameLayout2 = this.host;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
            frameLayout2 = null;
        }
        int hh = frameLayout2.getHeight();
        if (hw <= 0 || hh <= 0) {
            return;
        }
        float aspect = size.getHeight() / size.getWidth();
        int w = hw;
        int h = MathKt.roundToInt(hw / aspect);
        if (h < hh) {
            h = hh;
            w = MathKt.roundToInt(hh * aspect);
        }
        TextureView textureView2 = this.texture;
        if (textureView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("texture");
            textureView2 = null;
        }
        ViewGroup.LayoutParams layoutParams = textureView2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) layoutParams;
        if (lp.width != w || lp.height != h) {
            lp.width = w;
            lp.height = h;
            lp.gravity = 17;
            TextureView textureView3 = this.texture;
            if (textureView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("texture");
            } else {
                textureView = textureView3;
            }
            textureView.setLayoutParams(lp);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture st, int width, int height) {
        Intrinsics.checkNotNullParameter(st, "st");
        if (hasCamera()) {
            openCamera();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture st, int width, int height) {
        Intrinsics.checkNotNullParameter(st, "st");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture st) {
        Intrinsics.checkNotNullParameter(st, "st");
        closeCamera();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture st) {
        Intrinsics.checkNotNullParameter(st, "st");
    }
}
