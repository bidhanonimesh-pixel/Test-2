package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PersonalProfileStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005J\"\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 J\u0016\u0010!\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010$\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010&\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010'\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0005J\u001e\u0010)\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005J\u001a\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010+\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010,\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010-\u001a\u00020%H\u0002J\u0018\u0010.\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006/"}, d2 = {"Lcom/candy/assistant/PersonalProfileStore;", "", "<init>", "()V", "PREFS", "", "CIPHER_KEY", "KEY_ALIAS", "TRANSFORMATION", "supportedFields", "", "getSupportedFields", "()Ljava/util/List;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "key", "Ljavax/crypto/SecretKey;", "encrypt", "plain", "", "decrypt", "encoded", "saveField", "", "field", "value", "saveAll", "values", "", "getField", "isReadable", "", "readAll", "Lorg/json/JSONObject;", "clear", "answerContextForQuestion", "question", "saveCustomField", "customFields", "exportJson", "writeAll", "json", "writeEncrypted", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class PersonalProfileStore {
    private static final String CIPHER_KEY = "profile_ciphertext";
    private static final String KEY_ALIAS = "mira_personal_profile_aes_v1";
    private static final String PREFS = "mira_private_profile_v1";
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";
    public static final PersonalProfileStore INSTANCE = new PersonalProfileStore();
    private static final List<String> supportedFields = CollectionsKt.listOf((Object[]) new String[]{"name", "age", "class_or_education", "occupation", "address", "phone", "email", "city", "state", "country", "languages", "school_or_college", "workplace", "birthday", "emergency_contact", "preferred_name", "about_me", "custom_notes", "date_of_birth", "course", "interests"});

    private PersonalProfileStore() {
    }

    public final List<String> getSupportedFields() {
        return supportedFields;
    }

    private final SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, 0);
    }

    private final SecretKey key() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore ks = KeyStore.getInstance("AndroidKeyStore");
        ks.load(null);
        Key key = ks.getKey(KEY_ALIAS, null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey == null) {
            KeyGenerator generator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            generator.init(new KeyGenParameterSpec.Builder(KEY_ALIAS, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(true).build());
            SecretKey secretKeyGenerateKey = generator.generateKey();
            Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
            return secretKeyGenerateKey;
        }
        SecretKey it = secretKey;
        return it;
    }

    private final String encrypt(byte[] plain) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(1, key());
        byte[] encrypted = cipher.doFinal(plain);
        byte[] iv = cipher.getIV();
        Intrinsics.checkNotNullExpressionValue(iv, "getIV(...)");
        Intrinsics.checkNotNull(encrypted);
        byte[] combined = ArraysKt.plus(iv, encrypted);
        String strEncodeToString = Base64.encodeToString(combined, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    private final byte[] decrypt(String encoded) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] combined = Base64.decode(encoded, 2);
        if (!(combined.length > 12)) {
            throw new IllegalArgumentException("Invalid encrypted profile".toString());
        }
        Intrinsics.checkNotNull(combined);
        byte[] iv = ArraysKt.copyOfRange(combined, 0, 12);
        byte[] ciphertext = ArraysKt.copyOfRange(combined, 12, combined.length);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(2, key(), new GCMParameterSpec(128, iv));
        byte[] bArrDoFinal = cipher.doFinal(ciphertext);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    public final synchronized void saveField(Context context, String field, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!supportedFields.contains(field)) {
            throw new IllegalArgumentException("Unsupported profile field".toString());
        }
        JSONObject current = readAll(context);
        String clean = StringsKt.take(StringsKt.trim((CharSequence) value).toString(), 2000);
        if (StringsKt.isBlank(clean)) {
            current.remove(field);
        } else {
            current.put(field, clean);
        }
        writeAll(context, current);
    }

    public final synchronized void saveAll(Context context, Map<String, String> values) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(values, "values");
        JSONObject json = new JSONObject();
        for (Map.Entry<String, String> entry : values.entrySet()) {
            String field = entry.getKey();
            String value = entry.getValue();
            if (supportedFields.contains(field) && !StringsKt.isBlank(value)) {
                json.put(field, StringsKt.take(StringsKt.trim((CharSequence) value).toString(), 2000));
            }
        }
        String string = json.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeEncrypted(context, string);
    }

    public final String getField(Context context, String field) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(field, "field");
        if (!supportedFields.contains(field)) {
            return "";
        }
        String strOptString = readAll(context).optString(field, "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    public final boolean isReadable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String encoded = prefs(context).getString(CIPHER_KEY, null);
        if (encoded == null) {
            return true;
        }
        try {
            byte[] bArrDecrypt = decrypt(encoded);
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            new JSONObject(new String(bArrDecrypt, UTF_8));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public final JSONObject readAll(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String encoded = prefs(context).getString(CIPHER_KEY, null);
        if (encoded == null) {
            return new JSONObject();
        }
        try {
            byte[] bArrDecrypt = decrypt(encoded);
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            return new JSONObject(new String(bArrDecrypt, UTF_8));
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    public final void clear(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().remove(CIPHER_KEY).apply();
    }

    public final String answerContextForQuestion(Context context, String question) {
        String q;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(question, "question");
        JSONObject p = readAll(context);
        String q2 = question.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q2, "toLowerCase(...)");
        LinkedHashMap selected = new LinkedHashMap();
        List groups = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"name", "preferred_name"}), CollectionsKt.listOf((Object[]) new String[]{"name", "naam", "who am i", "mera naam", "my name"})), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"age", "birthday", "date_of_birth"}), CollectionsKt.listOf((Object[]) new String[]{"age", "umar", "age kitni", "birthday", "janamdin", "date of birth"})), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"class_or_education", "course", "school_or_college", "occupation", "workplace"}), CollectionsKt.listOf((Object[]) new String[]{"class", "study", "padh", "college", "school", "course", "job", "work", "occupation", "profession"})), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"address", "city", "state", "country"}), CollectionsKt.listOf((Object[]) new String[]{"address", "pata", "kahan rehta", "where do i live", "city", "state", "country"})), TuplesKt.to(CollectionsKt.listOf("phone"), CollectionsKt.listOf((Object[]) new String[]{"phone", "mobile number", "number mera", "mera number"})), TuplesKt.to(CollectionsKt.listOf("email"), CollectionsKt.listOf((Object[]) new String[]{"email", "e-mail", "mail id"})), TuplesKt.to(CollectionsKt.listOf("languages"), CollectionsKt.listOf((Object[]) new String[]{"language", "bhasha"})), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"about_me", "custom_notes"}), CollectionsKt.listOf((Object[]) new String[]{"mere baare", "about me", "my details", "personal details", "mere details"}))});
        Iterator it = groups.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Iterable fields = (List) pair.component1();
            List triggers = (List) pair.component2();
            List $this$any$iv = triggers;
            if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                groups = groups;
                it = it;
                z2 = false;
            } else {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        groups = groups;
                        it = it;
                        z2 = false;
                        break;
                    }
                    Object element$iv = it2.next();
                    Iterator it3 = it2;
                    groups = groups;
                    it = it;
                    List triggers2 = triggers;
                    if (StringsKt.contains$default((CharSequence) q2, (CharSequence) element$iv, false, 2, (Object) null)) {
                        z2 = true;
                        break;
                    }
                    it2 = it3;
                    groups = groups;
                    it = it;
                    triggers = triggers2;
                }
            }
            if (z2) {
                Iterable $this$forEach$iv = fields;
                int $i$f$forEach = 0;
                for (Object element$iv2 : $this$forEach$iv) {
                    String f = (String) element$iv2;
                    String it4 = p.optString(f, "");
                    Intrinsics.checkNotNull(it4);
                    if (StringsKt.isBlank(it4)) {
                        it4 = null;
                    }
                    if (it4 != null) {
                        selected.put(f, it4);
                    }
                    $this$forEach$iv = $this$forEach$iv;
                    $i$f$forEach = $i$f$forEach;
                }
            }
        }
        Iterable $this$any$iv2 = CollectionsKt.listOf((Object[]) new String[]{"mere baare", "about me", "my details", "personal details", "mere details"});
        int $i$f$any = 0;
        if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
            z = false;
            q = null;
        } else {
            Iterator it5 = $this$any$iv2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    q = null;
                    z = false;
                    break;
                }
                Object element$iv3 = it5.next();
                Iterable $this$any$iv3 = $this$any$iv2;
                int $i$f$any2 = $i$f$any;
                String q3 = q2;
                Iterator it6 = it5;
                q = null;
                if (StringsKt.contains$default((CharSequence) q2, (CharSequence) element$iv3, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
                $this$any$iv2 = $this$any$iv3;
                it5 = it6;
                $i$f$any = $i$f$any2;
                q2 = q3;
            }
        }
        if (z) {
            for (Object element$iv4 : CollectionsKt.listOf((Object[]) new String[]{"name", "preferred_name", "age", "birthday", "date_of_birth", "class_or_education", "course", "school_or_college", "occupation", "workplace", "languages", "interests", "about_me", "custom_notes"})) {
                String f2 = (String) element$iv4;
                String it7 = p.optString(f2, "");
                Intrinsics.checkNotNull(it7);
                if (StringsKt.isBlank(it7)) {
                    it7 = q;
                }
                if (it7 != null) {
                    selected.put(f2, it7);
                }
            }
        }
        if (selected.isEmpty()) {
            return "";
        }
        Set setEntrySet = selected.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        return CollectionsKt.joinToString$default(setEntrySet, "\n", null, null, 0, null, new Function1() { // from class: com.candy.assistant.PersonalProfileStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PersonalProfileStore.answerContextForQuestion$lambda$13((Map.Entry) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence answerContextForQuestion$lambda$13(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        Object key = entry.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
        String k = (String) key;
        Object value = entry.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
        String v = (String) value;
        return k + ": " + StringsKt.take(v, 500);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x003c  */
    public final synchronized void saveCustomField(Context context, String key, String value) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String cleanKey = StringsKt.take(StringsKt.trim((CharSequence) key).toString(), 60);
        if (StringsKt.isBlank(cleanKey)) {
            z = false;
        } else {
            if (new Regex("[A-Za-z0-9 _.-]+").matches(cleanKey)) {
                z = true;
            } else {
                z = false;
            }
        }
        if (!z) {
            throw new IllegalArgumentException("Invalid custom field name".toString());
        }
        JSONObject json = readAll(context);
        JSONObject custom = json.optJSONObject("_custom");
        if (custom == null) {
            custom = new JSONObject();
        }
        if (StringsKt.isBlank(value)) {
            custom.remove(cleanKey);
        } else {
            custom.put(cleanKey, StringsKt.take(StringsKt.trim((CharSequence) value).toString(), 2000));
        }
        if (custom.length() == 0) {
            json.remove("_custom");
        } else {
            json.put("_custom", custom);
        }
        writeAll(context, json);
    }

    public final Map<String, String> customFields(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject custom = readAll(context).optJSONObject("_custom");
        if (custom == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap out = new LinkedHashMap();
        Iterator<String> itKeys = custom.keys();
        while (itKeys.hasNext()) {
            String k = itKeys.next();
            out.put(k, custom.optString(k, ""));
        }
        return out;
    }

    public final String exportJson(Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = readAll(context).toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void writeAll(Context context, JSONObject json) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        String string = json.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeEncrypted(context, string);
    }

    private final void writeEncrypted(Context context, String plain) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = plain.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String encrypted = encrypt(bytes);
        prefs(context).edit().putString(CIPHER_KEY, encrypted).apply();
    }
}
