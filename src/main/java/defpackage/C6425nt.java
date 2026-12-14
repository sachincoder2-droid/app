package defpackage;

import android.content.Context;
import android.webkit.JavascriptInterface;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: nt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6425nt {
    public final Context a;

    public C6425nt(Context context) {
        this.a = context;
    }

    @JavascriptInterface
    public final void fail(String str) {
        C5911ly1 c5911ly1;
        ConcurrentHashMap concurrentHashMap = AbstractC6961pt.b;
        if (str == null || (c5911ly1 = (C5911ly1) concurrentHashMap.remove(str)) == null) {
            return;
        }
        AbstractC6961pt.b(this.a, (C6693ot) c5911ly1.O, false);
    }

    @JavascriptInterface
    public final void save(String str, String str2) {
        C5911ly1 c5911ly1;
        boolean zC;
        ConcurrentHashMap concurrentHashMap = AbstractC6961pt.b;
        if (str == null || (c5911ly1 = (C5911ly1) concurrentHashMap.remove(str)) == null) {
            return;
        }
        C6693ot c6693ot = (C6693ot) c5911ly1.O;
        String str3 = (String) c5911ly1.P;
        AW2 aw2F = null;
        if (str2 != null) {
            if (str2.length() > 48000000) {
                str2 = null;
            }
            if (str2 != null) {
                aw2F = AbstractC3538d53.f(str2);
            }
        }
        Context context = this.a;
        if (aw2F != null) {
            String str4 = c6693ot.a;
            if (str3.length() == 0) {
                str3 = (String) aw2F.P;
            }
            zC = AbstractC6961pt.c(context, str4, str3, (byte[]) aw2F.Q);
        } else {
            zC = false;
        }
        AbstractC6961pt.b(context, c6693ot, zC);
    }
}
