package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ug3 {
    public static C6986pz0 a;

    public static final PW1 a(float f, float f2, float f3, float f4, long j) {
        long jA = AbstractC6923pj1.a(LU.b(j), LU.c(j));
        return new PW1(f, f2, f3, f4, jA, jA, jA, jA);
    }

    public static final LinkedHashMap b(ArrayList arrayList) {
        String str = C0516Ey1.P;
        C0516Ey1 c0516Ey1M = C7057qE0.m("/", false);
        C5911ly1[] c5911ly1Arr = {new C5911ly1(c0516Ey1M, new C6335nY2(c0516Ey1M))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(PU0.f(1));
        PU0.i(linkedHashMap, c5911ly1Arr);
        for (C6335nY2 c6335nY2 : AbstractC6552oM.k0(arrayList, new C4189fX2(3))) {
            if (((C6335nY2) linkedHashMap.put(c6335nY2.a, c6335nY2)) == null) {
                while (true) {
                    C0516Ey1 c0516Ey1 = c6335nY2.a;
                    C0516Ey1 c0516Ey1C = c0516Ey1.c();
                    if (c0516Ey1C == null) {
                        break;
                    }
                    C6335nY2 c6335nY3 = (C6335nY2) linkedHashMap.get(c0516Ey1C);
                    if (c6335nY3 != null) {
                        c6335nY3.h.add(c0516Ey1);
                        break;
                    }
                    C6335nY2 c6335nY4 = new C6335nY2(c0516Ey1C);
                    linkedHashMap.put(c0516Ey1C, c6335nY4);
                    c6335nY4.h.add(c0516Ey1);
                    c6335nY2 = c6335nY4;
                }
            }
        }
        return linkedHashMap;
    }

    public static final String c(int i) {
        Qg3.g(16);
        return "0x".concat(Integer.toString(i, 16));
    }

    public static final void d(BI0 bi0) {
        S03.h(bi0).A();
    }

    public static final boolean e(PW1 pw1) {
        float fB = LU.b(pw1.e);
        long j = pw1.e;
        if (fB == LU.c(j)) {
            float fB2 = LU.b(j);
            long j2 = pw1.f;
            if (fB2 == LU.b(j2) && LU.b(j) == LU.c(j2)) {
                float fB3 = LU.b(j);
                long j3 = pw1.g;
                if (fB3 == LU.b(j3) && LU.b(j) == LU.c(j3)) {
                    float fB4 = LU.b(j);
                    long j4 = pw1.h;
                    if (fB4 == LU.b(j4) && LU.b(j) == LU.c(j4)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final C6335nY2 f(C3349cO1 c3349cO1) throws IOException {
        Long lValueOf;
        int iG = c3349cO1.G();
        if (iG != 33639248) {
            throw new IOException("bad zip: expected " + c(33639248) + " but was " + c(iG));
        }
        c3349cO1.r(4L);
        short sD = c3349cO1.d();
        int i = sD & 65535;
        if ((sD & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + c(i));
        }
        int iD = c3349cO1.d() & 65535;
        short sD2 = c3349cO1.d();
        int i2 = sD2 & 65535;
        short sD3 = c3349cO1.d();
        int i3 = sD3 & 65535;
        if (i2 == -1) {
            lValueOf = null;
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.set(14, 0);
            gregorianCalendar.set(((i3 >> 9) & 127) + 1980, ((i3 >> 5) & 15) - 1, sD3 & 31, (i2 >> 11) & 31, (i2 >> 5) & 63, (sD2 & 31) << 1);
            lValueOf = Long.valueOf(gregorianCalendar.getTime().getTime());
        }
        Long l = lValueOf;
        c3349cO1.G();
        C5498kQ1 c5498kQ1 = new C5498kQ1();
        c5498kQ1.O = ((long) c3349cO1.G()) & 4294967295L;
        C5498kQ1 c5498kQ2 = new C5498kQ1();
        c5498kQ2.O = ((long) c3349cO1.G()) & 4294967295L;
        int iD2 = c3349cO1.d() & 65535;
        int iD3 = c3349cO1.d() & 65535;
        int iD4 = c3349cO1.d() & 65535;
        c3349cO1.r(8L);
        C5498kQ1 c5498kQ3 = new C5498kQ1();
        c5498kQ3.O = ((long) c3349cO1.G()) & 4294967295L;
        String strG = c3349cO1.g(iD2);
        if (AbstractC5868ln2.y(strG, (char) 0)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j = c5498kQ2.O == 4294967295L ? 8 : 0L;
        if (c5498kQ1.O == 4294967295L) {
            j += (long) 8;
        }
        if (c5498kQ3.O == 4294967295L) {
            j += (long) 8;
        }
        long j2 = j;
        C4696hQ1 c4696hQ1 = new C4696hQ1();
        g(c3349cO1, iD3, new C6871pY2(c4696hQ1, j2, c5498kQ2, c3349cO1, c5498kQ1, c5498kQ3));
        if (j2 > 0 && !c4696hQ1.O) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        c3349cO1.g(iD4);
        String str = C0516Ey1.P;
        return new C6335nY2(C7057qE0.m("/", false).e(strG), AbstractC8011tn2.l(strG, "/", false), c5498kQ1.O, c5498kQ2.O, iD, l, c5498kQ3.O);
    }

    public static final void g(C3349cO1 c3349cO1, int i, InterfaceC0555Fi0 interfaceC0555Fi0) throws IOException {
        long j = i;
        while (j != 0) {
            if (j < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iD = c3349cO1.d() & 65535;
            long jD = ((long) c3349cO1.d()) & 65535;
            long j2 = j - ((long) 4);
            if (j2 < jD) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            c3349cO1.i0(jD);
            C0702Gt c0702Gt = c3349cO1.P;
            long j3 = c0702Gt.P;
            interfaceC0555Fi0.j(Integer.valueOf(iD), Long.valueOf(jD));
            long j4 = (c0702Gt.P + jD) - j3;
            if (j4 < 0) {
                throw new IOException(AbstractC6494o8.j("unsupported zip: too many bytes processed for ", iD));
            }
            if (j4 > 0) {
                c0702Gt.r(j4);
            }
            j = j2 - jD;
        }
    }

    public static final Z70 h(C3349cO1 c3349cO1, Z70 z70) throws IOException {
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        c5766lQ1.O = z70 != null ? (Long) z70.f : null;
        C5766lQ1 c5766lQ2 = new C5766lQ1();
        C5766lQ1 c5766lQ3 = new C5766lQ1();
        int iG = c3349cO1.G();
        if (iG != 67324752) {
            throw new IOException("bad zip: expected " + c(67324752) + " but was " + c(iG));
        }
        c3349cO1.r(2L);
        short sD = c3349cO1.d();
        int i = sD & 65535;
        if ((sD & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + c(i));
        }
        c3349cO1.r(18L);
        long jD = ((long) c3349cO1.d()) & 65535;
        int iD = c3349cO1.d() & 65535;
        c3349cO1.r(jD);
        if (z70 == null) {
            c3349cO1.r(iD);
            return null;
        }
        g(c3349cO1, iD, new Z6(c3349cO1, c5766lQ1, c5766lQ2, c5766lQ3, 19));
        return new Z70(z70.b, z70.c, (Long) z70.d, (Long) c5766lQ3.O, (Long) c5766lQ1.O, (Long) c5766lQ2.O);
    }
}
