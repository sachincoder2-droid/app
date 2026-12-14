package defpackage;

import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: renamed from: fD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4106fD {
    public static final C4106fD c = new C4106fD(AbstractC6552oM.t0(new ArrayList()), null);
    public final Set a;
    public final Kg3 b;

    public C4106fD(Set set, Kg3 kg3) {
        this.a = set;
        this.b = kg3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    public final void a(String str, InterfaceC0035Ai0 interfaceC0035Ai0) throws NoSuchAlgorithmException, SSLPeerUnverifiedException {
        Set set = this.a;
        Q50 q50 = Q50.O;
        List<C3838eD> arrayList = q50;
        for (Object obj : set) {
            C3838eD c3838eD = (C3838eD) obj;
            String str2 = c3838eD.a;
            boolean zEquals = false;
            if (AbstractC8011tn2.u(str2, "**.", false)) {
                int length = str2.length() - 3;
                int length2 = str.length() - length;
                if (AbstractC8011tn2.p(str.length() - length, 3, length, str, c3838eD.a, false) && (length2 == 0 || str.charAt(length2 - 1) == '.')) {
                    zEquals = true;
                }
            } else if (AbstractC8011tn2.u(str2, "*.", false)) {
                int length3 = str2.length() - 1;
                int length4 = str.length() - length3;
                if (AbstractC8011tn2.p(str.length() - length3, 1, length3, str, c3838eD.a, false) && AbstractC5868ln2.P(str, '.', length4 - 1, 4) == -1) {
                    zEquals = true;
                }
            } else {
                zEquals = str.equals(str2);
            }
            if (zEquals) {
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList();
                }
                ZF2.b(arrayList).add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) interfaceC0035Ai0.a();
        for (X509Certificate x509Certificate : list) {
            C1849Ru c1849RuC = null;
            C1849Ru c1849RuC2 = null;
            for (C3838eD c3838eD2 : arrayList) {
                String str3 = c3838eD2.b;
                boolean zB = AbstractC2894ag3.b(str3, "sha256");
                C1849Ru c1849Ru = c3838eD2.c;
                if (zB) {
                    if (c1849RuC == null) {
                        c1849RuC = C7191qj1.B(x509Certificate.getPublicKey().getEncoded()).c("SHA-256");
                    }
                    if (AbstractC2894ag3.b(c1849Ru, c1849RuC)) {
                        return;
                    }
                } else {
                    if (!AbstractC2894ag3.b(str3, "sha1")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + c3838eD2.b);
                    }
                    if (c1849RuC2 == null) {
                        c1849RuC2 = C7191qj1.B(x509Certificate.getPublicKey().getEncoded()).c("SHA-1");
                    }
                    if (AbstractC2894ag3.b(c1849Ru, c1849RuC2)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb.append("\n    ");
            sb.append(Lg3.e(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        for (C3838eD c3838eD3 : arrayList) {
            sb.append("\n    ");
            sb.append(c3838eD3);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4106fD) {
            C4106fD c4106fD = (C4106fD) obj;
            if (AbstractC2894ag3.b(c4106fD.a, this.a) && AbstractC2894ag3.b(c4106fD.b, this.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        Kg3 kg3 = this.b;
        return iHashCode + (kg3 != null ? kg3.hashCode() : 0);
    }
}
