package com.candy.assistant;

import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.vosk.BuildConfig;

/* JADX INFO: compiled from: CharacterSlot.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¨\u0006\u0015"}, d2 = {"Lcom/candy/assistant/CharacterProvider;", "", "attach", "", "host", "Landroid/widget/FrameLayout;", "setState", "state", "Lcom/candy/assistant/VoiceState;", "setTheme", "theme", "Lcom/candy/assistant/CandyTheme;", "onPause", "onResume", BuildConfig.BUILD_TYPE, "onUserText", "text", "", "onCandyText", "onCandyCue", "cue", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public interface CharacterProvider {
    void attach(FrameLayout host);

    void onCandyCue(String cue);

    void onCandyText(String text);

    void onPause();

    void onResume();

    void onUserText(String text);

    void release();

    void setState(VoiceState state);

    void setTheme(CandyTheme theme);

    /* JADX INFO: compiled from: CharacterSlot.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class DefaultImpls {
        public static void onUserText(CharacterProvider $this, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
        }

        public static void onCandyText(CharacterProvider $this, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
        }

        public static void onCandyCue(CharacterProvider $this, String cue) {
            Intrinsics.checkNotNullParameter(cue, "cue");
        }
    }
}
