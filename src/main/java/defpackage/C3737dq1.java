package defpackage;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: dq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3737dq1 implements HostnameVerifier {
    public static final C3737dq1 a = new C3737dq1();

    public static List a(X509Certificate x509Certificate, int i) {
        Object obj;
        Q50 q50 = Q50.O;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return q50;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && AbstractC2894ag3.b(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return q50;
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00e6  */
    public static boolean b(String str, X509Certificate x509Certificate) {
        boolean zB;
        int length;
        if (AbstractC5471kJ2.f.e(str)) {
            String strK = Ac3.k(str);
            List listA = a(x509Certificate, 7);
            if (!listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    if (AbstractC2894ag3.b(strK, Ac3.k((String) it.next()))) {
                        return true;
                    }
                }
            }
        } else {
            if (str.length() == ((int) AbstractC2889af3.c(str))) {
                str = str.toLowerCase(Locale.US);
            }
            List<String> listA2 = a(x509Certificate, 2);
            if (!listA2.isEmpty()) {
                for (String lowerCase : listA2) {
                    if (str.length() == 0 || AbstractC8011tn2.u(str, ".", false) || AbstractC8011tn2.l(str, "..", false) || lowerCase == null || lowerCase.length() == 0 || AbstractC8011tn2.u(lowerCase, ".", false) || AbstractC8011tn2.l(lowerCase, "..", false)) {
                        zB = false;
                    } else {
                        String strConcat = !AbstractC8011tn2.l(str, ".", false) ? str.concat(".") : str;
                        if (!AbstractC8011tn2.l(lowerCase, ".", false)) {
                            lowerCase = lowerCase.concat(".");
                        }
                        if (lowerCase.length() == ((int) AbstractC2889af3.c(lowerCase))) {
                            lowerCase = lowerCase.toLowerCase(Locale.US);
                        }
                        if (!AbstractC5868ln2.x(lowerCase, "*", false)) {
                            zB = AbstractC2894ag3.b(strConcat, lowerCase);
                        } else if (!AbstractC8011tn2.u(lowerCase, "*.", false) || AbstractC5868ln2.K(lowerCase, '*', 1, false, 4) != -1 || strConcat.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                            zB = false;
                        } else {
                            String strSubstring = lowerCase.substring(1);
                            if (AbstractC8011tn2.l(strConcat, strSubstring, false) && ((length = strConcat.length() - strSubstring.length()) <= 0 || AbstractC5868ln2.P(strConcat, '.', length - 1, 4) == -1)) {
                                zB = true;
                            } else {
                                zB = false;
                            }
                        }
                    }
                    if (zB) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        if (!(str.length() == ((int) AbstractC2889af3.c(str)))) {
            return false;
        }
        try {
            return b(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}
