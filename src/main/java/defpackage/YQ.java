package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class YQ {
    public static final YQ e;
    public static final YQ f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        C4926iH c4926iH = C4926iH.r;
        C4926iH c4926iH2 = C4926iH.s;
        C4926iH c4926iH3 = C4926iH.t;
        C4926iH c4926iH4 = C4926iH.l;
        C4926iH c4926iH5 = C4926iH.n;
        C4926iH c4926iH6 = C4926iH.m;
        C4926iH c4926iH7 = C4926iH.o;
        C4926iH c4926iH8 = C4926iH.q;
        C4926iH c4926iH9 = C4926iH.p;
        C4926iH[] c4926iHArr = {c4926iH, c4926iH2, c4926iH3, c4926iH4, c4926iH5, c4926iH6, c4926iH7, c4926iH8, c4926iH9, C4926iH.j, C4926iH.k, C4926iH.h, C4926iH.i, C4926iH.f, C4926iH.g, C4926iH.e};
        XQ xq = new XQ();
        xq.b((C4926iH[]) Arrays.copyOf(new C4926iH[]{c4926iH, c4926iH2, c4926iH3, c4926iH4, c4926iH5, c4926iH6, c4926iH7, c4926iH8, c4926iH9}, 9));
        VB2 vb2 = VB2.TLS_1_3;
        VB2 vb3 = VB2.TLS_1_2;
        xq.e(vb2, vb3);
        xq.d();
        xq.a();
        XQ xq2 = new XQ();
        xq2.b((C4926iH[]) Arrays.copyOf(c4926iHArr, 16));
        xq2.e(vb2, vb3);
        xq2.d();
        e = xq2.a();
        XQ xq3 = new XQ();
        xq3.b((C4926iH[]) Arrays.copyOf(c4926iHArr, 16));
        xq3.e(vb2, vb3, VB2.TLS_1_1, VB2.TLS_1_0);
        xq3.d();
        xq3.a();
        f = new YQ(false, false, null, null);
    }

    public YQ(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C4926iH.b.u(str));
        }
        return AbstractC6552oM.q0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !AbstractC5471kJ2.j(strArr, sSLSocket.getEnabledProtocols(), C1088Kl1.b)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || AbstractC5471kJ2.j(strArr2, sSLSocket.getEnabledCipherSuites(), C4926iH.c);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(AbstractC7420rb3.h(str));
        }
        return AbstractC6552oM.q0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof YQ)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        YQ yq = (YQ) obj;
        boolean z = yq.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        return !z2 || (Arrays.equals(this.c, yq.c) && Arrays.equals(this.d, yq.d) && this.b == yq.b);
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
