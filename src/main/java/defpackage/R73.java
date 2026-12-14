package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class R73 {
    public static final long a(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static boolean e(String str, String str2) {
        String string = AbstractC5868ln2.s0(str2).toString();
        if (string.length() == 0) {
            return false;
        }
        ArrayList arrayListL = l(str);
        if (arrayListL.isEmpty()) {
            return false;
        }
        Iterator it = arrayListL.iterator();
        while (it.hasNext()) {
            if (AbstractC8011tn2.n((String) it.next(), string)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(long j) {
        long j2 = (j & 9187343241974906880L) ^ 9187343241974906880L;
        return (((~j2) & (j2 - 4294967297L)) & (-9223372034707292160L)) == 0;
    }

    public static final boolean g(long j) {
        return (j & 9223372034707292159L) != 9205357640488583168L;
    }

    public static final boolean h(long j) {
        return (j & 9223372034707292159L) == 9205357640488583168L;
    }

    public static final long i(float f, long j, long j2) {
        float fJ = ZF2.j(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f);
        float fJ2 = ZF2.j(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f);
        return (((long) Float.floatToRawIntBits(fJ)) << 32) | (((long) Float.floatToRawIntBits(fJ2)) & 4294967295L);
    }

    public static ArrayList l(String str) {
        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(str).toString(), new char[]{' ', '\t', '\n'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public abstract boolean b(Z z, U u, U u2);

    public abstract boolean c(Z z, Object obj, Object obj2);

    public abstract boolean d(Z z, Y y, Y y2);

    public abstract void j(Y y, Y y2);

    public abstract void k(Y y, Thread thread);
}
