package com.candy.assistant;

import kotlin.Metadata;

/* JADX INFO: compiled from: CharacterSlot.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/candy/assistant/CharacterConfig;", "", "<init>", "()V", "animatedAvatar", "", "getAnimatedAvatar", "()Z", "setAnimatedAvatar", "(Z)V", "clipToCircle", "getClipToCircle", "setClipToCircle", "portalScale", "", "getPortalScale", "()F", "setPortalScale", "(F)V", "freeScale", "getFreeScale", "setFreeScale", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CharacterConfig {
    private static boolean clipToCircle;
    public static final CharacterConfig INSTANCE = new CharacterConfig();
    private static boolean animatedAvatar = true;
    private static float portalScale = 0.92f;
    private static float freeScale = 1.35f;

    private CharacterConfig() {
    }

    public final boolean getAnimatedAvatar() {
        return animatedAvatar;
    }

    public final void setAnimatedAvatar(boolean z) {
        animatedAvatar = z;
    }

    public final boolean getClipToCircle() {
        return clipToCircle;
    }

    public final void setClipToCircle(boolean z) {
        clipToCircle = z;
    }

    public final float getPortalScale() {
        return portalScale;
    }

    public final void setPortalScale(float f) {
        portalScale = f;
    }

    public final float getFreeScale() {
        return freeScale;
    }

    public final void setFreeScale(float f) {
        freeScale = f;
    }
}
