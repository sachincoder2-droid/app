package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: hh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4773hh3 {
    public static final long a(float f, float f2) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = AbstractC5798lY1.b;
        return jFloatToRawIntBits;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
    public static C3315cG e(FW1 fw1, String str) {
        Object next;
        int iIntValue;
        boolean z;
        boolean z2;
        C3048bG c3048bG;
        int i;
        Long l;
        C3048bG c3048bG2;
        String str2;
        Integer num;
        String strJ = fw1.j(str);
        Iterator it = fw1.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((C8201uW1) next).a, str));
        C8201uW1 c8201uW1 = (C8201uW1) next;
        C8201uW1 c8201uW1G = fw1.g(str);
        if (strJ != null) {
            String string = AbstractC5868ln2.s0(strJ).toString();
            if (AbstractC2894ag3.b(string, "0")) {
                num = 0;
            } else {
                num = AbstractC2894ag3.b(string, "1") ? 1 : null;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        C2780aG c2780aGE = AbstractC4505gh3.e(fw1.g);
        C5850lj0 c5850lj0 = c2780aGE.a;
        int iF = c5850lj0.f();
        GW1 gw1 = GW1.PLAYING;
        OJ1 oj1 = c5850lj0.b;
        GW1 gw2 = fw1.h;
        boolean z3 = c2780aGE.b;
        if (gw2 == gw1 && strJ != null && z3 && !AbstractC1258Mc0.b(iF) && oj1.b == iIntValue) {
            String str3 = fw1.e;
            if (str3.length() == 0 || str3.equals(strJ)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        int iOrdinal = gw2.ordinal();
        if (iOrdinal != 0) {
            String str4 = "";
            String str5 = fw1.j;
            CW1 cw1 = fw1.o;
            if (iOrdinal == 1) {
                if (cw1 != null && cw1.a == null) {
                    c3048bG2 = new C3048bG(cw1.b, 3, false);
                } else if (cw1 != null) {
                    c3048bG2 = new C3048bG(cw1.b, AbstractC2894ag3.b(cw1.a, strJ) ? 1 : 2, false);
                } else if (AbstractC1258Mc0.b(iF)) {
                    c3048bG = f(c5850lj0, iIntValue);
                    z2 = false;
                } else {
                    z2 = false;
                    c3048bG = new C3048bG(str5 != null ? str5 : "", 5, false);
                }
                c3048bG = c3048bG2;
                z2 = false;
            } else if (iOrdinal == 2) {
                if (cw1 != null && (str2 = cw1.b) != null) {
                    str4 = str2;
                } else if (str5 != null) {
                    str4 = str5;
                }
                c3048bG = new C3048bG(str4, 4, false);
                z2 = false;
            } else {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                z2 = false;
                c3048bG = null;
            }
        } else {
            z2 = false;
            if (AbstractC1258Mc0.b(iF) && z3) {
                C3048bG c3048bGF = f(c5850lj0, iIntValue);
                c3048bG = new C3048bG(c3048bGF.b, c3048bGF.a, true);
            } else {
                c3048bG = null;
            }
        }
        String str6 = c8201uW1G != null ? c8201uW1G.c : null;
        int[] iArr = oj1.a;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        int i2 = oj1.b;
        boolean zE = oj1.e();
        List listA = z ? c5850lj0.a() : Q50.O;
        boolean z4 = (str6 == null || !fw1.l.contains(str6)) ? z2 : true;
        long jLongValue = (str6 == null || (l = (Long) fw1.u.get(str6)) == null) ? 0L : l.longValue();
        String str7 = fw1.p;
        if (str7 == null) {
            i = 1;
        } else {
            i = str7.equals(strJ) ? 2 : 3;
        }
        Set set = fw1.q;
        return new C3315cG(fw1.a, fw1.h, strJ, iIntValue, c8201uW1, c8201uW1G, iArrCopyOf, i2, zE, (ArrayList) c2780aGE.c, listA, z, iF, c2780aGE.b, c3048bG, z4, jLongValue, i, (strJ == null || !set.contains(strJ)) ? z2 : true, (str6 == null || !set.contains(str6)) ? z2 : true, fw1.r, fw1.d());
    }

    public static C3048bG f(C5850lj0 c5850lj0, int i) {
        String str;
        int iF = c5850lj0.f();
        switch (AbstractC0094Ax.C(iF)) {
            case 0:
            case 6:
                str = null;
                break;
            case 1:
                str = "checkmate";
                break;
            case 2:
                str = "stalemate";
                break;
            case 3:
                str = "fifty_moves";
                break;
            case 4:
                str = "repetition";
                break;
            case 5:
                str = "insufficient_material";
                break;
            default:
                throw new C6288nN();
        }
        if (str == null) {
            str = "";
        }
        if (iF == 2) {
            return new C3048bG(str, c5850lj0.g() == i ? 1 : 2, false);
        }
        return AbstractC1258Mc0.a(iF) ? new C3048bG(str, 3, false) : new C3048bG(str, 5, false);
    }

    public static final long g(long j, long j2) {
        float fD = C2088Ub2.d(j);
        long j3 = AbstractC5798lY1.a;
        if (j2 == j3) {
            Cf3.d("ScaleFactor is unspecified");
            throw null;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * fD;
        float fB = C2088Ub2.b(j);
        if (j2 != j3) {
            return AbstractC4986iW.a(fIntBitsToFloat, Float.intBitsToFloat((int) (j2 & 4294967295L)) * fB);
        }
        Cf3.d("ScaleFactor is unspecified");
        throw null;
    }

    public static int h(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case TYPE_UINT32_VALUE:
                return 14;
            case TYPE_ENUM_VALUE:
                return 15;
            case TYPE_SFIXED32_VALUE:
            default:
                return 0;
            case 16:
                return 17;
        }
    }

    public Object b(int i) {
        C9192yC0 c9192yC0I = c().i(i);
        return ((MJ0) c9192yC0I.c).a().k(Integer.valueOf(i - c9192yC0I.a));
    }

    public abstract C0991Jn0 c();

    public Object d(int i) {
        Object objK;
        C9192yC0 c9192yC0I = c().i(i);
        int i2 = i - c9192yC0I.a;
        InterfaceC0139Bi0 key = ((MJ0) c9192yC0I.c).getKey();
        return (key == null || (objK = key.k(Integer.valueOf(i2))) == null) ? new C8739wX(i) : objK;
    }
}
