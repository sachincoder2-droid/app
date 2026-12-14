package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public final class H9 extends ZE1 {
    public static final boolean d;
    public final ArrayList c;

    static {
        d = C6718oz0.k() && Build.VERSION.SDK_INT >= 29;
    }

    public H9() {
        ArrayList arrayListA = AbstractC0450Ei.A(new InterfaceC9330yi2[]{(!C6718oz0.k() || Build.VERSION.SDK_INT < 29) ? null : new I9(), new YX(C8225uc.f), new YX(SR.a), new YX(C9096xr.a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListA) {
            if (((InterfaceC9330yi2) obj).c()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    @Override // defpackage.ZE1
    public final Kg3 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        S9 s9 = x509TrustManagerExtensions != null ? new S9(x509TrustManager, x509TrustManagerExtensions) : null;
        return s9 != null ? s9 : super.b(x509TrustManager);
    }

    @Override // defpackage.ZE1
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object next;
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((InterfaceC9330yi2) next).a(sSLSocket));
        InterfaceC9330yi2 interfaceC9330yi2 = (InterfaceC9330yi2) next;
        if (interfaceC9330yi2 != null) {
            interfaceC9330yi2.d(sSLSocket, str, list);
        }
    }

    @Override // defpackage.ZE1
    public final String f(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((InterfaceC9330yi2) next).a(sSLSocket));
        InterfaceC9330yi2 interfaceC9330yi2 = (InterfaceC9330yi2) next;
        if (interfaceC9330yi2 != null) {
            return interfaceC9330yi2.b(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.ZE1
    public final boolean h(String str) {
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
