package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Ia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0834Ia {
    public static final /* synthetic */ int a = 0;
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final int a(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    public static int b(Collection collection, boolean z, boolean z2, ArrayList arrayList) {
        if (collection.isEmpty() || !z) {
            return 3;
        }
        if (z2) {
            if (arrayList.isEmpty()) {
                return 3;
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    Collection collection2 = collection;
                    if (!collection2.isEmpty()) {
                        Iterator it2 = collection2.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC8011tn2.n((String) it2.next(), str)) {
                                return 1;
                            }
                        }
                    }
                }
            }
        }
        return 2;
    }

    public static final float c(float[] fArr, int i, float[] fArr2, int i2) {
        int i3 = i * 4;
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3] * fArr2[i2]);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0134  */
    /* JADX WARN: Code duplicated, block: B:109:0x013c  */
    /* JADX WARN: Code duplicated, block: B:110:0x013f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:214:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:241:0x02f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    public static C6045mT0 d(FW1 fw1, String str) {
        int iIntValue;
        boolean z;
        C5777lT0 c5777lT0;
        C5777lT0 c5777lT1;
        int i;
        Integer numValueOf;
        Integer num;
        Object next;
        boolean z2;
        Integer num2;
        int iIntValue2;
        Integer numI;
        int iIntValue3;
        Long l;
        YB0 yb0;
        Object next2;
        int iIntValue4;
        String str2;
        int iIntValue5;
        String str3;
        String str4;
        int iIntValue6;
        int i2 = AbstractC9316yf3.i(fw1.c.size(), 2, 4);
        String strJ = fw1.j(str);
        if (strJ == null) {
            iIntValue = -1;
        } else {
            Integer numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.s0(strJ).toString());
            if (numJ == null || (iIntValue6 = numJ.intValue()) < 0 || iIntValue6 >= 4) {
                numJ = null;
            }
            if (numJ == null) {
                iIntValue = -1;
            } else {
                if (numJ.intValue() >= i2) {
                    numJ = null;
                }
                if (numJ != null) {
                    iIntValue = numJ.intValue();
                } else {
                    iIntValue = -1;
                }
            }
        }
        int i3 = iIntValue;
        C5509kT0 c5509kT0D = Ji3.d(fw1);
        GW1 gw1 = GW1.PLAYING;
        GW1 gw2 = fw1.h;
        boolean z3 = c5509kT0D.b;
        FT0 ft0 = c5509kT0D.a;
        if (gw2 != gw1 || i3 < 0 || !z3 || ft0.e() || ft0.c != i3) {
            z = false;
        } else if (ft0.f.contains(Integer.valueOf(i3))) {
            z = false;
        } else {
            String str5 = fw1.e;
            if (str5.length() == 0 || str5.equals(strJ)) {
                z = true;
            } else {
                z = false;
            }
        }
        int iOrdinal = gw2.ordinal();
        CW1 cw1 = fw1.o;
        if (iOrdinal != 0) {
            String str6 = "";
            String str7 = fw1.j;
            if (iOrdinal == 1) {
                if ((cw1 != null ? cw1.a : null) != null) {
                    c5777lT0 = new C5777lT0(cw1.b, AbstractC2894ag3.b(cw1.a, strJ) ? 1 : 2, false);
                } else if (ft0.e()) {
                    c5777lT0 = new C5777lT0("home", ft0.e == i3 ? 1 : 2, false);
                } else {
                    if (cw1 != null && (str3 = cw1.b) != null) {
                        str6 = str3;
                    } else if (str7 != null) {
                        str6 = str7;
                    }
                    c5777lT1 = new C5777lT0(str6, 4, false);
                }
                c5777lT1 = c5777lT0;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                c5777lT1 = null;
            } else {
                if (cw1 != null && (str4 = cw1.b) != null) {
                    str6 = str4;
                } else if (str7 != null) {
                    str6 = str7;
                }
                c5777lT1 = new C5777lT0(str6, 3, false);
            }
        } else if (ft0.e() && z3) {
            c5777lT0 = new C5777lT0("home", ft0.e == i3 ? 1 : 2, true);
            c5777lT1 = c5777lT0;
        } else {
            c5777lT1 = null;
        }
        if (cw1 == null || (str2 = cw1.a) == null) {
            i = ft0.e;
            numValueOf = Integer.valueOf(i);
            if (i >= 0) {
                num = numValueOf;
            } else {
                num = null;
            }
        } else {
            Integer numJ2 = AbstractC7743sn2.j(10, AbstractC5868ln2.s0(str2).toString());
            if (numJ2 == null || (iIntValue5 = numJ2.intValue()) < 0 || iIntValue5 >= 4) {
                numJ2 = null;
            }
            if (numJ2 == null) {
                i = ft0.e;
                numValueOf = Integer.valueOf(i);
                if (i >= 0) {
                    num = numValueOf;
                } else {
                    num = null;
                }
            } else {
                if (numJ2.intValue() >= i2) {
                    numJ2 = null;
                }
                if (numJ2 == null) {
                    i = ft0.e;
                    numValueOf = Integer.valueOf(i);
                    if (i >= 0) {
                        num = numValueOf;
                    } else {
                        num = null;
                    }
                } else {
                    num = numJ2;
                }
            }
        }
        C8201uW1 c8201uW1G = fw1.g(str);
        String str8 = c8201uW1G != null ? c8201uW1G.c : null;
        List list = fw1.c;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((C8201uW1) next).a, str));
        C8201uW1 c8201uW1 = (C8201uW1) next;
        ZB0 zb0O = AbstractC9316yf3.o(0, i2);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        YB0 it2 = zb0O.iterator();
        while (it2.Q) {
            int iA = it2.a();
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    yb0 = it2;
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                yb0 = it2;
                Iterator it4 = it3;
                Integer numJ3 = AbstractC7743sn2.j(10, AbstractC5868ln2.s0(((C8201uW1) next2).c).toString());
                Integer num3 = (numJ3 == null || (iIntValue4 = numJ3.intValue()) < 0 || iIntValue4 >= 4) ? null : numJ3;
                if (num3 != null && num3.intValue() == iA) {
                    break;
                }
                it2 = yb0;
                it3 = it4;
            }
            arrayList.add((C8201uW1) next2);
            it2 = yb0;
        }
        Set set = fw1.l;
        boolean z4 = str8 != null && set.contains(str8);
        long jLongValue = (str8 == null || (l = (Long) fw1.u.get(str8)) == null) ? 0L : l.longValue();
        Set set2 = fw1.q;
        boolean z5 = strJ != null && set2.contains(strJ);
        if (!list.isEmpty()) {
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z2 = false;
                    break;
                }
                C8201uW1 c8201uW2 = (C8201uW1) it5.next();
                if (!AbstractC2894ag3.b(c8201uW2.a, str) && set2.contains(c8201uW2.c)) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        boolean zD = fw1.d();
        Set set3 = ft0.f;
        ArrayList arrayList2 = new ArrayList();
        Iterator it6 = set.iterator();
        while (it6.hasNext()) {
            Iterator it7 = it6;
            Integer numJ4 = AbstractC7743sn2.j(10, AbstractC5868ln2.s0((String) it6.next()).toString());
            Integer num4 = (numJ4 == null || (iIntValue3 = numJ4.intValue()) < 0 || iIntValue3 >= 4) ? null : numJ4;
            if (num4 != null) {
                arrayList2.add(num4);
            }
            it6 = it7;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it8 = arrayList2.iterator();
        while (it8.hasNext()) {
            Object next3 = it8.next();
            Iterator it9 = it8;
            if (((Number) next3).intValue() < i2) {
                arrayList3.add(next3);
            }
            it8 = it9;
        }
        Set setT0 = AbstractC6552oM.t0(arrayList3);
        int iIntValue7 = (!z || (numI = fw1.i(strJ)) == null) ? 0 : numI.intValue();
        ArrayList arrayList4 = new ArrayList();
        Iterator it10 = set2.iterator();
        while (it10.hasNext()) {
            Iterator it11 = it10;
            Integer numJ5 = AbstractC7743sn2.j(10, AbstractC5868ln2.s0((String) it10.next()).toString());
            if (numJ5 != null && (iIntValue2 = numJ5.intValue()) >= 0) {
                num2 = iIntValue2 < 4 ? numJ5 : null;
                if (num2 != null) {
                    arrayList4.add(num2);
                }
                it10 = it11;
            }
            if (num2 != null) {
                arrayList4.add(num2);
            }
            it10 = it11;
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it12 = arrayList4.iterator();
        while (it12.hasNext()) {
            Object next4 = it12.next();
            Iterator it13 = it12;
            if (((Number) next4).intValue() < i2) {
                arrayList5.add(next4);
            }
            it12 = it13;
        }
        return new C6045mT0(fw1.a, fw1.h, strJ, i3, c8201uW1, c8201uW1G, arrayList, ft0, (ArrayList) c5509kT0D.c, z, c5509kT0D.b, c5777lT1, z4, jLongValue, z5, z2, fw1.r, zD, fw1.m, fw1.f, set3, setT0, num, iIntValue7, AbstractC6552oM.t0(arrayList5));
    }

    public static final void e(float[] fArr, float[] fArr2) {
        float fC = c(fArr2, 0, fArr, 0);
        float fC2 = c(fArr2, 0, fArr, 1);
        float fC3 = c(fArr2, 0, fArr, 2);
        float fC4 = c(fArr2, 0, fArr, 3);
        float fC5 = c(fArr2, 1, fArr, 0);
        float fC6 = c(fArr2, 1, fArr, 1);
        float fC7 = c(fArr2, 1, fArr, 2);
        float fC8 = c(fArr2, 1, fArr, 3);
        float fC9 = c(fArr2, 2, fArr, 0);
        float fC10 = c(fArr2, 2, fArr, 1);
        float fC11 = c(fArr2, 2, fArr, 2);
        float fC12 = c(fArr2, 2, fArr, 3);
        float fC13 = c(fArr2, 3, fArr, 0);
        float fC14 = c(fArr2, 3, fArr, 1);
        float fC15 = c(fArr2, 3, fArr, 2);
        float fC16 = c(fArr2, 3, fArr, 3);
        fArr[0] = fC;
        fArr[1] = fC2;
        fArr[2] = fC3;
        fArr[3] = fC4;
        fArr[4] = fC5;
        fArr[5] = fC6;
        fArr[6] = fC7;
        fArr[7] = fC8;
        fArr[8] = fC9;
        fArr[9] = fC10;
        fArr[10] = fC11;
        fArr[11] = fC12;
        fArr[12] = fC13;
        fArr[13] = fC14;
        fArr[14] = fC15;
        fArr[15] = fC16;
    }
}
