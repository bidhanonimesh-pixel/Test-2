package com.candy.assistant;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: SocialComment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/candy/assistant/SocialComment;", "", "<init>", "()V", "NAME", "", "NAME_REACT", "PROMPT", "declarations", "Lorg/json/JSONArray;", "COMMENT_BUTTON", "Lkotlin/text/Regex;", "ADD_BOX", "POST_BUTTON", "labels", "", "n", "Landroid/view/accessibility/AccessibilityNodeInfo;", "execute", "Lcom/candy/assistant/ActionResult;", "args", "Lorg/json/JSONObject;", "LIKED_RX", "SUBSCRIBED_RX", "LIKE_RX", "SUB_RX", "executeReact", "editableComment", "svc", "Lcom/candy/assistant/CandyAccessibilityService;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class SocialComment {
    public static final String NAME = "comment_on_post";
    public static final String NAME_REACT = "social_react";
    public static final String PROMPT = "\n\nCOMMENTS (YouTube / Instagram / Facebook): when he says 'comment kar', 'comment likh', 'isme comment daal' etc, call comment_on_post(text) right away; you do NOT need a confirmation. If he did not give the comment text, write ONE short natural Hinglish comment yourself that fits what is on the screen (look_at_screen first if you need to know what the video/reel is) and post that. The video/reel must already be open on the screen; if not, open the app first. After the tool answers, tell him in one short sentence whether the comment was posted or what exactly failed; never say it is posted unless the tool said so. LIKE / SUBSCRIBE / FOLLOW: for 'like kar', 'subscribe kar', 'follow kar' on the YouTube / Instagram / Facebook screen that is open, call social_react(action=like|subscribe|follow) directly, no confirmation, and report the tool's result in one short sentence.";
    public static final SocialComment INSTANCE = new SocialComment();
    private static final Regex COMMENT_BUTTON = new Regex("(?i)^(comments?|view( all)? [\\d.,kmb]* ?comments?|[\\d.,kmb]+ comments?|comment( on.*)?|read comments?|open comments?)$");
    private static final Regex ADD_BOX = new Regex("(?i)(add a (public )?comment|add comment|write a comment|comment as |add a reply|say something)");
    private static final Regex POST_BUTTON = new Regex("(?i)^(post|send|post comment|send comment|comment|reply|share)$");
    private static final Regex LIKED_RX = new Regex("(?i)^(unlike|liked|remove like)\\b.*");
    private static final Regex SUBSCRIBED_RX = new Regex("(?i)^(unsubscribe|subscribed|following|requested|unfollow)\\b.*");
    private static final Regex LIKE_RX = new Regex("(?i)^(like|like this (video|post|reel)|like( [\\d.,kmb]+)?|like button)$");
    private static final Regex SUB_RX = new Regex("(?i)^(subscribe|follow|follow back)$");

    private SocialComment() {
    }

    public final JSONArray declarations() {
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("name", NAME_REACT).put("description", "Press Like, Subscribe or Follow on the YouTube video / Short, Instagram post / reel or Facebook post that is open on screen. Runs directly, no confirmation needed. Says if it was already liked / subscribed.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("action", new JSONObject().put("type", "STRING").put("description", "like, subscribe or follow"))).put("required", new JSONArray().put("action")))).put(new JSONObject().put("name", NAME).put("description", "Post a comment on the YouTube video / Short, Instagram post / reel or Facebook post that is open on the screen right now. Opens the comment box, types the text and presses Post. Runs directly, no confirmation needed.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("text", new JSONObject().put("type", "STRING").put("description", "The comment text exactly as it should be posted"))).put("required", new JSONArray().put("text"))));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }

    private final List<String> labels(AccessibilityNodeInfo n) {
        String[] strArr = new String[3];
        CharSequence text = n.getText();
        strArr[0] = text != null ? text.toString() : null;
        CharSequence contentDescription = n.getContentDescription();
        strArr[1] = contentDescription != null ? contentDescription.toString() : null;
        CharSequence hintText = n.getHintText();
        strArr[2] = hintText != null ? hintText.toString() : null;
        Iterable $this$map$iv = CollectionsKt.listOfNotNull((Object[]) strArr);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv2;
    }

    public final ActionResult execute(JSONObject args) throws InterruptedException {
        CharSequence text;
        AccessibilityNodeInfo row;
        Intrinsics.checkNotNullParameter(args, "args");
        String strOptString = args.optString("text");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String text2 = StringsKt.trim((CharSequence) strOptString).toString();
        if (text2.length() == 0) {
            return new ActionResult(false, "Comment ka text khali hai. Pehle comment likho phir comment_on_post chalao.");
        }
        final CandyAccessibilityService svc = CandyAccessibilityService.INSTANCE.awaitInstance(ToolScheduler.DUPLICATE_WINDOW_MS);
        if (svc == null) {
            return new ActionResult(false, "Accessibility band hai, isliye comment nahi kar paya. Settings me Candy Phone Control ON karo.");
        }
        final String pkg = svc.currentPackage();
        if (pkg != null) {
            String string = null;
            if (StringsKt.startsWith$default(pkg, "com.google.android.youtube", false, 2, (Object) null) || StringsKt.startsWith$default(pkg, "com.instagram", false, 2, (Object) null) || StringsKt.startsWith$default(pkg, "com.facebook", false, 2, (Object) null)) {
                AccessibilityNodeInfo field = editableComment(svc);
                if (field == null) {
                    AccessibilityNodeInfo btn = (AccessibilityNodeInfo) CollectionsKt.firstOrNull((List) svc.findNodes(pkg, new Function1() { // from class: com.candy.assistant.SocialComment$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(SocialComment.execute$lambda$3((AccessibilityNodeInfo) obj));
                        }
                    }));
                    if (btn != null) {
                        svc.click(btn);
                        Thread.sleep(1100L);
                    }
                    field = editableComment(svc);
                }
                if (field == null && (row = (AccessibilityNodeInfo) CollectionsKt.firstOrNull((List) svc.findNodes(pkg, new Function1() { // from class: com.candy.assistant.SocialComment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(SocialComment.execute$lambda$5((AccessibilityNodeInfo) obj));
                    }
                }))) != null) {
                    svc.click(row);
                    field = svc.waitFor(ToolScheduler.DUPLICATE_WINDOW_MS, new Function0() { // from class: com.candy.assistant.SocialComment$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SocialComment.execute$lambda$6(svc);
                        }
                    });
                }
                if (field == null) {
                    return new ActionResult(false, "Comment box nahi khula. Shayad is video/post par comments band hain ya comment button screen par nahi dikha. User ko ek chhote vakya me sach batao; describe_screen se dekh kar dobara try kar sakti ho.");
                }
                if (!svc.setTextRobust(field, text2)) {
                    return new ActionResult(false, "Comment box khul gaya par text type nahi ho paya. User ko batao.");
                }
                Thread.sleep(500L);
                AccessibilityNodeInfo post = svc.waitFor(ToolScheduler.DUPLICATE_WINDOW_MS, new Function0() { // from class: com.candy.assistant.SocialComment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SocialComment.execute$lambda$9(svc, pkg);
                    }
                });
                if (post == null) {
                    return new ActionResult(false, "Comment likh diya par Post / Send button nahi mila, isliye post nahi hua. User ko batao.");
                }
                if (!svc.click(post)) {
                    return new ActionResult(false, "Post button dab nahi paya, comment post nahi hua.");
                }
                Thread.sleep(AssistantStateMachine.QUIET_SLEEP_MS);
                AccessibilityNodeInfo accessibilityNodeInfoEditableComment = editableComment(svc);
                if (accessibilityNodeInfoEditableComment != null && (text = accessibilityNodeInfoEditableComment.getText()) != null) {
                    string = text.toString();
                }
                if (string == null) {
                    string = "";
                }
                String still = StringsKt.trim((CharSequence) string).toString();
                if ((still.length() > 0) && Intrinsics.areEqual(still, text2)) {
                    return new ActionResult(false, "Post dabaya par comment box me text abhi bhi hai, shayad post nahi hua (internet / app ne roka). User ko sach batao.");
                }
                return new ActionResult(true, "Comment post ho gaya: \"" + StringsKt.take(text2, 80) + "\". User ko ek chhote vakya me batao ki comment ho gaya.");
            }
        }
        return new ActionResult(false, "Abhi screen par YouTube / Instagram / Facebook khula nahi hai (abhi: " + (pkg == null ? "unknown" : pkg) + "). Pehle open_app se app kholo aur video/reel chalao, phir comment_on_post chalao.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean execute$lambda$3(AccessibilityNodeInfo n) {
        boolean z;
        Intrinsics.checkNotNullParameter(n, "n");
        if (n.isEditable()) {
            return false;
        }
        Iterable $this$any$iv = INSTANCE.labels(n);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (COMMENT_BUTTON.matches(it)) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean execute$lambda$5(AccessibilityNodeInfo n) {
        Intrinsics.checkNotNullParameter(n, "n");
        Iterable $this$any$iv = INSTANCE.labels(n);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (ADD_BOX.containsMatchIn(it)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccessibilityNodeInfo execute$lambda$6(CandyAccessibilityService $svc) {
        return INSTANCE.editableComment($svc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccessibilityNodeInfo execute$lambda$9(CandyAccessibilityService $svc, String $pkg) {
        return (AccessibilityNodeInfo) CollectionsKt.lastOrNull((List) $svc.findNodes($pkg, new Function1() { // from class: com.candy.assistant.SocialComment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SocialComment.execute$lambda$9$lambda$8((AccessibilityNodeInfo) obj));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean execute$lambda$9$lambda$8(AccessibilityNodeInfo n) {
        boolean z;
        Intrinsics.checkNotNullParameter(n, "n");
        if (n.isEditable() || !n.isVisibleToUser()) {
            return false;
        }
        Iterable $this$any$iv = INSTANCE.labels(n);
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (POST_BUTTON.matches(it2)) {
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
        if (!z) {
            return false;
        }
        if (!n.isClickable()) {
            AccessibilityNodeInfo parent = n.getParent();
            if (!(parent != null && parent.isClickable())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:55:0x0112  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0084, code lost:
    
        if (r1.equals("subscribe") == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0097, code lost:
    
        if (r1.equals("follow") == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009a, code lost:
    
        r5 = com.candy.assistant.SocialComment.SUB_RX;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ActionResult executeReact(JSONObject args) throws InterruptedException {
        Object obj;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(args, "args");
        String strOptString = args.optString("action");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String action = StringsKt.trim((CharSequence) strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(action, "toLowerCase(...)");
        CandyAccessibilityService svc = CandyAccessibilityService.INSTANCE.awaitInstance(ToolScheduler.DUPLICATE_WINDOW_MS);
        if (svc == null) {
            return new ActionResult(false, "Accessibility band hai, isliye " + action + " nahi kar paya. Settings me Candy Phone Control ON karo.");
        }
        String pkg = svc.currentPackage();
        if (pkg == null || !(StringsKt.startsWith$default(pkg, "com.google.android.youtube", false, 2, (Object) null) || StringsKt.startsWith$default(pkg, "com.instagram", false, 2, (Object) null) || StringsKt.startsWith$default(pkg, "com.facebook", false, 2, (Object) null))) {
            return new ActionResult(false, "Abhi screen par YouTube / Instagram / Facebook khula nahi hai (abhi: " + (pkg == null ? "unknown" : pkg) + "). Pehle open_app se kholo.");
        }
        switch (action.hashCode()) {
            case -1268958287:
                break;
            case 3321751:
                if (action.equals("like")) {
                    Regex rx = LIKE_RX;
                    Iterable iterableFindNodes = svc.findNodes(pkg, new Function1() { // from class: com.candy.assistant.SocialComment$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(SocialComment.executeReact$lambda$10((AccessibilityNodeInfo) obj2));
                        }
                    });
                    Iterable $this$firstOrNull$iv = iterableFindNodes;
                    Iterator it = $this$firstOrNull$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            AccessibilityNodeInfo n = (AccessibilityNodeInfo) element$iv;
                            Iterable $this$any$iv = INSTANCE.labels(n);
                            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                z3 = false;
                            } else {
                                Iterator it2 = $this$any$iv.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        Object element$iv2 = it2.next();
                                        String it3 = (String) element$iv2;
                                        if (rx.matches(it3)) {
                                            z3 = true;
                                        }
                                    } else {
                                        z3 = false;
                                    }
                                }
                            }
                            if (z3) {
                                if (!n.isClickable()) {
                                    AccessibilityNodeInfo parent = n.getParent();
                                    if (!(parent != null && parent.isClickable())) {
                                        z4 = false;
                                    }
                                }
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                obj = element$iv;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    AccessibilityNodeInfo btn = (AccessibilityNodeInfo) obj;
                    if (btn != null) {
                        if (!svc.click(btn)) {
                            return new ActionResult(false, action + " button dab nahi paya.");
                        }
                        Thread.sleep(700L);
                        return new ActionResult(true, action + " ho gaya. User ko ek chhote vakya me batao.");
                    }
                    Regex doneRx = Intrinsics.areEqual(action, "like") ? LIKED_RX : SUBSCRIBED_RX;
                    Iterable $this$any$iv2 = iterableFindNodes;
                    if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                        z = false;
                    } else {
                        Iterator it4 = $this$any$iv2.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                Object element$iv3 = it4.next();
                                Iterable $this$any$iv3 = INSTANCE.labels((AccessibilityNodeInfo) element$iv3);
                                if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
                                    z2 = false;
                                } else {
                                    Iterator it5 = $this$any$iv3.iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            Object element$iv4 = it5.next();
                                            String it6 = (String) element$iv4;
                                            Iterator it7 = it5;
                                            if (doneRx.matches(it6)) {
                                                z2 = true;
                                            } else {
                                                it5 = it7;
                                            }
                                        } else {
                                            z2 = false;
                                        }
                                    }
                                }
                                if (z2) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    }
                    if (z) {
                        return new ActionResult(true, "Ye pehle se " + (Intrinsics.areEqual(action, "like") ? "like" : "subscribe / follow") + " kiya hua hai. User ko batao ki pehle se ho chuka hai.");
                    }
                    return new ActionResult(false, action + " ka button screen par nahi dikha. describe_screen se dekh kar dobara try karo ya user ko batao.");
                }
                return new ActionResult(false, "action sirf like, subscribe ya follow ho sakta hai.");
            case 514841930:
                break;
            default:
                return new ActionResult(false, "action sirf like, subscribe ya follow ho sakta hai.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean executeReact$lambda$10(AccessibilityNodeInfo n) {
        Intrinsics.checkNotNullParameter(n, "n");
        return (n.isEditable() || !n.isVisibleToUser() || INSTANCE.labels(n).isEmpty()) ? false : true;
    }

    private final AccessibilityNodeInfo editableComment(CandyAccessibilityService svc) {
        return (AccessibilityNodeInfo) CollectionsKt.firstOrNull((List) svc.findNodes(null, new Function1() { // from class: com.candy.assistant.SocialComment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SocialComment.editableComment$lambda$15((AccessibilityNodeInfo) obj));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean editableComment$lambda$15(AccessibilityNodeInfo n) {
        Intrinsics.checkNotNullParameter(n, "n");
        return n.isEditable() && n.isVisibleToUser();
    }
}
