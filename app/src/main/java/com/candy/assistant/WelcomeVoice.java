package com.candy.assistant;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.vosk.BuildConfig;

/* JADX INFO: compiled from: WelcomeVoice.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0018\u001a\u00020\u0010J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aJ\b\u0010\u001c\u001a\u00020\u001aH\u0002R\u0018\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\n \u0007*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/candy/assistant/WelcomeVoice;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", AssistantState.OWNER_APP, "kotlin.jvm.PlatformType", "Landroid/content/Context;", BrainRecordService.EXTRA_AUDIO, "Landroid/media/AudioManager;", "player", "Landroid/media/MediaPlayer;", "focusRequest", "Landroid/media/AudioFocusRequest;", "released", "", "attrs", "Landroid/media/AudioAttributes;", "Landroid/media/AudioAttributes;", "focusListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "isPlaying", "()Z", "playIfFirstLaunch", "stop", "", BuildConfig.BUILD_TYPE, "cleanup", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class WelcomeVoice {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_DONE = "welcome_played";
    private static final String PREFS = "candy_welcome_prefs";
    private static volatile boolean attempted;
    private final Context app;
    private final AudioAttributes attrs;
    private final AudioManager audio;
    private final AudioManager.OnAudioFocusChangeListener focusListener;
    private AudioFocusRequest focusRequest;
    private MediaPlayer player;
    private boolean released;

    public WelcomeVoice(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.app = context.getApplicationContext();
        Object systemService = this.app.getSystemService(BrainRecordService.EXTRA_AUDIO);
        this.audio = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        this.attrs = new AudioAttributes.Builder().setUsage(1).setContentType(1).build();
        this.focusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.candy.assistant.WelcomeVoice$$ExternalSyntheticLambda3
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                WelcomeVoice.focusListener$lambda$0(WelcomeVoice.this, i);
            }
        };
    }

    /* JADX INFO: compiled from: WelcomeVoice.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/candy/assistant/WelcomeVoice$Companion;", "", "<init>", "()V", "PREFS", "", "KEY_DONE", "attempted", "", "isDone", "ctx", "Landroid/content/Context;", "markDone", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isDone(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                return ctx.getApplicationContext().getSharedPreferences(WelcomeVoice.PREFS, 0).getBoolean(WelcomeVoice.KEY_DONE, false);
            } catch (Throwable th) {
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void markDone(Context ctx) {
            try {
                ctx.getApplicationContext().getSharedPreferences(WelcomeVoice.PREFS, 0).edit().putBoolean(WelcomeVoice.KEY_DONE, true).apply();
            } catch (Throwable th) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void focusListener$lambda$0(WelcomeVoice this$0, int change) {
        switch (change) {
            case -3:
                try {
                    MediaPlayer mediaPlayer = this$0.player;
                    if (mediaPlayer != null) {
                        mediaPlayer.setVolume(0.3f, 0.3f);
                    }
                    break;
                } catch (Throwable th) {
                }
                break;
            case -2:
            case -1:
                this$0.stop();
                break;
            case 1:
                try {
                    MediaPlayer mediaPlayer2 = this$0.player;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.setVolume(1.0f, 1.0f);
                    }
                } catch (Throwable th2) {
                    return;
                }
                break;
        }
    }

    public final boolean isPlaying() {
        return this.player != null;
    }

    public final boolean playIfFirstLaunch() {
        if (!this.released && this.player == null && !attempted) {
            Companion companion = INSTANCE;
            Context app = this.app;
            Intrinsics.checkNotNullExpressionValue(app, "app");
            if (!companion.isDone(app)) {
                attempted = true;
                AudioManager am = this.audio;
                if (am == null || am.getMode() != 0) {
                    return false;
                }
                AudioFocusRequest req = new AudioFocusRequest.Builder(2).setAudioAttributes(this.attrs).setOnAudioFocusChangeListener(this.focusListener).setAcceptsDelayedFocusGain(false).build();
                if (am.requestAudioFocus(req) != 1) {
                    return false;
                }
                this.focusRequest = req;
                try {
                    MediaPlayer mp = new MediaPlayer();
                    this.player = mp;
                    mp.setAudioAttributes(this.attrs);
                    AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.app.getResources().openRawResourceFd(R.raw.candy_welcome);
                    try {
                        AssetFileDescriptor fd = assetFileDescriptorOpenRawResourceFd;
                        mp.setDataSource(fd.getFileDescriptor(), fd.getStartOffset(), fd.getLength());
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(assetFileDescriptorOpenRawResourceFd, null);
                        mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.candy.assistant.WelcomeVoice$$ExternalSyntheticLambda0
                            @Override // android.media.MediaPlayer.OnPreparedListener
                            public final void onPrepared(MediaPlayer mediaPlayer) {
                                WelcomeVoice.playIfFirstLaunch$lambda$2(WelcomeVoice.this, mediaPlayer);
                            }
                        });
                        mp.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.candy.assistant.WelcomeVoice$$ExternalSyntheticLambda1
                            @Override // android.media.MediaPlayer.OnCompletionListener
                            public final void onCompletion(MediaPlayer mediaPlayer) {
                                WelcomeVoice.playIfFirstLaunch$lambda$3(WelcomeVoice.this, mediaPlayer);
                            }
                        });
                        mp.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.candy.assistant.WelcomeVoice$$ExternalSyntheticLambda2
                            @Override // android.media.MediaPlayer.OnErrorListener
                            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                                return WelcomeVoice.playIfFirstLaunch$lambda$4(WelcomeVoice.this, mediaPlayer, i, i2);
                            }
                        });
                        mp.prepareAsync();
                        return true;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(assetFileDescriptorOpenRawResourceFd, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    cleanup();
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playIfFirstLaunch$lambda$2(WelcomeVoice this$0, MediaPlayer m) {
        if (this$0.released || this$0.player != m) {
            return;
        }
        try {
            m.start();
        } catch (Throwable th) {
            this$0.cleanup();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playIfFirstLaunch$lambda$3(WelcomeVoice this$0, MediaPlayer m) {
        if (this$0.player == m) {
            Companion companion = INSTANCE;
            Context app = this$0.app;
            Intrinsics.checkNotNullExpressionValue(app, "app");
            companion.markDone(app);
            this$0.cleanup();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playIfFirstLaunch$lambda$4(WelcomeVoice this$0, MediaPlayer m, int i, int i2) {
        if (this$0.player == m) {
            this$0.cleanup();
            return true;
        }
        return true;
    }

    public final void stop() {
        cleanup();
    }

    public final void release() {
        this.released = true;
        cleanup();
    }

    private final void cleanup() {
        MediaPlayer mp = this.player;
        this.player = null;
        if (mp != null) {
            try {
                mp.setOnPreparedListener(null);
                mp.setOnCompletionListener(null);
                mp.setOnErrorListener(null);
            } catch (Throwable th) {
            }
            try {
                if (mp.isPlaying()) {
                    mp.stop();
                }
            } catch (Throwable th2) {
            }
            try {
                mp.reset();
            } catch (Throwable th3) {
            }
            try {
                mp.release();
            } catch (Throwable th4) {
            }
        }
        AudioFocusRequest fr = this.focusRequest;
        this.focusRequest = null;
        if (fr != null) {
            try {
                AudioManager audioManager = this.audio;
                if (audioManager != null) {
                    audioManager.abandonAudioFocusRequest(fr);
                }
            } catch (Throwable th5) {
            }
        }
    }
}
