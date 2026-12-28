package com.candy.assistant;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.vosk.BuildConfig;

/* JADX INFO: compiled from: CharacterSlot.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020*H\u0002J\b\u0010,\u001a\u00020(H\u0002J\b\u0010-\u001a\u00020(H\u0002J\b\u0010.\u001a\u00020(H\u0002J\b\u0010/\u001a\u00020(H\u0002J\u0010\u00100\u001a\u00020(2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u00101\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u00102\u001a\u00020(2\u0006\u00103\u001a\u00020%H\u0016J\u0010\u00104\u001a\u00020(2\u0006\u00103\u001a\u00020%H\u0016J\u0010\u00105\u001a\u00020(2\u0006\u00106\u001a\u00020%H\u0016J\b\u00107\u001a\u00020(H\u0016J\b\u00108\u001a\u00020(H\u0016J\b\u00109\u001a\u00020(H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/candy/assistant/AutoCharacterProvider;", "Lcom/candy/assistant/CharacterProvider;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "host", "Landroid/widget/FrameLayout;", "video", "Lcom/candy/assistant/TextureVideoView;", "image", "Landroid/widget/ImageView;", "lottie", "Landroid/view/View;", "avatar", "Lcom/candy/assistant/AvatarView;", "anime", "Lcom/candy/assistant/AnimeAvatarView;", "mode", "", "videoRes", "", "imgIdle", "imgSpeak", "lottieIdle", "lottieSpeak", "lottieCurrent", "state", "Lcom/candy/assistant/VoiceState;", "theme", "Lcom/candy/assistant/CandyTheme;", "bob", "Landroid/animation/ValueAnimator;", "d", "", "id", "name", "", "type", "attach", "", "buildAnime", "", "buildLottie", "buildVideo", "fallbackFromVideo", "buildImage", "buildAvatar", "setState", "setTheme", "onUserText", "text", "onCandyText", "onCandyCue", "cue", "onPause", "onResume", BuildConfig.BUILD_TYPE, "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AutoCharacterProvider implements CharacterProvider {
    private AnimeAvatarView anime;
    private AvatarView avatar;
    private ValueAnimator bob;
    private final Context ctx;
    private final float d;
    private FrameLayout host;
    private ImageView image;
    private int imgIdle;
    private int imgSpeak;
    private View lottie;
    private int lottieCurrent;
    private int lottieIdle;
    private int lottieSpeak;
    private int mode;
    private VoiceState state;
    private CandyTheme theme;
    private TextureVideoView video;
    private int[] videoRes;

    public AutoCharacterProvider(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
        this.videoRes = new int[0];
        this.state = VoiceState.IDLE;
        this.theme = CandyThemes.INSTANCE.getAurora();
        this.d = this.ctx.getResources().getDisplayMetrics().density;
    }

    private final int id(String name, String type) {
        return this.ctx.getResources().getIdentifier(name, type, this.ctx.getPackageName());
    }

    @Override // com.candy.assistant.CharacterProvider
    public void attach(FrameLayout host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        host.removeAllViews();
        this.lottieIdle = id("mira_lottie_idle", "raw");
        this.lottieSpeak = id("mira_lottie_speaking", "raw");
        int[] $this$filter$iv = {id("anime1", "raw"), id("anime2", "raw")};
        Collection destination$iv$iv = new ArrayList();
        int length = $this$filter$iv.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int element$iv$iv = $this$filter$iv[i];
            if (element$iv$iv != 0) {
                destination$iv$iv.add(Integer.valueOf(element$iv$iv));
            }
            i++;
        }
        this.videoRes = CollectionsKt.toIntArray((List) destination$iv$iv);
        this.imgIdle = id("candy_character", "drawable");
        this.imgSpeak = id("candy_character_speaking", "drawable");
        if ((!CharacterConfig.INSTANCE.getAnimatedAvatar() || id("avatar_base", "drawable") == 0 || !buildAnime()) && (this.lottieIdle == 0 || !buildLottie())) {
            if (!(this.videoRes.length == 0)) {
                buildVideo();
            } else if (this.imgIdle != 0) {
                buildImage();
            } else {
                buildAvatar();
            }
        }
        setState(this.state);
    }

    private final boolean buildAnime() {
        AnimeAvatarView v = new AnimeAvatarView(this.ctx);
        if (!v.getUsable()) {
            return false;
        }
        v.setTheme(this.theme);
        this.anime = v;
        FrameLayout frameLayout = this.host;
        Intrinsics.checkNotNull(frameLayout);
        frameLayout.addView(v, new FrameLayout.LayoutParams(-1, -1));
        this.mode = 5;
        return true;
    }

    private final boolean buildLottie() {
        try {
            Class<?> cls = Class.forName("com.airbnb.lottie.LottieAnimationView");
            Object objNewInstance = cls.getConstructor(Context.class).newInstance(this.ctx);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type android.view.View");
            View v = (View) objNewInstance;
            cls.getMethod("setRepeatCount", Integer.TYPE).invoke(v, -1);
            FrameLayout frameLayout = this.host;
            Intrinsics.checkNotNull(frameLayout);
            frameLayout.addView(v, new FrameLayout.LayoutParams(-1, -1));
            this.lottie = v;
            this.mode = 1;
            return true;
        } catch (Throwable th) {
            this.lottie = null;
            return false;
        }
    }

    private final void buildVideo() {
        TextureVideoView v = new TextureVideoView(this.ctx);
        v.setCenterCrop(true);
        v.setOnError(new Function0() { // from class: com.candy.assistant.AutoCharacterProvider$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AutoCharacterProvider.buildVideo$lambda$3$lambda$2(AutoCharacterProvider.this);
            }
        });
        this.video = v;
        FrameLayout frameLayout = this.host;
        Intrinsics.checkNotNull(frameLayout);
        frameLayout.addView(v, new FrameLayout.LayoutParams(-1, -1));
        this.mode = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildVideo$lambda$3$lambda$2(final AutoCharacterProvider this$0) {
        FrameLayout frameLayout = this$0.host;
        if (frameLayout != null) {
            frameLayout.post(new Runnable() { // from class: com.candy.assistant.AutoCharacterProvider$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this$0.fallbackFromVideo();
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fallbackFromVideo() {
        TextureVideoView it = this.video;
        if (it != null) {
            it.release();
            FrameLayout frameLayout = this.host;
            if (frameLayout != null) {
                frameLayout.removeView(it);
            }
        }
        this.video = null;
        if (this.imgIdle != 0) {
            buildImage();
        } else {
            buildAvatar();
        }
        setState(this.state);
    }

    private final void buildImage() {
        final ImageView iv = new ImageView(this.ctx);
        iv.setScaleType(CharacterConfig.INSTANCE.getClipToCircle() ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_CENTER);
        iv.setImageResource(this.imgIdle);
        this.image = iv;
        FrameLayout frameLayout = this.host;
        Intrinsics.checkNotNull(frameLayout);
        frameLayout.addView(iv, new FrameLayout.LayoutParams(-1, -1));
        this.mode = 3;
        ValueAnimator $this$buildImage_u24lambda_u247 = ValueAnimator.ofFloat(0.0f, 1.0f);
        $this$buildImage_u24lambda_u247.setDuration(2600L);
        $this$buildImage_u24lambda_u247.setRepeatCount(-1);
        $this$buildImage_u24lambda_u247.setRepeatMode(2);
        $this$buildImage_u24lambda_u247.setInterpolator(new AccelerateDecelerateInterpolator());
        $this$buildImage_u24lambda_u247.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.candy.assistant.AutoCharacterProvider$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AutoCharacterProvider.buildImage$lambda$7$lambda$6(iv, AutoCharacterProvider.this, valueAnimator);
            }
        });
        $this$buildImage_u24lambda_u247.start();
        this.bob = $this$buildImage_u24lambda_u247;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildImage$lambda$7$lambda$6(ImageView $iv, AutoCharacterProvider this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float f = ((Float) animatedValue).floatValue();
        $iv.setTranslationY((-this$0.d) * 6.0f * f);
        $iv.setScaleX((f * 0.02f) + 1.0f);
        $iv.setScaleY((0.02f * f) + 1.0f);
    }

    private final void buildAvatar() {
        AvatarView a = new AvatarView(this.ctx);
        a.setTheme(this.theme);
        this.avatar = a;
        FrameLayout frameLayout = this.host;
        Intrinsics.checkNotNull(frameLayout);
        frameLayout.addView(a, new FrameLayout.LayoutParams(-1, -1));
        this.mode = 4;
    }

    @Override // com.candy.assistant.CharacterProvider
    public void setState(VoiceState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        boolean speaking = state == VoiceState.SPEAKING;
        switch (this.mode) {
            case 1:
                int res = (!speaking || this.lottieSpeak == 0) ? this.lottieIdle : this.lottieSpeak;
                View v = this.lottie;
                if (v != null && res != this.lottieCurrent) {
                    this.lottieCurrent = res;
                    try {
                        Class<?> cls = v.getClass();
                        cls.getMethod("setAnimation", Integer.TYPE).invoke(v, Integer.valueOf(res));
                        cls.getMethod("playAnimation", new Class[0]).invoke(v, new Object[0]);
                        break;
                    } catch (Throwable th) {
                    }
                }
                break;
            case 2:
                int res2 = (!speaking || this.videoRes.length < 2) ? this.videoRes[0] : this.videoRes[1];
                TextureVideoView textureVideoView = this.video;
                if (textureVideoView != null) {
                    textureVideoView.play(res2);
                }
                break;
            case 3:
                int res3 = (!speaking || this.imgSpeak == 0) ? this.imgIdle : this.imgSpeak;
                ImageView imageView = this.image;
                if (imageView != null) {
                    imageView.setImageResource(res3);
                }
                ValueAnimator valueAnimator = this.bob;
                if (valueAnimator != null) {
                    valueAnimator.setDuration(speaking ? 900L : 2600L);
                }
                break;
            case 4:
                AvatarView it = this.avatar;
                if (it != null) {
                    it.setListening(state != VoiceState.IDLE);
                    it.setSpeaking(speaking);
                }
                break;
            case 5:
                AnimeAvatarView animeAvatarView = this.anime;
                if (animeAvatarView != null) {
                    animeAvatarView.setVoiceState(state);
                }
                break;
        }
    }

    @Override // com.candy.assistant.CharacterProvider
    public void setTheme(CandyTheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.theme = theme;
        AvatarView avatarView = this.avatar;
        if (avatarView != null) {
            avatarView.setTheme(theme);
        }
        AnimeAvatarView animeAvatarView = this.anime;
        if (animeAvatarView != null) {
            animeAvatarView.setTheme(theme);
        }
    }

    @Override // com.candy.assistant.CharacterProvider
    public void onUserText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        AnimeAvatarView animeAvatarView = this.anime;
        if (animeAvatarView != null) {
            animeAvatarView.onUserText(text);
        }
    }

    @Override // com.candy.assistant.CharacterProvider
    public void onCandyText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        AnimeAvatarView animeAvatarView = this.anime;
        if (animeAvatarView != null) {
            animeAvatarView.onCandyText(text);
        }
    }

    @Override // com.candy.assistant.CharacterProvider
    public void onCandyCue(String cue) {
        Intrinsics.checkNotNullParameter(cue, "cue");
        AnimeAvatarView animeAvatarView = this.anime;
        if (animeAvatarView != null) {
            animeAvatarView.onCandyCue(cue);
        }
    }

    @Override // com.candy.assistant.CharacterProvider
    public void onPause() {
        TextureVideoView textureVideoView = this.video;
        if (textureVideoView != null) {
            textureVideoView.pausePlayback();
        }
        AnimeAvatarView animeAvatarView = this.anime;
        if (animeAvatarView != null) {
            animeAvatarView.pause();
        }
    }

    @Override // com.candy.assistant.CharacterProvider
    public void onResume() {
        TextureVideoView textureVideoView = this.video;
        if (textureVideoView != null) {
            textureVideoView.resumePlayback();
        }
        AnimeAvatarView animeAvatarView = this.anime;
        if (animeAvatarView != null) {
            animeAvatarView.resume();
        }
    }

    @Override // com.candy.assistant.CharacterProvider
    public void release() {
        ValueAnimator valueAnimator = this.bob;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.bob = null;
        TextureVideoView textureVideoView = this.video;
        if (textureVideoView != null) {
            textureVideoView.release();
        }
        AnimeAvatarView animeAvatarView = this.anime;
        if (animeAvatarView != null) {
            animeAvatarView.release();
        }
        this.anime = null;
    }
}
