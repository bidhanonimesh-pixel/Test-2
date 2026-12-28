package com.candy.assistant;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.FilesKt;
import kotlin.io.OnErrorAction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.Response;

/**
 * Non-synthetic Java wrappers for Kotlin/OkHttp $default methods that javac cannot
 * call directly because kotlinc marks them ACC_SYNTHETIC in bytecode.
 */
public final class KtCompat {
    private KtCompat() {
    }

    // ---- StringsKt ----

    public static boolean contains$default(CharSequence s, CharSequence other, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 2) != 0) {
            ignoreCase = false;
        }
        return StringsKt.contains(s, other, ignoreCase);
    }

    public static boolean contains$default(CharSequence s, char c, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 2) != 0) {
            ignoreCase = false;
        }
        return StringsKt.contains(s, c, ignoreCase);
    }

    public static boolean startsWith$default(String s, String prefix, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 2) != 0) {
            ignoreCase = false;
        }
        return StringsKt.startsWith(s, prefix, ignoreCase);
    }

    public static boolean startsWith$default(CharSequence s, CharSequence prefix, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 2) != 0) {
            ignoreCase = false;
        }
        return StringsKt.startsWith(s, prefix, ignoreCase);
    }

    public static boolean startsWith$default(CharSequence s, char c, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 2) != 0) {
            ignoreCase = false;
        }
        return StringsKt.startsWith(s, c, ignoreCase);
    }

    public static boolean endsWith$default(String s, String suffix, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 2) != 0) {
            ignoreCase = false;
        }
        return StringsKt.endsWith(s, suffix, ignoreCase);
    }

    public static boolean endsWith$default(CharSequence s, CharSequence suffix, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 2) != 0) {
            ignoreCase = false;
        }
        return StringsKt.endsWith(s, suffix, ignoreCase);
    }

    public static boolean endsWith$default(CharSequence s, char c, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 2) != 0) {
            ignoreCase = false;
        }
        return StringsKt.endsWith(s, c, ignoreCase);
    }

    public static String replace$default(String s, String oldValue, String newValue, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 4) != 0) {
            ignoreCase = false;
        }
        return StringsKt.replace(s, oldValue, newValue, ignoreCase);
    }

    public static String replace$default(String s, char oldChar, char newChar, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 4) != 0) {
            ignoreCase = false;
        }
        return StringsKt.replace(s, oldChar, newChar, ignoreCase);
    }

    public static List<String> split$default(CharSequence s, String[] delimiters, boolean ignoreCase, int limit, int mask, Object marker) {
        if ((mask & 2) != 0) {
            ignoreCase = false;
        }
        if ((mask & 4) != 0) {
            limit = 0;
        }
        return StringsKt.split(s, delimiters, ignoreCase, limit);
    }

    public static List<String> split$default(CharSequence s, char[] delimiters, boolean ignoreCase, int limit, int mask, Object marker) {
        if ((mask & 2) != 0) {
            ignoreCase = false;
        }
        if ((mask & 4) != 0) {
            limit = 0;
        }
        return StringsKt.split(s, delimiters, ignoreCase, limit);
    }

    public static String substringBefore$default(String s, char delimiter, String missingDelimiterValue, int mask, Object marker) {
        if ((mask & 2) != 0) {
            missingDelimiterValue = s;
        }
        return StringsKt.substringBefore(s, delimiter, missingDelimiterValue);
    }

    public static String substringBefore$default(String s, String delimiter, String missingDelimiterValue, int mask, Object marker) {
        if ((mask & 2) != 0) {
            missingDelimiterValue = s;
        }
        return StringsKt.substringBefore(s, delimiter, missingDelimiterValue);
    }

    public static String substringBeforeLast$default(String s, char delimiter, String missingDelimiterValue, int mask, Object marker) {
        if ((mask & 2) != 0) {
            missingDelimiterValue = s;
        }
        return StringsKt.substringBeforeLast(s, delimiter, missingDelimiterValue);
    }

    public static String substringBeforeLast$default(String s, String delimiter, String missingDelimiterValue, int mask, Object marker) {
        if ((mask & 2) != 0) {
            missingDelimiterValue = s;
        }
        return StringsKt.substringBeforeLast(s, delimiter, missingDelimiterValue);
    }

    public static String substringAfter$default(String s, char delimiter, String missingDelimiterValue, int mask, Object marker) {
        if ((mask & 2) != 0) {
            missingDelimiterValue = s;
        }
        return StringsKt.substringAfter(s, delimiter, missingDelimiterValue);
    }

    public static String substringAfter$default(String s, String delimiter, String missingDelimiterValue, int mask, Object marker) {
        if ((mask & 2) != 0) {
            missingDelimiterValue = s;
        }
        return StringsKt.substringAfter(s, delimiter, missingDelimiterValue);
    }

    public static String substringAfterLast$default(String s, char delimiter, String missingDelimiterValue, int mask, Object marker) {
        if ((mask & 2) != 0) {
            missingDelimiterValue = s;
        }
        return StringsKt.substringAfterLast(s, delimiter, missingDelimiterValue);
    }

    public static String substringAfterLast$default(String s, String delimiter, String missingDelimiterValue, int mask, Object marker) {
        if ((mask & 2) != 0) {
            missingDelimiterValue = s;
        }
        return StringsKt.substringAfterLast(s, delimiter, missingDelimiterValue);
    }

    public static int indexOf$default(CharSequence s, char c, int startIndex, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 2) != 0) {
            startIndex = 0;
        }
        if ((mask & 4) != 0) {
            ignoreCase = false;
        }
        return StringsKt.indexOf(s, c, startIndex, ignoreCase);
    }

    public static int indexOf$default(CharSequence s, String str, int startIndex, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 2) != 0) {
            startIndex = 0;
        }
        if ((mask & 4) != 0) {
            ignoreCase = false;
        }
        return StringsKt.indexOf(s, str, startIndex, ignoreCase);
    }

    public static int lastIndexOf$default(CharSequence s, char c, int startIndex, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 2) != 0) {
            startIndex = StringsKt.getLastIndex(s);
        }
        if ((mask & 4) != 0) {
            ignoreCase = false;
        }
        return StringsKt.lastIndexOf(s, c, startIndex, ignoreCase);
    }

    public static int lastIndexOf$default(CharSequence s, String str, int startIndex, boolean ignoreCase, int mask, Object marker) {
        if ((mask & 2) != 0) {
            startIndex = StringsKt.getLastIndex(s);
        }
        if ((mask & 4) != 0) {
            ignoreCase = false;
        }
        return StringsKt.lastIndexOf(s, str, startIndex, ignoreCase);
    }

    // ---- CollectionsKt / ArraysKt ----

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static String joinToString$default(Iterable<?> iter, CharSequence sep, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated, Function1 transform, int mask, Object marker) {
        if ((mask & 1) != 0) sep = ", ";
        if ((mask & 2) != 0) prefix = "";
        if ((mask & 4) != 0) postfix = "";
        if ((mask & 8) != 0) limit = -1;
        if ((mask & 16) != 0) truncated = "...";
        if ((mask & 32) != 0) transform = null;
        return CollectionsKt.joinToString(iter, sep, prefix, postfix, limit, truncated, transform);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static String joinToString$default(Object[] arr, CharSequence sep, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated, Function1 transform, int mask, Object marker) {
        if ((mask & 1) != 0) sep = ", ";
        if ((mask & 2) != 0) prefix = "";
        if ((mask & 4) != 0) postfix = "";
        if ((mask & 8) != 0) limit = -1;
        if ((mask & 16) != 0) truncated = "...";
        if ((mask & 32) != 0) transform = null;
        return ArraysKt.joinToString(arr, sep, prefix, postfix, limit, truncated, transform);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static String joinToString$default(byte[] arr, CharSequence sep, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated, Function1 transform, int mask, Object marker) {
        if ((mask & 1) != 0) sep = ", ";
        if ((mask & 2) != 0) prefix = "";
        if ((mask & 4) != 0) postfix = "";
        if ((mask & 8) != 0) limit = -1;
        if ((mask & 16) != 0) truncated = "...";
        if ((mask & 32) != 0) transform = null;
        return ArraysKt.joinToString(arr, sep, prefix, postfix, limit, truncated, transform);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static String joinToString$default(int[] arr, CharSequence sep, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated, Function1 transform, int mask, Object marker) {
        if ((mask & 1) != 0) sep = ", ";
        if ((mask & 2) != 0) prefix = "";
        if ((mask & 4) != 0) postfix = "";
        if ((mask & 8) != 0) limit = -1;
        if ((mask & 16) != 0) truncated = "...";
        if ((mask & 32) != 0) transform = null;
        return ArraysKt.joinToString(arr, sep, prefix, postfix, limit, truncated, transform);
    }

    // ---- Regex ----

    public static MatchResult find$default(Regex regex, CharSequence input, int startIndex, int mask, Object marker) {
        if ((mask & 2) != 0) {
            startIndex = 0;
        }
        return regex.find(input, startIndex);
    }

    public static Sequence<MatchResult> findAll$default(Regex regex, CharSequence input, int startIndex, int mask, Object marker) {
        if ((mask & 2) != 0) {
            startIndex = 0;
        }
        return regex.findAll(input, startIndex);
    }

    // ---- FilesKt ----

    public static void writeText$default(File file, String text, Charset charset, int mask, Object marker) {
        if ((mask & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        FilesKt.writeText(file, text, charset);
    }

    public static String readText$default(File file, Charset charset, int mask, Object marker) {
        if ((mask & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return FilesKt.readText(file, charset);
    }

    public static List<String> readLines$default(File file, Charset charset, int mask, Object marker) {
        if ((mask & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return FilesKt.readLines(file, charset);
    }

    public static File copyTo$default(File src, File target, boolean overwrite, int bufferSize, int mask, Object marker) {
        if ((mask & 2) != 0) {
            overwrite = false;
        }
        if ((mask & 4) != 0) {
            bufferSize = 8192;
        }
        return FilesKt.copyTo(src, target, overwrite, bufferSize);
    }

    @SuppressWarnings("unchecked")
    public static boolean copyRecursively$default(File src, File target, boolean overwrite, Function2<? super File, ? super IOException, ? extends OnErrorAction> onError, int mask, Object marker) {
        if ((mask & 2) != 0) {
            overwrite = false;
        }
        if ((mask & 4) != 0 || onError == null) {
            onError = (f, e) -> OnErrorAction.TERMINATE;
        }
        return FilesKt.copyRecursively(src, target, overwrite, onError);
    }

    // ---- ByteStreamsKt ----

    public static long copyTo$default(InputStream in, OutputStream out, int bufferSize, int mask, Object marker) {
        if ((mask & 2) != 0) {
            bufferSize = 8192;
        }
        return ByteStreamsKt.copyTo(in, out, bufferSize);
    }

    // ---- OkHttp Response ----

    public static String header$default(Response response, String name, String defaultValue, int mask, Object marker) {
        if ((mask & 2) != 0) {
            defaultValue = null;
        }
        return response.header(name, defaultValue);
    }
}
