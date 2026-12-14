package defpackage;

import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

/* JADX INFO: renamed from: nf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6369nf3 {
    public static C6986pz0 a;

    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractC6101mf3 a(C5625ku c5625ku, String str, String str2, int i) {
        Object next;
        String str3;
        List list;
        Iterable iterableC0;
        EnumC3751du enumC3751du;
        C5625ku c5625kuA = c5625ku;
        int i2 = 0;
        String strReplace = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT).replace('_', ' ').replace('-', ' ');
        Object obj = null;
        if (strReplace.length() != 0) {
            Iterator it = EnumC3751du.X.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b(((EnumC3751du) next).O, strReplace));
            EnumC3751du enumC3751du2 = (EnumC3751du) next;
            if (enumC3751du2 == null) {
                for (Object obj2 : EnumC3751du.X) {
                    if (((EnumC3751du) obj2).Q.contains(strReplace)) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (EnumC3751du) obj;
            } else {
                obj = enumC3751du2;
            }
        }
        EnumC3751du enumC3751du3 = obj;
        if (enumC3751du3 == 0) {
            String string = AbstractC5868ln2.s0(str).toString();
            C5954m70 c5954m70 = EnumC3751du.X;
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(c5954m70, 10));
            C2974b0 c2974b0 = new C2974b0(c5954m70, i2);
            while (c2974b0.hasNext()) {
                arrayList.add(((EnumC3751du) c2974b0.next()).O);
            }
            return new C4823hu(string, arrayList);
        }
        String strF = f(str2);
        if (strF.length() == 0 && i != 3) {
            return new C4287fu(enumC3751du3);
        }
        if (enumC3751du3 == EnumC3751du.R && i == 3) {
            return new C4287fu(enumC3751du3);
        }
        if (!enumC3751du3.P) {
            int iOrdinal = enumC3751du3.ordinal();
            if (iOrdinal == 0) {
                str3 = c5625kuA.b;
            } else if (iOrdinal == 1) {
                str3 = c5625kuA.c;
            } else if (iOrdinal == 2) {
                str3 = c5625kuA.d;
            } else if (iOrdinal == 3) {
                str3 = c5625kuA.e;
            } else if (iOrdinal == 6) {
                str3 = c5625kuA.h;
            } else if (iOrdinal != 9) {
                switch (iOrdinal) {
                    case 12:
                        str3 = c5625kuA.n;
                        break;
                    case TYPE_UINT32_VALUE:
                        str3 = c5625kuA.o;
                        break;
                    case TYPE_ENUM_VALUE:
                        str3 = c5625kuA.p;
                        break;
                    default:
                        str3 = "";
                        break;
                }
            } else {
                str3 = c5625kuA.k;
            }
            int iC = AbstractC0094Ax.C(i);
            if (iC != 0) {
                if (iC != 1) {
                    if (iC != 2) {
                        throw new C6288nN();
                    }
                    strF = "";
                } else if (!AbstractC8011tn2.o(str3)) {
                    strF = AbstractC5868ln2.x(str3, strF, true) ? str3 : NK.g(str3, ", ", strF);
                }
            }
            String strP0 = AbstractC5868ln2.p0(300, strF);
            int iOrdinal2 = enumC3751du3.ordinal();
            if (iOrdinal2 == 0) {
                c5625kuA = C5625ku.a(c5625ku, 0L, strP0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131069);
            } else if (iOrdinal2 == 1) {
                c5625kuA = C5625ku.a(c5625ku, 0L, null, strP0, null, null, null, null, null, null, null, null, null, null, null, null, null, 131067);
            } else if (iOrdinal2 == 2) {
                c5625kuA = C5625ku.a(c5625ku, 0L, null, null, strP0, null, null, null, null, null, null, null, null, null, null, null, null, 131063);
            } else if (iOrdinal2 == 3) {
                c5625kuA = C5625ku.a(c5625ku, 0L, null, null, null, strP0, null, null, null, null, null, null, null, null, null, null, null, 131055);
            } else if (iOrdinal2 == 6) {
                c5625kuA = C5625ku.a(c5625ku, 0L, null, null, null, null, null, null, strP0, null, null, null, null, null, null, null, null, 130943);
            } else {
                if (iOrdinal2 != 9) {
                    switch (iOrdinal2) {
                        case 12:
                            c5625kuA = C5625ku.a(c5625ku, 0L, null, null, null, null, null, null, null, null, null, null, null, null, strP0, null, null, 122879);
                            break;
                        case TYPE_UINT32_VALUE:
                            c5625kuA = C5625ku.a(c5625ku, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, strP0, null, 114687);
                            break;
                        case TYPE_ENUM_VALUE:
                            c5625kuA = C5625ku.a(c5625ku, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, strP0, 98303);
                            break;
                    }
                    new C4019eu(c5625kuA, enumC3751du3);
                    return r13;
                }
                c5625kuA = C5625ku.a(c5625ku, 0L, null, null, null, null, null, null, null, null, null, strP0, null, null, null, null, null, 130047);
            }
            new C4019eu(c5625kuA, enumC3751du3);
            return r13;
        }
        int iOrdinal3 = enumC3751du3.ordinal();
        Q50 q50 = Q50.O;
        if (iOrdinal3 == 4) {
            list = c5625kuA.f;
        } else if (iOrdinal3 == 5) {
            list = c5625kuA.g;
        } else if (iOrdinal3 == 7) {
            list = c5625kuA.i;
        } else if (iOrdinal3 == 8) {
            list = c5625kuA.j;
        } else if (iOrdinal3 != 10) {
            list = iOrdinal3 != 11 ? q50 : c5625kuA.m;
        } else {
            list = c5625kuA.l;
        }
        boolean z = enumC3751du3 == EnumC3751du.S || enumC3751du3 == EnumC3751du.T || enumC3751du3 == EnumC3751du.U || enumC3751du3 == EnumC3751du.V;
        String strE = AbstractC6079mb1.e(" ", str2.replace('\r', '\n'), " ");
        C3348cO0 c3348cO0 = new C3348cO0();
        c3348cO0.add("\n");
        c3348cO0.add(";");
        c3348cO0.add("|");
        if (z) {
            c3348cO0.add(",");
            c3348cO0.add(" aur ");
            c3348cO0.add(" and ");
            c3348cO0.add(" & ");
            c3348cO0.add(" or ");
        }
        ListIterator listIterator = AbstractC6820pM.c(c3348cO0).listIterator(0);
        while (true) {
            C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
            if (!c2042Tq0.hasNext()) {
                break;
            }
            strE = AbstractC8011tn2.r(strE, (String) c2042Tq0.next(), "\u0001", true);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = AbstractC5868ln2.e0(strE, new String[]{"\u0001"}).iterator();
        while (it2.hasNext()) {
            String strP1 = AbstractC5868ln2.p0(160, AbstractC5868ln2.t0(f((String) it2.next()), '-', 8226, '*', ' '));
            if (strP1.length() > 0) {
                if (!arrayList2.isEmpty()) {
                    Iterator it3 = arrayList2.iterator();
                    do {
                        if (it3.hasNext()) {
                        }
                    } while (!AbstractC8011tn2.n((String) it3.next(), strP1));
                }
                arrayList2.add(strP1);
                break;
            }
        }
        int iC2 = AbstractC0094Ax.C(i);
        if (iC2 == 0) {
            iterableC0 = arrayList2;
        } else if (iC2 == 1) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList2) {
                String str4 = (String) obj3;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it4 = list.iterator();
                    do {
                        if (it4.hasNext()) {
                        }
                    } while (!AbstractC8011tn2.n((String) it4.next(), str4));
                }
                arrayList3.add(obj3);
            }
            iterableC0 = AbstractC6552oM.c0(arrayList3, list);
        } else {
            if (iC2 != 2) {
                throw new C6288nN();
            }
            iterableC0 = q50;
            if (strF.length() != 0) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : list) {
                    String str5 = (String) obj4;
                    if (!arrayList2.isEmpty()) {
                        Iterator it5 = arrayList2.iterator();
                        do {
                            if (it5.hasNext()) {
                            }
                        } while (!AbstractC8011tn2.n((String) it5.next(), str5));
                    }
                    arrayList4.add(obj4);
                }
                int size = arrayList4.size();
                iterableC0 = arrayList4;
                if (size == list.size()) {
                    return new C4555gu(enumC3751du3, strF);
                }
            }
        }
        List listL0 = AbstractC6552oM.l0(iterableC0, 12);
        int iOrdinal4 = enumC3751du3.ordinal();
        if (iOrdinal4 == 4) {
            c5625kuA = C5625ku.a(c5625ku, 0L, null, null, null, null, listL0, null, null, null, null, null, null, null, null, null, null, 131039);
        } else if (iOrdinal4 == 5) {
            c5625kuA = C5625ku.a(c5625ku, 0L, null, null, null, null, null, listL0, null, null, null, null, null, null, null, null, null, 131007);
        } else if (iOrdinal4 == 7) {
            c5625kuA = C5625ku.a(c5625ku, 0L, null, null, null, null, null, null, null, listL0, null, null, null, null, null, null, null, 130815);
        } else if (iOrdinal4 == 8) {
            c5625kuA = C5625ku.a(c5625ku, 0L, null, null, null, null, null, null, null, null, listL0, null, null, null, null, null, null, 130559);
        } else {
            if (iOrdinal4 != 10) {
                if (iOrdinal4 != 11) {
                    enumC3751du = enumC3751du3;
                } else {
                    c5625kuA = C5625ku.a(c5625ku, 0L, null, null, null, null, null, null, null, null, null, null, null, listL0, null, null, null, 126975);
                }
                new C4019eu(c5625kuA, enumC3751du);
                return r15;
            }
            c5625kuA = C5625ku.a(c5625ku, 0L, null, null, null, null, null, null, null, null, null, null, listL0, null, null, null, null, 129023);
        }
        enumC3751du = enumC3751du3;
        new C4019eu(c5625kuA, enumC3751du);
        return r15;
    }

    public static Double b(ArrayList arrayList, int i) {
        if (i <= 0 || arrayList.size() < i + 1) {
            return null;
        }
        return c(((Number) arrayList.get((arrayList.size() - 1) - i)).doubleValue(), ((Number) AbstractC6552oM.R(arrayList)).doubleValue());
    }

    public static Double c(double d, double d2) {
        if (d == 0.0d) {
            return null;
        }
        return Double.valueOf(((d2 - d) / d) * 100.0d);
    }

    public static List d(ArrayList arrayList, int i) {
        if (i <= 0 || arrayList.size() < i) {
            return Q50.O;
        }
        double d = 2.0d / ((double) (i + 1));
        ArrayList arrayList2 = new ArrayList((arrayList.size() - i) + 1);
        double dA = AbstractC6552oM.A(AbstractC6552oM.l0(arrayList, i));
        arrayList2.add(Double.valueOf(dA));
        int size = arrayList.size();
        while (i < size) {
            dA = ((((double) 1) - d) * dA) + (((Number) arrayList.get(i)).doubleValue() * d);
            arrayList2.add(Double.valueOf(dA));
            i++;
        }
        return arrayList2;
    }

    public static String e(double d) {
        return (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static String f(String str) {
        List listD0 = AbstractC5868ln2.d0(str.replace('\n', ' ').replace('\r', ' ').replace('\t', ' '), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
    }

    public static ArrayList g(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : AbstractC5868ln2.d0(str.replace('\r', '\n'), new char[]{';', '\n'}, 0, 6)) {
            int iK = AbstractC5868ln2.K(str2, '=', 0, false, 6);
            if (iK <= 0) {
                iK = AbstractC5868ln2.K(str2, ':', 0, false, 6);
            }
            if (iK > 0) {
                String string = AbstractC5868ln2.s0(str2.substring(0, iK)).toString();
                String string2 = AbstractC5868ln2.s0(str2.substring(iK + 1)).toString();
                if (string.length() > 0 && string2.length() > 0) {
                    arrayList.add(new C5911ly1(string, string2));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0488 A[PHI: r6
  0x0488: PHI (r6v38 double) = (r6v32 double), (r6v40 double) binds: [B:186:0x04f4, B:155:0x0486] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:160:0x0491 A[PHI: r6
  0x0491: PHI (r6v34 double) = (r6v32 double), (r6v40 double) binds: [B:192:0x0502, B:158:0x048e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x0187  */
    public static C3495cw2 h(C3348cO0 c3348cO0, Double d, Double d2) {
        double d3;
        Double d4;
        Double dValueOf;
        Double d5;
        Double d6;
        Double d7;
        Double d8;
        C5911ly1 c5911ly1;
        Double d9;
        int i;
        boolean z;
        boolean z2;
        Double d10;
        Double dValueOf2;
        boolean z3;
        int i2;
        ZT0 zt0;
        C1825Ro c1825Ro;
        double d11;
        EnumC3849eF2 enumC3849eF2;
        Double dValueOf3 = null;
        if (c3348cO0.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(c3348cO0, 10));
        ListIterator listIterator = c3348cO0.listIterator(0);
        while (true) {
            C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
            if (!c2042Tq0.hasNext()) {
                break;
            }
            arrayList.add(Double.valueOf(((C2597Yz) c2042Tq0.next()).e));
        }
        double dDoubleValue = ((Number) AbstractC6552oM.R(arrayList)).doubleValue();
        Double dI = i(arrayList, 20);
        Double dI2 = i(arrayList, 50);
        Double dI3 = i(arrayList, 200);
        int i3 = 1;
        if (c3348cO0.d() < 15) {
            d3 = dDoubleValue;
            d4 = dI;
        } else {
            ZB0 zb0O = AbstractC9316yf3.o(1, c3348cO0.d());
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(zb0O, 10));
            YB0 it = zb0O.iterator();
            while (it.Q) {
                int iA = it.a();
                C2597Yz c2597Yz = (C2597Yz) c3348cO0.get(iA);
                double d12 = ((C2597Yz) c3348cO0.get(iA - i3)).e;
                double d13 = c2597Yz.c;
                double d14 = c2597Yz.d;
                arrayList2.add(Double.valueOf(Math.max(d13 - d14, Math.max(Math.abs(d13 - d12), Math.abs(d14 - d12)))));
                dI = dI;
                dDoubleValue = dDoubleValue;
                i3 = 1;
            }
            d3 = dDoubleValue;
            d4 = dI;
            double dA = AbstractC6552oM.A(AbstractC6552oM.l0(arrayList2, 14));
            int size = arrayList2.size();
            for (int i4 = 14; i4 < size; i4++) {
                dA = (((Number) arrayList2.get(i4)).doubleValue() + (dA * ((double) 13))) / ((double) 14);
            }
            dValueOf3 = Double.valueOf(dA);
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(c3348cO0, 10));
        ListIterator listIterator2 = c3348cO0.listIterator(0);
        while (true) {
            C2042Tq0 c2042Tq1 = (C2042Tq0) listIterator2;
            if (!c2042Tq1.hasNext()) {
                break;
            }
            arrayList3.add(Long.valueOf(((C2597Yz) c2042Tq1.next()).f));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (((Number) obj).longValue() > 0) {
                arrayList4.add(obj);
            }
        }
        if (arrayList4.size() >= 21) {
            Iterator it2 = AbstractC6552oM.m0(20, AbstractC6552oM.E(arrayList4)).iterator();
            int i5 = 0;
            double dLongValue = 0.0d;
            while (it2.hasNext()) {
                dLongValue += ((Number) it2.next()).longValue();
                i5++;
                if (i5 < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
            double d15 = i5 == 0 ? Double.NaN : dLongValue / ((double) i5);
            if (d15 > 0.0d) {
                dValueOf = Double.valueOf(((Number) AbstractC6552oM.R(arrayList4)).doubleValue() / d15);
            } else {
                dValueOf = null;
            }
        } else {
            dValueOf = null;
        }
        List listM0 = AbstractC6552oM.m0(90, c3348cO0);
        if (listM0.size() < 9) {
            c5911ly1 = new C5911ly1(null, null);
            d5 = dValueOf3;
            d6 = dValueOf;
            d7 = d4;
            d8 = dI3;
        } else {
            double d16 = ((C2597Yz) AbstractC6552oM.R(listM0)).e;
            int size2 = listM0.size() - 3;
            Double dValueOf4 = null;
            int i6 = 3;
            Double dValueOf5 = null;
            while (i6 < size2) {
                Double d17 = dI3;
                int i7 = size2;
                double d18 = ((C2597Yz) listM0.get(i6)).d;
                Double d19 = dValueOf3;
                Double d20 = dValueOf;
                double d21 = ((C2597Yz) listM0.get(i6)).c;
                int i8 = i6 - 3;
                int i9 = i6 + 3;
                if (i8 <= i9) {
                    int i10 = i8;
                    z = true;
                    z2 = true;
                    while (true) {
                        if (i10 != i6) {
                            boolean z4 = z;
                            d9 = d4;
                            i = i6;
                            if (((C2597Yz) listM0.get(i10)).d < d18) {
                                z4 = false;
                            }
                            z = z4;
                            if (((C2597Yz) listM0.get(i10)).c > d21) {
                                z2 = false;
                            }
                        } else {
                            d9 = d4;
                            i = i6;
                        }
                        if (i10 == i9) {
                            break;
                        }
                        i10++;
                        d4 = d9;
                        i6 = i;
                    }
                } else {
                    d9 = d4;
                    i = i6;
                    z = true;
                    z2 = true;
                }
                if (z && d18 < d16 && (dValueOf5 == null || d18 > dValueOf5.doubleValue())) {
                    dValueOf5 = Double.valueOf(d18);
                }
                if (z2 && d21 > d16 && (dValueOf4 == null || d21 < dValueOf4.doubleValue())) {
                    dValueOf4 = Double.valueOf(d21);
                }
                i6 = i + 1;
                dI3 = d17;
                size2 = i7;
                dValueOf3 = d19;
                dValueOf = d20;
                d4 = d9;
            }
            d5 = dValueOf3;
            d6 = dValueOf;
            d7 = d4;
            d8 = dI3;
            c5911ly1 = new C5911ly1(dValueOf5, dValueOf4);
        }
        Double d22 = (Double) c5911ly1.O;
        Double d23 = (Double) c5911ly1.P;
        int i11 = 15;
        if (arrayList.size() < 15) {
            d10 = d23;
            dValueOf2 = null;
        } else {
            int i12 = 1;
            double d24 = 0.0d;
            double d25 = 0.0d;
            while (true) {
                double dDoubleValue2 = ((Number) arrayList.get(i12)).doubleValue() - ((Number) arrayList.get(i12 - 1)).doubleValue();
                if (dDoubleValue2 >= 0.0d) {
                    d25 += dDoubleValue2;
                } else {
                    d24 -= dDoubleValue2;
                }
                if (i12 == 14) {
                    break;
                }
                i12++;
            }
            double d26 = 14;
            double d27 = d25 / d26;
            double d28 = d24 / d26;
            int size3 = arrayList.size();
            while (i11 < size3) {
                double dDoubleValue3 = ((Number) arrayList.get(i11)).doubleValue() - ((Number) arrayList.get(i11 - 1)).doubleValue();
                Double d29 = d23;
                int i13 = size3;
                double d30 = 13;
                d27 = ((d27 * d30) + (dDoubleValue3 > 0.0d ? dDoubleValue3 : 0.0d)) / d26;
                d28 = ((d28 * d30) + (dDoubleValue3 < 0.0d ? -dDoubleValue3 : 0.0d)) / d26;
                i11++;
                size3 = i13;
                d23 = d29;
            }
            d10 = d23;
            dValueOf2 = d28 == 0.0d ? d27 == 0.0d ? Double.valueOf(50.0d) : Double.valueOf(100.0d) : Double.valueOf(100.0d - (100.0d / ((d27 / d28) + 1.0d)));
        }
        List listD = d(arrayList, 12);
        List listD2 = d(arrayList, 26);
        if (listD.isEmpty() || listD2.isEmpty()) {
            z3 = false;
            i2 = 20;
            zt0 = null;
        } else {
            int iMin = Math.min(listD.size(), listD2.size());
            z3 = false;
            ZB0 zb0O2 = AbstractC9316yf3.o(0, iMin);
            ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(zb0O2, 10));
            YB0 it3 = zb0O2.iterator();
            while (it3.Q) {
                int iA2 = it3.a();
                arrayList5.add(Double.valueOf(((Number) listD.get((listD.size() - iMin) + iA2)).doubleValue() - ((Number) listD2.get((listD2.size() - iMin) + iA2)).doubleValue()));
            }
            Double d31 = (Double) AbstractC6552oM.S(d(arrayList5, 9));
            zt0 = new ZT0(((Number) AbstractC6552oM.R(arrayList5)).doubleValue(), d31, d31 != null ? Double.valueOf(((Number) AbstractC6552oM.R(arrayList5)).doubleValue() - d31.doubleValue()) : null);
            i2 = 20;
        }
        Double dI4 = i(arrayList, i2);
        if (dI4 != null) {
            double dDoubleValue4 = dI4.doubleValue();
            Iterator it4 = AbstractC6552oM.m0(i2, arrayList).iterator();
            double d32 = 0.0d;
            while (it4.hasNext()) {
                double dDoubleValue5 = ((Number) it4.next()).doubleValue() - dDoubleValue4;
                d32 += dDoubleValue5 * dDoubleValue5;
            }
            double dSqrt = Math.sqrt(d32 / ((double) 20)) * 2.0d;
            c1825Ro = new C1825Ro(dDoubleValue4 - dSqrt, dDoubleValue4, dDoubleValue4 + dSqrt);
        } else {
            c1825Ro = null;
        }
        Double dValueOf6 = d5 != null ? d3 == 0.0d ? null : Double.valueOf((d5.doubleValue() / d3) * 100.0d) : null;
        Double dValueOf7 = (d == null || d2 == null || d.doubleValue() <= d2.doubleValue()) ? null : Double.valueOf(AbstractC9316yf3.g(((d3 - d2.doubleValue()) / (d.doubleValue() - d2.doubleValue())) * 100.0d, 0.0d, 100.0d));
        Double dB = b(arrayList, 5);
        Double dB2 = b(arrayList, 21);
        Double dB3 = b(arrayList, 63);
        EnumC3849eF2 enumC3849eF3 = EnumC3849eF2.DOWN;
        EnumC3849eF2 enumC3849eF4 = EnumC3849eF2.UP;
        EnumC3849eF2 enumC3849eF5 = EnumC3849eF2.SIDEWAYS;
        if (dI2 == null) {
            if (d7 != null) {
                d11 = d3;
                Double dC = c(d7.doubleValue(), d11);
                if (dC != null) {
                    double dDoubleValue6 = dC.doubleValue();
                    if (dDoubleValue6 > 2.0d) {
                        enumC3849eF3 = enumC3849eF4;
                    } else if (dDoubleValue6 >= -2.0d) {
                        enumC3849eF3 = enumC3849eF5;
                    }
                    enumC3849eF2 = enumC3849eF3;
                }
            } else {
                d11 = d3;
            }
            enumC3849eF2 = enumC3849eF5;
        } else {
            d11 = d3;
            Double dC2 = c(dI2.doubleValue(), d11);
            if (dC2 != null) {
                double dDoubleValue7 = dC2.doubleValue();
                boolean z5 = (d7 == null || d7.doubleValue() <= dI2.doubleValue() || (d8 != null && dI2.doubleValue() <= d8.doubleValue())) ? z3 : true;
                if (d7 != null && d7.doubleValue() < dI2.doubleValue() && (d8 == null || dI2.doubleValue() < d8.doubleValue())) {
                    z3 = true;
                }
                if (dDoubleValue7 > 1.5d && z5) {
                    enumC3849eF3 = EnumC3849eF2.STRONG_UP;
                } else if (dDoubleValue7 > 1.5d) {
                    enumC3849eF3 = enumC3849eF4;
                } else if (dDoubleValue7 < -1.5d && z3) {
                    enumC3849eF3 = EnumC3849eF2.STRONG_DOWN;
                } else if (dDoubleValue7 >= -1.5d) {
                    enumC3849eF3 = enumC3849eF5;
                }
                enumC3849eF2 = enumC3849eF3;
            } else {
                enumC3849eF2 = enumC3849eF5;
            }
        }
        return new C3495cw2(d11, d7, dI2, d8, dValueOf2, zt0, c1825Ro, d5, dValueOf6, d, d2, dValueOf7, dB, dB2, dB3, d22, d10, d6, enumC3849eF2, c3348cO0.d());
    }

    public static Double i(ArrayList arrayList, int i) {
        if (i <= 0 || arrayList.size() < i) {
            return null;
        }
        return Double.valueOf(AbstractC6552oM.A(AbstractC6552oM.m0(i, arrayList)));
    }

    public static void j(View view) {
        try {
            if (!SL2.j0) {
                SL2.j0 = true;
                if (Build.VERSION.SDK_INT < 28) {
                    SL2.h0 = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                    SL2.i0 = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    SL2.h0 = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    SL2.i0 = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                Method method = SL2.h0;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = SL2.i0;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = SL2.i0;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = SL2.h0;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            SL2.k0 = true;
        }
    }
}
