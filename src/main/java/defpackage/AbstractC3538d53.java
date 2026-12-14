package defpackage;

import android.content.Context;
import android.provider.Settings;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.Serializable;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: d53, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3538d53 {
    public static final long[] a = {600000, 3600000, 10800000, 21600000, 43200000, 86400000};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static final void a(List list, Set set, U7 u7, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        ?? arrayList;
        c7639sQ.d0(-290985163);
        c7639sQ.b0(-1343074179);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = T03.h("", H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        c7639sQ.r(false);
        String str = (String) interfaceC6123mk1.getValue();
        c7639sQ.b0(-1343072303);
        boolean zG = c7639sQ.g(str) | c7639sQ.g(list) | c7639sQ.g(set);
        Object objQ2 = c7639sQ.Q();
        if (zG || objQ2 == c6536oI) {
            String string = AbstractC5868ln2.s0((String) interfaceC6123mk1.getValue()).toString();
            if (string.length() == 0) {
                arrayList = list;
            } else {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (AbstractC5868ln2.x(((C0854If) obj).b, string, true)) {
                        arrayList.add(obj);
                    }
                }
            }
            objQ2 = AbstractC6552oM.k0(arrayList, new C0002Aa(new G30(set, 5), 18));
            c7639sQ.l0(objQ2);
        }
        c7639sQ.r(false);
        Q93.a(interfaceC0035Ai0, UO.a, null, ZF2.m(-725048065, c7639sQ, new C5933m3(20, interfaceC0035Ai0)), null, UO.c, ZF2.m(888114498, c7639sQ, new Z6((List) objQ2, interfaceC6123mk1, set, u7, 13)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i >> 9) & 14) | 1772592, 0, 16276);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8((Object) list, (Object) set, (Serializable) u7, interfaceC0035Ai0, i, 11);
        }
    }

    public static final void b(boolean z, XZ0 xz0, XZ0 xz1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-415368503);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(xz0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(xz1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(957807919);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = T03.h(Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_message_alerts", 0).getBoolean("announce_whatsapp", true)), H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(843784255, c7639sQ, new C6780pC(z, xz1, interfaceC6123mk1, (C3639dU) ((DQ) objQ2).O, context, xz0)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6375nh(z, xz0, xz1, i, 3);
        }
    }

    public static final void c(C1396Nk2 c1396Nk2, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        boolean z;
        c7639sQ.d0(-1010926924);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c1396Nk2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            interfaceC3170bi2 = C2527Yh1.b;
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-1523980207);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                try {
                    z = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f;
                } catch (Exception unused) {
                }
                objQ = Boolean.valueOf(z);
                c7639sQ.l0(objQ);
            }
            Boolean bool = (Boolean) objQ;
            boolean zBooleanValue = bool.booleanValue();
            c7639sQ.r(false);
            C1292Mk2 c1292Mk2 = c1396Nk2.o;
            if (c1292Mk2 == null) {
                c1292Mk2 = new C1292Mk2(AbstractC6384ni3.d(context));
                c1396Nk2.o = c1292Mk2;
            }
            boolean zA = ((EnumC3344cN0) T03.b(new ZN1(((InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a)).f().j), c7639sQ).getValue()).a(EnumC3344cN0.R);
            UG2 ug2 = UG2.a;
            c7639sQ.b0(-1523969009);
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object objQ2 = c7639sQ.Q();
            if (z2 || objQ2 == c6536oI) {
                objQ2 = new C0877Ik2(c1396Nk2, null);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, ug2);
            Boolean boolValueOf = Boolean.valueOf(zA);
            c7639sQ.b0(-1523963520);
            boolean zH = (i4 == 4) | c7639sQ.h(zA);
            Object objQ3 = c7639sQ.Q();
            if (zH || objQ3 == c6536oI) {
                objQ3 = new C0981Jk2(zBooleanValue, c1396Nk2, zA, null);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            A03.f(boolValueOf, bool, (InterfaceC0555Fi0) objQ3, c7639sQ);
            AbstractC6106mg3.a(d.c, new C1585Pg(c1396Nk2, c1292Mk2, zBooleanValue), c7639sQ, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1395Nk1(c1396Nk2, interfaceC3170bi2, i, 10);
        }
    }

    public static final void d(int i, C7639sQ c7639sQ, boolean z) {
        int i2;
        c7639sQ.d0(-1486527324);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-1234055630);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ == c6536oI) {
                objQ = T03.h(AbstractC2735a53.a(context), h53);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(-1234052861, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(null, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-1234050637, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C1375Nf1(null, interfaceC6123mk2, context), UG2.a);
            AbstractC2904ai3.j(AbstractC3429cg3.a(), AbstractC5952m63.i(R.string.settings_safety_messages_announce_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_safety_messages_announce_subtitle, c7639sQ), 0L, null, false, "messages.announce_apps", ZF2.m(-887404765, c7639sQ, new C1479Of1(z, interfaceC6123mk2, interfaceC6123mk1, context, interfaceC6123mk3)), c7639sQ, 113246208, 116);
            if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                List list = (List) interfaceC6123mk2.getValue();
                if (list == null) {
                    list = Q50.O;
                }
                Set set = (Set) interfaceC6123mk1.getValue();
                U7 u7 = new U7(interfaceC6123mk1, context, interfaceC6123mk2, 12);
                c7639sQ.b0(-1233950684);
                Object objQ2 = c7639sQ.Q();
                if (objQ2 == c6536oI) {
                    objQ2 = new O91(interfaceC6123mk3, 3);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                a(list, set, u7, (InterfaceC0035Ai0) objQ2, c7639sQ, 3144);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3(i, 2, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [mk1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Iterable, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.Set] */
    public static final void e(Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, LinkedHashSet linkedHashSet) {
        List list = (List) interfaceC6123mk1.getValue();
        Set setT0 = null;
        if (list != null) {
            if (!(!list.isEmpty())) {
                list = null;
            }
            if (list != null) {
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C0854If) it.next()).a);
                }
                setT0 = AbstractC6552oM.t0(arrayList);
            }
        }
        if (setT0 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : linkedHashSet) {
                if (setT0.contains((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            linkedHashSet = AbstractC6552oM.t0(arrayList2);
        }
        interfaceC6123mk2.setValue(linkedHashSet);
        Collection collection = (Collection) linkedHashSet;
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(collection, 10));
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            AbstractC0094Ax.w((String) it2.next(), arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (((String) obj2).length() > 0) {
                arrayList4.add(obj2);
            }
        }
        AbstractC0094Ax.d(0, context, "maya_message_alerts").putString("announce_apps", AbstractC6552oM.Q(AbstractC6552oM.j0(AbstractC6552oM.C(arrayList4)), "|", null, null, null, 62)).apply();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00df  */
    public static AW2 f(String str) {
        int iK;
        String lowerCase;
        Object nu1;
        byte[] bArr;
        int i = 6;
        boolean z = false;
        if (str == null || !str.regionMatches(true, 0, "data:", 0, 5) || (iK = AbstractC5868ln2.K(str, ',', 0, false, 6)) < 0) {
            return null;
        }
        List listD0 = AbstractC5868ln2.d0(str.substring(5, iK), new char[]{';'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        String str2 = (String) AbstractC6552oM.K(arrayList);
        if (str2 == null) {
            lowerCase = "text/plain";
        } else {
            if (!AbstractC5868ln2.y(str2, '/')) {
                str2 = null;
            }
            if (str2 != null) {
                lowerCase = str2.toLowerCase(Locale.ROOT);
            } else {
                lowerCase = "text/plain";
            }
        }
        String strSubstring = str.substring(iK + 1);
        try {
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (AbstractC8011tn2.n((String) it2.next(), "base64")) {
                            Base64.Decoder decoder = Base64.getDecoder();
                            StringBuilder sb = new StringBuilder();
                            for (int i2 = 0; i2 < strSubstring.length(); i2++) {
                                char cCharAt = strSubstring.charAt(i2);
                                if (!Qg3.j(cCharAt)) {
                                    sb.append(cCharAt);
                                }
                            }
                            nu1 = decoder.decode(sb.toString());
                            break;
                        }
                    }
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                bArr = (byte[]) nu1;
                if (bArr == null) {
                    return null;
                }
                return new AW2(lowerCase, bArr, z, i);
            }
            nu1 = URLDecoder.decode(AbstractC8011tn2.r(strSubstring, "+", "%2B", false), "UTF-8").getBytes(SD.a);
            break;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        bArr = (byte[]) nu1;
        if (bArr == null) {
            return null;
        }
        return new AW2(lowerCase, bArr, z, i);
    }

    public static C2111Uh1 g(C2007Th1 c2007Th1, List list, long j) {
        long jLongValue;
        Long lValueOf;
        Object next;
        int i;
        if (c2007Th1 == null) {
            c2007Th1 = new C2007Th1(0, 7, 0, 0L);
        } else if (c2007Th1.c != 2) {
            c2007Th1 = c2007Th1.a > 0 ? new C2007Th1(1, 4, 0, j) : new C2007Th1(0, 7, 0, 0L);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            jLongValue = c2007Th1.b;
            if (!zHasNext) {
                break;
            }
            Object next2 = it.next();
            long j2 = ((C1903Sh1) next2).a;
            if (j2 > jLongValue && j2 <= 60000 + j) {
                arrayList.add(next2);
            }
        }
        if (arrayList.isEmpty()) {
            return new C2111Uh1(c2007Th1, null);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            C1903Sh1 c1903Sh1 = (C1903Sh1) obj;
            if (c1903Sh1.d || j - c1903Sh1.a > 600000) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            lValueOf = Long.valueOf(((C1903Sh1) it2.next()).a);
            while (it2.hasNext()) {
                Long lValueOf2 = Long.valueOf(((C1903Sh1) it2.next()).a);
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
        } else {
            lValueOf = null;
        }
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((C1903Sh1) obj2).b) {
                arrayList3.add(obj2);
            }
        }
        Iterator it3 = arrayList3.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                long j3 = ((C1903Sh1) next).a;
                do {
                    Object next3 = it3.next();
                    long j4 = ((C1903Sh1) next3).a;
                    if (j3 < j4) {
                        next = next3;
                        j3 = j4;
                    }
                } while (it3.hasNext());
            }
        } else {
            next = null;
        }
        C1903Sh1 c1903Sh2 = (C1903Sh1) next;
        return (c1903Sh2 == null || (i = c2007Th1.a) >= 2) ? new C2111Uh1(C2007Th1.a(c2007Th1, 0, jLongValue, 5), null) : new C2111Uh1(C2007Th1.a(c2007Th1, i + 1, jLongValue, 4), c1903Sh2);
    }
}
