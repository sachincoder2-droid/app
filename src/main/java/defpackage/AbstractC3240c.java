package defpackage;

import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: renamed from: c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3240c {
    public static final C1849Ru a;
    public static final C1849Ru b;
    public static final C1849Ru c;
    public static final C1849Ru d;
    public static final C1849Ru e;

    static {
        C1849Ru c1849Ru = new C1849Ru("/".getBytes(SD.a));
        c1849Ru.Q = "/";
        a = c1849Ru;
        C1849Ru c1849Ru2 = new C1849Ru("\\".getBytes(SD.a));
        c1849Ru2.Q = "\\";
        b = c1849Ru2;
        C1849Ru c1849Ru3 = new C1849Ru("/\\".getBytes(SD.a));
        c1849Ru3.Q = "/\\";
        c = c1849Ru3;
        C1849Ru c1849Ru4 = new C1849Ru(".".getBytes(SD.a));
        c1849Ru4.Q = ".";
        d = c1849Ru4;
        C1849Ru c1849Ru5 = new C1849Ru("..".getBytes(SD.a));
        c1849Ru5.Q = "..";
        e = c1849Ru5;
    }

    public static final int a(C0516Ey1 c0516Ey1) {
        if (c0516Ey1.O.d() == 0) {
            return -1;
        }
        C1849Ru c1849Ru = c0516Ey1.O;
        if (c1849Ru.i(0) != 47) {
            if (c1849Ru.i(0) != 92) {
                if (c1849Ru.d() <= 2 || c1849Ru.i(1) != 58 || c1849Ru.i(2) != 92) {
                    return -1;
                }
                char cI = (char) c1849Ru.i(0);
                return (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) ? -1 : 3;
            }
            if (c1849Ru.d() > 2 && c1849Ru.i(1) == 92) {
                int iF = c1849Ru.f(2, b.O);
                return iF == -1 ? c1849Ru.d() : iF;
            }
        }
        return 1;
    }

    public static final C0516Ey1 b(C0516Ey1 c0516Ey1, C0516Ey1 c0516Ey2, boolean z) {
        c0516Ey2.getClass();
        if (a(c0516Ey2) != -1 || c0516Ey2.g() != null) {
            return c0516Ey2;
        }
        C1849Ru c1849RuC = c(c0516Ey1);
        if (c1849RuC == null && (c1849RuC = c(c0516Ey2)) == null) {
            c1849RuC = f(C0516Ey1.P);
        }
        C0702Gt c0702Gt = new C0702Gt();
        c0702Gt.W(c0516Ey1.O);
        if (c0702Gt.P > 0) {
            c0702Gt.W(c1849RuC);
        }
        c0702Gt.W(c0516Ey2.O);
        return d(c0702Gt, z);
    }

    public static final C1849Ru c(C0516Ey1 c0516Ey1) {
        C1849Ru c1849Ru = c0516Ey1.O;
        C1849Ru c1849Ru2 = a;
        if (C1849Ru.g(c1849Ru, c1849Ru2) != -1) {
            return c1849Ru2;
        }
        C1849Ru c1849Ru3 = b;
        if (C1849Ru.g(c0516Ey1.O, c1849Ru3) != -1) {
            return c1849Ru3;
        }
        return null;
    }

    public static final C0516Ey1 d(C0702Gt c0702Gt, boolean z) throws EOFException {
        C1849Ru c1849Ru;
        C1849Ru c1849Ru2;
        char cG;
        C1849Ru c1849Ru3;
        C1849Ru c1849RuO;
        C0702Gt c0702Gt2 = new C0702Gt();
        C1849Ru c1849RuE = null;
        int i = 0;
        while (true) {
            if (!c0702Gt.y(0L, a)) {
                c1849Ru = b;
                if (!c0702Gt.y(0L, c1849Ru)) {
                    break;
                }
            }
            byte b2 = c0702Gt.readByte();
            if (c1849RuE == null) {
                c1849RuE = e(b2);
            }
            i++;
        }
        boolean z2 = i >= 2 && AbstractC2894ag3.b(c1849RuE, c1849Ru);
        C1849Ru c1849Ru4 = c;
        if (z2) {
            c0702Gt2.W(c1849RuE);
            c1849RuE.q(c0702Gt2, c1849RuE.d());
        } else if (i > 0) {
            c0702Gt2.W(c1849RuE);
        } else {
            long jW = c0702Gt.w(c1849Ru4);
            if (c1849RuE == null) {
                c1849RuE = jW == -1 ? f(C0516Ey1.P) : e(c0702Gt.g(jW));
            }
            if (AbstractC2894ag3.b(c1849RuE, c1849Ru)) {
                c1849Ru2 = c1849RuE;
                if (c0702Gt.P >= 2 && c0702Gt.g(1L) == 58 && (('a' <= (cG = (char) c0702Gt.g(0L)) && cG < '{') || ('A' <= cG && cG < '['))) {
                    if (jW == 2) {
                        c0702Gt2.j(c0702Gt, 3L);
                    } else {
                        c0702Gt2.j(c0702Gt, 2L);
                    }
                }
            } else {
                c1849Ru2 = c1849RuE;
            }
            c1849RuE = c1849Ru2;
        }
        boolean z3 = c0702Gt2.P > 0;
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean zI = c0702Gt.I();
            c1849Ru3 = d;
            if (zI) {
                break;
            }
            long jW2 = c0702Gt.w(c1849Ru4);
            if (jW2 == -1) {
                c1849RuO = c0702Gt.o(c0702Gt.P);
            } else {
                c1849RuO = c0702Gt.o(jW2);
                c0702Gt.readByte();
            }
            C1849Ru c1849Ru5 = e;
            if (c1849RuO.equals(c1849Ru5)) {
                if (!z3 || !arrayList.isEmpty()) {
                    if (!z || (!z3 && (arrayList.isEmpty() || AbstractC2894ag3.b(AbstractC6552oM.R(arrayList), c1849Ru5)))) {
                        arrayList.add(c1849RuO);
                    } else if ((!z2 || arrayList.size() != 1) && !arrayList.isEmpty()) {
                        arrayList.remove(AbstractC6820pM.f(arrayList));
                    }
                }
            } else if (!c1849RuO.equals(c1849Ru3) && !c1849RuO.equals(C1849Ru.R)) {
                arrayList.add(c1849RuO);
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                c0702Gt2.W(c1849RuE);
            }
            c0702Gt2.W((C1849Ru) arrayList.get(i2));
        }
        if (c0702Gt2.P == 0) {
            c0702Gt2.W(c1849Ru3);
        }
        return new C0516Ey1(c0702Gt2.o(c0702Gt2.P));
    }

    public static final C1849Ru e(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        throw new IllegalArgumentException(AbstractC6494o8.j("not a directory separator: ", b2));
    }

    public static final C1849Ru f(String str) {
        if (AbstractC2894ag3.b(str, "/")) {
            return a;
        }
        if (AbstractC2894ag3.b(str, "\\")) {
            return b;
        }
        throw new IllegalArgumentException(AbstractC1329Mu.h("not a directory separator: ", str));
    }
}
