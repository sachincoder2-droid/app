package defpackage;

import java.util.List;

/* JADX INFO: renamed from: b83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3018b83 {
    public static C6986pz0 a;

    /* JADX WARN: Code duplicated, block: B:38:0x00c2  */
    public static C7490rr1 a(String str) {
        boolean z;
        String str2;
        Long lK;
        if (str != null) {
            List listD0 = AbstractC5868ln2.d0(str, new char[]{'|'}, 0, 6);
            if (listD0.size() >= 6 && ((CharSequence) listD0.get(0)).length() != 0) {
                String str3 = (String) listD0.get(0);
                Integer numJ = AbstractC7743sn2.j(10, (String) listD0.get(1));
                if (numJ != null) {
                    int iIntValue = numJ.intValue();
                    String str4 = (String) listD0.get(2);
                    if (AbstractC2894ag3.b(str4, "1")) {
                        z = true;
                    } else if (AbstractC2894ag3.b(str4, "0")) {
                        z = false;
                    }
                    Long lK2 = AbstractC7743sn2.k((String) listD0.get(3));
                    if (lK2 != null) {
                        double dLongValue = lK2.longValue() / 1000.0d;
                        Long lK3 = AbstractC7743sn2.k((String) listD0.get(4));
                        if (lK3 != null) {
                            long jLongValue = lK3.longValue();
                            Long lK4 = AbstractC7743sn2.k((String) listD0.get(5));
                            if (lK4 != null) {
                                long jLongValue2 = lK4.longValue();
                                String str5 = (String) AbstractC6552oM.L(6, listD0);
                                long jLongValue3 = (str5 == null || (lK = AbstractC7743sn2.k(str5)) == null) ? -1L : lK.longValue();
                                String str6 = (String) AbstractC6552oM.L(7, listD0);
                                if (str6 == null) {
                                    str2 = "check";
                                } else {
                                    String str7 = str6.length() > 0 ? str6 : null;
                                    if (str7 == null) {
                                        str2 = "check";
                                    } else {
                                        str2 = str7;
                                    }
                                }
                                return new C7490rr1(str3, iIntValue, z, dLongValue, jLongValue, jLongValue2, jLongValue3, str2);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    public static int c(AbstractC8575vu2 abstractC8575vu2) {
        if (abstractC8575vu2 instanceof C7503ru2) {
            return ((C7503ru2) abstractC8575vu2).b.b;
        }
        if (abstractC8575vu2 instanceof C7771su2) {
            return ((C7771su2) abstractC8575vu2).a.b;
        }
        if (abstractC8575vu2 instanceof C8307uu2) {
            return ((C8307uu2) abstractC8575vu2).a.b;
        }
        if (abstractC8575vu2 instanceof C8039tu2) {
            return ((C8039tu2) abstractC8575vu2).b;
        }
        if (abstractC8575vu2 instanceof C6700ou2) {
            return ((C6700ou2) abstractC8575vu2).a;
        }
        if (abstractC8575vu2 instanceof C6968pu2) {
            return ((C6968pu2) abstractC8575vu2).c;
        }
        if (abstractC8575vu2.equals(C7236qu2.a)) {
            return 0;
        }
        throw new C6288nN();
    }
}
