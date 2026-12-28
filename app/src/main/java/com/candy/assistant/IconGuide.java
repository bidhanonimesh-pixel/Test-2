package com.candy.assistant;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IconGuide.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\r\u001a\u00020\u00072\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/candy/assistant/IconGuide;", "", "<init>", "()V", "ID_WORDS", "", "Lkotlin/Pair;", "", "IG_LITE_TABS", "IG_TABS", "IG_SIDE", "YT_SIDE", "name", "pkg", "items", "Landroid/graphics/Rect;", "screen", "bottomCount", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class IconGuide {
    public static final IconGuide INSTANCE = new IconGuide();
    private static final List<Pair<String, String>> ID_WORDS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("clips_tab", "Reels tab"), TuplesKt.to("reels_tab", "Reels tab"), TuplesKt.to("tab_reels", "Reels tab"), TuplesKt.to("shorts_tab", "Shorts tab"), TuplesKt.to("tab_shorts", "Shorts tab"), TuplesKt.to("pivot_shorts", "Shorts tab"), TuplesKt.to("feed_tab", "Home tab"), TuplesKt.to("tab_home", "Home tab"), TuplesKt.to("home_tab", "Home tab"), TuplesKt.to("pivot_home", "Home tab"), TuplesKt.to("search_tab", "Search tab"), TuplesKt.to("tab_search", "Search tab"), TuplesKt.to("explore", "Search/Explore"), TuplesKt.to("creation_tab", "Create (+)"), TuplesKt.to("create", "Create (+)"), TuplesKt.to(AssistantState.OWNER_CAMERA, "Camera"), TuplesKt.to("profile_tab", "Profile tab"), TuplesKt.to("tab_profile", "Profile tab"), TuplesKt.to("avatar", "Profile picture"), TuplesKt.to("direct", "Messages (DM)"), TuplesKt.to("inbox", "Messages (DM)"), TuplesKt.to("message", "Messages (DM)"), TuplesKt.to("notification", "Notifications"), TuplesKt.to("activity", "Notifications"), TuplesKt.to("like", "Like (heart/thumb)"), TuplesKt.to("dislike", "Dislike"), TuplesKt.to("comment", "Comments"), TuplesKt.to("share", "Share"), TuplesKt.to("send", "Share/Send"), TuplesKt.to("save", "Save (bookmark)"), TuplesKt.to("bookmark", "Save (bookmark)"), TuplesKt.to("remix", "Remix"), TuplesKt.to("follow", "Follow"), TuplesKt.to("more", "More (3 dots)"), TuplesKt.to("overflow", "More (3 dots)"), TuplesKt.to("menu", "Menu"), TuplesKt.to("back", "Back"), TuplesKt.to("close", "Close"), TuplesKt.to("search", "Search"), TuplesKt.to("mic", "Mic / voice search"), TuplesKt.to("cast", "Cast"), TuplesKt.to("mute", "Mute / unmute"), TuplesKt.to(BrainRecordService.EXTRA_AUDIO, "Sound / music")});
    private static final List<String> IG_LITE_TABS = CollectionsKt.listOf((Object[]) new String[]{"Home", "Reels", "Messages (DM)", "Search", "Profile"});
    private static final List<String> IG_TABS = CollectionsKt.listOf((Object[]) new String[]{"Home", "Search", "Create (+)", "Reels", "Profile"});
    private static final List<String> IG_SIDE = CollectionsKt.listOf((Object[]) new String[]{"Like (heart)", "Comments", "Share/Send", "Save", "More (3 dots)"});
    private static final List<String> YT_SIDE = CollectionsKt.listOf((Object[]) new String[]{"Like (thumb up)", "Dislike (thumb down)", "Comments", "Share", "Remix / more"});

    private IconGuide() {
    }

    public static /* synthetic */ List name$default(IconGuide iconGuide, String str, List list, Rect rect, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return iconGuide.name(str, list, rect, i);
    }

    /* JADX WARN: Code duplicated, block: B:155:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:188:0x0495  */
    /* JADX WARN: Code duplicated, block: B:189:0x0498  */
    /* JADX WARN: Code duplicated, block: B:192:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:193:0x04a9  */
    public final List<String> name(String pkg, List<Pair<Rect, String>> items, Rect screen, int bottomCount) {
        String str;
        String str2;
        int T;
        float H;
        boolean lite;
        String str3;
        int i;
        String str4;
        float f;
        String str5;
        String str6;
        String id;
        Iterable $this$forEachIndexed$iv;
        Object element$iv;
        final List<Pair<Rect, String>> items2 = items;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(items2, "items");
        Intrinsics.checkNotNullParameter(screen, "screen");
        int L = screen.width() > 0 ? screen.left : 0;
        int T2 = screen.height() > 0 ? screen.top : 0;
        float W = screen.width() > 0 ? screen.width() : 1080.0f;
        float H2 = screen.height() > 0 ? screen.height() : 2340.0f;
        String str7 = null;
        boolean ig = StringsKt.contains$default((CharSequence) pkg, (CharSequence) "instagram", false, 2, (Object) null);
        boolean lite2 = StringsKt.contains$default((CharSequence) pkg, (CharSequence) "lite", false, 2, (Object) null);
        boolean yt = StringsKt.contains$default((CharSequence) pkg, (CharSequence) "youtube", false, 2, (Object) null);
        int size = items.size();
        String[] out = new String[size];
        for (int i2 = 0; i2 < size; i2++) {
            out[i2] = "";
        }
        List<Pair<Rect, String>> $this$forEachIndexed$iv2 = items2;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv2) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String id2 = (String) ((Pair) item$iv).component2();
            String low = StringsKt.substringAfter$default(id2, '/', str7, 2, (Object) str7).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(low, "toLowerCase(...)");
            if (low.length() > 0) {
                Iterable $this$firstOrNull$iv = ID_WORDS;
                Iterator it = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        id = str7;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                        element$iv = id;
                        break;
                    }
                    element$iv = it.next();
                    String low2 = low;
                    Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                    String id3 = id2;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    id = null;
                    if (StringsKt.contains$default((CharSequence) low, (CharSequence) ((Pair) element$iv).getFirst(), false, 2, (Object) null)) {
                        break;
                    }
                    str7 = null;
                    id2 = id3;
                    $this$firstOrNull$iv = $this$firstOrNull$iv2;
                    low = low2;
                    $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                }
                Pair it2 = (Pair) element$iv;
                if (it2 != null) {
                    out[index$iv] = it2.getSecond() + " icon";
                }
            } else {
                id = str7;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
            }
            str7 = id;
            index$iv = index$iv2;
            $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
        }
        Iterable $this$filter$iv = CollectionsKt.getIndices(items2);
        int $i$f$filter = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterator<Integer> it3 = $this$filter$iv.iterator();
        while (true) {
            str = "right";
            if (!it3.hasNext()) {
                break;
            }
            Iterable $this$filter$iv2 = $this$filter$iv;
            Integer next = it3.next();
            int $i$f$filter2 = $i$f$filter;
            int it4 = next.intValue();
            if ((((out[it4].length() == 0) && Intrinsics.areEqual(name$region(T2, H2, L, W, items2.get(it4).getFirst()), "right")) ? 1 : 0) != 0) {
                destination$iv$iv.add(next);
            }
            $this$filter$iv = $this$filter$iv2;
            $i$f$filter = $i$f$filter2;
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        List rightIdx = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.candy.assistant.IconGuide$name$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int it5 = ((Number) t).intValue();
                Integer numValueOf = Integer.valueOf(((Rect) ((Pair) items2.get(it5)).getFirst()).centerY());
                int it6 = ((Number) t2).intValue();
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((Rect) ((Pair) items2.get(it6)).getFirst()).centerY()));
            }
        });
        Iterable $this$filter$iv3 = CollectionsKt.getIndices(items2);
        int $i$f$filter3 = 0;
        Collection destination$iv$iv2 = new ArrayList();
        Iterable $this$filterTo$iv$iv = $this$filter$iv3;
        Iterator<Integer> it5 = $this$filterTo$iv$iv.iterator();
        while (true) {
            Iterable $this$filter$iv4 = $this$filter$iv3;
            str2 = "top";
            if (!it5.hasNext()) {
                break;
            }
            int $i$f$filter4 = $i$f$filter3;
            Integer next2 = it5.next();
            Iterable $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
            int it6 = next2.intValue();
            if ((out[it6].length() == 0) && Intrinsics.areEqual(name$region(T2, H2, L, W, items2.get(it6).getFirst()), "top")) {
                destination$iv$iv2.add(next2);
            }
            $i$f$filter3 = $i$f$filter4;
            $this$filter$iv3 = $this$filter$iv4;
            $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
        }
        Iterable $this$sortedBy$iv2 = (List) destination$iv$iv2;
        List topIdx = CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.candy.assistant.IconGuide$name$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int it7 = ((Number) t).intValue();
                Integer numValueOf = Integer.valueOf(((Rect) ((Pair) items2.get(it7)).getFirst()).centerX());
                int it8 = ((Number) t2).intValue();
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((Rect) ((Pair) items2.get(it8)).getFirst()).centerX()));
            }
        });
        int i3 = 0;
        int size2 = items2.size();
        while (i3 < size2) {
            if (!(out[i3].length() > 0)) {
                Rect r = items2.get(i3).getFirst();
                i = size2;
                String strName$region = name$region(T2, H2, L, W, r);
                String str8 = "Create (+)";
                H = H2;
                T = T2;
                switch (strName$region.hashCode()) {
                    case -1383228885:
                        rightIdx = rightIdx;
                        str2 = str2;
                        lite = lite2;
                        str3 = str;
                        if (strName$region.equals("bottom")) {
                            int n = 5;
                            if (!ig) {
                                if (yt) {
                                    if (3 <= bottomCount && bottomCount < 7) {
                                        n = bottomCount;
                                    }
                                } else if (3 <= bottomCount && bottomCount < 7) {
                                    n = bottomCount;
                                }
                            }
                            int k = RangesKt.coerceIn((int) (((r.centerX() - L) / W) * n), 0, n - 1);
                            if (ig && lite) {
                                str8 = (String) CollectionsKt.getOrNull(IG_LITE_TABS, k);
                            } else if (ig) {
                                str8 = (String) CollectionsKt.getOrNull(IG_TABS, k);
                            } else if (yt && k == 0) {
                                str8 = "Home";
                            } else if (yt && k == 1) {
                                str8 = "Shorts (reels)";
                            } else if (yt && k == n - 1) {
                                str8 = "You / Profile";
                            } else if (!yt || n != 4 || k != 2) {
                                str8 = null;
                            }
                            String guess = str8;
                            out[i3] = guess != null ? guess + " tab icon (guess)" : "bottom bar icon #" + (k + 1) + " of " + n;
                        } else {
                            f = 2;
                            if (r.centerY() - T < H / f) {
                                str5 = "upper";
                            } else {
                                str5 = "lower";
                            }
                            if (r.centerX() - L < W / f) {
                                str6 = "left";
                            } else {
                                str6 = str3;
                            }
                            out[i3] = "icon button (no name) at " + str5 + " " + str6;
                        }
                        break;
                    case 115029:
                        rightIdx = rightIdx;
                        lite = lite2;
                        str3 = str;
                        if (strName$region.equals(str2)) {
                            int order = topIdx.indexOf(Integer.valueOf(i3));
                            int fromRight = (topIdx.size() - 1) - order;
                            if (r.centerX() - L < 0.16f * W) {
                                str8 = "Back / menu";
                            } else if (ig && fromRight == 0) {
                                str8 = "Messages (DM)";
                            } else if (ig && fromRight == 1) {
                                str8 = "Notifications (heart)";
                            } else if (!ig || fromRight != 2) {
                                str8 = (yt && fromRight == 0) ? "Search" : (yt && fromRight == 1) ? "Notifications / Cast" : null;
                            }
                            String g = str8;
                            out[i3] = g != null ? g + " icon (guess)" : "top bar icon #" + (order + 1) + " of " + topIdx.size();
                        } else {
                            str2 = str2;
                            f = 2;
                            if (r.centerY() - T < H / f) {
                                str5 = "upper";
                            } else {
                                str5 = "lower";
                            }
                            if (r.centerX() - L < W / f) {
                                str6 = "left";
                            } else {
                                str6 = str3;
                            }
                            out[i3] = "icon button (no name) at " + str5 + " " + str6;
                        }
                        break;
                    case 108511772:
                        if (strName$region.equals(str)) {
                            int order2 = rightIdx.indexOf(Integer.valueOf(i3));
                            String g2 = (String) CollectionsKt.getOrNull(yt ? YT_SIDE : ig ? IG_SIDE : CollectionsKt.emptyList(), order2);
                            if (g2 != null) {
                                str3 = str;
                                lite = lite2;
                                if (rightIdx.size() >= 3) {
                                    str4 = g2 + " icon (guess, reel side button)";
                                }
                                out[i3] = str4;
                                str2 = str2;
                            } else {
                                lite = lite2;
                                str3 = str;
                            }
                            str4 = "right side icon #" + (order2 + 1) + " of " + rightIdx.size();
                            out[i3] = str4;
                            str2 = str2;
                        } else {
                            rightIdx = rightIdx;
                            str2 = str2;
                            lite = lite2;
                            str3 = str;
                            f = 2;
                            if (r.centerY() - T < H / f) {
                                str5 = "upper";
                            } else {
                                str5 = "lower";
                            }
                            if (r.centerX() - L < W / f) {
                                str6 = "left";
                            } else {
                                str6 = str3;
                            }
                            out[i3] = "icon button (no name) at " + str5 + " " + str6;
                        }
                        break;
                    default:
                        rightIdx = rightIdx;
                        str2 = str2;
                        lite = lite2;
                        str3 = str;
                        f = 2;
                        if (r.centerY() - T < H / f) {
                            str5 = "upper";
                        } else {
                            str5 = "lower";
                        }
                        if (r.centerX() - L < W / f) {
                            str6 = "left";
                        } else {
                            str6 = str3;
                        }
                        out[i3] = "icon button (no name) at " + str5 + " " + str6;
                        break;
                }
            } else {
                rightIdx = rightIdx;
                str2 = str2;
                T = T2;
                H = H2;
                lite = lite2;
                str3 = str;
                i = size2;
            }
            i3++;
            items2 = items;
            size2 = i;
            H2 = H;
            T2 = T;
            str2 = str2;
            str = str3;
            lite2 = lite;
            rightIdx = rightIdx;
        }
        return ArraysKt.toList(out);
    }

    private static final String name$region(int T, float H, int L, float W, Rect r) {
        float cy = (r.centerY() - T) / H;
        float cx = (r.centerX() - L) / W;
        if (cy > 0.86f && r.width() < 0.4f * W) {
            return "bottom";
        }
        if (cy < 0.14f) {
            return "top";
        }
        return cx > 0.8f ? "right" : "middle";
    }
}
