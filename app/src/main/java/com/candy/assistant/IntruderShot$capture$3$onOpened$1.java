package com.candy.assistant;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: IntruderShot.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/candy/assistant/IntruderShot$capture$3$onOpened$1", "Landroid/hardware/camera2/CameraCaptureSession$StateCallback;", "onConfigured", "", "s", "Landroid/hardware/camera2/CameraCaptureSession;", "onConfigureFailed", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class IntruderShot$capture$3$onOpened$1 extends CameraCaptureSession.StateCallback {
    final /* synthetic */ Ref.ObjectRef<CameraDevice> $cam;
    final /* synthetic */ CameraDevice $d;
    final /* synthetic */ AtomicBoolean $done;
    final /* synthetic */ Handler $h;
    final /* synthetic */ Function1<File, Unit> $onDone;
    final /* synthetic */ ImageReader $r;
    final /* synthetic */ Ref.ObjectRef<ImageReader> $reader;
    final /* synthetic */ int $sensor;
    final /* synthetic */ HandlerThread $thread;

    /* JADX WARN: Multi-variable type inference failed */
    IntruderShot$capture$3$onOpened$1(Handler $h, CameraDevice $d, ImageReader $r, int $sensor, AtomicBoolean $done, Ref.ObjectRef<CameraDevice> objectRef, Ref.ObjectRef<ImageReader> objectRef2, HandlerThread $thread, Function1<? super File, Unit> function1) {
        this.$h = $h;
        this.$d = $d;
        this.$r = $r;
        this.$sensor = $sensor;
        this.$done = $done;
        this.$cam = objectRef;
        this.$reader = objectRef2;
        this.$thread = $thread;
        this.$onDone = (Function1<File, Unit>) function1;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigured(final CameraCaptureSession s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Handler handler = this.$h;
        final CameraDevice cameraDevice = this.$d;
        final ImageReader imageReader = this.$r;
        final int i = this.$sensor;
        final Handler handler2 = this.$h;
        final AtomicBoolean atomicBoolean = this.$done;
        final Ref.ObjectRef<CameraDevice> objectRef = this.$cam;
        final Ref.ObjectRef<ImageReader> objectRef2 = this.$reader;
        final HandlerThread handlerThread = this.$thread;
        final Function1<File, Unit> function1 = this.$onDone;
        handler.postDelayed(new Runnable() { // from class: com.candy.assistant.IntruderShot$capture$3$onOpened$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                IntruderShot$capture$3$onOpened$1.onConfigured$lambda$0(cameraDevice, imageReader, i, s, handler2, atomicBoolean, objectRef, objectRef2, handlerThread, function1);
            }
        }, 700L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfigured$lambda$0(CameraDevice $d, ImageReader $r, int $sensor, CameraCaptureSession $s, Handler $h, AtomicBoolean $done, Ref.ObjectRef $cam, Ref.ObjectRef $reader, HandlerThread $thread, Function1 $onDone) {
        try {
            CaptureRequest.Builder rb = $d.createCaptureRequest(2);
            Intrinsics.checkNotNullExpressionValue(rb, "createCaptureRequest(...)");
            rb.addTarget($r.getSurface());
            rb.set(CaptureRequest.JPEG_ORIENTATION, Integer.valueOf($sensor));
            try {
                $s.capture(rb.build(), null, $h);
            } catch (Throwable th) {
                IntruderShot.capture$finish($done, $cam, $reader, $thread, $onDone, null);
            }
        } catch (Throwable th2) {
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigureFailed(CameraCaptureSession s) {
        Intrinsics.checkNotNullParameter(s, "s");
        IntruderShot.capture$finish(this.$done, this.$cam, this.$reader, this.$thread, this.$onDone, null);
    }
}
