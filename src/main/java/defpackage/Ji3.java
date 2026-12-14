package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ji3 {
    public static C6627od3 a;
    public static C6986pz0 b;

    public static FT0 a(FT0 ft0, Set set) {
        Iterator it = AbstractC6552oM.j0(set).iterator();
        while (it.hasNext()) {
            ft0 = ft0.k(((Number) it.next()).intValue());
        }
        return ft0;
    }

    public static int b(FW1 fw1, String str) {
        if (fw1 == null || !AbstractC2894ag3.b(fw1.b, "ludo")) {
            return 1;
        }
        String strJ = fw1.j(str);
        if (strJ == null) {
            return 2;
        }
        if (fw1.h != GW1.PLAYING || fw1.x.contains(strJ)) {
            return 3;
        }
        String str2 = fw1.e;
        return (str2.length() <= 0 || str2.equals(strJ)) ? 0 : 4;
    }

    public static AbstractC9331yi3 c(FW1 fw1, String str, C8184uS0 c8184uS0, boolean z) {
        int iB;
        int iIntValue;
        if (z) {
            iB = b(fw1, str);
            if (iB == 0) {
                iB = fw1.d() ? 8 : 0;
            }
        } else {
            iB = b(fw1, str);
        }
        if (iB != 0) {
            return new C5241jT0(iB);
        }
        Integer numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.s0(fw1.j(str)).toString());
        if (numJ == null || (iIntValue = numJ.intValue()) < 0 || iIntValue >= 4) {
            numJ = null;
        }
        if (numJ == null) {
            return new C5241jT0(2);
        }
        int iIntValue2 = numJ.intValue();
        C5509kT0 c5509kT0D = d(fw1);
        if (!c5509kT0D.b) {
            return new C5241jT0(7);
        }
        FT0 ft0 = c5509kT0D.a;
        if (ft0.e()) {
            return new C5241jT0(3);
        }
        if (ft0.c != iIntValue2) {
            return new C5241jT0(4);
        }
        C5911ly1 c5911ly1A = ft0.a(c8184uS0);
        if (c5911ly1A == null) {
            return new C5241jT0(6);
        }
        FT0 ft1 = (FT0) c5911ly1A.O;
        C8720wS0 c8720wS0 = (C8720wS0) c5911ly1A.P;
        int i = fw1.f + 1;
        boolean z2 = c8184uS0.c;
        int i2 = c8184uS0.a;
        return new C4975iT0(fw1.a, i, z2 ? AbstractC1329Mu.g("{\"roll\":", i2, ",\"pass\":true}") : AbstractC3708dj.l(AbstractC6079mb1.h("{\"roll\":", i2, ",\"token\":"), c8184uS0.b, "}"), ft1.f(), ft1.e() ? new C4513gj1(String.valueOf(ft1.e), "home") : null, String.valueOf(c8720wS0.f), c8720wS0, z, ft1);
    }

    public static C5509kT0 d(FW1 fw1) {
        int iIntValue;
        int i = AbstractC9316yf3.i(fw1.c.size(), 2, 4);
        Set set = fw1.x;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Integer numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.s0((String) it.next()).toString());
            if (numJ == null || (iIntValue = numJ.intValue()) < 0 || iIntValue >= 4) {
                numJ = null;
            }
            if (numJ != null) {
                arrayList.add(numJ);
            }
        }
        Set setT0 = AbstractC6552oM.t0(arrayList);
        Set set2 = FT0.g;
        FT0 ft0P = C6718oz0.p(i);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setT0) {
            int iIntValue2 = ((Number) obj).intValue();
            if (iIntValue2 >= 0 && iIntValue2 < i) {
                arrayList2.add(obj);
            }
        }
        Set setS0 = AbstractC6552oM.s0(arrayList2);
        List list = fw1.g;
        ArrayList arrayList3 = new ArrayList(list.size());
        for (C7397rW1 c7397rW1 : AbstractC6552oM.k0(list, new C6793pF0(9))) {
            C8184uS0 c8184uS0D = XV.d(c7397rW1.c);
            if (c8184uS0D == null) {
                return new C5509kT0(a(ft0P, setS0), false, arrayList3);
            }
            String strValueOf = c7397rW1.b;
            Integer numF = XV.f(strValueOf);
            while (numF != null) {
                if (numF.intValue() == ft0P.c) {
                    break;
                }
                int i2 = ft0P.c;
                if (!setS0.contains(Integer.valueOf(i2))) {
                    break;
                }
                setS0.remove(Integer.valueOf(i2));
                ft0P = ft0P.k(i2);
            }
            if (numF != null) {
                if (numF.intValue() != ft0P.c) {
                    return new C5509kT0(a(ft0P, setS0), false, arrayList3);
                }
            }
            C5911ly1 c5911ly1A = ft0P.a(c8184uS0D);
            if (c5911ly1A == null) {
                return new C5509kT0(a(ft0P, setS0), false, arrayList3);
            }
            ft0P = (FT0) c5911ly1A.O;
            C8720wS0 c8720wS0 = (C8720wS0) c5911ly1A.P;
            if (strValueOf.length() == 0) {
                strValueOf = String.valueOf(c8720wS0.a);
            }
            arrayList3.add(new C4707hT0(c8720wS0, c7397rW1.a, strValueOf, c7397rW1.e));
        }
        return new C5509kT0(a(ft0P, setS0), true, arrayList3);
    }

    public static synchronized Ei3 e(String str) {
        Ei3 ei3;
        byte b2 = (byte) (((byte) (0 | 1)) | 2);
        if (b2 != 3) {
            StringBuilder sb = new StringBuilder();
            if ((b2 & 1) == 0) {
                sb.append(" enableFirelog");
            }
            if ((b2 & 2) == 0) {
                sb.append(" firelogEventType");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        C9599zi3 c9599zi3 = new C9599zi3(str, 1, true);
        synchronized (Ji3.class) {
            try {
                if (a == null) {
                    a = new C6627od3(2);
                }
                ei3 = (Ei3) a.s(c9599zi3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return ei3;
        return ei3;
    }
}
