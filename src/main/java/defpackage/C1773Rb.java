package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: Rb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1773Rb implements InterfaceC8402vF2 {
    public final X509TrustManager a;
    public final Method b;

    public C1773Rb(X509TrustManager x509TrustManager, Method method) {
        this.a = x509TrustManager;
        this.b = method;
    }

    @Override // defpackage.InterfaceC8402vF2
    public final X509Certificate a(X509Certificate x509Certificate) {
        try {
            return ((TrustAnchor) this.b.invoke(this.a, x509Certificate)).getTrustedCert();
        } catch (IllegalAccessException e) {
            throw new AssertionError("unable to get issues and signature", e);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1773Rb)) {
            return false;
        }
        C1773Rb c1773Rb = (C1773Rb) obj;
        return AbstractC2894ag3.b(this.a, c1773Rb.a) && AbstractC2894ag3.b(this.b, c1773Rb.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.a + ", findByIssuerAndSignatureMethod=" + this.b + ')';
    }
}
