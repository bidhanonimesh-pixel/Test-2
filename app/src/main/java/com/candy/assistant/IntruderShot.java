package com.candy.assistant;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import com.sun.jna.Function;
import java.io.File;
import java.io.FileFilter;
import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: IntruderShot.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J$\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u000b0\u000eJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0012"}, d2 = {"Lcom/candy/assistant/IntruderShot;", "", "<init>", "()V", "dir", "Ljava/io/File;", "c", "Landroid/content/Context;", "files", "", "clear", "", "capture", "onDone", "Lkotlin/Function1;", "save", "bytes", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class IntruderShot {
    public static final IntruderShot INSTANCE = new IntruderShot();

    private IntruderShot() {
    }

    public final File dir(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        File it = new File(c.getApplicationContext().getFilesDir(), "intruders");
        it.mkdirs();
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean files$lambda$1(File f) {
        Intrinsics.checkNotNull(f);
        return Intrinsics.areEqual(FilesKt.getExtension(f), "jpg");
    }

    public final List<File> files(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Object[] $this$sortedByDescending$iv = dir(c).listFiles(new FileFilter() { // from class: com.candy.assistant.IntruderShot$$ExternalSyntheticLambda2
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return IntruderShot.files$lambda$1(file);
            }
        });
        if ($this$sortedByDescending$iv == null) {
            $this$sortedByDescending$iv = new File[0];
        }
        return ArraysKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.candy.assistant.IntruderShot$files$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                File it = (File) t2;
                File it2 = (File) t;
                return ComparisonsKt.compareValues(Long.valueOf(it.lastModified()), Long.valueOf(it2.lastModified()));
            }
        });
    }

    public final void clear(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Iterable $this$forEach$iv = files(c);
        for (Object element$iv : $this$forEach$iv) {
            File it = (File) element$iv;
            it.delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x010d: MOVE (r22 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY] A[D('reader' kotlin.jvm.internal.Ref$ObjectRef)]), block:B:43:0x010c */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x0116: MOVE (r22 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY] A[D('reader' kotlin.jvm.internal.Ref$ObjectRef)]), block:B:45:0x0115 */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x011f: MOVE (r22 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY] A[D('reader' kotlin.jvm.internal.Ref$ObjectRef)]), block:B:47:0x011e */
    /* JADX WARN: Type inference failed for: r0v12, types: [android.hardware.camera2.CameraManager] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v20, types: [android.os.Handler] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r4v16, types: [T, android.media.ImageReader, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    public final void capture(Context c, final Function1<? super File, Unit> onDone) {
        final Ref.ObjectRef reader;
        final Handler r11;
        Object obj;
        Ref.ObjectRef reader2;
        Ref.ObjectRef reader3;
        Ref.ObjectRef reader4;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        final Context app = c.getApplicationContext();
        byte[] frame = BrainCameraFrames.INSTANCE.getLatest();
        if (frame != null && BrainCameraFrames.INSTANCE.getLatestIsFront() && System.currentTimeMillis() - BrainCameraFrames.INSTANCE.getLatestAt() < AssistantStateMachine.STOP_TIMEOUT_MS) {
            Intrinsics.checkNotNull(app);
            onDone.invoke(save(app, frame));
            return;
        }
        if (app.checkSelfPermission("android.permission.CAMERA") != 0) {
            onDone.invoke(null);
            return;
        }
        final AtomicBoolean done = new AtomicBoolean(false);
        final HandlerThread thread = new HandlerThread("intruder-shot");
        thread.start();
        Handler h = new Handler(thread.getLooper());
        final Ref.ObjectRef cam = new Ref.ObjectRef();
        final Ref.ObjectRef reader5 = new Ref.ObjectRef();
        h.postDelayed(new Runnable() { // from class: com.candy.assistant.IntruderShot$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                IntruderShot.capture$finish(done, cam, reader5, thread, onDone, null);
            }
        }, 7000L);
        try {
            Object systemService = app.getSystemService(AssistantState.OWNER_CAMERA);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
            var r0 = (CameraManager) systemService;
            Object[] cameraIdList = r0.getCameraIdList();
            Intrinsics.checkNotNullExpressionValue(cameraIdList, "getCameraIdList(...)");
            Object[] $this$firstOrNull$iv = cameraIdList;
            int $i$f$firstOrNull = 0;
            int length = $this$firstOrNull$iv.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    obj = null;
                    break;
                }
                try {
                    Object element$iv = $this$firstOrNull$iv[i];
                    String it = (String) element$iv;
                    Object[] $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                    int $i$f$firstOrNull2 = $i$f$firstOrNull;
                    Integer num = (Integer) r0.getCameraCharacteristics(it).get(CameraCharacteristics.LENS_FACING);
                    if (num != null && num.intValue() == 0) {
                        obj = element$iv;
                        break;
                    } else {
                        i++;
                        $this$firstOrNull$iv = $this$firstOrNull$iv2;
                        $i$f$firstOrNull = $i$f$firstOrNull2;
                    }
                } catch (CameraAccessException e) {
                    reader = reader5;
                    capture$finish(done, cam, reader, thread, onDone, null);
                } catch (SecurityException e2) {
                    reader = reader5;
                    capture$finish(done, cam, reader, thread, onDone, null);
                } catch (Throwable th) {
                    reader = reader5;
                    r11 = h;
                    capture$finish(done, cam, reader, thread, onDone, null);
                }
            }
            String id = (String) obj;
            try {
                if (id == null) {
                    capture$finish(done, cam, reader5, thread, onDone, null);
                    return;
                }
                try {
                    Integer num2 = (Integer) r0.getCameraCharacteristics(id).get(CameraCharacteristics.SENSOR_ORIENTATION);
                    final int sensor = num2 != null ? num2.intValue() : 270;
                    final var NewInstance = ImageReader.newInstance(CameraActivity.FRAME_MAX_SIDE, 480, Function.MAX_NARGS, 1);
                    Intrinsics.checkNotNullExpressionValue(NewInstance, "newInstance(...)");
                    try {
                        reader5.element = NewInstance;
                        reader = reader5;
                        try {
                            NewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.candy.assistant.IntruderShot$$ExternalSyntheticLambda1
                                @Override // android.media.ImageReader.OnImageAvailableListener
                                public final void onImageAvailable(ImageReader imageReader) {
                                    IntruderShot.capture$lambda$7(app, done, cam, reader5, thread, onDone, imageReader);
                                }
                            }, h);
                            r11 = h;
                            try {
                                r0.openCamera(id, new CameraDevice.StateCallback() { // from class: com.candy.assistant.IntruderShot.capture.3
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                                    public void onOpened(CameraDevice d) {
                                        Intrinsics.checkNotNullParameter(d, "d");
                                        cam.element = d;
                                        try {
                                            d.createCaptureSession(CollectionsKt.listOf(NewInstance.getSurface()), new IntruderShot$capture$3$onOpened$1(r11, d, NewInstance, sensor, done, cam, reader, thread, onDone), r11);
                                        } catch (Throwable th2) {
                                            IntruderShot.capture$finish(done, cam, reader, thread, onDone, null);
                                        }
                                    }

                                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                                    public void onDisconnected(CameraDevice d) {
                                        Intrinsics.checkNotNullParameter(d, "d");
                                        IntruderShot.capture$finish(done, cam, reader, thread, onDone, null);
                                    }

                                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                                    public void onError(CameraDevice d, int error) {
                                        Intrinsics.checkNotNullParameter(d, "d");
                                        IntruderShot.capture$finish(done, cam, reader, thread, onDone, null);
                                    }
                                }, r11);
                            } catch (CameraAccessException e3) {
                                capture$finish(done, cam, reader, thread, onDone, null);
                            } catch (SecurityException e4) {
                                capture$finish(done, cam, reader, thread, onDone, null);
                            } catch (Throwable th2) {
                                capture$finish(done, cam, reader, thread, onDone, null);
                            }
                        } catch (CameraAccessException e5) {
                        } catch (SecurityException e6) {
                        } catch (Throwable th3) {
                            r11 = h;
                        }
                    } catch (CameraAccessException e7) {
                        reader = reader5;
                    } catch (SecurityException e8) {
                        reader = reader5;
                    } catch (Throwable th4) {
                        reader = reader5;
                        r11 = h;
                    }
                } catch (CameraAccessException e9) {
                    reader = reader5;
                } catch (SecurityException e10) {
                    reader = reader5;
                } catch (Throwable th5) {
                    r11 = h;
                    reader = reader5;
                }
            } catch (CameraAccessException e11) {
                reader = reader4;
            } catch (SecurityException e12) {
                reader = reader3;
            } catch (Throwable th6) {
                r11 = onDone;
                reader = reader2;
            }
        } catch (CameraAccessException e13) {
            reader = reader5;
        } catch (SecurityException e14) {
            reader = reader5;
        } catch (Throwable th7) {
            reader = reader5;
            r11 = h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void capture$finish(AtomicBoolean done, Ref.ObjectRef<CameraDevice> objectRef, Ref.ObjectRef<ImageReader> objectRef2, HandlerThread thread, Function1<? super File, Unit> function1, File f) {
        if (done.compareAndSet(false, true)) {
            try {
                CameraDevice cameraDevice = objectRef.element;
                if (cameraDevice != null) {
                    cameraDevice.close();
                }
            } catch (Throwable th) {
            }
            try {
                ImageReader imageReader = objectRef2.element;
                if (imageReader != null) {
                    imageReader.close();
                }
            } catch (Throwable th2) {
            }
            thread.quitSafely();
            function1.invoke(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void capture$lambda$7(Context $app, AtomicBoolean $done, Ref.ObjectRef $cam, Ref.ObjectRef $reader, HandlerThread $thread, Function1 $onDone, ImageReader rd) {
        Image img;
        try {
            img = rd.acquireLatestImage();
        } catch (Throwable th) {
            img = null;
        }
        if (img == null) {
            return;
        }
        ByteBuffer buf = img.getPlanes()[0].getBuffer();
        byte[] bytes = new byte[buf.remaining()];
        buf.get(bytes);
        img.close();
        IntruderShot intruderShot = INSTANCE;
        Intrinsics.checkNotNull($app);
        capture$finish($done, $cam, $reader, $thread, $onDone, intruderShot.save($app, bytes));
    }

    private final File save(Context c, byte[] bytes) {
        try {
            File f = new File(dir(c), "stranger_" + System.currentTimeMillis() + ".jpg");
            FilesKt.writeBytes(f, bytes);
            Iterable $this$forEach$iv = CollectionsKt.drop(files(c), 20);
            for (Object element$iv : $this$forEach$iv) {
                File it = (File) element$iv;
                it.delete();
            }
            return f;
        } catch (Throwable th) {
            return null;
        }
    }
}
