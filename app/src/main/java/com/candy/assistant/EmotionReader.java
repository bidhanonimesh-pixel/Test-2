package com.candy.assistant;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnimeAvatar.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\t\"\u00020\u0007H\u0002¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\r\u001a\u00020\u0007J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0007J.\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¨\u0006\u0017"}, d2 = {"Lcom/candy/assistant/EmotionReader;", "", "<init>", "()V", "hits", "", "t", "", "words", "", "(Ljava/lang/String;[Ljava/lang/String;)I", "fromCandy", "Lcom/candy/assistant/EmotionGuess;", "raw", "fromCue", "Lcom/candy/assistant/Face;", "fromUser", "best", "s", "", "", "curiousMin", "min", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class EmotionReader {
    public static final EmotionReader INSTANCE = new EmotionReader();

    private EmotionReader() {
    }

    private final int hits(String t, String... words) {
        int n = 0;
        for (String w : words) {
            if (StringsKt.contains$default((CharSequence) t, (CharSequence) w, false, 2, (Object) null)) {
                n++;
            }
        }
        return n;
    }

    public final EmotionGuess fromCandy(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String lowerCase = raw.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.isBlank(lowerCase)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Face.LAUGHING, Float.valueOf(hits(lowerCase, "haha", "hehe", "hihi", "lol", "lmao", "😂", "🤣") * 0.45f));
        linkedHashMap.put(Face.HAPPY, Float.valueOf(hits(lowerCase, "khush", "happy", "yay", "great", "wonderful", "badhiya", "mast", "awesome", "amazing", "nice", "😊", "😄", "🥰", "shukriya", "welcome") * 0.3f));
        linkedHashMap.put(Face.EXCITED, Float.valueOf(hits(lowerCase, "excited", "omg", "oh my god", "wow", "woohoo", "congrat", "badhai", "!!", "🎉") * 0.4f));
        linkedHashMap.put(Face.SURPRISED, Float.valueOf(hits(lowerCase, "whaat", "really?", "sach me", "sachi", "kya baat", "arre", "no way", "seriously", "😮", "😲") * 0.4f));
        linkedHashMap.put(Face.SAD, Float.valueOf(hits(lowerCase, " sad", "dukh", "udaas", "sorry", "maaf", "miss you", "yaad", "bura laga", "unfortunately", "😢", "😞", "💔") * 0.35f));
        linkedHashMap.put(Face.CRYING, Float.valueOf(hits(lowerCase, "sniff", "rona", "ro rahi", "aansu", "😭", "tears") * 0.5f));
        linkedHashMap.put(Face.ANGRY, Float.valueOf(hits(lowerCase, "naraaz", "naraz", "gussa", "ghussa", "uff", "hmph", "pout", "annoyed", "😠", "😤", "😡", "bas bahut", "bahut ho gaya", "dimag kharab", "kaan kheench", "baat nahi kar", "mat bolo", "chup", "seriously", "kya samajh rakha", "bura laga", "furious", "angry", "ohho", "ruk ", "गुस्सा", "नाराज") * 0.5f));
        linkedHashMap.put(Face.SHY, Float.valueOf(hits(lowerCase, "sharm", "shy", "blush", "aww stop", "bas karo", "😳", "☺") * 0.4f));
        linkedHashMap.put(Face.EMPATHETIC, Float.valueOf(hits(lowerCase, "i understand", "samajh sakti", "samajhti", "main hoon na", "must be hard", "kitna mushkil", "tough", "hard time") * 0.35f));
        linkedHashMap.put(Face.CARING, Float.valueOf(hits(lowerCase, "khayal", "aaram", "rest", "paani", "khana", "have you eaten", "neend", "take care", "tabiyat", "sehat", "❤", "💕") * 0.35f));
        linkedHashMap.put(Face.REASSURING, Float.valueOf(hits(lowerCase, "don't worry", "dont worry", "chinta mat", "tension mat", "sab theek", "it will be fine", "it's okay", "its okay", "koi baat nahi", "relax", "you can do it", "tum kar loge") * 0.4f));
        linkedHashMap.put(Face.THINKING, Float.valueOf(hits(lowerCase, "hmm", "let me think", "sochne", "soch rahi", "let me check", "ek minute", "dekhti hoon", "let me see", "umm") * 0.4f));
        linkedHashMap.put(Face.CONFUSED, Float.valueOf(hits(lowerCase, "confused", "samajh nahi", "not sure", "pata nahi", "kya matlab", "didn't get", "what do you mean") * 0.4f));
        linkedHashMap.put(Face.CURIOUS, Float.valueOf(((StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "?", false, 2, (Object) null) ? 1.0f : 0.0f) * 0.3f) + (hits(lowerCase, "kya", "kyun", "kaise", "tell me", "batao", "interesting") * 0.2f)));
        return best(linkedHashMap, 0.3f, 0.45f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:?, code lost:
    
        return com.candy.assistant.Face.SAD;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:?, code lost:
    
        return com.candy.assistant.Face.ANGRY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:?, code lost:
    
        return com.candy.assistant.Face.CARING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:?, code lost:
    
        return com.candy.assistant.Face.LAUGHING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:?, code lost:
    
        return com.candy.assistant.Face.HAPPY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:?, code lost:
    
        return com.candy.assistant.Face.CRYING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        if (r0.equals("irritated") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
    
        if (r0.equals("upset") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if (r0.equals("sulky") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r0.equals("proud") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (r0.equals("happy") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (r0.equals("angry") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0072, code lost:
    
        if (r0.equals("pout") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007b, code lost:
    
        if (r0.equals("hurt") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0084, code lost:
    
        if (r0.equals("gasp") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009e, code lost:
    
        if (r0.equals("sad") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ab, code lost:
    
        if (r0.equals("scolding") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b5, code lost:
    
        if (r0.equals("playful") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00bf, code lost:
    
        if (r0.equals("furious") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c9, code lost:
    
        if (r0.equals("annoyed") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e5, code lost:
    
        if (r0.equals("loving") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ef, code lost:
    
        if (r0.equals("giggle") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002a, code lost:
    
        if (r0.equals("surprised") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0106, code lost:
    
        if (r0.equals("crying") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0110, code lost:
    
        if (r0.equals("caring") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x011d, code lost:
    
        if (r0.equals("laughter") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0127, code lost:
    
        if (r0.equals("laughing") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0134, code lost:
    
        if (r0.equals("teasing") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0141, code lost:
    
        if (r0.equals("sniffle") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:?, code lost:
    
        return com.candy.assistant.Face.SURPRISED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        if (r0.equals("worried") == false) goto L96;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Face fromCue(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String lowerCase = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -2061942617:
                break;
            case -1439099233:
                break;
            case -1413564991:
                break;
            case -1413554688:
                break;
            case -1367599218:
                break;
            case -1351690824:
                break;
            case -1321239270:
                if (lowerCase.equals("excited")) {
                    return Face.EXCITED;
                }
                return null;
            case -1246024133:
                break;
            case -1096888401:
                break;
            case -899765118:
                if (lowerCase.equals("sleepy")) {
                    return Face.SLEEPY;
                }
                return null;
            case -852235926:
                break;
            case -505774521:
                break;
            case -493566519:
                break;
            case -491063637:
                break;
            case 113622:
                break;
            case 113860:
                if (lowerCase.equals("shy")) {
                    return Face.SHY;
                }
                return null;
            case 3165367:
                break;
            case 3214351:
                break;
            case 3447006:
                break;
            case 92961185:
                break;
            case 99047136:
                break;
            case 106940924:
                break;
            case 109797688:
                break;
            case 111502311:
                break;
            case 1520123238:
                break;
            case 1525373104:
                break;
            case 1757705883:
                break;
            default:
                return null;
        }
    }

    public final EmotionGuess fromUser(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String lowerCase = raw.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.isBlank(lowerCase)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Face.ANGRY, Float.valueOf(hits(lowerCase, "shut up", "chup kar", "chup ho ja", "bakwas", "bekar", "stupid", "idiot", "pagal", "useless", "tu na", "dimag mat", "nalayak", "बकवास", "चुप") * 0.55f));
        linkedHashMap.put(Face.EMPATHETIC, Float.valueOf(hits(lowerCase, "sad", "udaas", "dukhi", "rona", "depress", "akela", "lonely", "bura lag", "hurt", "miss ", "frustrat") * 0.5f));
        linkedHashMap.put(Face.CARING, Float.valueOf(hits(lowerCase, "tired", "thak", "bimar", "bimaar", "sick", "dard", "pain", "neend", "sar dard", "fever", "bukhar") * 0.5f));
        linkedHashMap.put(Face.REASSURING, Float.valueOf(hits(lowerCase, "stress", "tension", "pareshan", "worried", "darr", "nervous", "exam", "how do i", "kaise karu", "kya karu", "help me") * 0.5f));
        linkedHashMap.put(Face.HAPPY, Float.valueOf(hits(lowerCase, "happy", "khush", "yay", "mast", "thank", "shukriya", "dhanyavad", "great") * 0.4f));
        linkedHashMap.put(Face.EXCITED, Float.valueOf(hits(lowerCase, "selected", "pass ho", "promotion", " won", "jeet", "congrat", "good news", "!!!") * 0.5f));
        linkedHashMap.put(Face.SHY, Float.valueOf(hits(lowerCase, "cute", "beautiful", "pretty", "sundar", "pyari", "love you", "you are the best") * 0.5f));
        linkedHashMap.put(Face.LAUGHING, Float.valueOf(hits(lowerCase, "haha", "lol", "joke", "funny", "hasi", "mazaak") * 0.5f));
        linkedHashMap.put(Face.SURPRISED, Float.valueOf(hits(lowerCase, "guess what", "believe nahi", "shocking", "omg", "wow", "achanak") * 0.5f));
        linkedHashMap.put(Face.CURIOUS, Float.valueOf(((StringsKt.endsWith$default(StringsKt.trim((CharSequence) lowerCase).toString(), "?", false, 2, (Object) null) ? 1.0f : 0.0f) * 0.25f) + (hits(lowerCase, "kya", "kyun", "what", "why", "how", "kaun") * 0.15f)));
        return best(linkedHashMap, 0.3f, 0.4f);
    }

    private final EmotionGuess best(Map<Face, Float> s, float curiousMin, float min) {
        Face bf = null;
        float bv = 0.0f;
        for (Map.Entry<Face, Float> entry : s.entrySet()) {
            Face f = entry.getKey();
            float v = entry.getValue().floatValue();
            if (v > bv) {
                bv = v;
                bf = f;
            }
        }
        if (bf == null) {
            return null;
        }
        Face face = bf;
        float need = face == Face.CURIOUS ? curiousMin : min;
        if (bv >= need) {
            return new EmotionGuess(face, RangesKt.coerceAtMost(bv, 1.0f));
        }
        return null;
    }
}
