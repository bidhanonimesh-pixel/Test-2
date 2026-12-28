package com.candy.assistant;

import android.content.Context;
import android.util.Base64;
import com.sun.jna.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainLlm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002?@B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002JF\u0010\u0016\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u000eJ0\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J8\u0010 \u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002J@\u0010!\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dJt\u0010%\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001d2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0+2\u0018\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050-2\u0014\b\u0002\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002000/Jl\u00102\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001d2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0+2\u0018\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050-2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002000/H\u0002Jt\u00103\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001d2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0+2\u0018\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050-2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002000/H\u0002J\u0010\u00104\u001a\u00020(2\u0006\u00105\u001a\u00020(H\u0002J\u0010\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u0015H\u0002J\u0018\u00108\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\t2\u0006\u00109\u001a\u00020\u0015H\u0002J\u0018\u0010:\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0015H\u0002J\u0010\u0010;\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010<\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010=\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/candy/assistant/BrainLlm;", "", "<init>", "()V", "GEMINI_BASE", "", "JSON", "Lokhttp3/MediaType;", "mainEndpoint", "Lcom/candy/assistant/BrainLlm$Endpoint;", "c", "Landroid/content/Context;", "hermesEndpoint", "hermesConfigured", "", "custom", "prefix", "available", "brainLabel", "geminiBlocked", "resp", "Lorg/json/JSONObject;", "ask", "system", "user", "ep", "temperature", "", "maxTokens", "", "grounded", "askOpenAi", "askGemini", "askWithImage", "images", "", "", "runAgent", "task", "tools", "Lorg/json/JSONArray;", "maxSteps", "cancelled", "Lkotlin/Function0;", "onTool", "Lkotlin/Function2;", "onNote", "Lkotlin/Function1;", "", "MAX_TOOL_RESULT", "agentGemini", "agentOpenAi", "toOpenAiTools", "decls", "lowerTypes", "src", "openAiCall", "body", "geminiCall", "geminiText", "geminiSources", "errorMessage", "key", "Kind", "Endpoint", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainLlm {
    private static final String GEMINI_BASE = "https://generativelanguage.googleapis.com/v1beta/models/";
    public static final BrainLlm INSTANCE = new BrainLlm();
    private static final MediaType JSON = MediaType.Companion.get("application/json");
    private static final int MAX_TOOL_RESULT = 4000;

    /* JADX INFO: compiled from: BrainLlm.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/candy/assistant/BrainLlm$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "GEMINI", "OPENAI", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public enum Kind {
        GEMINI,
        OPENAI;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    private BrainLlm() {
    }

    /* JADX INFO: compiled from: BrainLlm.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/candy/assistant/BrainLlm$Endpoint;", "", "kind", "Lcom/candy/assistant/BrainLlm$Kind;", "base", "", "model", "key", "extra", "Lorg/json/JSONObject;", "<init>", "(Lcom/candy/assistant/BrainLlm$Kind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "getKind", "()Lcom/candy/assistant/BrainLlm$Kind;", "getBase", "()Ljava/lang/String;", "getModel", "getKey", "getExtra", "()Lorg/json/JSONObject;", "label", "getLabel", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Endpoint {
        private final String base;
        private final JSONObject extra;
        private final String key;
        private final Kind kind;
        private final String model;

        public Endpoint(Kind kind, String base, String model, String key, JSONObject extra) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(base, "base");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(key, "key");
            this.kind = kind;
            this.base = base;
            this.model = model;
            this.key = key;
            this.extra = extra;
        }

        public /* synthetic */ Endpoint(Kind kind, String str, String str2, String str3, JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(kind, str, str2, str3, (i & 16) != 0 ? null : jSONObject);
        }

        public final String getBase() {
            return this.base;
        }

        public final JSONObject getExtra() {
            return this.extra;
        }

        public final String getKey() {
            return this.key;
        }

        public final Kind getKind() {
            return this.kind;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getLabel() {
            return this.kind == Kind.GEMINI ? "Gemini" : this.model;
        }
    }

    public final Endpoint mainEndpoint(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Endpoint endpointCustom = custom(c, "llm");
        if (endpointCustom != null) {
            return endpointCustom;
        }
        return new Endpoint(Kind.GEMINI, "", "", "", null, 16, null);
    }

    public final Endpoint hermesEndpoint(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Endpoint endpointCustom = custom(c, "hermes");
        return endpointCustom == null ? mainEndpoint(c) : endpointCustom;
    }

    public final boolean hermesConfigured(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return custom(c, "hermes") != null;
    }

    private final Endpoint custom(Context c, String prefix) {
        String base = StringsKt.trimEnd(StringsKt.trim((CharSequence) BrainCore.INSTANCE.getSetting(c, prefix + "_base")).toString(), '/');
        String model = StringsKt.trim((CharSequence) BrainCore.INSTANCE.getSetting(c, prefix + "_model")).toString();
        String key = StringsKt.trim((CharSequence) BrainCore.INSTANCE.getSetting(c, prefix + "_key")).toString();
        if (StringsKt.isBlank(base) || StringsKt.isBlank(model)) {
            return null;
        }
        return new Endpoint(Kind.OPENAI, base, model, key, null, 16, null);
    }

    public final boolean available(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return mainEndpoint(c).getKind() == Kind.OPENAI || !GeminiKeys.INSTANCE.all(c).isEmpty();
    }

    public final String brainLabel(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Endpoint m = mainEndpoint(c);
        return m.getKind() == Kind.OPENAI ? m.getLabel() : "Gemini Brain";
    }

    private final boolean geminiBlocked(JSONObject resp) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = resp.optJSONObject("promptFeedback");
        String strOptString = null;
        String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("blockReason") : null;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        if (!StringsKt.isBlank(strOptString2)) {
            return true;
        }
        JSONArray jSONArrayOptJSONArray = resp.optJSONArray("candidates");
        if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
            strOptString = jSONObjectOptJSONObject.optString("finishReason");
        }
        String fr = strOptString != null ? strOptString : "";
        return SetsKt.setOf(new String[]{"SAFETY", "PROHIBITED_CONTENT", "BLOCKLIST", "SPII", "RECITATION", "IMAGE_SAFETY"}).contains(fr);
    }

    public final String ask(Context c, String system, String user, Endpoint ep, double temperature, int maxTokens, boolean grounded) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(system, "system");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(ep, "ep");
        return ep.getKind() == Kind.OPENAI ? askOpenAi(ep, system, user, temperature, maxTokens) : askGemini(c, system, user, temperature, maxTokens, grounded);
    }

    private final String askOpenAi(Endpoint ep, String system, String user, double temperature, int maxTokens) throws JSONException, BrainLlmException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject msg;
        JSONArray msgs = new JSONArray();
        if (!StringsKt.isBlank(system)) {
            msgs.put(new JSONObject().put("role", "system").put("content", system));
        }
        msgs.put(new JSONObject().put("role", "user").put("content", user));
        JSONObject body = new JSONObject().put("model", ep.getModel()).put("messages", msgs).put("temperature", temperature).put("max_tokens", maxTokens);
        Intrinsics.checkNotNull(body);
        JSONArray jSONArrayOptJSONArray = openAiCall(ep, body).optJSONArray("choices");
        if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (msg = jSONObjectOptJSONObject.optJSONObject("message")) == null) {
            throw new BrainLlmException("Model ne khaali jawab diya.");
        }
        String strOptString = msg.optString("content");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String string = StringsKt.trim((CharSequence) strOptString).toString();
        if (StringsKt.isBlank(string)) {
            throw new BrainLlmException("Model ne khaali jawab diya.");
        }
        return string;
    }

    private final String askGemini(Context c, String system, String user, double temperature, int maxTokens, boolean grounded) throws JSONException, BrainLlmException {
        JSONObject body = new JSONObject().put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", user))))).put("generationConfig", new JSONObject().put("temperature", temperature).put("maxOutputTokens", maxTokens));
        if (!StringsKt.isBlank(system)) {
            body.put("systemInstruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", system))));
        }
        if (grounded) {
            body.put("tools", new JSONArray().put(new JSONObject().put("google_search", new JSONObject())));
        }
        Intrinsics.checkNotNull(body);
        JSONObject resp = geminiCall(c, body);
        String text = geminiText(resp);
        if (StringsKt.isBlank(text)) {
            if (geminiBlocked(resp)) {
                throw new BrainLlmException("Gemini ne is request ka jawab dene se mana kar diya (safety).");
            }
            throw new BrainLlmException("Model ne khaali jawab diya.");
        }
        if (grounded) {
            String srcs = geminiSources(resp);
            return !StringsKt.isBlank(srcs) ? text + "\n\nSources:\n" + srcs : text;
        }
        return text;
    }

    public static /* synthetic */ String askWithImage$default(BrainLlm brainLlm, Context context, String str, String str2, List list, double d, int i, int i2, Object obj) {
        double d2;
        int i3;
        if ((i2 & 16) == 0) {
            d2 = d;
        } else {
            d2 = 0.2d;
        }
        if ((i2 & 32) == 0) {
            i3 = i;
        } else {
            i3 = 4096;
        }
        return brainLlm.askWithImage(context, str, str2, list, d2, i3);
    }

    public final String askWithImage(Context c, String system, String user, List<byte[]> images, double temperature, int maxTokens) throws JSONException, BrainLlmException {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(system, "system");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(images, "images");
        JSONArray parts = new JSONArray();
        parts.put(new JSONObject().put("text", user));
        for (byte[] img : CollectionsKt.take(images, 6)) {
            parts.put(new JSONObject().put("inlineData", new JSONObject().put("mimeType", "image/jpeg").put("data", Base64.encodeToString(img, 2))));
        }
        JSONObject body = new JSONObject().put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", parts))).put("generationConfig", new JSONObject().put("temperature", temperature).put("maxOutputTokens", maxTokens));
        if (!StringsKt.isBlank(system)) {
            body.put("systemInstruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", system))));
        }
        Intrinsics.checkNotNull(body);
        String text = geminiText(geminiCall(c, body));
        if (StringsKt.isBlank(text)) {
            throw new BrainLlmException("Model ne image par khaali jawab diya.");
        }
        return text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String runAgent$default(BrainLlm brainLlm, Context context, Endpoint endpoint, String str, String str2, JSONArray jSONArray, int i, Function0 function0, Function2 function2, Function1 function1, int i2, Object obj) {
        Function1 function3;
        if ((i2 & Function.MAX_NARGS) == 0) {
            function3 = function1;
        } else {
            function3 = new Function1() { // from class: com.candy.assistant.BrainLlm$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BrainLlm.runAgent$lambda$1((String) obj2);
                }
            };
        }
        return brainLlm.runAgent(context, endpoint, str, str2, jSONArray, i, function0, function2, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runAgent$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final String runAgent(Context c, Endpoint ep, String system, String task, JSONArray tools, int maxSteps, Function0<Boolean> cancelled, Function2<? super String, ? super JSONObject, String> onTool, Function1<? super String, Unit> onNote) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(ep, "ep");
        Intrinsics.checkNotNullParameter(system, "system");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(cancelled, "cancelled");
        Intrinsics.checkNotNullParameter(onTool, "onTool");
        Intrinsics.checkNotNullParameter(onNote, "onNote");
        return ep.getKind() == Kind.OPENAI ? agentOpenAi(c, ep, system, task, tools, maxSteps, cancelled, onTool, onNote) : agentGemini(c, system, task, tools, maxSteps, cancelled, onTool, onNote);
    }

    private final String agentGemini(Context c, String system, String task, JSONArray tools, int maxSteps, Function0<Boolean> cancelled, Function2<? super String, ? super JSONObject, String> onTool, Function1<? super String, Unit> onNote) throws JSONException, BrainLlmException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject content;
        String str;
        JSONObject args;
        String result;
        int i;
        JSONArray parts;
        JSONObject body;
        ArrayList calls;
        StringBuilder answer;
        String str2 = "text";
        JSONArray contents = new JSONArray().put(new JSONObject().put("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", task))));
        String lastText = "";
        int step = 1;
        if (1 <= maxSteps) {
            while (true) {
                String str3 = "Cancel kar diya gaya.";
                if (!cancelled.invoke().booleanValue()) {
                    JSONObject body2 = new JSONObject().put("contents", contents).put("generationConfig", new JSONObject().put("temperature", 0.3d).put("maxOutputTokens", 8192));
                    if (!StringsKt.isBlank(system)) {
                        body2.put("systemInstruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put(str2, system))));
                    }
                    if (tools.length() > 0) {
                        body2.put("tools", new JSONArray().put(new JSONObject().put("functionDeclarations", tools)));
                    }
                    Intrinsics.checkNotNull(body2);
                    JSONObject resp = geminiCall(c, body2);
                    String lastText2 = lastText;
                    JSONArray jSONArrayOptJSONArray = resp.optJSONArray("candidates");
                    if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (content = jSONObjectOptJSONObject.optJSONObject("content")) == null) {
                        throw new BrainLlmException("Model ne koi jawab nahi diya (shayad safety block).");
                    }
                    JSONArray jSONArrayOptJSONArray2 = content.optJSONArray("parts");
                    if (jSONArrayOptJSONArray2 == null) {
                        jSONArrayOptJSONArray2 = new JSONArray();
                    }
                    JSONArray parts2 = jSONArrayOptJSONArray2;
                    if (!content.has("role")) {
                        content.put("role", "model");
                    }
                    contents.put(content);
                    StringBuilder answer2 = new StringBuilder();
                    ArrayList calls2 = new ArrayList();
                    int length = parts2.length();
                    int i2 = 0;
                    while (i2 < length) {
                        JSONArray parts3 = parts2;
                        JSONObject p = parts3.optJSONObject(i2);
                        if (p == null) {
                            i = length;
                            parts = parts3;
                            body = body2;
                            answer = answer2;
                            calls = calls2;
                        } else {
                            i = length;
                            parts = parts3;
                            if (p.has("functionCall")) {
                                JSONObject it = p.optJSONObject("functionCall");
                                if (it != null) {
                                    body = body2;
                                    calls = calls2;
                                    calls.add(it);
                                    answer = answer2;
                                } else {
                                    body = body2;
                                    calls = calls2;
                                    answer = answer2;
                                }
                            } else {
                                body = body2;
                                calls = calls2;
                                if (!p.has(str2) || p.optBoolean("thought", false)) {
                                    answer = answer2;
                                } else {
                                    answer = answer2;
                                    answer.append(p.optString(str2));
                                }
                            }
                        }
                        i2++;
                        calls2 = calls;
                        answer2 = answer;
                        length = i;
                        parts2 = parts;
                        body2 = body;
                    }
                    StringBuilder answer3 = answer2;
                    ArrayList calls3 = calls2;
                    if (!StringsKt.isBlank(answer3)) {
                        String string = answer3.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        lastText2 = StringsKt.trim((CharSequence) string).toString();
                    }
                    if (!calls3.isEmpty()) {
                        JSONArray reply = new JSONArray();
                        Iterator it2 = calls3.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            String str4 = str2;
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            JSONObject fc = (JSONObject) next;
                            if (cancelled.invoke().booleanValue()) {
                                return str3;
                            }
                            Iterator it3 = it2;
                            ArrayList calls4 = calls3;
                            String name = fc.optString("name");
                            JSONObject jSONObjectOptJSONObject2 = fc.optJSONObject("args");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                            }
                            JSONObject args2 = jSONObjectOptJSONObject2;
                            onNote.invoke("Step " + step + ": " + name);
                            try {
                                Intrinsics.checkNotNull(name);
                                str = str3;
                                args = args2;
                                try {
                                    result = onTool.invoke(name, args);
                                } catch (Throwable th) {
                                    Throwable e = th;
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = e.getClass().getSimpleName();
                                    }
                                    result = "ERROR: " + message;
                                }
                            } catch (Throwable th2) {
                                Throwable e = th2;
                                str = str3;
                                args = args2;
                            }
                            reply.put(new JSONObject().put("functionResponse", new JSONObject().put("name", name).put("response", new JSONObject().put("result", StringsKt.take(result, MAX_TOOL_RESULT)))));
                            str2 = str4;
                            it2 = it3;
                            calls3 = calls4;
                            str3 = str;
                        }
                        String str5 = str2;
                        contents.put(new JSONObject().put("role", "user").put("parts", reply));
                        if (step == maxSteps) {
                            lastText = lastText2;
                            break;
                        }
                        step++;
                        lastText = lastText2;
                        str2 = str5;
                    } else {
                        return lastText2;
                    }
                } else {
                    return "Cancel kar diya gaya.";
                }
            }
        }
        String str6 = lastText;
        if (StringsKt.isBlank(str6)) {
            str6 = "Step limit (" + maxSteps + ") khatam ho gayi, kaam adhura reh gaya.";
        }
        return str6;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private final String agentOpenAi(Context c, Endpoint ep, String system, String task, JSONArray tools, int maxSteps, Function0<Boolean> cancelled, Function2<? super String, ? super JSONObject, String> onTool, Function1<? super String, Unit> onNote) throws JSONException, BrainLlmException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject msg;
        JSONArray calls;
        JSONObject args;
        String result;
        BrainLlm brainLlm = this;
        JSONArray msgs = new JSONArray();
        if (!StringsKt.isBlank(system)) {
            msgs.put(new JSONObject().put("role", "system").put("content", system));
        }
        msgs.put(new JSONObject().put("role", "user").put("content", task));
        JSONArray oaTools = brainLlm.toOpenAiTools(tools);
        String lastText = "";
        int step = 1;
        if (1 <= maxSteps) {
            while (!cancelled.invoke().booleanValue()) {
                JSONObject body = new JSONObject().put("model", ep.getModel()).put("messages", msgs).put("temperature", 0.3d).put("max_tokens", 8192);
                if (oaTools.length() > 0) {
                    body.put("tools", oaTools).put("tool_choice", "auto");
                }
                Intrinsics.checkNotNull(body);
                JSONArray jSONArrayOptJSONArray = brainLlm.openAiCall(ep, body).optJSONArray("choices");
                if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (msg = jSONObjectOptJSONObject.optJSONObject("message")) == null) {
                    throw new BrainLlmException("Model ne koi jawab nahi diya.");
                }
                msgs.put(msg);
                String strOptString = msg.optString("content");
                String lastText2 = lastText;
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String text = StringsKt.trim((CharSequence) strOptString).toString();
                if (!StringsKt.isBlank(text)) {
                    lastText2 = text;
                }
                JSONArray calls2 = msg.optJSONArray("tool_calls");
                if (calls2 != null && calls2.length() != 0) {
                    int length = calls2.length();
                    int i = 0;
                    while (i < length) {
                        if (cancelled.invoke().booleanValue()) {
                            return "Cancel kar diya gaya.";
                        }
                        JSONObject tc = calls2.optJSONObject(i);
                        if (tc == null) {
                            calls = calls2;
                        } else {
                            calls = calls2;
                            JSONObject fn = tc.optJSONObject("function");
                            if (fn != null) {
                                String name = fn.optString("name");
                                try {
                                    String strOptString2 = fn.optString("arguments");
                                    if (StringsKt.isBlank(strOptString2)) {
                                        strOptString2 = "{}";
                                    }
                                    try {
                                        args = new JSONObject(strOptString2);
                                    } catch (Exception e) {
                                        args = new JSONObject();
                                    }
                                } catch (Exception e2) {
                                }
                                onNote.invoke("Step " + step + ": " + name);
                                try {
                                    Intrinsics.checkNotNull(name);
                                    try {
                                        result = onTool.invoke(name, args);
                                    } catch (Throwable th) {
                                        Throwable e = th;
                                        String message = e.getMessage();
                                        if (message == null) {
                                            message = e.getClass().getSimpleName();
                                        }
                                        result = "ERROR: " + message;
                                    }
                                } catch (Throwable th2) {
                                    Throwable e = th2;
                                }
                                msgs.put(new JSONObject().put("role", "tool").put("tool_call_id", tc.optString("id")).put("content", StringsKt.take(result, MAX_TOOL_RESULT)));
                            }
                        }
                        i++;
                        calls2 = calls;
                        length = length;
                        oaTools = oaTools;
                    }
                    JSONArray oaTools2 = oaTools;
                    if (step != maxSteps) {
                        step++;
                        brainLlm = this;
                        lastText = lastText2;
                        oaTools = oaTools2;
                    } else {
                        lastText = lastText2;
                    }
                }
                return lastText2;
            }
            return "Cancel kar diya gaya.";
        }
        String str = lastText;
        if (StringsKt.isBlank(str)) {
            str = "Step limit (" + maxSteps + ") khatam ho gayi, kaam adhura reh gaya.";
        }
        return str;
    }

    private final JSONArray toOpenAiTools(JSONArray decls) throws JSONException {
        JSONObject it;
        JSONArray out = new JSONArray();
        int length = decls.length();
        for (int i = 0; i < length; i++) {
            JSONObject d = decls.optJSONObject(i);
            if (d != null) {
                JSONObject it2 = d.optJSONObject("parameters");
                if (it2 == null || (it = INSTANCE.lowerTypes(it2)) == null) {
                    it = new JSONObject().put("type", "object").put("properties", new JSONObject());
                }
                out.put(new JSONObject().put("type", "function").put("function", new JSONObject().put("name", d.optString("name")).put("description", d.optString("description")).put("parameters", it)));
            }
        }
        return out;
    }

    private final JSONObject lowerTypes(JSONObject src) throws JSONException {
        JSONObject out = new JSONObject();
        Iterator<String> itKeys = src.keys();
        while (itKeys.hasNext()) {
            String k = itKeys.next();
            Object v = src.get(k);
            if (Intrinsics.areEqual(k, "type") && (v instanceof String)) {
                String lowerCase = ((String) v).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                out.put(k, lowerCase);
            } else if (v instanceof JSONObject) {
                out.put(k, lowerTypes((JSONObject) v));
            } else {
                out.put(k, v);
            }
        }
        return out;
    }

    private final JSONObject openAiCall(Endpoint ep, JSONObject body) throws JSONException, BrainLlmException {
        String lastErr = "Network error";
        JSONObject x = ep.getExtra();
        if (x != null) {
            Iterator<String> itKeys = x.keys();
            while (itKeys.hasNext()) {
                String k = itKeys.next();
                if (!body.has(k)) {
                    body.put(k, x.get(k));
                }
            }
        }
        for (int attempt = 0; attempt < 3; attempt++) {
            Request.Builder builderUrl = new Request.Builder().url(ep.getBase() + "/chat/completions");
            RequestBody.Companion companion = RequestBody.Companion;
            String string = body.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Request.Builder rb = builderUrl.post(companion.create(string, JSON));
            if (!StringsKt.isBlank(ep.getKey())) {
                rb.header("Authorization", "Bearer " + ep.getKey());
            }
            try {
                Response responseExecute = BrainCore.INSTANCE.getHttp().newCall(rb.build()).execute();
                try {
                    Response r = responseExecute;
                    int code = r.code();
                    ResponseBody responseBodyBody = r.body();
                    String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                    if (strString == null) {
                        strString = "";
                    }
                    String str = strString;
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(responseExecute, null);
                    boolean z = false;
                    if (200 <= code && code < 300) {
                        z = true;
                    }
                    if (z) {
                        try {
                            return new JSONObject(str);
                        } catch (Exception e) {
                            throw new BrainLlmException("Endpoint ka jawab samajh nahi aaya.");
                        }
                    }
                    lastErr = "HTTP " + code + ": " + errorMessage(str, ep.getKey());
                    if (code != 429 && code < 500) {
                        break;
                    }
                    try {
                        Thread.sleep(((long) (attempt + 1)) * ToolScheduler.DUPLICATE_WINDOW_MS);
                    } catch (InterruptedException e2) {
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(responseExecute, th);
                        throw th2;
                    }
                }
            } catch (Exception e3) {
                lastErr = "Internet / endpoint se connect nahi hua (" + e3.getClass().getSimpleName() + ")";
                try {
                    Thread.sleep(((long) (attempt + 1)) * AssistantStateMachine.QUIET_SLEEP_MS);
                } catch (InterruptedException e4) {
                }
            }
        }
        throw new BrainLlmException(lastErr);
    }

    private final JSONObject geminiCall(Context c, JSONObject body) throws BrainLlmException {
        Throwable th;
        String strString;
        List<String> listAll = GeminiKeys.INSTANCE.all(c);
        if (listAll.isEmpty()) {
            throw new BrainLlmException("Gemini API key nahi mili. Settings > Gemini API Key me daalo (ya Brain & Tools me apna model endpoint).");
        }
        List models = CollectionsKt.take(GeminiModels.INSTANCE.codingCandidates((String) CollectionsKt.first((List) listAll)), 5);
        List<String> $this$flatMap$iv = models;
        Collection destination$iv$iv = new ArrayList();
        for (String m : $this$flatMap$iv) {
            List<String> $this$map$iv = listAll;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                List<String> $this$flatMap$iv2 = $this$flatMap$iv;
                String k = (String) item$iv$iv;
                destination$iv$iv2.add(TuplesKt.to(m, k));
                $this$flatMap$iv = $this$flatMap$iv2;
            }
            List<String> $this$flatMap$iv3 = $this$flatMap$iv;
            Iterable list$iv$iv = (List) destination$iv$iv2;
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            $this$flatMap$iv = $this$flatMap$iv3;
        }
        List all = (List) destination$iv$iv;
        List $this$filterNot$iv = all;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            Pair it = (Pair) element$iv$iv;
            if (!GeminiKeys.INSTANCE.isBlocked((String) it.getSecond(), (String) it.getFirst())) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        Collection collection = (List) destination$iv$iv3;
        if (collection.isEmpty()) {
            collection = all;
        }
        List pairs = (List) collection;
        int i = 0;
        int transientRetries = 0;
        String lastErr = "Gemini se jawab nahi mila.";
        while (i < pairs.size()) {
            Pair pair = (Pair) pairs.get(i);
            String model = (String) pair.component1();
            String key = (String) pair.component2();
            Request.Builder builderHeader = new Request.Builder().url(GEMINI_BASE + model + ":generateContent").header("x-goog-api-key", key);
            RequestBody.Companion companion = RequestBody.Companion;
            String string = body.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Request req = builderHeader.post(companion.create(string, JSON)).build();
            try {
                Response responseExecute = BrainCore.INSTANCE.getHttp().newCall(req).execute();
                try {
                    Response r = responseExecute;
                    int code = r.code();
                    ResponseBody responseBodyBody = r.body();
                    if (responseBodyBody != null) {
                        try {
                            strString = responseBodyBody.string();
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                try {
                                    CloseableKt.closeFinally(responseExecute, th);
                                    throw th3;
                                } catch (Exception e) {
                                    e = e;
                                    lastErr = "Internet se connect nahi hua (" + e.getClass().getSimpleName() + ")";
                                    int transientRetries2 = transientRetries + 1;
                                    if (transientRetries < 2) {
                                        try {
                                            Thread.sleep(AssistantStateMachine.QUIET_SLEEP_MS);
                                            transientRetries = transientRetries2;
                                            listAll = listAll;
                                            models = models;
                                        } catch (InterruptedException e2) {
                                        }
                                    } else {
                                        i++;
                                        transientRetries = transientRetries2;
                                        listAll = listAll;
                                        models = models;
                                    }
                                }
                            }
                        }
                    } else {
                        strString = null;
                    }
                    if (strString == null) {
                        strString = "";
                    }
                    String str = strString;
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(responseExecute, null);
                    boolean z = false;
                    if (200 <= code && code < 300) {
                        z = true;
                    }
                    if (z) {
                        GeminiModels.INSTANCE.setGoodCoding(model);
                        try {
                            return new JSONObject(str);
                        } catch (Exception e3) {
                            throw new BrainLlmException("Gemini ka jawab samajh nahi aaya.");
                        }
                    }
                    String msg = errorMessage(str, key);
                    lastErr = "HTTP " + code + ": " + msg;
                    if (code == 503 || code == 500 || code == 502 || code == 504) {
                        int transientRetries3 = transientRetries + 1;
                        if (transientRetries < 3) {
                            List<String> list = listAll;
                            List models2 = models;
                            try {
                                Thread.sleep(((long) transientRetries3) * ToolScheduler.DUPLICATE_WINDOW_MS);
                                transientRetries = transientRetries3;
                                listAll = list;
                                models = models2;
                            } catch (InterruptedException e4) {
                            }
                        } else {
                            transientRetries = transientRetries3;
                        }
                    }
                    if (code == 400 && !new Regex("(?i)model|not found|not supported|api key").containsMatchIn(msg)) {
                        break;
                    }
                    GeminiKeys.INSTANCE.noteError(key, model, code, msg);
                    i++;
                    listAll = listAll;
                    models = models;
                } catch (Throwable th4) {
                    throw th4;
                }
            } catch (Throwable th5) {
                Throwable e = th5;
                listAll = listAll;
                models = models;
            }
        }
        throw new BrainLlmException(lastErr);
    }

    private final String geminiText(JSONObject resp) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray parts;
        JSONArray jSONArrayOptJSONArray = resp.optJSONArray("candidates");
        if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("content")) == null || (parts = jSONObjectOptJSONObject2.optJSONArray("parts")) == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = parts.length();
        for (int i = 0; i < length; i++) {
            JSONObject p = parts.optJSONObject(i);
            if (p != null && p.has("text") && !p.optBoolean("thought", false)) {
                sb.append(p.optString("text"));
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    private final String geminiSources(JSONObject resp) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray chunks;
        JSONObject w;
        JSONArray jSONArrayOptJSONArray = resp.optJSONArray("candidates");
        if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("groundingMetadata")) == null || (chunks = jSONObjectOptJSONObject2.optJSONArray("groundingChunks")) == null) {
            return "";
        }
        LinkedHashSet seen = new LinkedHashSet();
        StringBuilder sb = new StringBuilder();
        int length = chunks.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject3 = chunks.optJSONObject(i);
            if (jSONObjectOptJSONObject3 != null && (w = jSONObjectOptJSONObject3.optJSONObject("web")) != null) {
                String uri = w.optString("uri");
                Intrinsics.checkNotNull(uri);
                if (!StringsKt.isBlank(uri) && seen.add(uri)) {
                    StringBuilder sbAppend = sb.append("- ");
                    String strOptString = w.optString("title");
                    if (StringsKt.isBlank(strOptString)) {
                        strOptString = uri;
                    }
                    sbAppend.append(strOptString).append(" ").append(uri).append('\n');
                    if (seen.size() >= 6) {
                        break;
                    }
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    private final String errorMessage(String body, String key) {
        String m;
        try {
            m = CandyLiveClient.INSTANCE.extractErrorMessage(body);
        } catch (Throwable th) {
            m = body;
        }
        String t = StringsKt.take(StringsKt.isBlank(m) ? body : m, 300);
        return key.length() >= 8 ? KtCompat.replace$default(t, key, "***", false, 4, (Object) null) : t;
    }
}
