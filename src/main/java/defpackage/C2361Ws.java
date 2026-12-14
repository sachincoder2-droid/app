package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.io.File;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Ws, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2361Ws extends WebViewClient {
    public final C3747dt a;
    public final /* synthetic */ BrowserActivity b;

    public C2361Ws(BrowserActivity browserActivity, C3747dt c3747dt) {
        this.b = browserActivity;
        this.a = c3747dt;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        this.a.b.setValue(str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Object value;
        M01 m01;
        C3747dt c3747dt = this.a;
        c3747dt.b.setValue(str);
        String title = webView.getTitle();
        if (title != null) {
            if (!(!AbstractC8011tn2.o(title))) {
                title = null;
            }
            if (title != null) {
                c3747dt.c.setValue(title);
            }
        }
        c3747dt.f = false;
        c3747dt.g = 100;
        Set set = BrowserActivity.q0;
        if (this.b.v(c3747dt)) {
            C2713a11 c2713a11 = C2713a11.a;
            String title2 = webView.getTitle();
            C2544Yl2 c2544Yl2 = C2713a11.b;
            do {
                value = c2544Yl2.getValue();
                m01 = (M01) value;
            } while (!c2544Yl2.h(value, M01.a(m01, str, title2 == null ? m01.b : title2, false, 100, null, 16)));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Object value;
        C3747dt c3747dt = this.a;
        c3747dt.b.setValue(str);
        c3747dt.f = true;
        c3747dt.g = 0;
        Set set = BrowserActivity.q0;
        if (this.b.v(c3747dt)) {
            C2713a11.i.incrementAndGet();
            C2713a11.d.i(null);
            C2544Yl2 c2544Yl2 = C2713a11.b;
            do {
                value = c2544Yl2.getValue();
            } while (!c2544Yl2.h(value, M01.a((M01) value, str, null, true, 0, null, 2)));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Object value;
        if (webResourceRequest.isForMainFrame()) {
            Set set = BrowserActivity.q0;
            if (this.b.v(this.a)) {
                C2713a11 c2713a11 = C2713a11.a;
                CharSequence description = webResourceError.getDescription();
                String string = description != null ? description.toString() : null;
                if (string == null) {
                    string = "";
                }
                C2544Yl2 c2544Yl2 = C2713a11.b;
                do {
                    value = c2544Yl2.getValue();
                } while (!c2544Yl2.h(value, M01.a((M01) value, null, null, false, 0, string, 11)));
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Object nu1;
        C2713a11 c2713a11 = C2713a11.a;
        String str = "renderer gone crashed=" + renderProcessGoneDetail.didCrash();
        C2713a11.g = str;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("WEB screen failed: ".concat(str));
        C3747dt c3747dt = this.a;
        WebView webView2 = c3747dt.e;
        BrowserActivity browserActivity = this.b;
        if (webView2 == webView) {
            Set set = BrowserActivity.q0;
            browserActivity.getClass();
            BrowserActivity.s(c3747dt);
        } else {
            try {
                webView.destroy();
            } catch (Throwable unused) {
            }
        }
        Set set2 = BrowserActivity.q0;
        if (!browserActivity.v(c3747dt)) {
            return true;
        }
        try {
            browserActivity.x(c3747dt);
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) == null) {
            return true;
        }
        browserActivity.finish();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        C1668Qa2 c1668Qa2E = XV.e(webResourceRequest.getUrl().toString());
        if (c1668Qa2E == null) {
            return null;
        }
        Map map = AbstractC1772Ra2.a;
        try {
            return AbstractC1772Ra2.b(this.b.getApplicationContext(), c1668Qa2E);
        } catch (Exception e) {
            return AbstractC1772Ra2.a(500, "Website khul nahi paayi (" + e.getClass().getSimpleName() + ").");
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Object nu1;
        Intent intentAddCategory;
        String scheme = webResourceRequest.getUrl().getScheme();
        String lowerCase = scheme != null ? scheme.toLowerCase(Locale.ROOT) : null;
        if (lowerCase == null) {
            lowerCase = "";
        }
        if (BrowserActivity.q0.contains(lowerCase)) {
            return false;
        }
        C2713a11 c2713a11 = C2713a11.a;
        Uri url = webResourceRequest.getUrl();
        try {
            if (AbstractC8011tn2.n(url.getScheme(), "intent")) {
                intentAddCategory = Intent.parseUri(url.toString(), 1);
                intentAddCategory.addCategory("android.intent.category.BROWSABLE");
                intentAddCategory.setComponent(null);
                intentAddCategory.setSelector(null);
            } else {
                intentAddCategory = new Intent("android.intent.action.VIEW", url).addCategory("android.intent.category.BROWSABLE");
            }
            BrowserActivity browserActivity = this.b;
            if (!(browserActivity instanceof Activity)) {
                intentAddCategory.addFlags(268435456);
            }
            browserActivity.startActivity(intentAddCategory);
        } catch (ActivityNotFoundException | SecurityException | Exception unused) {
            if (lowerCase.equals("intent")) {
                try {
                    nu1 = Intent.parseUri(webResourceRequest.getUrl().toString(), 1).getStringExtra("browser_fallback_url");
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                String str = (String) (nu1 instanceof NU1 ? null : nu1);
                if (str != null && (AbstractC8011tn2.u(str, "https://", false) || AbstractC8011tn2.u(str, "http://", false))) {
                    webView.loadUrl(str);
                }
            }
        }
        return true;
    }
}
