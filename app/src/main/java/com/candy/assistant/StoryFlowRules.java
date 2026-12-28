package com.candy.assistant;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: StoryFlowRules.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u001e\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0013\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\u0019\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\fJ\u0014\u0010\u001b\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\fJ\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\fJ\u0014\u0010\u001f\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\fJ\"\u0010$\u001a\u00020\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\fR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/candy/assistant/StoryFlowRules;", "", "<init>", "()V", "normalize", "", "raw", "PUBLISH_LABELS", "", "NEXT_LABELS", "SHARE_LABELS", "FORBIDDEN_WORDS", "", "FORBIDDEN_ID_PARTS", "NON_COMPOSER_ID_PARTS", "isForbiddenControl", "", "labels", "viewId", "isNonComposerId", "classifyLabel", "Lcom/candy/assistant/StoryFlowRules$Control;", "label", "COMPOSER_MARKERS", "FEED_MARKERS", "hasComposerContext", "texts", "looksLikeHomeFeed", "ERROR_MARKERS", "errorText", "PROGRESS_MARKERS", "inProgress", "SUBSCRIPTION_TERMS", "BILLING_SIGNALS", "Lkotlin/text/Regex;", "PAYWALL_CTAS", "isPaywall", "visibleTexts", "clickableLabels", "Control", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class StoryFlowRules {
    public static final StoryFlowRules INSTANCE = new StoryFlowRules();
    private static final Set<String> PUBLISH_LABELS = SetsKt.setOf((Object[]) new String[]{"your story", "your stories", "add to your story", "share to your story", "share to story", "share to stories", "share now", "share story", "add to story", "आपकी स्टोरी", "अपनी स्टोरी", "स्टोरी पर साझा करें", "आपकी स्टोरी में जोड़ें"});
    private static final Set<String> NEXT_LABELS = SetsKt.setOf((Object[]) new String[]{"next", "अगला"});
    private static final Set<String> SHARE_LABELS = SetsKt.setOf((Object[]) new String[]{"share", "शेयर करें", "साझा करें"});
    private static final List<String> FORBIDDEN_WORDS = CollectionsKt.listOf((Object[]) new String[]{"subscribe", "subscription", "meta verified", "get verified", "verified badge", "upgrade", "membership", "free trial", "premium"});
    private static final List<String> FORBIDDEN_ID_PARTS = CollectionsKt.listOf((Object[]) new String[]{"subscri", "verified", "paywall", "upsell", "upgrade", "membership", "premium", "billing", "purchase", "payment"});
    private static final List<String> NON_COMPOSER_ID_PARTS = CollectionsKt.listOf((Object[]) new String[]{"row_feed", "tray", "comment", "tab_bar", "direct_thread", "profile_header"});
    private static final List<String> COMPOSER_MARKERS = CollectionsKt.listOf((Object[]) new String[]{"close friends", "your story", "share to", "add to your story", "text", "stickers", "sticker", "effects", "draw", "music", "mention", "tag people", "add location", "who can see", "story settings", "save to camera roll", "आपकी स्टोरी", "क्लोज़ फ़्रेंड्स", "close friends"});
    private static final List<String> FEED_MARKERS = CollectionsKt.listOf((Object[]) new String[]{"home", "reels", "search and explore", "messages", "direct", "profile", "creation tab", "new post"});
    private static final List<String> ERROR_MARKERS = CollectionsKt.listOf((Object[]) new String[]{"couldn't share", "could not share", "couldn't post", "try again", "something went wrong", "failed to share", "upload failed", "can't share", "isn't available", "not available right now"});
    private static final List<String> PROGRESS_MARKERS = CollectionsKt.listOf((Object[]) new String[]{"sharing", "uploading", "posting", "sending", "processing"});
    private static final List<String> SUBSCRIPTION_TERMS = CollectionsKt.listOf((Object[]) new String[]{"meta verified", "get verified", "subscribe", "subscription", "upgrade plan", "payment required", "verified badge"});
    private static final Regex BILLING_SIGNALS = new Regex("(₹|\\$|€|£|rs\\.?)\\s?\\d|\\d\\s?(/|per )\\s?(mo|month|year|yr)|\\bper month\\b|\\bbilled\\b|\\bfree trial\\b|\\bcancel anytime\\b|\\bauto-?renew", RegexOption.IGNORE_CASE);
    private static final Set<String> PAYWALL_CTAS = SetsKt.setOf((Object[]) new String[]{"subscribe", "subscribe now", "get meta verified", "start free trial", "upgrade", "upgrade now", "continue to payment", "subscribe to meta verified"});

    private StoryFlowRules() {
    }

    /* JADX INFO: compiled from: StoryFlowRules.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/candy/assistant/StoryFlowRules$Control;", "", "<init>", "(Ljava/lang/String;I)V", "PUBLISH", "NEXT", "SHARE", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public enum Control {
        PUBLISH,
        NEXT,
        SHARE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Control> getEntries() {
            return $ENTRIES;
        }
    }

    public final String normalize(String raw) {
        String lowerCase = (raw == null ? "" : raw).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.trimEnd(StringsKt.trim((CharSequence) new Regex("\\s+").replace(StringsKt.replace$default(lowerCase, Typography.nbsp, ' ', false, 4, (Object) null), " ")).toString(), '.', Typography.ellipsis, ':', '!', ',', ' ');
    }

    public final boolean isForbiddenControl(List<String> labels, String viewId) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(labels, "labels");
        String id = normalize(viewId);
        Iterable $this$any$iv = FORBIDDEN_ID_PARTS;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it.next();
                String it2 = (String) element$iv;
                if (StringsKt.contains$default((CharSequence) id, (CharSequence) it2, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        List<String> $this$any$iv2 = labels;
        if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
            return false;
        }
        for (Object element$iv2 : $this$any$iv2) {
            String l = (String) element$iv2;
            String n = INSTANCE.normalize(l);
            Iterable $this$any$iv3 = FORBIDDEN_WORDS;
            if (!($this$any$iv3 instanceof Collection) || !((Collection) $this$any$iv3).isEmpty()) {
                Iterator it3 = $this$any$iv3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = false;
                        break;
                    }
                    Object element$iv3 = it3.next();
                    String it4 = (String) element$iv3;
                    if (StringsKt.contains$default((CharSequence) n, (CharSequence) it4, false, 2, (Object) null)) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public final boolean isNonComposerId(String viewId) {
        boolean z;
        String id = normalize(viewId);
        if (id.length() > 0) {
            Iterable $this$any$iv = NON_COMPOSER_ID_PARTS;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        String it2 = (String) element$iv;
                        if (StringsKt.contains$default((CharSequence) id, (CharSequence) it2, false, 2, (Object) null)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final Control classifyLabel(String label) {
        String n = normalize(label);
        if (n.length() == 0) {
            return null;
        }
        if (PUBLISH_LABELS.contains(n)) {
            return Control.PUBLISH;
        }
        if (NEXT_LABELS.contains(n)) {
            return Control.NEXT;
        }
        if (SHARE_LABELS.contains(n)) {
            return Control.SHARE;
        }
        return null;
    }

    public final boolean hasComposerContext(List<String> texts) {
        boolean strong;
        int count$iv;
        boolean z;
        Intrinsics.checkNotNullParameter(texts, "texts");
        List<String> $this$map$iv = texts;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(INSTANCE.normalize((String) item$iv$iv));
        }
        Iterable set = (List) destination$iv$iv;
        Iterable $this$any$iv = set;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strong = false;
                    break;
                }
                Object element$iv = it.next();
                String it2 = (String) element$iv;
                if (Intrinsics.areEqual(it2, "close friends") || Intrinsics.areEqual(it2, "share to your story") || Intrinsics.areEqual(it2, "add to your story") || Intrinsics.areEqual(it2, "who can see your story")) {
                    strong = true;
                    break;
                }
            }
        } else {
            strong = false;
        }
        Iterable $this$count$iv = COMPOSER_MARKERS;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv2 : $this$count$iv) {
                String m = (String) element$iv2;
                Iterable $this$any$iv2 = set;
                if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                    Iterator it3 = $this$any$iv2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv3 = it3.next();
                        if (Intrinsics.areEqual((String) element$iv3, m)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                if (z && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int hits = count$iv;
        return strong || hits >= 2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d8 A[LOOP:2: B:20:0x0080->B:34:0x00d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d6 A[SYNTHETIC] */
    public final boolean looksLikeHomeFeed(List<String> texts) {
        int count$iv;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(texts, "texts");
        List<String> $this$map$iv = texts;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(INSTANCE.normalize((String) item$iv$iv));
        }
        List set = (List) destination$iv$iv;
        Iterable $this$count$iv = FEED_MARKERS;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            z = false;
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                String m = (String) element$iv;
                List $this$any$iv = set;
                if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                    set = set;
                    z2 = false;
                } else {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            set = set;
                            z2 = false;
                            break;
                        }
                        Object element$iv2 = it.next();
                        String it2 = (String) element$iv2;
                        if (Intrinsics.areEqual(it2, m)) {
                            set = set;
                        } else {
                            set = set;
                            if (!StringsKt.startsWith$default(it2, m + ",", false, 2, (Object) null) && !StringsKt.startsWith$default(it2, m + " tab", false, 2, (Object) null)) {
                                z3 = false;
                            }
                            if (z3) {
                                z2 = true;
                                break;
                            }
                            set = set;
                        }
                        z3 = true;
                        if (z3) {
                            z2 = true;
                            break;
                        }
                        set = set;
                    }
                }
                if (z2) {
                    count$iv++;
                    if (count$iv < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            z = false;
        }
        int hits = count$iv;
        if (hits < 3 || hasComposerContext(texts)) {
            return z;
        }
        return true;
    }

    public final String errorText(List<String> texts) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        for (String t : texts) {
            String n = normalize(t);
            if (n.length() <= 160) {
                Iterable $this$any$iv = ERROR_MARKERS;
                boolean z = false;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    for (Object element$iv : $this$any$iv) {
                        String it = (String) element$iv;
                        if (StringsKt.contains$default((CharSequence) n, (CharSequence) it, false, 2, (Object) null)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    return StringsKt.take(StringsKt.trim((CharSequence) t).toString(), 120);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    public final boolean inProgress(List<String> texts) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(texts, "texts");
        List<String> $this$any$iv = texts;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String t = (String) element$iv;
            String n = INSTANCE.normalize(t);
            if (n.length() <= 40) {
                Iterable $this$any$iv2 = PROGRESS_MARKERS;
                if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                    Iterator it = $this$any$iv2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv2 = it.next();
                        String it2 = (String) element$iv2;
                        if (StringsKt.startsWith$default(n, it2, false, 2, (Object) null)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final boolean isPaywall(List<String> visibleTexts, List<String> clickableLabels) {
        boolean hasTerm;
        List all;
        boolean z;
        boolean hasBilling;
        boolean hasCta;
        boolean z2;
        Intrinsics.checkNotNullParameter(visibleTexts, "visibleTexts");
        Intrinsics.checkNotNullParameter(clickableLabels, "clickableLabels");
        List<String> $this$map$iv = visibleTexts;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(INSTANCE.normalize(it));
        }
        List all2 = (List) destination$iv$iv;
        List $this$any$iv = all2;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            hasTerm = false;
        } else {
            Iterator it2 = $this$any$iv.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    hasTerm = false;
                    break;
                }
                Object element$iv = it2.next();
                String t = (String) element$iv;
                Iterable $this$any$iv2 = SUBSCRIPTION_TERMS;
                if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                    all = all2;
                    z = false;
                } else {
                    Iterator it3 = $this$any$iv2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            all = all2;
                            z = false;
                            break;
                        }
                        Object element$iv2 = it3.next();
                        String it4 = (String) element$iv2;
                        all = all2;
                        if (StringsKt.contains$default((CharSequence) t, (CharSequence) it4, false, 2, (Object) null)) {
                            z = true;
                            break;
                        }
                        all2 = all;
                    }
                }
                if (z) {
                    hasTerm = true;
                    break;
                }
                all2 = all;
            }
        }
        if (!hasTerm) {
            return false;
        }
        List<String> $this$any$iv3 = visibleTexts;
        if (!($this$any$iv3 instanceof Collection) || !$this$any$iv3.isEmpty()) {
            Iterator it5 = $this$any$iv3.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    hasBilling = false;
                    break;
                }
                Object element$iv3 = it5.next();
                String it6 = (String) element$iv3;
                if (BILLING_SIGNALS.containsMatchIn(it6)) {
                    hasBilling = true;
                    break;
                }
            }
        } else {
            hasBilling = false;
        }
        List<String> $this$map$iv2 = clickableLabels;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String it7 = (String) item$iv$iv2;
            destination$iv$iv2.add(INSTANCE.normalize(it7));
        }
        Iterable $this$any$iv4 = (List) destination$iv$iv2;
        if (!($this$any$iv4 instanceof Collection) || !((Collection) $this$any$iv4).isEmpty()) {
            Iterator it8 = $this$any$iv4.iterator();
            while (true) {
                if (!it8.hasNext()) {
                    hasCta = false;
                    break;
                }
                Object element$iv4 = it8.next();
                String it9 = (String) element$iv4;
                if (PAYWALL_CTAS.contains(it9)) {
                    hasCta = true;
                    break;
                }
            }
        } else {
            hasCta = false;
        }
        if (!hasBilling && !hasCta) {
            return false;
        }
        List<String> $this$any$iv5 = clickableLabels;
        if (!($this$any$iv5 instanceof Collection) || !$this$any$iv5.isEmpty()) {
            Iterator it10 = $this$any$iv5.iterator();
            while (true) {
                if (!it10.hasNext()) {
                    z2 = false;
                    break;
                }
                Object element$iv5 = it10.next();
                String it11 = (String) element$iv5;
                if (INSTANCE.classifyLabel(it11) == Control.PUBLISH && !INSTANCE.isForbiddenControl(CollectionsKt.listOf(it11), null)) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
        }
        boolean composerPublish = z2 && hasComposerContext(visibleTexts) && !hasCta;
        return !composerPublish;
    }
}
