package com.candy.assistant;

import android.app.ActivityManager;
import android.content.Context;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AudioCaps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0017\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0082\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/candy/assistant/AudioCaps;", "", "<init>", "()V", "cached", "Lcom/candy/assistant/AudioCaps$Profile;", "profile", "c", "Landroid/content/Context;", "useNoiseSuppressor", "", "safe", "f", "Lkotlin/Function0;", "Tier", "Profile", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AudioCaps {
    public static final AudioCaps INSTANCE = new AudioCaps();
    private static volatile Profile cached;

    /* JADX INFO: compiled from: AudioCaps.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Tier.values().length];
            try {
                iArr[Tier.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Tier.MID.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Tier.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: AudioCaps.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/candy/assistant/AudioCaps$Tier;", "", "<init>", "(Ljava/lang/String;I)V", "LOW", "MID", "HIGH", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public enum Tier {
        LOW,
        MID,
        HIGH;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Tier> getEntries() {
            return $ENTRIES;
        }
    }

    private AudioCaps() {
    }

    /* JADX INFO: compiled from: AudioCaps.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010\"\u001a\u00020#J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\u0081\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005HÆ\u0001J\u0013\u00101\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0005HÖ\u0001J\t\u00104\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016¨\u00065"}, d2 = {"Lcom/candy/assistant/AudioCaps$Profile;", "", "tier", "Lcom/candy/assistant/AudioCaps$Tier;", "cores", "", "memClassMb", "lowRam", "", "sdk", "aec", "ns", "agc", "maxSegmentMs", "maxPending", "minSpeechMs", "hangoverMs", "<init>", "(Lcom/candy/assistant/AudioCaps$Tier;IIZIZZZIIII)V", "getTier", "()Lcom/candy/assistant/AudioCaps$Tier;", "getCores", "()I", "getMemClassMb", "getLowRam", "()Z", "getSdk", "getAec", "getNs", "getAgc", "getMaxSegmentMs", "getMaxPending", "getMinSpeechMs", "getHangoverMs", "summary", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final /* data */ class Profile {
        private final boolean aec;
        private final boolean agc;
        private final int cores;
        private final int hangoverMs;
        private final boolean lowRam;
        private final int maxPending;
        private final int maxSegmentMs;
        private final int memClassMb;
        private final int minSpeechMs;
        private final boolean ns;
        private final int sdk;
        private final Tier tier;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Tier component1() {
            return this.tier;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final int component10() {
            return this.maxPending;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final int component11() {
            return this.minSpeechMs;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final int component12() {
            return this.hangoverMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int component2() {
            return this.cores;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int component3() {
            return this.memClassMb;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean component4() {
            return this.lowRam;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int component5() {
            return this.sdk;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean component6() {
            return this.aec;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean component7() {
            return this.ns;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean component8() {
            return this.agc;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int component9() {
            return this.maxSegmentMs;
        }

        public final Profile copy(Tier tier, int cores, int memClassMb, boolean lowRam, int sdk, boolean aec, boolean ns, boolean agc, int maxSegmentMs, int maxPending, int minSpeechMs, int hangoverMs) {
            Intrinsics.checkNotNullParameter(tier, "tier");
            return new Profile(tier, cores, memClassMb, lowRam, sdk, aec, ns, agc, maxSegmentMs, maxPending, minSpeechMs, hangoverMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Profile)) {
                return false;
            }
            Profile profile = (Profile) other;
            return this.tier == profile.tier && this.cores == profile.cores && this.memClassMb == profile.memClassMb && this.lowRam == profile.lowRam && this.sdk == profile.sdk && this.aec == profile.aec && this.ns == profile.ns && this.agc == profile.agc && this.maxSegmentMs == profile.maxSegmentMs && this.maxPending == profile.maxPending && this.minSpeechMs == profile.minSpeechMs && this.hangoverMs == profile.hangoverMs;
        }

        public int hashCode() {
            return (((((((((((((((((((((this.tier.hashCode() * 31) + Integer.hashCode(this.cores)) * 31) + Integer.hashCode(this.memClassMb)) * 31) + Boolean.hashCode(this.lowRam)) * 31) + Integer.hashCode(this.sdk)) * 31) + Boolean.hashCode(this.aec)) * 31) + Boolean.hashCode(this.ns)) * 31) + Boolean.hashCode(this.agc)) * 31) + Integer.hashCode(this.maxSegmentMs)) * 31) + Integer.hashCode(this.maxPending)) * 31) + Integer.hashCode(this.minSpeechMs)) * 31) + Integer.hashCode(this.hangoverMs);
        }

        public String toString() {
            return "Profile(tier=" + this.tier + ", cores=" + this.cores + ", memClassMb=" + this.memClassMb + ", lowRam=" + this.lowRam + ", sdk=" + this.sdk + ", aec=" + this.aec + ", ns=" + this.ns + ", agc=" + this.agc + ", maxSegmentMs=" + this.maxSegmentMs + ", maxPending=" + this.maxPending + ", minSpeechMs=" + this.minSpeechMs + ", hangoverMs=" + this.hangoverMs + ")";
        }

        public Profile(Tier tier, int cores, int memClassMb, boolean lowRam, int sdk, boolean aec, boolean ns, boolean agc, int maxSegmentMs, int maxPending, int minSpeechMs, int hangoverMs) {
            Intrinsics.checkNotNullParameter(tier, "tier");
            this.tier = tier;
            this.cores = cores;
            this.memClassMb = memClassMb;
            this.lowRam = lowRam;
            this.sdk = sdk;
            this.aec = aec;
            this.ns = ns;
            this.agc = agc;
            this.maxSegmentMs = maxSegmentMs;
            this.maxPending = maxPending;
            this.minSpeechMs = minSpeechMs;
            this.hangoverMs = hangoverMs;
        }

        public final int getCores() {
            return this.cores;
        }

        public final boolean getLowRam() {
            return this.lowRam;
        }

        public final int getMemClassMb() {
            return this.memClassMb;
        }

        public final int getSdk() {
            return this.sdk;
        }

        public final Tier getTier() {
            return this.tier;
        }

        public final boolean getAec() {
            return this.aec;
        }

        public final boolean getAgc() {
            return this.agc;
        }

        public final boolean getNs() {
            return this.ns;
        }

        public final int getMaxSegmentMs() {
            return this.maxSegmentMs;
        }

        public final int getMaxPending() {
            return this.maxPending;
        }

        public final int getMinSpeechMs() {
            return this.minSpeechMs;
        }

        public final int getHangoverMs() {
            return this.hangoverMs;
        }

        public final String summary() {
            return "tier=" + this.tier + " cores=" + this.cores + " mem=" + this.memClassMb + "MB lowRam=" + this.lowRam + " sdk=" + this.sdk + " AEC=" + this.aec + " NS=" + this.ns + " AGC=" + this.agc;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ec  */
    public final Profile profile(Context c) {
        int iAvailableProcessors;
        int mem;
        boolean low;
        Tier tier;
        boolean zIsAvailable;
        boolean zIsAvailable2;
        boolean zIsAvailable3;
        int i;
        int i2;
        int cores;
        int i3;
        Intrinsics.checkNotNullParameter(c, "c");
        Profile it = cached;
        if (it != null) {
            return it;
        }
        int i4 = 4;
        try {
            iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        } catch (Throwable th) {
            iAvailableProcessors = 4;
        }
        int cores2 = iAvailableProcessors;
        int mem2 = 128;
        try {
            Object systemService = c.getApplicationContext().getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager am = (ActivityManager) systemService;
            mem2 = am.getMemoryClass();
            boolean low2 = am.isLowRamDevice();
            mem = mem2;
            low = low2;
        } catch (Throwable th2) {
            mem = mem2;
            low = false;
        }
        int sdk = Build.VERSION.SDK_INT;
        if (low || mem < 128 || cores2 <= 2) {
            tier = Tier.LOW;
        } else {
            tier = (cores2 < 8 || mem < 256) ? Tier.MID : Tier.HIGH;
        }
        try {
            zIsAvailable = AcousticEchoCanceler.isAvailable();
        } catch (Throwable th3) {
            zIsAvailable = false;
        }
        try {
            zIsAvailable2 = NoiseSuppressor.isAvailable();
        } catch (Throwable th4) {
            zIsAvailable2 = false;
        }
        try {
            zIsAvailable3 = AutomaticGainControl.isAvailable();
        } catch (Throwable th5) {
            zIsAvailable3 = false;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[tier.ordinal()]) {
            case 1:
                i = 12000;
                break;
            case 2:
                i = 15000;
                break;
            case 3:
                i = 20000;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int i5 = i;
        switch (WhenMappings.$EnumSwitchMapping$0[tier.ordinal()]) {
            case 1:
                i2 = 2;
                cores = 280;
                switch (WhenMappings.$EnumSwitchMapping$0[tier.ordinal()]) {
                    case 1:
                        i3 = 280;
                        break;
                    case 2:
                        i3 = 240;
                        break;
                    case 3:
                        i3 = 200;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                switch (WhenMappings.$EnumSwitchMapping$0[tier.ordinal()]) {
                    case 1:
                        cores = 380;
                        break;
                    case 2:
                        cores = 320;
                        break;
                    case 3:
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                int mem3 = i3;
                Profile p = new Profile(tier, cores2, mem, low, sdk, zIsAvailable, zIsAvailable2, zIsAvailable3, i5, i2, mem3, cores);
                cached = p;
                return p;
            case 2:
                i4 = 3;
            case 3:
                i2 = i4;
                cores = 280;
                switch (WhenMappings.$EnumSwitchMapping$0[tier.ordinal()]) {
                    case 1:
                        i3 = 280;
                        break;
                    case 2:
                        i3 = 240;
                        break;
                    case 3:
                        i3 = 200;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                switch (WhenMappings.$EnumSwitchMapping$0[tier.ordinal()]) {
                    case 1:
                        cores = 380;
                        break;
                    case 2:
                        cores = 320;
                        break;
                    case 3:
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                int mem4 = i3;
                Profile p2 = new Profile(tier, cores2, mem, low, sdk, zIsAvailable, zIsAvailable2, zIsAvailable3, i5, i2, mem4, cores);
                cached = p2;
                return p2;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean useNoiseSuppressor(Context c) {
        boolean zActive;
        Intrinsics.checkNotNullParameter(c, "c");
        Profile p = profile(c);
        if (!p.getNs() || p.getTier() == Tier.LOW) {
            return false;
        }
        try {
            zActive = VoiceLock.INSTANCE.active(c);
        } catch (Throwable th) {
            zActive = false;
        }
        return zActive;
    }

    private final boolean safe(Function0<Boolean> f) {
        try {
            return f.invoke().booleanValue();
        } catch (Throwable th) {
            return false;
        }
    }
}
