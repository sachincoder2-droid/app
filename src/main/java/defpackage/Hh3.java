package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Hh3 {
    public static final void a(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "index: ", ", size: "));
        }
    }

    public static final void b(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "index: ", ", size: "));
        }
    }

    public static final void c(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder sbK = AbstractC1329Mu.k(i, i2, "fromIndex: ", ", toIndex: ", ", size: ");
            sbK.append(i3);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }

    public static final B22 d(Object obj) {
        if (obj != AbstractC8746wY2.a) {
            return (B22) obj;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final boolean e(Object obj) {
        return obj == AbstractC8746wY2.a;
    }

    public static String f(String str, String str2) {
        List listE0 = AbstractC5868ln2.e0(AbstractC5868ln2.Z(str, "\n"), new String[]{"\n"});
        List listE1 = AbstractC5868ln2.e0(AbstractC5868ln2.X("\n", str2), new String[]{"\n"});
        int iMin = Math.min(30, Math.min(listE0.size(), listE1.size()));
        while (true) {
            if (iMin <= 0) {
                iMin = 0;
                break;
            }
            List listSubList = listE0.subList(listE0.size() - iMin, listE0.size());
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listSubList, 10));
            Iterator it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC5868ln2.u0((String) it.next()).toString());
            }
            List listSubList2 = listE1.subList(0, iMin);
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listSubList2, 10));
            Iterator it2 = listSubList2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(AbstractC5868ln2.u0((String) it2.next()).toString());
            }
            if (arrayList.equals(arrayList2) && (iMin >= 2 || AbstractC5868ln2.s0((String) arrayList2.get(0)).toString().length() >= 20)) {
                break;
            }
            iMin--;
        }
        String strQ = AbstractC6552oM.Q(AbstractC6552oM.D(listE1, iMin), "\n", null, null, null, 62);
        if (!AbstractC8011tn2.l(str, "\n", false) && str.length() != 0) {
            str = str.concat("\n");
        }
        return AbstractC3708dj.j(str, strQ);
    }

    public static WJ g(RJ rj, PL pl) {
        String str = pl.a;
        if (rj != null) {
            String str2 = rj.a;
            if (AbstractC2894ag3.b(str2, str)) {
                return new VJ(str2, rj.c + 1, f(rj.b, pl.b));
            }
        }
        return new UJ(str);
    }

    public static WJ h(RJ rj, NL nl) {
        String str = nl.a;
        boolean z = rj != null && AbstractC2894ag3.b(rj.a, str);
        boolean z2 = nl.c;
        if (z2 && !z) {
            return new UJ(str);
        }
        String strF = nl.b;
        if (!z) {
            return new SJ(new RJ(1, 0, str, strF), strF.length());
        }
        String str2 = rj.b;
        if (z2) {
            strF = f(str2, strF);
        } else if (strF.length() <= str2.length()) {
            strF = str2;
        }
        int length = strF.length() - str2.length();
        int i = rj.c + 1;
        int i2 = length < 200 ? rj.d + 1 : 0;
        String str3 = rj.a;
        RJ rj2 = new RJ(i, i2, str3, strF);
        if (i2 >= 2) {
            return new TJ(1, i, strF.length(), str3);
        }
        return i > 8 ? new TJ(2, i, strF.length(), str3) : new SJ(rj2, length);
    }
}
