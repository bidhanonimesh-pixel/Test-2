package com.candy.assistant;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: BrowserActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\tH\u0014J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\tH\u0014J\b\u0010\u0017\u001a\u00020\tH\u0014J\b\u0010\u0018\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/candy/assistant/BrowserActivity;", "Landroid/app/Activity;", "<init>", "()V", "web", "Landroid/webkit/WebView;", "address", "Landroid/widget/TextView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onDestroy", "js", "Lcom/candy/assistant/ActionResult;", "script", "", "timeoutMs", "", "onResume", "onPause", "runBack", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrowserActivity extends Activity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile BrowserActivity active;
    private TextView address;
    private WebView web;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String it;
        super.onCreate(savedInstanceState);
        LinearLayout root = new LinearLayout(this);
        boolean z = true;
        root.setOrientation(1);
        root.setBackgroundColor(-15723750);
        TextView $this$onCreate_u24lambda_u241 = new TextView(this);
        $this$onCreate_u24lambda_u241.setTextColor(-1710101);
        $this$onCreate_u24lambda_u241.setTextSize(12.0f);
        $this$onCreate_u24lambda_u241.setPadding(14, 10, 14, 10);
        $this$onCreate_u24lambda_u241.setText("Candy Browser · Read-only Stage 1");
        this.address = $this$onCreate_u24lambda_u241;
        TextView textView = this.address;
        WebView webView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("address");
            textView = null;
        }
        root.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        this.web = new WebView(this);
        WebView webView2 = this.web;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("web");
            webView2 = null;
        }
        WebSettings $this$onCreate_u24lambda_u242 = webView2.getSettings();
        $this$onCreate_u24lambda_u242.setJavaScriptEnabled(true);
        $this$onCreate_u24lambda_u242.setDomStorageEnabled(true);
        $this$onCreate_u24lambda_u242.setAllowFileAccess(false);
        $this$onCreate_u24lambda_u242.setAllowContentAccess(false);
        $this$onCreate_u24lambda_u242.setAllowFileAccessFromFileURLs(false);
        $this$onCreate_u24lambda_u242.setAllowUniversalAccessFromFileURLs(false);
        $this$onCreate_u24lambda_u242.setMixedContentMode(1);
        $this$onCreate_u24lambda_u242.setJavaScriptCanOpenWindowsAutomatically(false);
        $this$onCreate_u24lambda_u242.setSupportMultipleWindows(false);
        WebView webView3 = this.web;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("web");
            webView3 = null;
        }
        webView3.setWebChromeClient(new WebChromeClient());
        WebView webView4 = this.web;
        if (webView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("web");
            webView4 = null;
        }
        webView4.setWebViewClient(new WebViewClient() { // from class: com.candy.assistant.BrowserActivity.onCreate.3
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri url;
                String u;
                String safe;
                if (request != null && (url = request.getUrl()) != null && (u = url.toString()) != null && (safe = BrowserIntelligence.INSTANCE.validateUrl(u)) != null && view != null) {
                    view.loadUrl(safe);
                }
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                TextView textView2 = BrowserActivity.this.address;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("address");
                    textView2 = null;
                }
                textView2.setText("Candy Browser · " + StringsKt.take(url == null ? "" : url, 180));
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                if (handler != null) {
                    handler.cancel();
                }
            }

            @Override // android.webkit.WebViewClient
            public void onSafeBrowsingHit(WebView view, WebResourceRequest request, int threatType, SafeBrowsingResponse callback) {
                if (callback != null) {
                    callback.backToSafety(true);
                }
            }
        });
        WebView webView5 = this.web;
        if (webView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("web");
            webView5 = null;
        }
        root.addView(webView5, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(root);
        String url = getIntent().getStringExtra(BrowserIntelligence.EXTRA_URL);
        String str = url;
        if (str != null && !StringsKt.isBlank(str)) {
            z = false;
        }
        if (!z && (it = BrowserIntelligence.INSTANCE.validateUrl(url)) != null) {
            WebView webView6 = this.web;
            if (webView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("web");
            } else {
                webView = webView6;
            }
            webView.loadUrl(it);
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        String p0;
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        String it = intent.getStringExtra(BrowserIntelligence.EXTRA_URL);
        if (it == null || (p0 = BrowserIntelligence.INSTANCE.validateUrl(it)) == null) {
            return;
        }
        WebView webView = this.web;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("web");
            webView = null;
        }
        webView.loadUrl(p0);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        WebView webView = this.web;
        WebView webView2 = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("web");
            webView = null;
        }
        webView.stopLoading();
        WebView webView3 = this.web;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("web");
        } else {
            webView2 = webView3;
        }
        webView2.destroy();
        super.onDestroy();
    }

    static /* synthetic */ ActionResult js$default(BrowserActivity browserActivity, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 6000;
        }
        return browserActivity.js(str, j);
    }

    private final ActionResult js(final String script, long timeoutMs) {
        String decoded;
        if (this.web == null) {
            return new ActionResult(false, "Candy Browser open nahi hai. Pehle browser_open_url ya browser_search call karo.");
        }
        final CountDownLatch latch = new CountDownLatch(1);
        final AtomicReference out = new AtomicReference(null);
        runOnUiThread(new Runnable() { // from class: com.candy.assistant.BrowserActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BrowserActivity.js$lambda$6(BrowserActivity.this, script, latch, out);
            }
        });
        if (!latch.await(timeoutMs, TimeUnit.MILLISECONDS)) {
            return new ActionResult(false, "Browser response timeout hua; page load hone ke baad dobara try karo.");
        }
        String raw = (String) out.get();
        if (raw == null) {
            return new ActionResult(false, "Browser se result nahi mila.");
        }
        try {
            Object objNextValue = new JSONTokener(raw).nextValue();
            if (objNextValue == null || (decoded = objNextValue.toString()) == null) {
                decoded = raw;
            }
        } catch (Exception e) {
            decoded = raw;
        }
        return new ActionResult(true, StringsKt.take(decoded, 12000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void js$lambda$6(BrowserActivity this$0, String $script, final CountDownLatch $latch, final AtomicReference $out) {
        try {
            WebView webView = this$0.web;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("web");
                webView = null;
            }
            webView.evaluateJavascript($script, new ValueCallback() { // from class: com.candy.assistant.BrowserActivity$$ExternalSyntheticLambda1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    BrowserActivity.js$lambda$6$lambda$5($out, $latch, (String) obj);
                }
            });
        } catch (Exception e) {
            $latch.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void js$lambda$6$lambda$5(AtomicReference $out, CountDownLatch $latch, String it) {
        $out.set(it);
        $latch.countDown();
    }

    /* JADX INFO: compiled from: BrowserActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fJ\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/candy/assistant/BrowserActivity$Companion;", "", "<init>", "()V", "readPage", "Lcom/candy/assistant/ActionResult;", "inspectPage", "clickControl", "index", "", "typeIntoControl", "text", "", "goBack", "scroll", "direction", "active", "Lcom/candy/assistant/BrowserActivity;", "current", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ActionResult readPage() {
            ActionResult actionResultJs$default;
            BrowserActivity browserActivityCurrent = current();
            return (browserActivityCurrent == null || (actionResultJs$default = BrowserActivity.js$default(browserActivityCurrent, "JSON.stringify({title:document.title,url:location.href,text:(document.body?document.body.innerText:'').slice(0,10000)})", 0L, 2, null)) == null) ? new ActionResult(false, "Candy Browser open nahi hai. Pehle browser_open_url ya browser_search call karo.") : actionResultJs$default;
        }

        public final ActionResult inspectPage() {
            ActionResult actionResultJs$default;
            BrowserActivity browserActivityCurrent = current();
            return (browserActivityCurrent == null || (actionResultJs$default = BrowserActivity.js$default(browserActivityCurrent, "JSON.stringify(Array.from(document.querySelectorAll('a,button,input:not([type=password]):not([type=hidden]):not([type=otp]):not([autocomplete*=cc-]),textarea,select,[role=button]')).filter(e=>{let r=e.getBoundingClientRect();return r.width>0&&r.height>0&&getComputedStyle(e).visibility!=='hidden'}).slice(0,80).map((e,index)=>({index,tag:e.tagName,role:e.getAttribute('role')||'',label:(e.innerText||e.getAttribute('aria-label')||e.getAttribute('placeholder')||e.name||'').trim().slice(0,120),type:e.type||'',href:e.href||'',disabled:!!e.disabled})))", 0L, 2, null)) == null) ? new ActionResult(false, "Candy Browser open nahi hai. Pehle browser_open_url ya browser_search call karo.") : actionResultJs$default;
        }

        public final ActionResult clickControl(int index) {
            ActionResult actionResultJs$default;
            if (!(index >= 0 && index < 80)) {
                return new ActionResult(false, "Control index 0 se 79 ke beech hona chahiye. Pehle browser_inspect_page call karo.");
            }
            String script = "(function(){const a=Array.from(document.querySelectorAll('a,button,input:not([type=password]):not([type=hidden]):not([type=otp]):not([autocomplete*=cc-]),textarea,select,[role=button]')).filter(e=>{let r=e.getBoundingClientRect();return r.width>0&&r.height>0&&getComputedStyle(e).visibility!=='hidden'}).slice(0,80);const e=a[" + index + "];if(!e)return JSON.stringify({ok:false,msg:'Control index page par nahi mila; dobara inspect karo'});const label=(e.innerText||e.getAttribute('aria-label')||e.value||e.name||'').trim().toLowerCase();const typ=(e.type||'').toLowerCase();const bad=/\\b(submit|send|pay|purchase|buy now|delete|remove|post|publish|book now|confirm|checkout|log ?in|sign ?in|sign ?up|subscribe|transfer|place order|save changes|allow|authorize)\\b/.test(label)||typ==='submit'||typ==='reset'||typ==='file'||e.closest('form')&&typ==='submit';if(bad)return JSON.stringify({ok:false,msg:'Safety ke liye ye sensitive/action button click block kiya'});if(e.disabled)return JSON.stringify({ok:false,msg:'Control disabled hai'});e.click();return JSON.stringify({ok:true,msg:'Safe visible control click kiya',label:label.slice(0,100),url:location.href})})()";
            BrowserActivity browserActivityCurrent = current();
            return (browserActivityCurrent == null || (actionResultJs$default = BrowserActivity.js$default(browserActivityCurrent, script, 0L, 2, null)) == null) ? new ActionResult(false, "Candy Browser open nahi hai.") : actionResultJs$default;
        }

        public final ActionResult typeIntoControl(int index, String text) {
            ActionResult actionResultJs$default;
            Intrinsics.checkNotNullParameter(text, "text");
            if (!(index >= 0 && index < 80)) {
                return new ActionResult(false, "Control index 0 se 79 ke beech hona chahiye. Pehle browser_inspect_page call karo.");
            }
            if (StringsKt.isBlank(text) || text.length() > 1000) {
                return new ActionResult(false, "Text khali ya 1000 characters se lamba hai.");
            }
            String encoded = JSONObject.quote(text);
            String script = "(function(){const a=Array.from(document.querySelectorAll('a,button,input:not([type=password]):not([type=hidden]):not([type=otp]):not([autocomplete*=cc-]),textarea,select,[role=button]')).filter(e=>{let r=e.getBoundingClientRect();return r.width>0&&r.height>0&&getComputedStyle(e).visibility!=='hidden'}).slice(0,80);const e=a[" + index + "];if(!e)return JSON.stringify({ok:false,msg:'Control index page par nahi mila; dobara inspect karo'});const tag=e.tagName.toLowerCase(),typ=(e.type||'').toLowerCase(),label=(e.getAttribute('aria-label')||e.getAttribute('placeholder')||e.name||'').toLowerCase(),auto=(e.getAttribute('autocomplete')||'').toLowerCase();if(!(tag==='input'&&(typ===''||typ==='text'||typ==='search'))&&tag!=='textarea')return JSON.stringify({ok:false,msg:'Sirf normal text/search input ya textarea mein typing allowed hai'});if(/password|email|tel|number|date|month|week|time|url|file|hidden|checkbox|radio|submit|button|reset/.test(typ)||/password|otp|one.?time|email|phone|mobile|address|payment|card|cvv|security|account/.test(label)||/password|one-time-code|email|tel|cc-|address/.test(auto))return JSON.stringify({ok:false,msg:'Sensitive field mein typing safety ke liye block hai'});e.focus();e.value=" + encoded + ";e.dispatchEvent(new Event('input',{bubbles:true}));e.dispatchEvent(new Event('change',{bubbles:true}));return JSON.stringify({ok:true,msg:'Text safe field mein type kiya; submit nahi kiya',label:label.slice(0,100),length:" + text + ".length})})()";
            BrowserActivity browserActivityCurrent = current();
            return (browserActivityCurrent == null || (actionResultJs$default = BrowserActivity.js$default(browserActivityCurrent, script, 0L, 2, null)) == null) ? new ActionResult(false, "Candy Browser open nahi hai.") : actionResultJs$default;
        }

        public final ActionResult goBack() {
            ActionResult actionResultRunBack;
            BrowserActivity browserActivityCurrent = current();
            return (browserActivityCurrent == null || (actionResultRunBack = browserActivityCurrent.runBack()) == null) ? new ActionResult(false, "Candy Browser open nahi hai.") : actionResultRunBack;
        }

        public final ActionResult scroll(String direction) {
            Intrinsics.checkNotNullParameter(direction, "direction");
            Set of = SetsKt.setOf(new String[]{"up", "down"});
            String lowerCase = direction.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!of.contains(lowerCase)) {
                return new ActionResult(false, "Direction up ya down honi chahiye.");
            }
            BrowserActivity browserActivityCurrent = current();
            if (browserActivityCurrent != null) {
                String lowerCase2 = direction.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                ActionResult actionResultJs$default = BrowserActivity.js$default(browserActivityCurrent, "window.scrollBy({top:" + (Intrinsics.areEqual(lowerCase2, "down") ? 650 : -650) + ",behavior:'instant'});JSON.stringify({url:location.href,scrollY:window.scrollY})", 0L, 2, null);
                if (actionResultJs$default != null) {
                    return actionResultJs$default;
                }
            }
            return new ActionResult(false, "Candy Browser open nahi hai.");
        }

        private final BrowserActivity current() {
            return BrowserActivity.active;
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        active = this;
    }

    @Override // android.app.Activity
    protected void onPause() {
        if (active == this) {
            active = null;
        }
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActionResult runBack() {
        WebView webView = this.web;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("web");
            webView = null;
        }
        if (!webView.canGoBack()) {
            return new ActionResult(false, "Candy Browser history mein previous page nahi hai.");
        }
        runOnUiThread(new Runnable() { // from class: com.candy.assistant.BrowserActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                BrowserActivity.runBack$lambda$7(BrowserActivity.this);
            }
        });
        return new ActionResult(true, "Candy Browser mein previous page par ja raha hai.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runBack$lambda$7(BrowserActivity this$0) {
        WebView webView = this$0.web;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("web");
            webView = null;
        }
        webView.goBack();
    }
}
