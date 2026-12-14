package defpackage;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Pp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1622Pp0 {
    public final VB2 a;
    public final C4926iH b;
    public final List c;
    public final C3208br2 d;

    public C1622Pp0(VB2 vb2, C4926iH c4926iH, List list, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.a = vb2;
        this.b = c4926iH;
        this.c = list;
        this.d = new C3208br2(new K4(5, interfaceC0035Ai0));
    }

    public final List a() {
        return (List) this.d.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1622Pp0) {
            C1622Pp0 c1622Pp0 = (C1622Pp0) obj;
            if (c1622Pp0.a == this.a && AbstractC2894ag3.b(c1622Pp0.b, this.b) && AbstractC2894ag3.b(c1622Pp0.a(), a()) && AbstractC2894ag3.b(c1622Pp0.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((a().hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        List<Certificate> listA = a();
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listA, 10));
        for (Certificate certificate : listA) {
            arrayList.add(certificate instanceof X509Certificate ? ((X509Certificate) certificate).getSubjectDN().toString() : certificate.getType());
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.a);
        sb.append(" cipherSuite=");
        sb.append(this.b);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List<Certificate> list = this.c;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
        for (Certificate certificate2 : list) {
            arrayList2.add(certificate2 instanceof X509Certificate ? ((X509Certificate) certificate2).getSubjectDN().toString() : certificate2.getType());
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
