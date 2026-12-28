package com.candy.assistant;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainCamera.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\"\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\"\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010\u00192\u0006\u0010$\u001a\u00020!H\u0002J\u0018\u0010%\u001a\u00020&2\u0006\u0010$\u001a\u00020!2\u0006\u0010'\u001a\u00020\u0019H\u0002J\"\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00190*0)2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010+\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002J\"\u0010,\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00062\b\b\u0002\u0010.\u001a\u00020\u0006H\u0002J\u0010\u0010/\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u00100\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u00101\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0006H\u0002R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/candy/assistant/BrainCamera;", "", "<init>", "()V", "CATEGORIES", "", "", "", "getCATEGORIES", "()Ljava/util/Map;", "PROMPT", "FRESH_MS", "", "MAX_PEOPLE", "", "MAX_REFS", "REF_MAX_SIDE", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "c", "Landroid/content/Context;", "name", "args", "Lorg/json/JSONObject;", "NO_FRAME", "freshFrame", "", "capturePhoto", "saveToGallery", "bytes", "peopleDir", "Ljava/io/File;", "personDir", "readMeta", "d", "writeMeta", "", "o", "allPeople", "", "Lkotlin/Pair;", "downsize", "introduce", "nameRaw", "relationRaw", "whoIsThis", "listPeople", "forget", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainCamera {
    private static final long FRESH_MS = 4000;
    private static final int MAX_PEOPLE = 30;
    private static final int MAX_REFS = 5;
    private static final String NO_FRAME = "Camera abhi on nahi hai ya frame nahi aa raha. User se kaho pehle 'camera kholo' bole, phir dobara bolo.";
    public static final String PROMPT = "\n\nCAMERA: capture_photo camera ki current photo gallery me save karta hai (pehle 'camera kholo' bolna padta hai). introduce_person(name, relation) se user kisi insaan ko sikhaye (jaise 'ye meri mummy hai': name=Mummy, relation=meri mummy; 'ye mera dost Rahul': name=Rahul, relation=dost; 'ye main hu': name=owner ka naam, relation=khud)  to use yaad rakho; who_is_this sirf un logon ko pehchanta hai jinhe pehle introduce kiya gaya ho, aur andaza nahi lagata. list_people se dekho kaun kaun yaad hai, forget_person se hatao. Data phone par rehta hai.";
    private static final int REF_MAX_SIDE = 512;
    public static final BrainCamera INSTANCE = new BrainCamera();
    private static final Map<String, Set<String>> CATEGORIES = MapsKt.mapOf(TuplesKt.to(AssistantState.OWNER_CAMERA, SetsKt.setOf(new String[]{"capture_photo", "introduce_person", "who_is_this", "list_people", "forget_person"})));

    private BrainCamera() {
    }

    public final Map<String, Set<String>> getCATEGORIES() {
        return CATEGORIES;
    }

    public final JSONArray declarations() {
        return BrainCore.INSTANCE.declList(BrainCore.INSTANCE.decl("capture_photo", "Saves the newest camera frame to the gallery. Camera must be on first.", null, CollectionsKt.emptyList()), BrainCore.INSTANCE.decl("introduce_person", "Remembers a person from the camera view so Candy can recognise them later.", new JSONObject().put("name", BrainCore.INSTANCE.str("Person's name")).put("relation", BrainCore.INSTANCE.str("Optional relation to the user, e.g. mummy, papa, dost, bhai")), CollectionsKt.listOf("name")), BrainCore.INSTANCE.decl("who_is_this", "Checks the camera view against people the user introduced. Never guesses.", null, CollectionsKt.emptyList()), BrainCore.INSTANCE.decl("list_people", "Lists the people Candy has been introduced to.", null, CollectionsKt.emptyList()), BrainCore.INSTANCE.decl("forget_person", "Forgets an introduced person and deletes their photos.", new JSONObject().put("name", BrainCore.INSTANCE.str("Person's name")), CollectionsKt.listOf("name")));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        ActionResult actionResultFail;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            switch (name) {
                case "capture_photo":
                    actionResultFail = capturePhoto(c);
                    break;
                case "introduce_person":
                    String strOptString = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = args.optString("relation");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    actionResultFail = introduce(c, strOptString, strOptString2);
                    break;
                case "who_is_this":
                    actionResultFail = whoIsThis(c);
                    break;
                case "forget_person":
                    String strOptString3 = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    actionResultFail = forget(c, strOptString3);
                    break;
                case "list_people":
                    actionResultFail = listPeople(c);
                    break;
                default:
                    actionResultFail = BrainCore.INSTANCE.fail("Ye camera tool pehchana nahi gaya: " + name);
                    break;
            }
            return actionResultFail;
        } catch (Throwable e) {
            BrainCore brainCore = BrainCore.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            return brainCore.fail("Camera tool me problem aayi: " + message);
        }
    }

    private final byte[] freshFrame() {
        byte[] f = BrainCameraFrames.INSTANCE.getLatest();
        if (f != null && System.currentTimeMillis() - BrainCameraFrames.INSTANCE.getLatestAt() <= 4000) {
            return f;
        }
        return null;
    }

    private final ActionResult capturePhoto(Context c) {
        String path;
        byte[] frame = freshFrame();
        if (frame == null) {
            return BrainCore.INSTANCE.fail(NO_FRAME);
        }
        String name = "candy_cam_" + System.currentTimeMillis() + ".jpg";
        String gallery = saveToGallery(c, frame, name);
        if (gallery == null) {
            File f = new File(BrainCore.INSTANCE.dir(c, "photos"), name);
            FilesKt.writeBytes(f, frame);
            path = f.getAbsolutePath();
        } else {
            path = gallery;
        }
        return BrainCore.INSTANCE.ok(gallery != null ? "Photo gallery me save ho gayi (Pictures/Candy). Chhote vakya me batao." : "Photo gallery me nahi daal paayi, ye save hui: " + path);
    }

    private final String saveToGallery(Context c, byte[] bytes, String name) {
        Uri uri;
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentResolver cr = c.getApplicationContext().getContentResolver();
        ContentValues cv = new ContentValues();
        cv.put("_display_name", name);
        cv.put("mime_type", "image/jpeg");
        cv.put("relative_path", "Pictures/Candy");
        boolean wrote = true;
        cv.put("is_pending", (Integer) 1);
        try {
            uri = cr.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, cv);
        } catch (Exception e) {
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        try {
            OutputStream outputStreamOpenOutputStream = cr.openOutputStream(uri);
            if (outputStreamOpenOutputStream != null) {
                OutputStream outputStream = outputStreamOpenOutputStream;
                try {
                    OutputStream it = outputStream;
                    it.write(bytes);
                    CloseableKt.closeFinally(outputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStream, th);
                        throw th2;
                    }
                }
            } else {
                wrote = false;
            }
        } catch (Exception e2) {
            wrote = false;
        }
        if (!wrote) {
            try {
                cr.delete(uri, null, null);
            } catch (Exception e3) {
            }
            return null;
        }
        try {
            ContentValues $this$saveToGallery_u24lambda_u242 = new ContentValues();
            $this$saveToGallery_u24lambda_u242.put("is_pending", (Integer) 0);
            Unit unit = Unit.INSTANCE;
            cr.update(uri, $this$saveToGallery_u24lambda_u242, null, null);
        } catch (Exception e4) {
        }
        return uri.toString();
    }

    private final File peopleDir(Context c) {
        return BrainCore.INSTANCE.dir(c, "people");
    }

    private final File personDir(Context c, String name) {
        return new File(peopleDir(c), BrainCore.INSTANCE.slug(name, 40));
    }

    private final JSONObject readMeta(File d) {
        File f = new File(d, "meta.json");
        if (!f.exists()) {
            return null;
        }
        try {
            return new JSONObject(KtCompat.readText$default(f, null, 1, null));
        } catch (Exception e) {
            return null;
        }
    }

    private final void writeMeta(File d, JSONObject o) {
        File file = new File(d, "meta.json");
        String string = o.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        KtCompat.writeText$default(file, string, null, 2, null);
    }

    private final List<Pair<File, JSONObject>> allPeople(Context c) {
        ArrayList out = new ArrayList();
        File[] kids = peopleDir(c).listFiles();
        if (kids == null) {
            return out;
        }
        for (Object _d : ArraysKt.sortedWith(kids, new Comparator() { // from class: com.candy.assistant.BrainCamera$allPeople$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                File it = (File) t;
                File it2 = (File) t2;
                return ComparisonsKt.compareValues(it.getName(), it2.getName());
            }
        })) {
            File d = (File) _d;
            if (d.isDirectory()) {
                Intrinsics.checkNotNull(d);
                JSONObject it = readMeta(d);
                if (it != null) {
                    out.add(TuplesKt.to(d, it));
                }
            }
        }
        return out;
    }

    private final byte[] downsize(byte[] bytes) {
        Bitmap src = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
        if (src == null) {
            return null;
        }
        float s = Math.min(1.0f, 512.0f / RangesKt.coerceAtLeast(Math.max(src.getWidth(), src.getHeight()), 1));
        int w = RangesKt.coerceAtLeast((int) (src.getWidth() * s), 1);
        int h = RangesKt.coerceAtLeast((int) (src.getHeight() * s), 1);
        Bitmap small = s < 1.0f ? Bitmap.createScaledBitmap(src, w, h, true) : src;
        Intrinsics.checkNotNull(small);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        small.compress(Bitmap.CompressFormat.JPEG, 80, out);
        if (small != src) {
            small.recycle();
        }
        src.recycle();
        return out.toByteArray();
    }

    static /* synthetic */ ActionResult introduce$default(BrainCamera brainCamera, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return brainCamera.introduce(context, str, str2);
    }

    private final ActionResult introduce(Context c, String nameRaw, String relationRaw) throws JSONException {
        String str;
        File dir;
        int i;
        String str2;
        String str3;
        String strTake;
        String name = BrainCore.INSTANCE.clean(nameRaw, 40);
        if (StringsKt.isBlank(name)) {
            return BrainCore.INSTANCE.fail("Naam batao jise yaad rakhna hai.");
        }
        byte[] frame = freshFrame();
        if (frame == null) {
            return BrainCore.INSTANCE.fail(NO_FRAME);
        }
        byte[] ref = downsize(frame);
        if (ref == null) {
            return BrainCore.INSTANCE.fail("Photo process nahi ho paayi, dobara try karo.");
        }
        File dir2 = personDir(c, name);
        JSONObject existing = readMeta(dir2);
        if (existing == null && allPeople(c).size() >= 30) {
            return BrainCore.INSTANCE.fail("Maximum 30 log yaad ho chuke hain. Pehle kisi ko forget_person se hatao.");
        }
        dir2.mkdirs();
        JSONObject meta = existing == null ? new JSONObject().put("name", name).put("desc", "").put("refs", 0).put("added", System.currentTimeMillis() / ((long) 1000)) : existing;
        String rel = BrainCore.INSTANCE.clean(relationRaw, 40);
        if (!StringsKt.isBlank(rel)) {
            meta.put("relation", rel);
        }
        int refs = meta.optInt("refs", 0);
        if (refs >= 5) {
            return BrainCore.INSTANCE.ok(name + " ki 5 photos pehle se hain, aur add karne ki zaroorat nahi. Chhote vakya me batao.");
        }
        FilesKt.writeBytes(new File(dir2, "ref_" + refs + ".jpg"), ref);
        meta.put("refs", refs + 1);
        String strOptString = meta.optString("desc");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        if (StringsKt.isBlank(strOptString)) {
            try {
                str = "refs";
                str2 = "";
                str3 = "desc";
                dir = dir2;
                try {
                    String strAskWithImage$default = BrainLlm.askWithImage$default(BrainLlm.INSTANCE, c, "Describe ONLY visible, neutral, non-sensitive features of the person (hair, glasses, beard, clothing colour, approximate age range). Do not guess identity, ethnicity, religion, health or emotions. Max 3 short sentences.", "Describe this person in a neutral way for later visual matching.", CollectionsKt.listOf(ref), 0.0d, 0, 48, null);
                    i = WhiteboardState.MAX_OPS;
                    try {
                        strTake = StringsKt.take(strAskWithImage$default, WhiteboardState.MAX_OPS);
                    } catch (Throwable th) {
                        strTake = str2;
                    }
                } catch (Throwable th2) {
                    i = WhiteboardState.MAX_OPS;
                }
            } catch (Throwable th3) {
                i = 400;
                str = "refs";
                str2 = "";
                str3 = "desc";
                dir = dir2;
            }
            String desc = strTake;
            meta.put(str3, BrainCore.INSTANCE.clean(desc, i));
        } else {
            str = "refs";
            dir = dir2;
        }
        Intrinsics.checkNotNull(meta);
        writeMeta(dir, meta);
        return BrainCore.INSTANCE.ok(name + " ko yaad kar liya (" + meta.optInt(str) + " photo). Ye data sirf phone par hai. Chhote vakya me batao.");
    }

    private final ActionResult whoIsThis(Context c) throws JSONException, BrainLlmException {
        int i;
        JSONObject json;
        String said;
        String lowerCase;
        Iterator it;
        Object element$iv;
        Object element$iv2;
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        byte[] bArrFreshFrame = freshFrame();
        if (bArrFreshFrame == null) {
            return BrainCore.INSTANCE.fail(NO_FRAME);
        }
        byte[] frame = bArrFreshFrame;
        Iterable $this$filter$iv = allPeople(c);
        Collection destination$iv$iv = new ArrayList();
        Iterator it2 = $this$filter$iv.iterator();
        while (true) {
            i = 1;
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv$iv = it2.next();
            Pair it3 = (Pair) element$iv$iv;
            if (((JSONObject) it3.getSecond()).optInt("refs", 0) > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List people = (List) destination$iv$iv;
        if (people.isEmpty()) {
            return BrainCore.INSTANCE.ok("Abhi koi introduced insaan nahi hai, isliye pehchanungi nahi. Pehle 'ye mera dost X hai' jaisa bolo.");
        }
        Iterable<Pair> chosen = CollectionsKt.take(people, 6);
        ArrayList images = new ArrayList();
        images.add(frame);
        StringBuilder labels = new StringBuilder();
        int i2 = 0;
        for (Pair p : chosen) {
            i2 += i;
            File d = (File) p.getFirst();
            File f = new File(d, "ref_0.jpg");
            if (f.exists()) {
                images.add(FilesKt.readBytes(f));
                labels.append("Image " + images.size() + " is a reference photo of \"" + ((JSONObject) p.getSecond()).optString("name") + "\". ");
            }
            i = 1;
        }
        if (images.size() < 2) {
            return BrainCore.INSTANCE.ok("Introduced logon ki photos nahi mili. Dobara introduce karo.");
        }
        Iterable $this$map$iv = chosen;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it4 = (Pair) item$iv$iv;
            destination$iv$iv2.add(((JSONObject) it4.getSecond()).optString("name"));
        }
        Iterable names = (List) destination$iv$iv2;
        String user = ((Object) labels) + "Known names: " + KtCompat.joinToString$default(names, ", ", null, null, 0, null, null, 62, null) + ". Who is the person in Image 1?";
        String raw = BrainLlm.INSTANCE.askWithImage(c, "You compare faces. Image 1 is the live camera view; the other images are reference photos of known people. Answer ONLY with JSON: {\"name\":\"<one of the known names or unknown>\",\"confidence\":\"high|medium|low\",\"reason\":\"short\"}. Say unknown unless the match is clear. Never guess. Use only the listed names.", user, images, 0.1d, WhiteboardState.MAX_OPS);
        try {
            String strSubstring = raw.substring(RangesKt.coerceAtLeast(KtCompat.indexOf$default((CharSequence) raw, '{', 0, false, 6, (Object) null), 0), RangesKt.coerceAtLeast(KtCompat.lastIndexOf$default((CharSequence) raw, '}', 0, false, 6, (Object) null) + 1, 1));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            json = new JSONObject(strSubstring);
            while (true) {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
                JSONObject json2 = json;
                String it5 = (String) element$iv;
                byte[] frame2 = frame;
                if (StringsKt.equals(it5, said, true)) {
                    break;
                }
                json = json2;
                frame = frame2;
            }
        } catch (Exception e) {
            json = null;
        }
        said = (json == null || (strOptString2 = json.optString("name")) == null) ? null : StringsKt.trim((CharSequence) strOptString2).toString();
        if (said == null) {
            said = "";
        }
        if (json == null || (strOptString = json.optString("confidence")) == null) {
            lowerCase = null;
        } else {
            lowerCase = strOptString.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        String str = lowerCase;
        if (StringsKt.isBlank(str)) {
            str = "low";
        }
        String conf = str;
        it = names.iterator();
        String match = (String) element$iv;
        if (match == null || Intrinsics.areEqual(conf, "low")) {
            return BrainCore.INSTANCE.ok("Pakka nahi bata sakti, ye shayad koi nahi hai jise pehle introduce kiya gaya. Chhote vakya me batao.");
        }
        List $this$firstOrNull$iv = people;
        Iterator it6 = $this$firstOrNull$iv.iterator();
        while (true) {
            if (!it6.hasNext()) {
                element$iv2 = null;
                break;
            }
            element$iv2 = it6.next();
            Pair it7 = (Pair) element$iv2;
            List $this$firstOrNull$iv2 = $this$firstOrNull$iv;
            List people2 = people;
            if (StringsKt.equals(((JSONObject) it7.getSecond()).optString("name"), match, true)) {
                break;
            }
            people = people2;
            $this$firstOrNull$iv = $this$firstOrNull$iv2;
        }
        Pair pair = (Pair) element$iv2;
        String strOptString3 = (pair == null || (jSONObject = (JSONObject) pair.getSecond()) == null) ? null : jSONObject.optString("relation");
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        String relTxt = strOptString3;
        return BrainCore.INSTANCE.ok("Lagta hai ye " + match + (StringsKt.isBlank(relTxt) ? "" : " (" + relTxt + ")") + " hai (confidence: " + conf + "). Ye andaza hai, pakka nahi. Chhote vakya me batao.");
    }

    private final ActionResult listPeople(Context c) {
        List<Pair<File, JSONObject>> listAllPeople = allPeople(c);
        if (listAllPeople.isEmpty()) {
            return BrainCore.INSTANCE.ok("Abhi koi insaan yaad nahi hai.");
        }
        String names = KtCompat.joinToString$default(listAllPeople, ", ", null, null, 0, null, new Function1() { // from class: com.candy.assistant.BrainCamera$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BrainCamera.listPeople$lambda$10((Pair) obj);
            }
        }, 30, null);
        return BrainCore.INSTANCE.ok("Yaad hai (" + listAllPeople.size() + "): " + names + ". Ye sab phone par save hai.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence listPeople$lambda$10(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strOptString = ((JSONObject) it.getSecond()).optString("name");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    private final ActionResult forget(Context c, String nameRaw) {
        String name = BrainCore.INSTANCE.clean(nameRaw, 40);
        if (StringsKt.isBlank(name)) {
            return BrainCore.INSTANCE.fail("Naam batao jise bhoolna hai.");
        }
        File dir = personDir(c, name);
        if (!dir.exists()) {
            return BrainCore.INSTANCE.ok(name + " naam ka koi insaan yaad nahi tha.");
        }
        FilesKt.deleteRecursively(dir);
        return BrainCore.INSTANCE.ok(name + " ko bhool gayi aur unki photos hata di. Chhote vakya me batao.");
    }
}
