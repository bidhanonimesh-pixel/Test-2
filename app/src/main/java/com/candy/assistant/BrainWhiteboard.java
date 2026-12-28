package com.candy.assistant;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainWhiteboard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0012\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0006H\u0002J\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0006H\u0002J\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J\b\u0010\u001f\u001a\u00020\u000eH\u0002J\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J \u0010!\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/candy/assistant/BrainWhiteboard;", "", "<init>", "()V", "CATEGORIES", "", "", "", "getCATEGORIES", "()Ljava/util/Map;", "PROMPT", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "c", "Landroid/content/Context;", "name", "args", "Lorg/json/JSONObject;", "isOpen", "", "ensureOpen", "open", "title", "draw", "opsJson", "explain", "topic", "extractJson", "s", "close", "save", "saveToGallery", "bytes", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainWhiteboard {
    public static final String PROMPT = "\n\nWHITEBOARD: Study/explain ke liye whiteboard_open se full-screen board kholo. whiteboard_draw se ops (text, line, arrow, rect, circle, eq, pen) draw karo, coordinates 0-100 percent. Kisi topic ko diagram se samjhana ho to whiteboard_explain(topic) call karo, wo khud draw karega aur ek chhota spoken jawab dega. whiteboard_clear se saaf karo, whiteboard_save se PNG gallery me save karo, whiteboard_close se band karo. Tool ka result hi batao, draw karne ka dikhawa mat karo.";
    public static final BrainWhiteboard INSTANCE = new BrainWhiteboard();
    private static final Map<String, Set<String>> CATEGORIES = MapsKt.mapOf(TuplesKt.to("whiteboard", SetsKt.setOf((Object[]) new String[]{"whiteboard_open", "whiteboard_draw", "whiteboard_explain", "whiteboard_clear", "whiteboard_save", "whiteboard_close"})));

    private BrainWhiteboard() {
    }

    public final Map<String, Set<String>> getCATEGORIES() {
        return CATEGORIES;
    }

    public final JSONArray declarations() throws JSONException {
        JSONObject pTitle = BrainCore.INSTANCE.str("Board title, short");
        JSONObject pOps = BrainCore.INSTANCE.str("JSON array of draw ops (t, x, y, ...), 0-100 percent");
        JSONObject pTopic = BrainCore.INSTANCE.str("Topic to draw and explain");
        JSONObject pName = BrainCore.INSTANCE.str("File name for the saved PNG (optional)");
        return BrainCore.INSTANCE.declList(BrainCore.INSTANCE.decl("whiteboard_open", "Opens the full-screen whiteboard, optional title.", new JSONObject().put("title", pTitle), CollectionsKt.emptyList()), BrainCore.INSTANCE.decl("whiteboard_draw", "Draws ops on the whiteboard. Coordinates are 0-100 percent.", new JSONObject().put("ops_json", pOps), CollectionsKt.listOf("ops_json")), BrainCore.INSTANCE.decl("whiteboard_explain", "Draws a diagram for a topic and explains it briefly.", new JSONObject().put("topic", pTopic), CollectionsKt.listOf("topic")), BrainCore.INSTANCE.decl("whiteboard_clear", "Clears everything on the whiteboard.", null, CollectionsKt.emptyList()), BrainCore.INSTANCE.decl("whiteboard_save", "Saves the whiteboard as PNG to the gallery.", new JSONObject().put("name", pName), CollectionsKt.emptyList()), BrainCore.INSTANCE.decl("whiteboard_close", "Closes the whiteboard.", null, CollectionsKt.emptyList()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        ActionResult actionResultFail;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            switch (name) {
                case "whiteboard_clear":
                    ensureOpen(c);
                    WhiteboardState.INSTANCE.clear();
                    actionResultFail = BrainCore.INSTANCE.ok("Whiteboard saaf kar diya. Chhote vakya me batao.");
                    break;
                case "whiteboard_close":
                    actionResultFail = close();
                    break;
                case "whiteboard_draw":
                    String strOptString = args.optString("ops_json");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    actionResultFail = draw(c, strOptString);
                    break;
                case "whiteboard_open":
                    String strOptString2 = args.optString("title");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    actionResultFail = open(c, strOptString2);
                    break;
                case "whiteboard_save":
                    String strOptString3 = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    actionResultFail = save(c, strOptString3);
                    break;
                case "whiteboard_explain":
                    String strOptString4 = args.optString("topic");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    actionResultFail = explain(c, strOptString4);
                    break;
                default:
                    actionResultFail = BrainCore.INSTANCE.fail("Ye whiteboard tool pehchana nahi gaya: " + name);
                    break;
            }
            return actionResultFail;
        } catch (Throwable e) {
            BrainCore brainCore = BrainCore.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            return brainCore.fail("Whiteboard me problem aayi: " + message);
        }
    }

    private final boolean isOpen() {
        return WhiteboardState.INSTANCE.getAttached() != null;
    }

    private final boolean ensureOpen(Context c) {
        if (isOpen()) {
            return true;
        }
        Context app = c.getApplicationContext();
        app.startActivity(new Intent(app, (Class<?>) WhiteboardActivity.class).addFlags(268435456));
        long end = System.currentTimeMillis() + AssistantStateMachine.QUIET_MS;
        while (System.currentTimeMillis() < end) {
            if (isOpen()) {
                return true;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
            }
        }
        return isOpen();
    }

    private final ActionResult open(Context c, String title) {
        WhiteboardState.INSTANCE.setTitle(title);
        if (!ensureOpen(c)) {
            return BrainCore.INSTANCE.fail("Whiteboard screen khul nahi paayi. Candy app ek baar kholo aur dobara bolo.");
        }
        WhiteboardState.INSTANCE.setTitle(title);
        return BrainCore.INSTANCE.ok("Whiteboard khul gaya. Ab draw kar sakti hoon.");
    }

    private final ActionResult draw(Context c, String opsJson) {
        if (!ensureOpen(c)) {
            return BrainCore.INSTANCE.fail("Whiteboard khula nahi, pehle 'whiteboard kholo' bolo.");
        }
        try {
            JSONArray arr = new JSONArray(opsJson);
            List<WbOp> list = WbParser.INSTANCE.parse(arr);
            if (list.isEmpty()) {
                return BrainCore.INSTANCE.fail("Koi valid op nahi mila (t: text, line, arrow, rect, circle, eq, pen).");
            }
            for (WbOp op : list) {
                WhiteboardState.INSTANCE.add(op);
                try {
                    Thread.sleep(250L);
                } catch (InterruptedException e) {
                }
            }
            return BrainCore.INSTANCE.ok(list.size() + " shape board par draw ho gaye.");
        } catch (Exception e2) {
            return BrainCore.INSTANCE.fail("ops_json sahi JSON array nahi hai.");
        }
    }

    private final ActionResult explain(Context c, String topic) {
        if (StringsKt.isBlank(topic)) {
            return BrainCore.INSTANCE.fail("Topic batao jo samjhana hai.");
        }
        if (!BrainLlm.INSTANCE.available(c)) {
            return BrainCore.INSTANCE.fail("Koi text model configure nahi hai (Gemini key ya Brain & Tools endpoint).");
        }
        BrainLlm brainLlm = BrainLlm.INSTANCE;
        String raw = brainLlm.ask(c, "You make a short diagram for a student. Reply ONLY with strict JSON: {\"ops\":[...],\"say\":\"2-3 sentence explanation in Hinglish\"}. ops use 0-100 percent coordinates. Allowed ops: {t:\"text\",x,y,text,size,color}, {t:\"line\",x1,y1,x2,y2}, {t:\"arrow\",x1,y1,x2,y2}, {t:\"rect\",x,y,w,h,label}, {t:\"circle\",x,y,r,label}, {t:\"eq\",x,y,text}, {t:\"pen\",points:[[x,y],...]}. Max 25 ops.", "Topic: " + topic, (72 & 8) != 0 ? brainLlm.mainEndpoint(c) : null, (72 & 16) != 0 ? 0.4d : 0.3d, (72 & 32) != 0 ? 8192 : 3000, (72 & 64) != 0 ? false : false);
        try {
            JSONObject json = new JSONObject(extractJson(raw));
            WbParser wbParser = WbParser.INSTANCE;
            JSONArray jSONArrayOptJSONArray = json.optJSONArray("ops");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            List<WbOp> ops = CollectionsKt.take(wbParser.parse(jSONArrayOptJSONArray), 25);
            if (!isOpen() && !ensureOpen(c)) {
                return BrainCore.INSTANCE.fail("Whiteboard khula nahi.");
            }
            WhiteboardState.INSTANCE.setTitle(topic);
            WhiteboardState.INSTANCE.clear();
            for (WbOp op : ops) {
                WhiteboardState.INSTANCE.add(op);
                try {
                    Thread.sleep(250L);
                } catch (InterruptedException e) {
                }
            }
            String strClean = BrainCore.INSTANCE.clean(json.optString("say"), WhiteboardState.MAX_OPS);
            if (StringsKt.isBlank(strClean)) {
                strClean = "Maine board par " + topic + " ka diagram bana diya.";
            }
            String say = strClean;
            return BrainCore.INSTANCE.ok("Whiteboard par " + topic + " ka diagram bana. User ko ye batao: " + say);
        } catch (Exception e2) {
            return BrainCore.INSTANCE.fail("Diagram ka jawab samajh nahi aaya. Dobara try karo.");
        }
    }

    private final String extractJson(String s) {
        int a = StringsKt.indexOf$default((CharSequence) s, '{', 0, false, 6, (Object) null);
        int b = StringsKt.lastIndexOf$default((CharSequence) s, '}', 0, false, 6, (Object) null);
        if (a < 0 || b <= a) {
            return s;
        }
        String strSubstring = s.substring(a, b + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final ActionResult close() {
        final WhiteboardActivity act = WhiteboardState.INSTANCE.getAttached();
        if (act == null) {
            return BrainCore.INSTANCE.ok("Whiteboard pehle se band hai.");
        }
        act.runOnUiThread(new Runnable() { // from class: com.candy.assistant.BrainWhiteboard$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                act.finish();
            }
        });
        return BrainCore.INSTANCE.ok("Whiteboard band kar diya.");
    }

    private final ActionResult save(Context c, String name) {
        List<WbOp> listSnapshot = WhiteboardState.INSTANCE.snapshot();
        if (listSnapshot.isEmpty()) {
            return BrainCore.INSTANCE.fail("Board khaali hai, save karne ke liye kuch draw karo.");
        }
        Bitmap bmp = Bitmap.createBitmap(1080, 1920, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bmp, "createBitmap(...)");
        try {
            WbRenderer wbRenderer = WbRenderer.INSTANCE;
            Canvas it = new Canvas(bmp);
            it.drawColor(Color.rgb(8, 12, 30));
            wbRenderer.draw(it, 1080, 1920, listSnapshot, 2.5f);
            BrainCore brainCore = BrainCore.INSTANCE;
            String title = name;
            if (StringsKt.isBlank(title)) {
                title = WhiteboardState.INSTANCE.getTitle();
            }
            String file = "candy_board_" + brainCore.slug(title, 30) + "_" + System.currentTimeMillis() + ".png";
            ByteArrayOutputStream it2 = new ByteArrayOutputStream();
            bmp.compress(Bitmap.CompressFormat.PNG, 100, it2);
            byte[] bytes = it2.toByteArray();
            File localDir = BrainCore.INSTANCE.dir(c, "whiteboards");
            FileOutputStream it3 = new FileOutputStream(new File(localDir, file));
            try {
                it3.write(bytes);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(it3, null);
                Intrinsics.checkNotNull(bytes);
                boolean galleryOk = saveToGallery(c, bytes, file);
                String path = new File(localDir, file).getAbsolutePath();
                ActionResult actionResultOk = BrainCore.INSTANCE.ok((galleryOk ? new StringBuilder().append("Whiteboard PNG gallery me save ho gaya (Pictures/Candy). Copy: ").append(path) : new StringBuilder().append("Whiteboard PNG save ho gaya: ").append(path).append(" (gallery me nahi daal paayi)")).toString());
                bmp.recycle();
                return actionResultOk;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(it3, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            bmp.recycle();
            throw th3;
        }
    }

    private final boolean saveToGallery(Context c, byte[] bytes, String name) {
        Uri uri;
        boolean wrote;
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        Context app = c.getApplicationContext();
        ContentValues cv = new ContentValues();
        cv.put("_display_name", name);
        cv.put("mime_type", "image/png");
        cv.put("relative_path", "Pictures/Candy");
        cv.put("is_pending", (Integer) 1);
        ContentResolver cr = app.getContentResolver();
        try {
            uri = cr.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, cv);
        } catch (Exception e) {
            uri = null;
        }
        if (uri == null) {
            return false;
        }
        try {
            OutputStream outputStreamOpenOutputStream = cr.openOutputStream(uri);
            if (outputStreamOpenOutputStream != null) {
                OutputStream outputStream = outputStreamOpenOutputStream;
                try {
                    OutputStream it = outputStream;
                    it.write(bytes);
                    CloseableKt.closeFinally(outputStream, null);
                    wrote = true;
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
            return false;
        }
        try {
            ContentValues $this$saveToGallery_u24lambda_u248 = new ContentValues();
            $this$saveToGallery_u24lambda_u248.put("is_pending", (Integer) 0);
            Unit unit = Unit.INSTANCE;
            cr.update(uri, $this$saveToGallery_u24lambda_u248, null, null);
        } catch (Exception e4) {
        }
        return true;
    }
}
