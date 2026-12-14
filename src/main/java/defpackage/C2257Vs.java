package defpackage;

import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.Set;

/* JADX INFO: renamed from: Vs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2257Vs extends WebChromeClient {
    public final C3747dt a;
    public final /* synthetic */ BrowserActivity b;

    public C2257Vs(BrowserActivity browserActivity, C3747dt c3747dt) {
        this.b = browserActivity;
        this.a = c3747dt;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        callback.invoke(str, false, false);
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        permissionRequest.deny();
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        Object value;
        C3747dt c3747dt = this.a;
        c3747dt.g = i;
        c3747dt.f = i < 100;
        Set set = BrowserActivity.q0;
        if (this.b.v(c3747dt)) {
            C2544Yl2 c2544Yl2 = C2713a11.b;
            do {
                value = c2544Yl2.getValue();
            } while (!c2544Yl2.h(value, M01.a((M01) value, null, null, i < 100, i, null, 19)));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        Object value;
        C3747dt c3747dt = this.a;
        if (str != null && !AbstractC8011tn2.o(str)) {
            c3747dt.c.setValue(str);
        }
        Set set = BrowserActivity.q0;
        if (this.b.v(c3747dt)) {
            C2713a11 c2713a11 = C2713a11.a;
            if (str == null || AbstractC8011tn2.o(str)) {
                return;
            }
            C2544Yl2 c2544Yl2 = C2713a11.b;
            do {
                value = c2544Yl2.getValue();
            } while (!c2544Yl2.h(value, M01.a((M01) value, null, str, false, 0, null, 29)));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        BrowserActivity browserActivity = this.b;
        ValueCallback valueCallback2 = browserActivity.n0;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        browserActivity.n0 = valueCallback;
        try {
            browserActivity.o0.f(fileChooserParams.createIntent());
            return true;
        } catch (Exception unused) {
            browserActivity.n0 = null;
            valueCallback.onReceiveValue(null);
            return true;
        }
    }
}
