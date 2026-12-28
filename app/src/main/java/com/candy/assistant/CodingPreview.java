package com.candy.assistant;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import java.io.ByteArrayInputStream;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CodingKit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J$\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/candy/assistant/CodingPreview;", "", "<init>", "()V", "HOST", "", "ORIGIN", "entryFile", "files", "", "mime", "path", "BRIDGE_JS", "injectBridge", "html", "serve", "Landroid/webkit/WebResourceResponse;", "uri", "Landroid/net/Uri;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CodingPreview {
    private static final String BRIDGE_JS = "(function(){if(window.__miraPatched)return;window.__miraPatched=true;function ok(u){return typeof u==='string'&&(u.indexOf('blob:')===0||u.indexOf('data:')===0);}window.__candySave=function(url,name){fetch(url).then(function(r){return r.blob();}).then(function(b){var fr=new FileReader();fr.onload=function(){try{CandyAndroid.saveFile(String(fr.result),name||'download',b.type||'');}catch(e){}};fr.readAsDataURL(b);}).catch(function(e){try{CandyAndroid.toast('Download fail: '+e);}catch(x){}});};window.print=function(){try{CandyAndroid.printPage(document.title||'Document');}catch(e){}};var oc=HTMLAnchorElement.prototype.click;HTMLAnchorElement.prototype.click=function(){if(this.hasAttribute('download')&&ok(this.href)){window.__candySave(this.href,this.getAttribute('download'));return;}return oc.apply(this,arguments);};var od=HTMLAnchorElement.prototype.dispatchEvent;HTMLAnchorElement.prototype.dispatchEvent=function(ev){if(ev&&ev.type==='click'&&this.hasAttribute('download')&&ok(this.href)){window.__candySave(this.href,this.getAttribute('download'));return true;}return od.apply(this,arguments);};document.addEventListener('click',function(e){var a=e.target&&e.target.closest?e.target.closest('a[download]'):null;if(a&&ok(a.href)){e.preventDefault();window.__candySave(a.href,a.getAttribute('download'));}},true);})();";
    public static final String HOST = "mira-preview.invalid";
    public static final CodingPreview INSTANCE = new CodingPreview();
    public static final String ORIGIN = "https://mira-preview.invalid/";

    private CodingPreview() {
    }

    public final String entryFile(Map<String, String> files) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(files, "files");
        if (files.containsKey("index.html")) {
            return "index.html";
        }
        Iterable $this$firstOrNull$iv = files.keySet();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            String it2 = (String) element$iv;
            if (StringsKt.endsWith(it2, ".html", true)) {
                return (String) element$iv;
            }
        }
        element$iv = null;
        return (String) element$iv;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x004a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0065 A[ORIG_RETURN, RETURN] */
    public final String mime(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String lowerCase = StringsKt.substringAfterLast(path, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "js":
                return "text/javascript";
            case "css":
                return "text/css";
            case "htm":
                return "text/html";
            case "svg":
                return "image/svg+xml";
            case "html":
                return "text/html";
            case "json":
                return "application/json";
            default:
                return "text/plain";
        }
    }

    private final String injectBridge(String html) {
        MatchResult m = KtCompat.find$default(new Regex("<head(\\s[^>]*)?>", RegexOption.IGNORE_CASE), html, 0, 2, null);
        if (m == null) {
            m = KtCompat.find$default(new Regex("<html(\\s[^>]*)?>", RegexOption.IGNORE_CASE), html, 0, 2, null);
        }
        if (m != null) {
            int at = m.getRange().getLast() + 1;
            String strSubstring = html.substring(0, at);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = html.substring(at);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return strSubstring + "<script>(function(){if(window.__miraPatched)return;window.__miraPatched=true;function ok(u){return typeof u==='string'&&(u.indexOf('blob:')===0||u.indexOf('data:')===0);}window.__candySave=function(url,name){fetch(url).then(function(r){return r.blob();}).then(function(b){var fr=new FileReader();fr.onload=function(){try{CandyAndroid.saveFile(String(fr.result),name||'download',b.type||'');}catch(e){}};fr.readAsDataURL(b);}).catch(function(e){try{CandyAndroid.toast('Download fail: '+e);}catch(x){}});};window.print=function(){try{CandyAndroid.printPage(document.title||'Document');}catch(e){}};var oc=HTMLAnchorElement.prototype.click;HTMLAnchorElement.prototype.click=function(){if(this.hasAttribute('download')&&ok(this.href)){window.__candySave(this.href,this.getAttribute('download'));return;}return oc.apply(this,arguments);};var od=HTMLAnchorElement.prototype.dispatchEvent;HTMLAnchorElement.prototype.dispatchEvent=function(ev){if(ev&&ev.type==='click'&&this.hasAttribute('download')&&ok(this.href)){window.__candySave(this.href,this.getAttribute('download'));return true;}return od.apply(this,arguments);};document.addEventListener('click',function(e){var a=e.target&&e.target.closest?e.target.closest('a[download]'):null;if(a&&ok(a.href)){e.preventDefault();window.__candySave(a.href,a.getAttribute('download'));}},true);})();</script>" + strSubstring2;
        }
        MatchResult doctype = KtCompat.find$default(new Regex("^\\s*<!doctype[^>]*>", RegexOption.IGNORE_CASE), html, 0, 2, null);
        if (doctype == null) {
            return "<script>(function(){if(window.__miraPatched)return;window.__miraPatched=true;function ok(u){return typeof u==='string'&&(u.indexOf('blob:')===0||u.indexOf('data:')===0);}window.__candySave=function(url,name){fetch(url).then(function(r){return r.blob();}).then(function(b){var fr=new FileReader();fr.onload=function(){try{CandyAndroid.saveFile(String(fr.result),name||'download',b.type||'');}catch(e){}};fr.readAsDataURL(b);}).catch(function(e){try{CandyAndroid.toast('Download fail: '+e);}catch(x){}});};window.print=function(){try{CandyAndroid.printPage(document.title||'Document');}catch(e){}};var oc=HTMLAnchorElement.prototype.click;HTMLAnchorElement.prototype.click=function(){if(this.hasAttribute('download')&&ok(this.href)){window.__candySave(this.href,this.getAttribute('download'));return;}return oc.apply(this,arguments);};var od=HTMLAnchorElement.prototype.dispatchEvent;HTMLAnchorElement.prototype.dispatchEvent=function(ev){if(ev&&ev.type==='click'&&this.hasAttribute('download')&&ok(this.href)){window.__candySave(this.href,this.getAttribute('download'));return true;}return od.apply(this,arguments);};document.addEventListener('click',function(e){var a=e.target&&e.target.closest?e.target.closest('a[download]'):null;if(a&&ok(a.href)){e.preventDefault();window.__candySave(a.href,a.getAttribute('download'));}},true);})();</script>" + html;
        }
        int at2 = doctype.getRange().getLast() + 1;
        String strSubstring3 = html.substring(0, at2);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = html.substring(at2);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return strSubstring3 + "<script>(function(){if(window.__miraPatched)return;window.__miraPatched=true;function ok(u){return typeof u==='string'&&(u.indexOf('blob:')===0||u.indexOf('data:')===0);}window.__candySave=function(url,name){fetch(url).then(function(r){return r.blob();}).then(function(b){var fr=new FileReader();fr.onload=function(){try{CandyAndroid.saveFile(String(fr.result),name||'download',b.type||'');}catch(e){}};fr.readAsDataURL(b);}).catch(function(e){try{CandyAndroid.toast('Download fail: '+e);}catch(x){}});};window.print=function(){try{CandyAndroid.printPage(document.title||'Document');}catch(e){}};var oc=HTMLAnchorElement.prototype.click;HTMLAnchorElement.prototype.click=function(){if(this.hasAttribute('download')&&ok(this.href)){window.__candySave(this.href,this.getAttribute('download'));return;}return oc.apply(this,arguments);};var od=HTMLAnchorElement.prototype.dispatchEvent;HTMLAnchorElement.prototype.dispatchEvent=function(ev){if(ev&&ev.type==='click'&&this.hasAttribute('download')&&ok(this.href)){window.__candySave(this.href,this.getAttribute('download'));return true;}return od.apply(this,arguments);};document.addEventListener('click',function(e){var a=e.target&&e.target.closest?e.target.closest('a[download]'):null;if(a&&ok(a.href)){e.preventDefault();window.__candySave(a.href,a.getAttribute('download'));}},true);})();</script>" + strSubstring4;
    }

    public final WebResourceResponse serve(Map<String, String> files, Uri uri) {
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!Intrinsics.areEqual(uri.getHost(), HOST)) {
            return null;
        }
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        String path2 = StringsKt.trimStart(path, '/');
        if (path2.length() == 0) {
            String strEntryFile = entryFile(files);
            path2 = strEntryFile != null ? strEntryFile : "";
        }
        String content = files.get(path2);
        if (content == null) {
            return new WebResourceResponse("text/plain", "UTF-8", 404, "Not Found", MapsKt.emptyMap(), new ByteArrayInputStream(new byte[0]));
        }
        String type = mime(path2);
        String body = Intrinsics.areEqual(type, "text/html") ? injectBridge(content) : content;
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("Cache-Control", "no-store"));
        byte[] bytes = body.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new WebResourceResponse(type, "UTF-8", 200, "OK", mapMapOf, new ByteArrayInputStream(bytes));
    }
}
