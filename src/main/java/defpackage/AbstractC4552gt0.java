package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: renamed from: gt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4552gt0 {
    static {
        new C1849Ru("\"\\".getBytes(SD.a)).Q = "\"\\";
        new C1849Ru("\t ,=".getBytes(SD.a)).Q = "\t ,=";
    }

    public static final boolean a(GU1 gu1) {
        if (AbstractC2894ag3.b(gu1.O.b, "HEAD")) {
            return false;
        }
        int i = gu1.R;
        if (((i >= 100 && i < 200) || i == 204 || i == 304) && AbstractC5471kJ2.k(gu1) == -1) {
            String strD = gu1.T.d("Transfer-Encoding");
            if (strD == null) {
                strD = null;
            }
            if (!"chunked".equalsIgnoreCase(strD)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v2 */
    public static final void b(C6536oI c6536oI, C5354jt0 c5354jt0, C2558Yp0 c2558Yp0) {
        int i;
        long j;
        int i2;
        C6852pU c6852pU;
        String strSubstring;
        if (c6536oI == C6536oI.V) {
            return;
        }
        Pattern pattern = C6852pU.j;
        int size = c2558Yp0.size();
        int i3 = 0;
        int i4 = 0;
        ArrayList arrayList = null;
        while (true) {
            i = 2;
            if (i4 >= size) {
                break;
            }
            if ("Set-Cookie".equalsIgnoreCase(c2558Yp0.e(i4))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(c2558Yp0.h(i4));
            }
            i4++;
        }
        List listUnmodifiableList = Q50.O;
        List listUnmodifiableList2 = arrayList != null ? Collections.unmodifiableList(arrayList) : listUnmodifiableList;
        int size2 = listUnmodifiableList2.size();
        int i5 = 0;
        ArrayList arrayList2 = null;
        while (i5 < size2) {
            String str = (String) listUnmodifiableList2.get(i5);
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c = ';';
            int iH = AbstractC5471kJ2.h(str, ';', i3, i3, 6);
            char c2 = '=';
            int iH2 = AbstractC5471kJ2.h(str, '=', i3, iH, i);
            if (iH2 == iH) {
                i2 = i3;
                c6852pU = null;
            } else {
                String strZ = AbstractC5471kJ2.z(i3, str, iH2);
                if (strZ.length() != 0 && AbstractC5471kJ2.m(strZ) == -1) {
                    String strZ2 = AbstractC5471kJ2.z(iH2 + 1, str, iH);
                    if (AbstractC5471kJ2.m(strZ2) == -1) {
                        int i6 = iH + 1;
                        int length = str.length();
                        boolean z = true;
                        int i7 = i3;
                        boolean z2 = i7 == true ? 1 : 0;
                        boolean z3 = z2 ? 1 : 0;
                        long j2 = -1;
                        long jD = 253402300799999L;
                        String str2 = null;
                        String str3 = null;
                        boolean z4 = i7;
                        while (true) {
                            if (i6 >= length) {
                                if (j2 == Long.MIN_VALUE) {
                                    j = Long.MIN_VALUE;
                                } else if (j2 != -1) {
                                    long j3 = jCurrentTimeMillis + (j2 <= 9223372036854775L ? j2 * ((long) 1000) : Long.MAX_VALUE);
                                    j = (j3 < jCurrentTimeMillis || j3 > 253402300799999L) ? 253402300799999L : j3;
                                } else {
                                    j = jD;
                                }
                                String str4 = c5354jt0.d;
                                if (str2 != null) {
                                    if (!AbstractC2894ag3.b(str4, str2) && (!AbstractC8011tn2.l(str4, str2, false) || str4.charAt((str4.length() - str2.length()) - 1) != '.' || AbstractC5471kJ2.f.e(str4))) {
                                        i2 = 0;
                                        c6852pU = null;
                                        break;
                                    }
                                } else {
                                    str2 = str4;
                                }
                                if (str4.length() != str2.length() && PublicSuffixDatabase.g.a(str2) == null) {
                                    c6852pU = null;
                                    i2 = 0;
                                    break;
                                }
                                i2 = 0;
                                if (str3 == null || !AbstractC8011tn2.u(str3, "/", false)) {
                                    String strB = c5354jt0.b();
                                    int iP = AbstractC5868ln2.P(strB, '/', 0, 6);
                                    strSubstring = iP != 0 ? strB.substring(0, iP) : "/";
                                } else {
                                    strSubstring = str3;
                                }
                                c6852pU = new C6852pU(strZ, strZ2, j, str2, strSubstring, z4, z2, z3, z);
                                break;
                            }
                            int iG = AbstractC5471kJ2.g(str, c, i6, length);
                            int iG2 = AbstractC5471kJ2.g(str, c2, i6, iG);
                            String strZ3 = AbstractC5471kJ2.z(i6, str, iG2);
                            String strZ4 = iG2 < iG ? AbstractC5471kJ2.z(iG2 + 1, str, iG) : "";
                            if (strZ3.equalsIgnoreCase("expires")) {
                                try {
                                    jD = AbstractC9532zU0.d(strZ4.length(), strZ4);
                                    z3 = true;
                                } catch (NumberFormatException | IllegalArgumentException unused) {
                                }
                            } else if (strZ3.equalsIgnoreCase("max-age")) {
                                try {
                                    long j4 = Long.parseLong(strZ4);
                                    j2 = j4 > 0 ? j4 : Long.MIN_VALUE;
                                } catch (NumberFormatException e) {
                                    if (!Pattern.compile("-?\\d+").matcher(strZ4).matches()) {
                                        throw e;
                                    }
                                    j2 = AbstractC8011tn2.u(strZ4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                }
                                z3 = true;
                            } else if (strZ3.equalsIgnoreCase("domain")) {
                                if (!(!AbstractC8011tn2.l(strZ4, ".", false))) {
                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                }
                                String strK = Ac3.k(AbstractC5868ln2.X(".", strZ4));
                                if (strK == null) {
                                    throw new IllegalArgumentException();
                                }
                                str2 = strK;
                                z = false;
                            } else if (strZ3.equalsIgnoreCase("path")) {
                                str3 = strZ4;
                            } else if (strZ3.equalsIgnoreCase("secure")) {
                                z4 = 1;
                            } else if (strZ3.equalsIgnoreCase("httponly")) {
                                z2 = true;
                            }
                            i6 = iG + 1;
                            c = ';';
                            c2 = '=';
                            z4 = z4;
                        }
                    } else {
                        i2 = i3;
                        c6852pU = null;
                    }
                } else {
                    i2 = i3;
                    c6852pU = null;
                }
            }
            if (c6852pU != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(c6852pU);
            }
            i5++;
            i3 = i2;
            i = 2;
        }
        if (arrayList2 != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList2);
        }
        listUnmodifiableList.isEmpty();
    }
}
