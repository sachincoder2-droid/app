package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.Set;

/* JADX INFO: renamed from: bt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3213bt extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ BrowserActivity Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3213bt(BrowserActivity browserActivity, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = browserActivity;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        WebView webView;
        WebView webView2;
        String strB;
        String strB2;
        String strB3;
        WebView webView3;
        WebView webView4;
        String strR = null;
        UG2 ug2 = UG2.a;
        BrowserActivity browserActivity = this.Q;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        switch (this.P) {
            case 0:
                BrowserActivity.p(interfaceC6123mk1, false);
                browserActivity.q("https://www.google.com/", false);
                break;
            case 1:
                BrowserActivity.p(interfaceC6123mk1, false);
                C3747dt c3747dtU = browserActivity.u();
                if (c3747dtU != null && (webView = c3747dtU.e) != null) {
                    webView.reload();
                }
                break;
            case 2:
                BrowserActivity.p(interfaceC6123mk1, false);
                C3747dt c3747dtU2 = browserActivity.u();
                if (c3747dtU2 != null && (webView2 = c3747dtU2.e) != null) {
                    c3747dtU2.d.setValue(Boolean.valueOf(true ^ c3747dtU2.a()));
                    WebSettings settings = webView2.getSettings();
                    if (c3747dtU2.a()) {
                        LQ1 lq1 = AbstractC7764st.a;
                        strR = AbstractC8011tn2.r(AbstractC7764st.a.g(WebSettings.getDefaultUserAgent(browserActivity), "(X11; Linux x86_64)"), " Mobile", "", false);
                    }
                    settings.setUserAgentString(strR);
                    webView2.reload();
                }
                break;
            case 3:
                BrowserActivity.p(interfaceC6123mk1, false);
                C3747dt c3747dtU3 = browserActivity.u();
                if (c3747dtU3 != null && (strB = c3747dtU3.b()) != null) {
                    if (!AbstractC7764st.a(strB) || XV.e(strB) != null) {
                        strB = null;
                    }
                    if (strB != null) {
                        try {
                            browserActivity.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", strB), null));
                        } catch (Throwable unused) {
                        }
                    }
                }
                break;
            case 4:
                BrowserActivity.p(interfaceC6123mk1, false);
                C3747dt c3747dtU4 = browserActivity.u();
                if (c3747dtU4 != null && (strB2 = c3747dtU4.b()) != null) {
                    if (!AbstractC7764st.a(strB2) || XV.e(strB2) != null) {
                        strB2 = null;
                    }
                    if (strB2 != null) {
                        Object systemService = browserActivity.getSystemService("clipboard");
                        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(ClipData.newPlainText("link", strB2));
                        }
                        Toast.makeText(browserActivity, AbstractC8765wc3.h(browserActivity, R.string.toolsui_browser_copied, new Object[0]), 0).show();
                    }
                }
                break;
            case 5:
                BrowserActivity.p(interfaceC6123mk1, false);
                C3747dt c3747dtU5 = browserActivity.u();
                if (c3747dtU5 != null && (strB3 = c3747dtU5.b()) != null) {
                    AbstractC5030if3.f(AbstractC8790wh3.a(browserActivity), null, 0, new C5621kt(XV.e(strB3), browserActivity, strB3, null), 3);
                }
                break;
            case 6:
                BrowserActivity.p(interfaceC6123mk1, false);
                browserActivity.getClass();
                try {
                    browserActivity.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS").addFlags(268435456));
                } catch (Throwable unused2) {
                }
                break;
            case 7:
                BrowserActivity.p(interfaceC6123mk1, false);
                browserActivity.finish();
                break;
            case 8:
                Set set = BrowserActivity.q0;
                interfaceC6123mk1.setValue(Boolean.FALSE);
                C3747dt c3747dtU6 = browserActivity.u();
                if (c3747dtU6 != null && (webView3 = c3747dtU6.e) != null) {
                    webView3.clearCache(true);
                }
                Toast.makeText(browserActivity, AbstractC8765wc3.h(browserActivity, R.string.toolsui_browser_cleared, new Object[0]), 0).show();
                break;
            default:
                Set set2 = BrowserActivity.q0;
                interfaceC6123mk1.setValue(Boolean.FALSE);
                browserActivity.getClass();
                CookieManager.getInstance().removeAllCookies(null);
                CookieManager.getInstance().flush();
                WebStorage.getInstance().deleteAllData();
                C3747dt c3747dtU7 = browserActivity.u();
                if (c3747dtU7 != null && (webView4 = c3747dtU7.e) != null) {
                    webView4.reload();
                }
                Toast.makeText(browserActivity, AbstractC8765wc3.h(browserActivity, R.string.toolsui_browser_cleared, new Object[0]), 0).show();
                break;
        }
        return ug2;
        return ug2;
        return ug2;
    }
}
