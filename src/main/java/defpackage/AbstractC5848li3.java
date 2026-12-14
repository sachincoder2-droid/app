package defpackage;

import android.graphics.RectF;

/* JADX INFO: renamed from: li3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5848li3 {
    public static final long a(int i, int i2, int i3, int i4) {
        boolean z = false;
        if (!(i2 >= i)) {
            Bf3.r("maxWidth(" + i2 + ") must be >= than minWidth(" + i + ')');
            throw null;
        }
        if (!(i4 >= i3)) {
            Bf3.r("maxHeight(" + i4 + ") must be >= than minHeight(" + i3 + ')');
            throw null;
        }
        if (i >= 0 && i3 >= 0) {
            z = true;
        }
        if (z) {
            return i(i, i2, i3, i4);
        }
        Bf3.r("minWidth(" + i + ") and minHeight(" + i3 + ") must be >= 0");
        throw null;
    }

    public static /* synthetic */ long b(int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 8) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return a(0, i, 0, i2);
    }

    public static final int c(int i) {
        if (i < 8191) {
            return 262142;
        }
        if (i < 32767) {
            return 65534;
        }
        if (i < 65535) {
            return 32766;
        }
        if (i < 262143) {
            return 8190;
        }
        throw new IllegalArgumentException(AbstractC1329Mu.g("Can't represent a size of ", i, " in Constraints"));
    }

    public static final int d(int i) {
        if (i < 8191) {
            return 13;
        }
        if (i < 32767) {
            return 15;
        }
        if (i < 65535) {
            return 16;
        }
        return i < 262143 ? 18 : 255;
    }

    public static final long e(long j, long j2) {
        return Mf3.a(AbstractC9316yf3.i((int) (j2 >> 32), C5772lS.k(j), C5772lS.i(j)), AbstractC9316yf3.i((int) (j2 & 4294967295L), C5772lS.j(j), C5772lS.h(j)));
    }

    public static final long f(long j, long j2) {
        return a(AbstractC9316yf3.i(C5772lS.k(j2), C5772lS.k(j), C5772lS.i(j)), AbstractC9316yf3.i(C5772lS.i(j2), C5772lS.k(j), C5772lS.i(j)), AbstractC9316yf3.i(C5772lS.j(j2), C5772lS.j(j), C5772lS.h(j)), AbstractC9316yf3.i(C5772lS.h(j2), C5772lS.j(j), C5772lS.h(j)));
    }

    public static final int g(int i, long j) {
        return AbstractC9316yf3.i(i, C5772lS.j(j), C5772lS.h(j));
    }

    public static final int h(int i, long j) {
        return AbstractC9316yf3.i(i, C5772lS.k(j), C5772lS.i(j));
    }

    public static final long i(int i, int i2, int i3, int i4) {
        int i5 = i4 == Integer.MAX_VALUE ? i3 : i4;
        int iD = d(i5);
        int i6 = i2 == Integer.MAX_VALUE ? i : i2;
        int iD2 = d(i6);
        if (iD + iD2 > 31) {
            throw new IllegalArgumentException(AbstractC1329Mu.e(i6, i5, "Can't represent a width of ", " and height of ", " in Constraints"));
        }
        int i7 = i2 + 1;
        int i8 = i7 & (~(i7 >> 31));
        int i9 = i4 + 1;
        int i10 = i9 & (~(i9 >> 31));
        int i11 = 0;
        if (iD2 != 13) {
            if (iD2 == 18) {
                i11 = 3;
            } else if (iD2 == 15) {
                i11 = 1;
            } else if (iD2 == 16) {
                i11 = 2;
            }
        }
        int i12 = (((i11 & 2) >> 1) * 3) + ((i11 & 1) << 1);
        return (((long) i8) << 33) | ((long) i11) | (((long) i) << 2) | (((long) i3) << (i12 + 15)) | (((long) i10) << (i12 + 46));
    }

    public static final Object j(C3738dq2 c3738dq2, InterfaceC0937Iz2 interfaceC0937Iz2, InterfaceC4174fU interfaceC4174fU) {
        Object objH = AbstractC8746wY2.h(new C7109qR0(c3738dq2, interfaceC0937Iz2, null), interfaceC4174fU);
        return objH == XU.O ? objH : UG2.a;
    }

    public static final boolean k(AbstractC2959aw1 abstractC2959aw1, float f, float f2, InterfaceC0620Fy1 interfaceC0620Fy1, InterfaceC0620Fy1 interfaceC0620Fy2) {
        boolean zN;
        if (!(abstractC2959aw1 instanceof C2583Yv1)) {
            if (!(abstractC2959aw1 instanceof C2687Zv1)) {
                if (abstractC2959aw1 instanceof C2479Xv1) {
                    return l(((C2479Xv1) abstractC2959aw1).a, f, f2, interfaceC0620Fy1, interfaceC0620Fy2);
                }
                throw new C6288nN();
            }
            PW1 pw1 = ((C2687Zv1) abstractC2959aw1).a;
            if (f < pw1.a) {
                return false;
            }
            float f3 = pw1.c;
            if (f >= f3) {
                return false;
            }
            float f4 = pw1.b;
            if (f2 < f4) {
                return false;
            }
            float f5 = pw1.d;
            if (f2 >= f5) {
                return false;
            }
            long j = pw1.e;
            float fB = LU.b(j);
            long j2 = pw1.f;
            if (LU.b(j2) + fB <= pw1.b()) {
                long j3 = pw1.h;
                float fB2 = LU.b(j3);
                long j4 = pw1.g;
                if (LU.b(j4) + fB2 <= pw1.b()) {
                    if (LU.c(j3) + LU.c(j) <= pw1.a()) {
                        if (LU.c(j4) + LU.c(j2) <= pw1.a()) {
                            float fB3 = LU.b(j);
                            float f6 = pw1.a;
                            float f7 = fB3 + f6;
                            float fC = LU.c(j) + f4;
                            float fB4 = f3 - LU.b(j2);
                            float fC2 = LU.c(j2) + f4;
                            float fB5 = f3 - LU.b(j4);
                            float fC3 = f5 - LU.c(j4);
                            float fC4 = f5 - LU.c(j3);
                            float fB6 = f6 + LU.b(j3);
                            if (f < f7 && f2 < fC) {
                                zN = n(f, f2, f7, fC, pw1.e);
                            } else if (f < fB6 && f2 > fC4) {
                                zN = n(f, f2, fB6, fC4, pw1.h);
                            } else if (f > fB4 && f2 < fC2) {
                                zN = n(f, f2, fB4, fC2, pw1.f);
                            } else if (f > fB5 && f2 > fC3) {
                                zN = n(f, f2, fB5, fC3, pw1.g);
                            }
                            return zN;
                        }
                    }
                }
            }
            InterfaceC0620Fy1 interfaceC0620Fy1A = interfaceC0620Fy2 == null ? AbstractC7148qa3.a() : interfaceC0620Fy2;
            InterfaceC0620Fy1.c(interfaceC0620Fy1A, pw1);
            return l(interfaceC0620Fy1A, f, f2, interfaceC0620Fy1, interfaceC0620Fy2);
        }
        C6298nP1 c6298nP1 = ((C2583Yv1) abstractC2959aw1).a;
        if (c6298nP1.a > f || f >= c6298nP1.c || c6298nP1.b > f2 || f2 >= c6298nP1.d) {
            return false;
        }
        return true;
    }

    public static final boolean l(InterfaceC0620Fy1 interfaceC0620Fy1, float f, float f2, InterfaceC0620Fy1 interfaceC0620Fy2, InterfaceC0620Fy1 interfaceC0620Fy3) {
        float f3 = f - 0.005f;
        float f4 = f2 - 0.005f;
        float f5 = f + 0.005f;
        float f6 = f2 + 0.005f;
        if (interfaceC0620Fy2 == null) {
            interfaceC0620Fy2 = AbstractC7148qa3.a();
        }
        C1461Ob c1461Ob = (C1461Ob) interfaceC0620Fy2;
        if (Float.isNaN(f3) || Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(f6)) {
            throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
        }
        if (c1461Ob.b == null) {
            c1461Ob.b = new RectF();
        }
        c1461Ob.b.set(f3, f4, f5, f6);
        c1461Ob.a.addRect(c1461Ob.b, AbstractC7148qa3.c(1));
        if (interfaceC0620Fy3 == null) {
            interfaceC0620Fy3 = AbstractC7148qa3.a();
        }
        C1461Ob c1461Ob2 = (C1461Ob) interfaceC0620Fy3;
        c1461Ob2.j(interfaceC0620Fy1, interfaceC0620Fy2, 1);
        boolean zIsEmpty = c1461Ob2.a.isEmpty();
        c1461Ob2.k();
        ((C1461Ob) interfaceC0620Fy2).k();
        return !zIsEmpty;
    }

    public static final boolean m(long j, long j2) {
        int iK = C5772lS.k(j);
        int i = C5772lS.i(j);
        int i2 = (int) (j2 >> 32);
        if (iK <= i2 && i2 <= i) {
            int iJ = C5772lS.j(j);
            int iH = C5772lS.h(j);
            int i3 = (int) (j2 & 4294967295L);
            if (iJ <= i3 && i3 <= iH) {
                return true;
            }
        }
        return false;
    }

    public static final boolean n(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fB = LU.b(j);
        float fC = LU.c(j);
        return ((f6 * f6) / (fC * fC)) + ((f5 * f5) / (fB * fB)) <= 1.0f;
    }

    public static final long o(long j, int i, int i2) {
        int iK = C5772lS.k(j) + i;
        if (iK < 0) {
            iK = 0;
        }
        int i3 = C5772lS.i(j);
        if (i3 != Integer.MAX_VALUE && (i3 = i3 + i) < 0) {
            i3 = 0;
        }
        int iJ = C5772lS.j(j) + i2;
        if (iJ < 0) {
            iJ = 0;
        }
        int iH = C5772lS.h(j);
        if (iH != Integer.MAX_VALUE) {
            int i4 = iH + i2;
            iH = i4 >= 0 ? i4 : 0;
        }
        return a(iK, i3, iJ, iH);
    }

    public static /* synthetic */ long p(int i, int i2, int i3, long j) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return o(j, i, i2);
    }
}
