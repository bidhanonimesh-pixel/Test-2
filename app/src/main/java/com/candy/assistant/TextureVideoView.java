package com.candy.assistant;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import android.view.TextureView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.vosk.BuildConfig;

/* JADX INFO: compiled from: CharacterSlot.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010*\u001a\u00020\t2\b\b\u0002\u0010+\u001a\u00020\u000fJ\u000e\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u001cJ\u000e\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020 J\b\u00102\u001a\u00020\tH\u0002J\b\u00103\u001a\u00020\tH\u0002J\b\u00104\u001a\u00020\tH\u0002J(\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u001cH\u0014J\u000e\u0010:\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u001cJ\u000e\u0010;\u001a\u00020\u000f2\u0006\u00101\u001a\u00020 J\u0006\u0010<\u001a\u00020\tJ\u0006\u0010=\u001a\u00020\tJ\b\u0010>\u001a\u00020\tH\u0002J\u0006\u0010?\u001a\u00020\tJ \u0010@\u001a\u00020\t2\u0006\u0010A\u001a\u00020B2\u0006\u00106\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001cH\u0016J \u0010C\u001a\u00020\t2\u0006\u0010A\u001a\u00020B2\u0006\u00106\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001cH\u0016J\u0010\u0010D\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020BH\u0016J\u0010\u0010E\u001a\u00020\t2\u0006\u0010A\u001a\u00020BH\u0016R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0011\"\u0004\b$\u0010\u0013R\"\u0010%\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u000b\"\u0004\b'\u0010\rR\u000e\u0010(\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/candy/assistant/TextureVideoView;", "Landroid/view/TextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onError", "Lkotlin/Function0;", "", "getOnError", "()Lkotlin/jvm/functions/Function0;", "setOnError", "(Lkotlin/jvm/functions/Function0;)V", "centerCrop", "", "getCenterCrop", "()Z", "setCenterCrop", "(Z)V", "onFirstFrame", "getOnFirstFrame", "setOnFirstFrame", "mp", "Landroid/media/MediaPlayer;", "surface", "Landroid/view/Surface;", "pendingRes", "", "prepared", "currentRes", "pendingPath", "", "currentPath", "loop", "getLoop", "setLoop", "onCompleted", "getOnCompleted", "setOnCompleted", "vw", "vh", "enableChromaKey", "shifted", "keyShifted", "keyApplied", "play", "resId", "playFile", "path", "startPlayer", "fail", "applyTransform", "onSizeChanged", "w", "h", "ow", "oh", "hasRes", "hasPath", "pausePlayback", "resumePlayback", "releasePlayer", BuildConfig.BUILD_TYPE, "onSurfaceTextureAvailable", "st", "Landroid/graphics/SurfaceTexture;", "onSurfaceTextureSizeChanged", "onSurfaceTextureDestroyed", "onSurfaceTextureUpdated", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class TextureVideoView extends TextureView implements TextureView.SurfaceTextureListener {
    private boolean centerCrop;
    private String currentPath;
    private int currentRes;
    private boolean keyApplied;
    private boolean keyShifted;
    private boolean loop;
    private MediaPlayer mp;
    private Function0<Unit> onCompleted;
    private Function0<Unit> onError;
    private Function0<Unit> onFirstFrame;
    private String pendingPath;
    private int pendingRes;
    private boolean prepared;
    private Surface surface;
    private int vh;
    private int vw;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextureVideoView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.centerCrop = true;
        this.loop = true;
        setSurfaceTextureListener(this);
        setOpaque(false);
    }

    public final Function0<Unit> getOnError() {
        return this.onError;
    }

    public final void setOnError(Function0<Unit> function0) {
        this.onError = function0;
    }

    public final boolean getCenterCrop() {
        return this.centerCrop;
    }

    public final void setCenterCrop(boolean z) {
        this.centerCrop = z;
    }

    public final Function0<Unit> getOnFirstFrame() {
        return this.onFirstFrame;
    }

    public final void setOnFirstFrame(Function0<Unit> function0) {
        this.onFirstFrame = function0;
    }

    public final boolean getLoop() {
        return this.loop;
    }

    public final void setLoop(boolean z) {
        this.loop = z;
    }

    public final Function0<Unit> getOnCompleted() {
        return this.onCompleted;
    }

    public final void setOnCompleted(Function0<Unit> function0) {
        this.onCompleted = function0;
    }

    public static /* synthetic */ void enableChromaKey$default(TextureVideoView textureVideoView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        textureVideoView.enableChromaKey(z);
    }

    public final void enableChromaKey(boolean shifted) {
        if (this.keyShifted == shifted && this.keyApplied) {
            return;
        }
        this.keyShifted = shifted;
        this.keyApplied = true;
        ColorMatrix cm = shifted ? new ColorMatrix(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 16.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 7.96875f, -15.9375f, 7.96875f, 0.0f, 223.125f}) : new ColorMatrix(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 3.1875f, -6.375f, 3.1875f, 0.0f, 446.25f});
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(cm));
        setLayerType(2, paint);
    }

    public final void play(int resId) {
        if (resId == 0) {
            Function0<Unit> function0 = this.onError;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (resId == this.currentRes && this.currentPath == null && this.prepared) {
            return;
        }
        this.pendingRes = resId;
        this.pendingPath = null;
        if (this.surface != null) {
            startPlayer();
        }
    }

    public final void playFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (Intrinsics.areEqual(path, this.currentPath) && this.prepared) {
            return;
        }
        this.pendingPath = path;
        this.pendingRes = 0;
        if (this.surface != null) {
            startPlayer();
        }
    }

    private final void startPlayer() {
        int res = this.pendingRes;
        String path = this.pendingPath;
        if (res == 0 && path == null) {
            return;
        }
        releasePlayer();
        try {
            MediaPlayer p = new MediaPlayer();
            this.mp = p;
            this.currentRes = res;
            this.currentPath = path;
            if (path != null) {
                p.setDataSource(path);
            } else {
                AssetFileDescriptor afd = getResources().openRawResourceFd(res);
                p.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
                afd.close();
            }
            p.setSurface(this.surface);
            p.setLooping(this.loop);
            p.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.candy.assistant.TextureVideoView$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    TextureVideoView.startPlayer$lambda$1(TextureVideoView.this, mediaPlayer);
                }
            });
            p.setVolume(0.0f, 0.0f);
            p.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.candy.assistant.TextureVideoView$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
                public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
                    TextureVideoView.startPlayer$lambda$2(TextureVideoView.this, mediaPlayer, i, i2);
                }
            });
            p.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.candy.assistant.TextureVideoView$$ExternalSyntheticLambda2
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    TextureVideoView.startPlayer$lambda$3(TextureVideoView.this, mediaPlayer);
                }
            });
            p.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.candy.assistant.TextureVideoView$$ExternalSyntheticLambda3
                @Override // android.media.MediaPlayer.OnInfoListener
                public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                    return TextureVideoView.startPlayer$lambda$4(TextureVideoView.this, mediaPlayer, i, i2);
                }
            });
            p.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.candy.assistant.TextureVideoView$$ExternalSyntheticLambda4
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                    return TextureVideoView.startPlayer$lambda$5(TextureVideoView.this, mediaPlayer, i, i2);
                }
            });
            p.prepareAsync();
        } catch (Throwable th) {
            fail();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPlayer$lambda$1(TextureVideoView this$0, MediaPlayer it) {
        Function0<Unit> function0;
        if (this$0.loop || (function0 = this$0.onCompleted) == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPlayer$lambda$2(TextureVideoView this$0, MediaPlayer mediaPlayer, int w, int h) {
        this$0.vw = w;
        this$0.vh = h;
        this$0.applyTransform();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPlayer$lambda$3(TextureVideoView this$0, MediaPlayer m) {
        try {
            m.start();
            this$0.prepared = true;
        } catch (Throwable th) {
            this$0.fail();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startPlayer$lambda$4(TextureVideoView this$0, MediaPlayer mediaPlayer, int what, int i) {
        Function0<Unit> function0;
        if (what != 3 || (function0 = this$0.onFirstFrame) == null) {
            return false;
        }
        function0.invoke();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startPlayer$lambda$5(TextureVideoView this$0, MediaPlayer mediaPlayer, int i, int i2) {
        this$0.fail();
        return true;
    }

    private final void fail() {
        releasePlayer();
        Function0<Unit> function0 = this.onError;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void applyTransform() {
        if (this.vw <= 0 || this.vh <= 0 || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float w = getWidth();
        float h = getHeight();
        float fit = this.centerCrop ? Math.max(w / this.vw, h / this.vh) : Math.min(w / this.vw, h / this.vh);
        Matrix m = new Matrix();
        m.setScale((this.vw * fit) / w, (this.vh * fit) / h, w / 2.0f, h / 2.0f);
        setTransform(m);
    }

    @Override // android.view.TextureView, android.view.View
    protected void onSizeChanged(int w, int h, int ow, int oh) {
        super.onSizeChanged(w, h, ow, oh);
        applyTransform();
    }

    public final boolean hasRes(int resId) {
        return resId == this.currentRes && this.currentPath == null && this.prepared;
    }

    public final boolean hasPath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return Intrinsics.areEqual(path, this.currentPath) && this.prepared;
    }

    public final void pausePlayback() {
        MediaPlayer mediaPlayer;
        try {
            if (!this.prepared || (mediaPlayer = this.mp) == null) {
                return;
            }
            mediaPlayer.pause();
        } catch (Throwable th) {
        }
    }

    public final void resumePlayback() {
        MediaPlayer mediaPlayer;
        try {
            if (!this.prepared || (mediaPlayer = this.mp) == null) {
                return;
            }
            mediaPlayer.start();
        } catch (Throwable th) {
        }
    }

    private final void releasePlayer() {
        try {
            MediaPlayer mediaPlayer = this.mp;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Throwable th) {
        }
        this.mp = null;
        this.prepared = false;
    }

    public final void release() {
        releasePlayer();
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
        }
        this.surface = null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture st, int w, int h) {
        Intrinsics.checkNotNullParameter(st, "st");
        this.surface = new Surface(st);
        if (this.pendingRes != 0 || this.pendingPath != null) {
            startPlayer();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture st, int w, int h) {
        Intrinsics.checkNotNullParameter(st, "st");
        applyTransform();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture st) {
        Intrinsics.checkNotNullParameter(st, "st");
        releasePlayer();
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
        }
        this.surface = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture st) {
        Intrinsics.checkNotNullParameter(st, "st");
    }
}
