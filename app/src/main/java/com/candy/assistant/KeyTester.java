package com.candy.assistant;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: KeyTester.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\fJ\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/candy/assistant/KeyTester;", "", "<init>", "()V", "client", "Lokhttp3/OkHttpClient;", "test", "", "key", "", "model", "onResult", "Lkotlin/Function1;", "run", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class KeyTester {
    public static final KeyTester INSTANCE = new KeyTester();
    private static final OkHttpClient client = new OkHttpClient.Builder().callTimeout(15, TimeUnit.SECONDS).build();

    private KeyTester() {
    }

    public final void test(final String key, final String model, final Function1<? super String, Unit> onResult) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        new Thread(new Runnable() { // from class: com.candy.assistant.KeyTester$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                KeyTester.test$lambda$0(key, model, onResult);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void test$lambda$0(String $key, String $model, Function1 $onResult) {
        String msg;
        try {
            msg = INSTANCE.run($key, $model);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            msg = "✗ Network error: " + message + "\nInternet check karo.";
        }
        $onResult.invoke(msg);
    }

    private final String run(String key, String model) throws IOException {
        Throwable th;
        String body;
        String str;
        Request req = new Request.Builder().url("https://generativelanguage.googleapis.com/v1beta/models?pageSize=1000").header("x-goog-api-key", key).build();
        Response responseExecute = client.newCall(req).execute();
        try {
            Response resp = responseExecute;
            ResponseBody responseBodyBody = resp.body();
            if (responseBodyBody == null) {
                body = null;
            } else {
                try {
                    body = responseBodyBody.string();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (body == null) {
                body = "";
            }
            if (!resp.isSuccessful()) {
                String strExtractErrorMessage = CandyLiveClient.INSTANCE.extractErrorMessage(body);
                if (StringsKt.isBlank(strExtractErrorMessage)) {
                    strExtractErrorMessage = resp.message();
                }
                String why = strExtractErrorMessage;
                String str2 = "✗ HTTP " + resp.code() + ": " + why + "\n\nKey galat, expired ya blocked hai. AI Studio se nayi key banao aur yahan save karo.";
                CloseableKt.closeFinally(responseExecute, null);
                return str2;
            }
            JSONArray models = new JSONObject(body).optJSONArray("models");
            if (models == null) {
                models = new JSONArray();
            }
            boolean found = false;
            boolean liveFlag = false;
            List live = new ArrayList();
            int i = 0;
            int length = models.length();
            while (i < length) {
                JSONObject m = models.getJSONObject(i);
                String strOptString = m.optString("name");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String name = StringsKt.removePrefix(strOptString, (CharSequence) "models/");
                JSONArray methods = m.optJSONArray("supportedGenerationMethods");
                boolean bidi = false;
                if (methods != null) {
                    int length2 = methods.length();
                    int j = 0;
                    while (j < length2) {
                        int i2 = length2;
                        try {
                            if (Intrinsics.areEqual(methods.optString(j), "bidiGenerateContent")) {
                                bidi = true;
                            }
                            j++;
                            length2 = i2;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                }
                if (bidi) {
                    live.add(name);
                }
                if (Intrinsics.areEqual(name, model)) {
                    found = true;
                    liveFlag = bidi;
                }
                i++;
                req = req;
                resp = resp;
            }
            if (found && liveFlag) {
                str = "✓ Key sahi hai aur " + model + " Live ke liye available hai.";
            } else if (found) {
                str = "✓ Key sahi hai aur " + model + " list me mila. (Live flag list me nahi dikha, phir bhi connect try karo.)";
            } else if (!live.isEmpty()) {
                str = "⚠ Key sahi hai, lekin " + model + " is key pe nahi mila.\nAvailable Live models:\n" + CollectionsKt.joinToString$default(CollectionsKt.take(live, 8), "\n", null, null, 0, null, new Function1() { // from class: com.candy.assistant.KeyTester$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return KeyTester.run$lambda$3$lambda$2((String) obj);
                    }
                }, 30, null) + "\n\nApiConfig.kt me MODEL ko inme se kisi ek se badal do.";
            } else {
                str = "⚠ Key sahi hai, lekin list me koi Live model nahi mila.";
            }
            CloseableKt.closeFinally(responseExecute, null);
            return str;
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            throw th;
        } catch (Throwable th5) {
            CloseableKt.closeFinally(responseExecute, th);
            throw th5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence run$lambda$3$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "• " + it;
    }
}
