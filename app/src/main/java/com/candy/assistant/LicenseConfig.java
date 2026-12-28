package com.candy.assistant;

import kotlin.Metadata;

/* JADX INFO: compiled from: LicenseManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/candy/assistant/LicenseConfig;", "", "<init>", "()V", "API_URL", "", "LOCKED_NOTICE", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class LicenseConfig {
    public static final String API_URL = "https://mira.page.gd/api.php";
    public static final LicenseConfig INSTANCE = new LicenseConfig();
    public static final String LOCKED_NOTICE = "Candy abhi chat-only mode me hai. Phone ke kaam, apps, calls, automation aur coding ke liye Settings me 'Access key' daalo (website se plan lo).";

    private LicenseConfig() {
    }
}
