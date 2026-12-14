package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: bS0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3097bS0 {
    public static final C3348cO0 a;

    static {
        C3348cO0 c3348cO0 = new C3348cO0();
        for (int i = 1; i < 6; i++) {
            c3348cO0.add(new C5911ly1(6, Integer.valueOf(i)));
        }
        for (int i2 = 5; -1 < i2; i2--) {
            c3348cO0.add(new C5911ly1(Integer.valueOf(i2), 6));
        }
        c3348cO0.add(new C5911ly1(0, 7));
        c3348cO0.add(new C5911ly1(0, 8));
        for (int i3 = 1; i3 < 6; i3++) {
            c3348cO0.add(new C5911ly1(Integer.valueOf(i3), 8));
        }
        for (int i4 = 9; i4 < 15; i4++) {
            c3348cO0.add(new C5911ly1(6, Integer.valueOf(i4)));
        }
        c3348cO0.add(new C5911ly1(7, 14));
        c3348cO0.add(new C5911ly1(8, 14));
        for (int i5 = 13; 8 < i5; i5--) {
            c3348cO0.add(new C5911ly1(8, Integer.valueOf(i5)));
        }
        for (int i6 = 9; i6 < 15; i6++) {
            c3348cO0.add(new C5911ly1(Integer.valueOf(i6), 8));
        }
        c3348cO0.add(new C5911ly1(14, 7));
        c3348cO0.add(new C5911ly1(14, 6));
        for (int i7 = 13; 8 < i7; i7--) {
            c3348cO0.add(new C5911ly1(Integer.valueOf(i7), 6));
        }
        for (int i8 = 5; -1 < i8; i8--) {
            c3348cO0.add(new C5911ly1(8, Integer.valueOf(i8)));
        }
        c3348cO0.add(new C5911ly1(7, 0));
        c3348cO0.add(new C5911ly1(6, 0));
        a = AbstractC6820pM.c(c3348cO0);
    }

    public static C5911ly1 a(ZR0 zr0, int i, int i2) {
        if (i == -1) {
            C5911ly1 c5911ly1C = c(zr0);
            return new C5911ly1(Float.valueOf(((Number) c5911ly1C.O).intValue() + (i2 / 2 == 0 ? 1.75f : 4.25f)), Float.valueOf(((Number) c5911ly1C.P).intValue() + (i2 % 2 == 0 ? 1.75f : 4.25f)));
        }
        if (i != 56) {
            if (i >= 51) {
                C5911ly1 c5911ly1 = (C5911ly1) b(zr0).get(i - 51);
                return new C5911ly1(Float.valueOf(((Number) c5911ly1.O).intValue() + 0.5f), Float.valueOf(((Number) c5911ly1.P).intValue() + 0.5f));
            }
            Set set = FT0.g;
            C5911ly1 c5911ly2 = (C5911ly1) a.get(C6718oz0.b(zr0, i));
            return new C5911ly1(Float.valueOf(((Number) c5911ly2.O).intValue() + 0.5f), Float.valueOf(((Number) c5911ly2.P).intValue() + 0.5f));
        }
        float f = (i2 - 1.5f) * 0.42f;
        int iOrdinal = zr0.ordinal();
        if (iOrdinal == 0) {
            return new C5911ly1(Float.valueOf(f + 7.5f), Float.valueOf(6.55f));
        }
        if (iOrdinal == 1) {
            return new C5911ly1(Float.valueOf(6.55f), Float.valueOf(f + 7.5f));
        }
        if (iOrdinal == 2) {
            return new C5911ly1(Float.valueOf(f + 7.5f), Float.valueOf(8.45f));
        }
        if (iOrdinal == 3) {
            return new C5911ly1(Float.valueOf(8.45f), Float.valueOf(f + 7.5f));
        }
        throw new C6288nN();
    }

    public static ArrayList b(ZR0 zr0) {
        ArrayList arrayList;
        int iOrdinal = zr0.ordinal();
        if (iOrdinal == 0) {
            ZB0 zb0 = new ZB0(1, 5, 1);
            arrayList = new ArrayList(AbstractC7088qM.r(zb0, 10));
            Iterator it = zb0.iterator();
            while (((YB0) it).Q) {
                arrayList.add(new C5911ly1(7, Integer.valueOf(((TB0) it).a())));
            }
        } else if (iOrdinal == 1) {
            ZB0 zb1 = new ZB0(1, 5, 1);
            arrayList = new ArrayList(AbstractC7088qM.r(zb1, 10));
            Iterator it2 = zb1.iterator();
            while (((YB0) it2).Q) {
                arrayList.add(new C5911ly1(Integer.valueOf(((TB0) it2).a()), 7));
            }
        } else if (iOrdinal == 2) {
            XB0 xb0 = new XB0(13, 9, -1);
            arrayList = new ArrayList(AbstractC7088qM.r(xb0, 10));
            Iterator it3 = xb0.iterator();
            while (((YB0) it3).Q) {
                arrayList.add(new C5911ly1(7, Integer.valueOf(((TB0) it3).a())));
            }
        } else {
            if (iOrdinal != 3) {
                throw new C6288nN();
            }
            XB0 xb1 = new XB0(13, 9, -1);
            arrayList = new ArrayList(AbstractC7088qM.r(xb1, 10));
            Iterator it4 = xb1.iterator();
            while (((YB0) it4).Q) {
                arrayList.add(new C5911ly1(Integer.valueOf(((TB0) it4).a()), 7));
            }
        }
        return arrayList;
    }

    public static C5911ly1 c(ZR0 zr0) {
        int iOrdinal = zr0.ordinal();
        if (iOrdinal == 0) {
            return new C5911ly1(0, 0);
        }
        if (iOrdinal == 1) {
            return new C5911ly1(0, 9);
        }
        if (iOrdinal == 2) {
            return new C5911ly1(9, 9);
        }
        if (iOrdinal == 3) {
            return new C5911ly1(9, 0);
        }
        throw new C6288nN();
    }
}
