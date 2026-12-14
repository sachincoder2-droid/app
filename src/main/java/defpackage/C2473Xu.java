package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: Xu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2473Xu implements InterfaceC5977mC0 {
    public static final C2473Xu b = new C2473Xu(1);
    public final /* synthetic */ int a;

    public /* synthetic */ C2473Xu(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:115:0x0200  */
    /* JADX WARN: Code duplicated, block: B:127:0x0243  */
    /* JADX WARN: Code duplicated, block: B:130:0x0251  */
    /* JADX WARN: Code duplicated, block: B:214:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x027e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x024b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0274 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0233 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0109  */
    /* JADX WARN: Code duplicated, block: B:66:0x0110  */
    /* JADX WARN: Code duplicated, block: B:69:0x011d A[LOOP:2: B:65:0x010e->B:69:0x011d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0148  */
    @Override // defpackage.InterfaceC5977mC0
    public final GU1 a(C9488zJ0 c9488zJ0) throws IOException {
        C2558Yp0 c2558Yp0;
        int i;
        int length;
        int length2;
        String string;
        String string2;
        int i2;
        int i3 = 3;
        Object obj = null;
        int i4 = 0;
        int i5 = 1;
        switch (this.a) {
            case 0:
                System.currentTimeMillis();
                LT1 lt1 = (LT1) c9488zJ0.i;
                NY ny = new NY(i3, lt1, obj);
                if (lt1 != null) {
                    C2057Tu c2057Tu = lt1.f;
                    if (c2057Tu == null) {
                        int i6 = C2057Tu.n;
                        C2558Yp0 c2558Yp1 = lt1.c;
                        int size = c2558Yp1.size();
                        String str = null;
                        int i7 = 0;
                        boolean z = false;
                        boolean z2 = false;
                        boolean z3 = false;
                        boolean z4 = false;
                        boolean z5 = false;
                        boolean z6 = false;
                        boolean z7 = false;
                        boolean z8 = false;
                        int i8 = 1;
                        int iY = -1;
                        int iY2 = -1;
                        int iY3 = -1;
                        int iY4 = -1;
                        while (i7 < size) {
                            String strE = c2558Yp1.e(i7);
                            String strH = c2558Yp1.h(i7);
                            if (AbstractC8011tn2.n(strE, "Cache-Control")) {
                                if (str == null) {
                                    str = strH;
                                }
                                i = i4;
                                while (i < strH.length()) {
                                    length = strH.length();
                                    length2 = i;
                                    while (true) {
                                        if (length2 < length) {
                                            length2 = strH.length();
                                        } else if (AbstractC5868ln2.y("=,;", strH.charAt(length2))) {
                                            length2++;
                                        }
                                    }
                                    string = AbstractC5868ln2.s0(strH.substring(i, length2)).toString();
                                    if (length2 != strH.length() || strH.charAt(length2) == ',' || strH.charAt(length2) == ';') {
                                        i = length2 + 1;
                                        string2 = null;
                                    } else {
                                        int length3 = length2 + 1;
                                        byte[] bArr = AbstractC5471kJ2.a;
                                        int length4 = strH.length();
                                        while (true) {
                                            if (length3 >= length4) {
                                                i2 = 1;
                                                length3 = strH.length();
                                            } else {
                                                char cCharAt = strH.charAt(length3);
                                                if (cCharAt == ' ' || cCharAt == '\t') {
                                                    length3++;
                                                } else {
                                                    i2 = 1;
                                                }
                                            }
                                        }
                                        if (length3 >= strH.length() || strH.charAt(length3) != '\"') {
                                            int length5 = strH.length();
                                            int length6 = length3;
                                            while (true) {
                                                if (length6 < length5) {
                                                    int i9 = length5;
                                                    if (!AbstractC5868ln2.y(",;", strH.charAt(length6))) {
                                                        length6++;
                                                        length5 = i9;
                                                    }
                                                } else {
                                                    length6 = strH.length();
                                                }
                                            }
                                            string2 = AbstractC5868ln2.s0(strH.substring(length3, length6)).toString();
                                            i = length6;
                                        } else {
                                            int i10 = length3 + i2;
                                            int iK = AbstractC5868ln2.K(strH, '\"', i10, false, 4);
                                            String strSubstring = strH.substring(i10, iK);
                                            int i11 = iK + 1;
                                            string2 = strSubstring;
                                            i = i11;
                                        }
                                    }
                                    if ("no-cache".equalsIgnoreCase(string)) {
                                        i5 = 1;
                                        z = true;
                                    } else if ("no-store".equalsIgnoreCase(string)) {
                                        i5 = 1;
                                        z2 = true;
                                    } else {
                                        if ("max-age".equalsIgnoreCase(string)) {
                                            iY = AbstractC5471kJ2.y(-1, string2);
                                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                                            iY2 = AbstractC5471kJ2.y(-1, string2);
                                        } else if ("private".equalsIgnoreCase(string)) {
                                            i5 = 1;
                                            z3 = true;
                                        } else if ("public".equalsIgnoreCase(string)) {
                                            i5 = 1;
                                            z4 = true;
                                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                                            i5 = 1;
                                            z5 = true;
                                        } else if ("max-stale".equalsIgnoreCase(string)) {
                                            iY3 = AbstractC5471kJ2.y(Reader.READ_DONE, string2);
                                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                                            iY4 = AbstractC5471kJ2.y(-1, string2);
                                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                                            i5 = 1;
                                            z6 = true;
                                        } else if ("no-transform".equalsIgnoreCase(string)) {
                                            i5 = 1;
                                            z7 = true;
                                        } else if ("immutable".equalsIgnoreCase(string)) {
                                            i5 = 1;
                                            z8 = true;
                                        } else {
                                            i5 = 1;
                                        }
                                        i5 = 1;
                                    }
                                }
                                int i12 = i5;
                                i7 += i12;
                                i5 = i12;
                                i4 = 0;
                            } else {
                                if (AbstractC8011tn2.n(strE, "Pragma")) {
                                }
                                int i13 = i5;
                                i7 += i13;
                                i5 = i13;
                                i4 = 0;
                            }
                            i8 = i4;
                            i = i4;
                            while (i < strH.length()) {
                                length = strH.length();
                                length2 = i;
                                while (true) {
                                    if (length2 < length) {
                                        length2 = strH.length();
                                    } else if (AbstractC5868ln2.y("=,;", strH.charAt(length2))) {
                                        length2++;
                                    }
                                }
                                string = AbstractC5868ln2.s0(strH.substring(i, length2)).toString();
                                if (length2 != strH.length()) {
                                    i = length2 + 1;
                                    string2 = null;
                                } else {
                                    i = length2 + 1;
                                    string2 = null;
                                }
                                if ("no-cache".equalsIgnoreCase(string)) {
                                    i5 = 1;
                                    z = true;
                                } else if ("no-store".equalsIgnoreCase(string)) {
                                    i5 = 1;
                                    z2 = true;
                                } else {
                                    if ("max-age".equalsIgnoreCase(string)) {
                                        iY = AbstractC5471kJ2.y(-1, string2);
                                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                                        iY2 = AbstractC5471kJ2.y(-1, string2);
                                    } else if ("private".equalsIgnoreCase(string)) {
                                        i5 = 1;
                                        z3 = true;
                                    } else if ("public".equalsIgnoreCase(string)) {
                                        i5 = 1;
                                        z4 = true;
                                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                                        i5 = 1;
                                        z5 = true;
                                    } else if ("max-stale".equalsIgnoreCase(string)) {
                                        iY3 = AbstractC5471kJ2.y(Reader.READ_DONE, string2);
                                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                                        iY4 = AbstractC5471kJ2.y(-1, string2);
                                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                                        i5 = 1;
                                        z6 = true;
                                    } else if ("no-transform".equalsIgnoreCase(string)) {
                                        i5 = 1;
                                        z7 = true;
                                    } else if ("immutable".equalsIgnoreCase(string)) {
                                        i5 = 1;
                                        z8 = true;
                                    } else {
                                        i5 = 1;
                                    }
                                    i5 = 1;
                                }
                            }
                            int i14 = i5;
                            i7 += i14;
                            i5 = i14;
                            i4 = 0;
                        }
                        c2057Tu = new C2057Tu(z, z2, iY, iY2, z3, z4, z5, iY3, iY4, z6, z7, z8, i8 == 0 ? null : str);
                        lt1.f = c2057Tu;
                    }
                    if (c2057Tu.j) {
                        Object obj2 = null;
                        ny = new NY(3, obj2, obj2);
                    }
                }
                C4420gO1 c4420gO1 = (C4420gO1) c9488zJ0.g;
                if (!(c4420gO1 instanceof C4420gO1)) {
                    c4420gO1 = null;
                }
                if (c4420gO1 != null) {
                    C8289uq0 c8289uq0 = c4420gO1.S;
                }
                LT1 lt2 = (LT1) ny.P;
                GU1 gu1 = (GU1) ny.Q;
                if (lt2 == null && gu1 == null) {
                    FU1 fu1 = new FU1();
                    fu1.a = lt1;
                    fu1.b = FM1.HTTP_1_1;
                    fu1.c = 504;
                    fu1.d = "Unsatisfiable Request (only-if-cached)";
                    fu1.g = AbstractC5471kJ2.c;
                    fu1.k = -1L;
                    fu1.l = System.currentTimeMillis();
                    return fu1.a();
                }
                if (lt2 == null) {
                    FU1 fu1D = gu1.d();
                    GU1 gu1N = C8770wd3.n(gu1);
                    FU1.b("cacheResponse", gu1N);
                    fu1D.i = gu1N;
                    return fu1D.a();
                }
                GU1 gu1F = c9488zJ0.f(lt2);
                if (gu1 != null) {
                    if (gu1F.R == 304) {
                        FU1 fu1D2 = gu1.d();
                        ArrayList arrayList = new ArrayList(20);
                        C2558Yp0 c2558Yp2 = gu1.T;
                        int size2 = c2558Yp2.size();
                        int i15 = 0;
                        while (true) {
                            C2558Yp0 c2558Yp3 = gu1F.T;
                            if (i15 >= size2) {
                                int size3 = c2558Yp3.size();
                                for (int i16 = 0; i16 < size3; i16++) {
                                    String strE2 = c2558Yp3.e(i16);
                                    if (!"Content-Length".equalsIgnoreCase(strE2) && !"Content-Encoding".equalsIgnoreCase(strE2) && !"Content-Type".equalsIgnoreCase(strE2) && C8770wd3.I(strE2)) {
                                        String strH2 = c2558Yp3.h(i16);
                                        arrayList.add(strE2);
                                        arrayList.add(AbstractC5868ln2.s0(strH2).toString());
                                    }
                                }
                                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                KA ka = new KA(1);
                                ka.a.addAll(Arrays.asList(strArr));
                                fu1D2.f = ka;
                                fu1D2.k = gu1F.Y;
                                fu1D2.l = gu1F.Z;
                                GU1 gu1N2 = C8770wd3.n(gu1);
                                FU1.b("cacheResponse", gu1N2);
                                fu1D2.i = gu1N2;
                                GU1 gu1N3 = C8770wd3.n(gu1F);
                                FU1.b("networkResponse", gu1N3);
                                fu1D2.h = gu1N3;
                                fu1D2.a();
                                gu1F.U.close();
                                throw null;
                            }
                            String strE3 = c2558Yp2.e(i15);
                            String strH3 = c2558Yp2.h(i15);
                            if ("Warning".equalsIgnoreCase(strE3)) {
                                c2558Yp0 = c2558Yp2;
                                if (!AbstractC8011tn2.u(strH3, "1", false)) {
                                }
                                i15++;
                                c2558Yp2 = c2558Yp0;
                            } else {
                                c2558Yp0 = c2558Yp2;
                            }
                            if ("Content-Length".equalsIgnoreCase(strE3) || "Content-Encoding".equalsIgnoreCase(strE3) || "Content-Type".equalsIgnoreCase(strE3) || !C8770wd3.I(strE3) || c2558Yp3.d(strE3) == null) {
                                arrayList.add(strE3);
                                arrayList.add(AbstractC5868ln2.s0(strH3).toString());
                            }
                            i15++;
                            c2558Yp2 = c2558Yp0;
                        }
                    } else {
                        C6026mO1 c6026mO1 = gu1.U;
                        if (c6026mO1 != null) {
                            AbstractC5471kJ2.d(c6026mO1);
                        }
                    }
                }
                FU1 fu1D3 = gu1F.d();
                GU1 gu1N4 = C8770wd3.n(gu1);
                FU1.b("cacheResponse", gu1N4);
                fu1D3.i = gu1N4;
                GU1 gu1N5 = C8770wd3.n(gu1F);
                FU1.b("networkResponse", gu1N5);
                fu1D3.h = gu1N5;
                return fu1D3.a();
            default:
                C4420gO1 c4420gO2 = (C4420gO1) c9488zJ0.g;
                synchronized (c4420gO2) {
                    try {
                        if (!c4420gO2.c0) {
                            throw new IllegalStateException("released".toString());
                        }
                        if (!(!c4420gO2.b0)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        if (!(!c4420gO2.a0)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C3015b80 c3015b80 = c4420gO2.W;
                C4273fq1 c4273fq1 = c4420gO2.O;
                try {
                    Z70 z70 = new Z70(c4420gO2, c3015b80, c3015b80.a(c9488zJ0.c, c9488zJ0.d, c9488zJ0.e, c4273fq1.o0, c4273fq1.T, !AbstractC2894ag3.b(((LT1) c9488zJ0.i).b, "GET")).j(c4273fq1, c9488zJ0));
                    c4420gO2.Z = z70;
                    c4420gO2.e0 = z70;
                    synchronized (c4420gO2) {
                        c4420gO2.a0 = true;
                        c4420gO2.b0 = true;
                    }
                    if (c4420gO2.d0) {
                        throw new IOException("Canceled");
                    }
                    return C9488zJ0.a(c9488zJ0, 0, z70, null, 61).f((LT1) c9488zJ0.i);
                } catch (VW1 e) {
                    c3015b80.b(e.P);
                    throw e;
                } catch (IOException e2) {
                    c3015b80.b(e2);
                    throw new VW1(e2);
                }
        }
    }
}
