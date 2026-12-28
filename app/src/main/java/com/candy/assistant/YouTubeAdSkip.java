package com.candy.assistant;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: YouTubeAdSkip.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¨\u0006\u0012"}, d2 = {"Lcom/candy/assistant/YouTubeAdSkip;", "", "<init>", "()V", "trySkip", "", "root", "Landroid/view/accessibility/AccessibilityNodeInfo;", "packageName", "", "collect", "", "n", "out", "", "depth", "", "max", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class YouTubeAdSkip {
    public static final YouTubeAdSkip INSTANCE = new YouTubeAdSkip();

    private YouTubeAdSkip() {
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0127 A[LOOP:3: B:39:0x00ce->B:57:0x0127, LOOP_END] */
    public final boolean trySkip(AccessibilityNodeInfo root, String packageName) {
        boolean z;
        boolean adContext;
        List texts;
        boolean z2;
        String string;
        String string2;
        String lowerCase;
        String string3;
        if (root == null) {
            return false;
        }
        if (packageName != null) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase2 = packageName.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (lowerCase2 == null || !StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "youtube", false, 2, (Object) null)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        ArrayList nodes = new ArrayList();
        collect(root, nodes, 0, 180);
        ArrayList $this$mapNotNull$iv = nodes;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            AccessibilityNodeInfo it = (AccessibilityNodeInfo) element$iv$iv$iv;
            CharSequence text = it.getText();
            if (text == null || (string2 = text.toString()) == null) {
                CharSequence contentDescription = it.getContentDescription();
                string2 = contentDescription != null ? contentDescription.toString() : null;
            }
            if (string2 == null || (string3 = StringsKt.trim((CharSequence) string2).toString()) == null) {
                lowerCase = null;
            } else {
                Locale US2 = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US2, "US");
                lowerCase = string3.toLowerCase(US2);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (lowerCase != null) {
                destination$iv$iv.add(lowerCase);
            }
        }
        List texts2 = (List) destination$iv$iv;
        List $this$any$iv = texts2;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            adContext = false;
        } else {
            Iterator it2 = $this$any$iv.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    adContext = false;
                    break;
                }
                Object element$iv = it2.next();
                String it3 = (String) element$iv;
                if (Intrinsics.areEqual(it3, "ad")) {
                    texts = texts2;
                } else {
                    texts = texts2;
                    if (!StringsKt.contains$default((CharSequence) it3, (CharSequence) "advertisement", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) it3, (CharSequence) "sponsored", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) it3, (CharSequence) "skip ads", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) it3, (CharSequence) "skip ad", false, 2, (Object) null)) {
                        z2 = false;
                    }
                    if (z2) {
                        adContext = true;
                        break;
                    }
                    texts2 = texts;
                }
                z2 = true;
                if (z2) {
                    adContext = true;
                    break;
                }
                texts2 = texts;
            }
        }
        if (!adContext) {
            return false;
        }
        Iterator it4 = nodes.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            Object next = it4.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            AccessibilityNodeInfo n = (AccessibilityNodeInfo) next;
            CharSequence text2 = n.getText();
            if (text2 == null || (string = text2.toString()) == null) {
                CharSequence contentDescription2 = n.getContentDescription();
                string = contentDescription2 != null ? contentDescription2.toString() : "";
            }
            String string4 = StringsKt.trim((CharSequence) string).toString();
            Locale US3 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US3, "US");
            String label = string4.toLowerCase(US3);
            Intrinsics.checkNotNullExpressionValue(label, "toLowerCase(...)");
            if (SetsKt.setOf((Object[]) new String[]{"skip ads", "skip ad", "skip advertisement"}).contains(label)) {
                if (n.isClickable() && n.isEnabled()) {
                    try {
                        return n.performAction(16);
                    } catch (Throwable th) {
                        return false;
                    }
                }
                AccessibilityNodeInfo p = n.getParent();
                int hops = 0;
                while (p != null) {
                    int hops2 = hops + 1;
                    if (hops >= 4) {
                        break;
                    }
                    if (p.isClickable() && p.isEnabled()) {
                        try {
                            return p.performAction(16);
                        } catch (Throwable th2) {
                            return false;
                        }
                    }
                    p = p.getParent();
                    hops = hops2;
                }
            }
        }
        return false;
    }

    private final void collect(AccessibilityNodeInfo n, List<AccessibilityNodeInfo> out, int depth, int max) {
        if (out.size() >= max || depth > 18) {
            return;
        }
        out.add(n);
        int childCount = n.getChildCount();
        for (int i = 0; i < childCount && out.size() < max; i++) {
            try {
                AccessibilityNodeInfo it = n.getChild(i);
                if (it != null) {
                    INSTANCE.collect(it, out, depth + 1, max);
                }
            } catch (Throwable th) {
            }
        }
    }
}
