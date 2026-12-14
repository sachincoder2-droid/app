package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: pM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6820pM {
    public static ArrayList a(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C8523vi(objArr, true));
    }

    public static int b(List list, Comparable comparable) {
        int size = list.size();
        int i = 0;
        n(list.size(), 0, size);
        int i2 = size - 1;
        while (i <= i2) {
            int i3 = (i + i2) >>> 1;
            int iC = B52.c((Comparable) list.get(i3), comparable);
            if (iC < 0) {
                i = i3 + 1;
            } else {
                if (iC <= 0) {
                    return i3;
                }
                i2 = i3 - 1;
            }
        }
        return -(i + 1);
    }

    public static C3348cO0 c(C3348cO0 c3348cO0) {
        if (c3348cO0.S != null) {
            throw new IllegalStateException();
        }
        c3348cO0.k();
        c3348cO0.R = true;
        return c3348cO0.Q > 0 ? c3348cO0 : C3348cO0.U;
    }

    public static String d(long j) {
        long jC = AbstractC9316yf3.c(j, 0L);
        if (jC < 60000) {
            long j2 = (jC + ((long) 50)) / ((long) 100);
            if (j2 >= 600) {
                return "1m 00s";
            }
            long j3 = 10;
            return (j2 / j3) + "." + (j2 % j3) + "s";
        }
        if (jC < 3600000) {
            long j4 = jC / ((long) 1000);
            long j5 = 60;
            return (j4 / j5) + "m " + AbstractC5868ln2.U(String.valueOf(j4 % j5), 2, '0') + "s";
        }
        long j6 = jC / ((long) 60000);
        long j7 = 60;
        return (j6 / j7) + "h " + AbstractC5868ln2.U(String.valueOf(j6 % j7), 2, '0') + "m";
    }

    public static ZB0 e(Collection collection) {
        return new ZB0(0, collection.size() - 1, 1);
    }

    public static int f(List list) {
        return list.size() - 1;
    }

    public static final void g(InterfaceC5941m42 interfaceC5941m42) {
        S03.h(interfaceC5941m42).B();
    }

    public static List h(Object obj) {
        return Collections.singletonList(obj);
    }

    public static List i(Object... objArr) {
        return objArr.length > 0 ? Arrays.asList(objArr) : Q50.O;
    }

    public static List j(Object obj) {
        return obj != null ? Collections.singletonList(obj) : Q50.O;
    }

    public static ArrayList k(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C8523vi(objArr, true));
    }

    public static String l(int i, String str) {
        StringBuilder sb = new StringBuilder();
        String strQ = AbstractC6552oM.Q(AbstractC5868ln2.d0(str, new char[]{'\n'}, 0, 6), "\n", null, null, new C8006tm1(new C5597kn(), 23), 30);
        int length = strQ.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strQ.charAt(i2);
            if (cCharAt == '\n' || cCharAt == '\t' || cCharAt < ' ') {
                cCharAt = ' ';
            }
            sb.append(cCharAt);
        }
        String strG = AbstractC2951au1.g(" {2,}", AbstractC6494o8.l(sb), " ");
        return strG.length() <= i ? strG : AbstractC5868ln2.p0(i - 1, strG).concat("…");
    }

    public static final List m(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : Collections.singletonList(list.get(0));
        }
        return Q50.O;
    }

    public static final void n(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException(AbstractC1329Mu.e(i2, i3, "fromIndex (", ") is greater than toIndex (", ")."));
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(AbstractC1329Mu.g("fromIndex (", i2, ") is less than zero."));
        }
        if (i3 > i) {
            throw new IndexOutOfBoundsException(AbstractC1329Mu.e(i3, i, "toIndex (", ") is greater than size (", ")."));
        }
    }

    public static List o(Iterable iterable, PN1 pn1) {
        List listR0 = AbstractC6552oM.r0(iterable);
        for (int iF = f(listR0); iF > 0; iF--) {
            int iF2 = pn1.f(iF + 1);
            listR0.set(iF2, listR0.set(iF, listR0.get(iF2)));
        }
        return listR0;
    }

    public static void p() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void q() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
