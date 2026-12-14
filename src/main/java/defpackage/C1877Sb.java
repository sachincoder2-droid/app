package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: Sb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1877Sb extends ZE1 {
    public static final boolean e;
    public final ArrayList c;
    public final C6804pI d;

    static {
        boolean z = false;
        if (C6718oz0.k() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        e = z;
    }

    public C1877Sb() throws NoSuchMethodException {
        C2124Uk2 c2124Uk2;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            c2124Uk2 = new C2124Uk2(cls);
        } catch (Exception e2) {
            ZE1.a.getClass();
            ZE1.i(5, "unable to load android socket classes", e2);
            c2124Uk2 = null;
        }
        ArrayList arrayListA = AbstractC0450Ei.A(new InterfaceC9330yi2[]{c2124Uk2, new YX(C8225uc.f), new YX(SR.a), new YX(C9096xr.a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListA) {
            if (((InterfaceC9330yi2) obj).c()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new C6804pI(method3, method2, method);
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
    public final InterfaceC8402vF2 c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new C1773Rb(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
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
    public final Object g() {
        C6804pI c6804pI = this.d;
        Method method = c6804pI.a;
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, null);
            c6804pI.b.invoke(objInvoke, "response.body().close()");
            return objInvoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // defpackage.ZE1
    public final boolean h(String str) {
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // defpackage.ZE1
    public final void j(Object obj, String str) {
        C6804pI c6804pI = this.d;
        c6804pI.getClass();
        if (obj != null) {
            try {
                c6804pI.c.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        ZE1.i(5, str, null);
    }
}
