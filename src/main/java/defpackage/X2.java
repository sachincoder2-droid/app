package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class X2 {
    public final C1799Rh1 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final C4106fD e;
    public final C6536oI f;
    public final Proxy g;
    public final ProxySelector h;
    public final C5354jt0 i;
    public final List j;
    public final List k;

    public X2(String str, int i, C1799Rh1 c1799Rh1, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C4106fD c4106fD, C6536oI c6536oI, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        this.a = c1799Rh1;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = c4106fD;
        this.f = c6536oI;
        this.g = proxy;
        this.h = proxySelector;
        C5086it0 c5086it0 = new C5086it0();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            c5086it0.a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            c5086it0.a = "https";
        }
        String strK = Ac3.k(C8770wd3.O(str, 0, 0, false, 7));
        if (strK == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        c5086it0.d = strK;
        if (1 > i || i >= 65536) {
            throw new IllegalArgumentException(AbstractC6494o8.j("unexpected port: ", i).toString());
        }
        c5086it0.e = i;
        this.i = c5086it0.a();
        this.j = AbstractC5471kJ2.x(list);
        this.k = AbstractC5471kJ2.x(list2);
    }

    public final boolean a(X2 x2) {
        return AbstractC2894ag3.b(this.a, x2.a) && AbstractC2894ag3.b(this.f, x2.f) && AbstractC2894ag3.b(this.j, x2.j) && AbstractC2894ag3.b(this.k, x2.k) && AbstractC2894ag3.b(this.h, x2.h) && AbstractC2894ag3.b(this.g, x2.g) && AbstractC2894ag3.b(this.c, x2.c) && AbstractC2894ag3.b(this.d, x2.d) && AbstractC2894ag3.b(this.e, x2.e) && this.i.e == x2.i.e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof X2) {
            X2 x2 = (X2) obj;
            if (AbstractC2894ag3.b(this.i, x2.i) && a(x2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((Objects.hashCode(this.g) + ((this.h.hashCode() + AbstractC9355yo2.e(this.k, AbstractC9355yo2.e(this.j, (this.f.hashCode() + ((this.a.hashCode() + AbstractC9355yo2.d(527, this.i.i, 31)) * 31)) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        C5354jt0 c5354jt0 = this.i;
        sb.append(c5354jt0.d);
        sb.append(':');
        sb.append(c5354jt0.e);
        sb.append(", ");
        Proxy proxy = this.g;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.h;
        }
        return AbstractC6079mb1.g(sb, str, '}');
    }
}
