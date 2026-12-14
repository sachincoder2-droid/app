package defpackage;

import androidx.compose.animation.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class Mg3 {
    public static C6627od3 a;

    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-285354761);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C5197jI0.c, c7639sQ);
            c7639sQ.b0(-2055980150);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            Long lValueOf = Long.valueOf(((Number) interfaceC6123mk1B.getValue()).longValue());
            c7639sQ.b0(-2055978061);
            boolean zG = c7639sQ.g(interfaceC6123mk1B);
            Object objQ2 = c7639sQ.Q();
            if (zG || objQ2 == obj) {
                objQ2 = new C4931iI0(interfaceC6123mk1B, interfaceC6123mk1, null);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, lValueOf);
            a.c(((Boolean) interfaceC6123mk1.getValue()).booleanValue(), interfaceC3170bi1, AbstractC3545d70.a(null, 3), AbstractC3545d70.b(null, 3), null, HO.a, c7639sQ, ((i2 << 3) & 112) | 200064, 16);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1733Qr(interfaceC3170bi1, i, 5);
        }
    }

    public static EnumC4642hD b(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return EnumC4642hD.W;
        }
        ArrayList<EnumC4642hD> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((EnumC4642hD) obj) != EnumC4642hD.X) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return EnumC4642hD.X;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (!((EnumC4642hD) it.next()).a()) {
                    if (!arrayList2.isEmpty()) {
                        for (EnumC4642hD enumC4642hD : arrayList2) {
                            enumC4642hD.getClass();
                            if (enumC4642hD != EnumC4642hD.V && enumC4642hD != EnumC4642hD.W) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj2 : arrayList2) {
                                    EnumC4642hD enumC4642hD2 = (EnumC4642hD) obj2;
                                    if (!enumC4642hD2.a() && enumC4642hD2 != EnumC4642hD.V && enumC4642hD2 != EnumC4642hD.W) {
                                        arrayList3.add(obj2);
                                    }
                                }
                                if (arrayList3.isEmpty()) {
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj3 : arrayList2) {
                                        if (((EnumC4642hD) obj3).a()) {
                                            arrayList4.add(obj3);
                                        }
                                    }
                                    return f(arrayList4);
                                }
                                Map mapO = AbstractC3137bb3.o(new C4374gD(arrayList3, 0));
                                int iIntValue = ((Number) AbstractC6552oM.W(mapO.values())).intValue();
                                for (EnumC4642hD enumC4642hD3 : EnumC4642hD.O) {
                                    Integer num = (Integer) mapO.get(enumC4642hD3);
                                    if (num != null && num.intValue() == iIntValue) {
                                        return enumC4642hD3;
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                    }
                    EnumC4642hD enumC4642hD4 = EnumC4642hD.V;
                    return arrayList2.contains(enumC4642hD4) ? enumC4642hD4 : EnumC4642hD.W;
                }
            }
        }
        return f(arrayList2);
    }

    public static EnumC4642hD c(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        int iHashCode = str.hashCode();
        if (iHashCode != -482028676) {
            if (iHashCode != -455626134) {
                if (iHashCode == 2020776 && str.equals("AUTH")) {
                    return EnumC4642hD.V;
                }
            } else if (str.equals("TRANSIENT")) {
                if (AbstractC5868ln2.x(lowerCase, "timeout", false) || AbstractC5868ln2.x(lowerCase, "timed out", false) || AbstractC5868ln2.x(lowerCase, "too slow", false)) {
                    return EnumC4642hD.U;
                }
                if (AbstractC5868ln2.x(lowerCase, "http 5", false) || AbstractC5868ln2.x(lowerCase, "(5", false) || AbstractC5868ln2.x(lowerCase, "overloaded", false) || AbstractC5868ln2.x(lowerCase, "unavailable", false) || AbstractC5868ln2.x(lowerCase, "busy", false)) {
                    return EnumC4642hD.T;
                }
                return (AbstractC5868ln2.x(lowerCase, "exception", false) || AbstractC5868ln2.x(lowerCase, "no response", false)) ? EnumC4642hD.Z : EnumC4642hD.b0;
            }
        } else if (str.equals("RATE_LIMIT")) {
            return EnumC4642hD.S;
        }
        if (AbstractC5868ln2.x(lowerCase, "plan refused", false) || AbstractC8011tn2.u(lowerCase, "relay ", false)) {
            return EnumC4642hD.a0;
        }
        if (AbstractC5868ln2.x(lowerCase, "no key", false)) {
            return EnumC4642hD.W;
        }
        return (AbstractC5868ln2.x(lowerCase, "blocked:", false) || AbstractC5868ln2.x(lowerCase, "safety", false) || AbstractC5868ln2.x(lowerCase, "refused by", false)) ? EnumC4642hD.Y : EnumC4642hD.b0;
    }

    public static final C3382cW2 d(C9006xW2 c9006xW2) {
        return new C3382cW2(c9006xW2.a, c9006xW2.t);
    }

    public static KV1 e(int i, long j, String str, String str2, Double d) {
        int i2 = i <= 0 ? 35 : AbstractC9316yf3.i(i, 5, 120);
        long j2 = j <= 0 ? 4000L : AbstractC9316yf3.j(j, 500L, 60000L);
        String strA = MV1.a(str, MV1.a);
        String strA2 = MV1.a(str2, MV1.b);
        Long lValueOf = null;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (dDoubleValue <= 0.0d || Double.isNaN(dDoubleValue)) {
                d = null;
            }
            if (d != null) {
                lValueOf = Long.valueOf((long) (d.doubleValue() * ((double) 1000)));
            }
        }
        return new KV1(i2, j2, strA, strA2, lValueOf, 32);
    }

    public static EnumC4642hD f(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((EnumC4642hD) it.next()) == EnumC4642hD.P);
            }
            return EnumC4642hD.P;
        }
        EnumC4642hD enumC4642hD = EnumC4642hD.Q;
        if (!arrayList.contains(enumC4642hD)) {
            enumC4642hD = EnumC4642hD.R;
            if (!arrayList.contains(enumC4642hD)) {
                return EnumC4642hD.S;
            }
        }
        return enumC4642hD;
    }
}
