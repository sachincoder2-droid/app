package defpackage;

import android.webkit.WebView;
import com.getmaya.android.ui.browser.BrowserActivity;

/* JADX INFO: renamed from: dt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3747dt {
    public final long a;
    public final C9126xy1 b;
    public final C9126xy1 c;
    public final C9126xy1 d;
    public WebView e;
    public boolean f;
    public int g;

    public C3747dt(BrowserActivity browserActivity, String str, String str2, boolean z) {
        long j = browserActivity.i0;
        browserActivity.i0 = 1 + j;
        this.a = j;
        H53 h53 = H53.Y;
        this.b = T03.h(str, h53);
        this.c = T03.h(str2, h53);
        this.d = T03.h(Boolean.valueOf(z), h53);
    }

    public final boolean a() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    public final String b() {
        return (String) this.b.getValue();
    }
}
