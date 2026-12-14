package defpackage;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: jX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5257jX0 {
    public static final Map a = PU0.g(new C5911ly1("name", Integer.valueOf(R.string.toolsui_mkt_f_name)), new C5911ly1("type", Integer.valueOf(R.string.toolsui_mkt_f_type)), new C5911ly1("location", Integer.valueOf(R.string.toolsui_mkt_f_location)), new C5911ly1("audience", Integer.valueOf(R.string.toolsui_mkt_f_audience)), new C5911ly1("services", Integer.valueOf(R.string.toolsui_mkt_f_services)), new C5911ly1("usps", Integer.valueOf(R.string.toolsui_mkt_f_usps)), new C5911ly1("tone", Integer.valueOf(R.string.toolsui_mkt_f_tone)), new C5911ly1("offers", Integer.valueOf(R.string.toolsui_mkt_f_offers)), new C5911ly1("faqs", Integer.valueOf(R.string.toolsui_mkt_f_faqs)), new C5911ly1("pillars", Integer.valueOf(R.string.toolsui_mkt_f_pillars)), new C5911ly1("platforms", Integer.valueOf(R.string.toolsui_mkt_f_platforms)), new C5911ly1("language", Integer.valueOf(R.string.toolsui_mkt_f_language)), new C5911ly1("handle", Integer.valueOf(R.string.toolsui_mkt_f_handle)), new C5911ly1("phone", Integer.valueOf(R.string.toolsui_mkt_f_phone)), new C5911ly1("website", Integer.valueOf(R.string.toolsui_mkt_p_website)));
    public static final SimpleDateFormat b;
    public static final SimpleDateFormat c;
    public static final SimpleDateFormat d;

    static {
        Locale locale = Locale.ENGLISH;
        b = new SimpleDateFormat("EEE d MMM", locale);
        c = new SimpleDateFormat("h:mm a", locale);
        d = new SimpleDateFormat("EEE d MMM, h:mm a", locale);
    }

    public static final void a(XS xs, String str, InterfaceC0035Ai0 interfaceC0035Ai0, C7081qK0 c7081qK0, C2397Xb c2397Xb, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(788348616);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (objQ == obj) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c7639sQ.b0(1509460751);
        boolean zG = c7639sQ.g(xs);
        Object objQ2 = c7639sQ.Q();
        if (zG || objQ2 == obj) {
            objQ2 = AbstractC8292ur.a(xs);
            c7639sQ.l0(objQ2);
        }
        String str2 = (String) objQ2;
        c7639sQ.r(false);
        c7639sQ.b0(1509465035);
        boolean zF = c7639sQ.f(xs.a);
        Object objQ3 = c7639sQ.Q();
        if (zF || objQ3 == obj) {
            objQ3 = T03.h(Boolean.FALSE, H53.Y);
            c7639sQ.l0(objQ3);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
        c7639sQ.r(false);
        c7639sQ.b0(1509541338);
        boolean zG2 = c7639sQ.g(interfaceC6123mk1) | ((((i & 896) ^ 384) > 256 && c7639sQ.g(interfaceC0035Ai0)) || (i & 384) == 256);
        Object objQ4 = c7639sQ.Q();
        if (zG2 || objQ4 == obj) {
            objQ4 = new C6216n6(interfaceC0035Ai0, interfaceC6123mk1, 8);
            c7639sQ.l0(objQ4);
        }
        c7639sQ.r(false);
        Q93.a((InterfaceC0035Ai0) objQ4, ZF2.m(-560870016, c7639sQ, new VW0(xs, context, str2, interfaceC0035Ai0, jCurrentTimeMillis, interfaceC6123mk1, c7081qK0, (C3639dU) wu, str)), null, ZF2.m(-1484037442, c7639sQ, new C8424vL0(c2397Xb, interfaceC0035Ai0, interfaceC6123mk1)), null, ZF2.m(1887762428, c7639sQ, new WW0(xs, 0)), ZF2.m(-721304933, c7639sQ, new WW0(xs, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772592, 0, 16276);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc((Object) xs, (Object) str, (Object) interfaceC0035Ai0, (HH0) c7081qK0, (InterfaceC0035Ai0) c2397Xb, i, 13);
        }
    }

    public static final boolean b(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }

    public static void c(XS xs, C7081qK0 c7081qK0, C3639dU c3639dU, Context context, InterfaceC6123mk1 interfaceC6123mk1, String str, EnumC8723wT enumC8723wT) {
        String strH;
        if (b(interfaceC6123mk1)) {
            return;
        }
        C0675Gm0 c0675Gm0 = EnumC8723wT.Q;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c0675Gm0.getClass();
        AbstractC0762Hi abstractC0762HiS = C0675Gm0.s(xs, enumC8723wT, jCurrentTimeMillis, xs.o);
        if (abstractC0762HiS instanceof C8187uT) {
            if (enumC8723wT == EnumC8723wT.T) {
                XS xs2 = ((C8187uT) abstractC0762HiS).b;
                if (xs2.t.isEmpty()) {
                    c7081qK0.k(xs2);
                    interfaceC6123mk1.setValue(Boolean.TRUE);
                    AbstractC5030if3.f(c3639dU, null, 0, new XW0(context, c7081qK0, abstractC0762HiS, str, interfaceC6123mk1, null), 3);
                    return;
                }
            }
            c7081qK0.k(((C8187uT) abstractC0762HiS).b);
            return;
        }
        if (abstractC0762HiS instanceof C8455vT) {
            int iC = AbstractC0094Ax.C(((C8455vT) abstractC0762HiS).b);
            if (iC == 0) {
                strH = AbstractC8765wc3.h(context, R.string.toolsui_mkt_refused_same, AbstractC8765wc3.h(context, p(enumC8723wT), new Object[0]).toLowerCase(Locale.ROOT));
            } else if (iC == 1) {
                strH = AbstractC8765wc3.h(context, R.string.toolsui_mkt_refused_copy, new Object[0]);
            } else if (iC == 2) {
                strH = AbstractC8765wc3.h(context, R.string.toolsui_mkt_refused_approval, new Object[0]);
            } else if (iC == 3) {
                strH = AbstractC8765wc3.h(context, R.string.toolsui_mkt_refused_time, new Object[0]);
            } else {
                if (iC != 4) {
                    throw new C6288nN();
                }
                strH = AbstractC8765wc3.h(context, R.string.toolsui_mkt_refused_past, new Object[0]);
            }
            Toast.makeText(context, strH, 0).show();
        }
    }

    public static final void d(int i, C7639sQ c7639sQ) {
        Object next;
        FT ft;
        Object next2;
        c7639sQ.d0(-145422302);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(-1278461249);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = C9644zu.i.n(context);
                c7639sQ.l0(objQ2);
            }
            C9644zu c9644zu = (C9644zu) objQ2;
            Object objI = AbstractC9355yo2.i(-1278459234, c7639sQ, false);
            if (objI == c6536oI) {
                objI = FT.h.p(context);
                c7639sQ.l0(objI);
            }
            FT ft2 = (FT) objI;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C2849aX0(c9644zu, ft2, null), UG2.a);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c9644zu.f, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c9644zu.h, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(ft2.g, c7639sQ);
            Iterator it = ((List) interfaceC6123mk1F.getValue()).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((C5625ku) next).a != ((Number) interfaceC6123mk1F2.getValue()).longValue());
            C5625ku c5625ku = (C5625ku) next;
            List list = (List) interfaceC6123mk1F3.getValue();
            long jLongValue = ((Number) interfaceC6123mk1F2.getValue()).longValue();
            c7639sQ.b0(-1278442309);
            boolean zG = c7639sQ.g(list) | c7639sQ.f(jLongValue);
            Object objQ3 = c7639sQ.Q();
            if (zG || objQ3 == c6536oI) {
                C4170fT c4170fT = C4170fT.a;
                List list2 = (List) interfaceC6123mk1F3.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    FT ft3 = ft2;
                    if (((XS) obj).b == ((Number) interfaceC6123mk1F2.getValue()).longValue()) {
                        arrayList.add(obj);
                    }
                    ft2 = ft3;
                }
                ft = ft2;
                objQ3 = C4170fT.c(arrayList);
                c7639sQ.l0(objQ3);
            } else {
                ft = ft2;
            }
            List list3 = (List) objQ3;
            Object objI2 = AbstractC9355yo2.i(-1278438663, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = R03.d(0);
                c7639sQ.l0(objI2);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI2;
            Object objI3 = AbstractC9355yo2.i(-1278437049, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(null, H53.Y);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objI3;
            c7639sQ.r(false);
            A03.i(null, c8322uy1.h() == 0 || c8322uy1.h() >= 4, 0.0f, 0.0f, null, ZF2.m(1788697496, c7639sQ, new C7530s1(c5625ku, c9644zu, ft, list3, c8322uy1, interfaceC6123mk1F, interfaceC6123mk1)), c7639sQ, 196608, 29);
            XS xs = (XS) interfaceC6123mk1.getValue();
            if (xs != null) {
                Iterator it2 = ((List) interfaceC6123mk1F3.getValue()).iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (((XS) next2).a != xs.a);
                XS xs2 = (XS) next2;
                c7639sQ.b0(-1278381594);
                if (xs2 == null) {
                    interfaceC6123mk1.setValue(null);
                } else {
                    String str = c5625ku != null ? c5625ku.k : null;
                    String str2 = str == null ? "" : str;
                    c7639sQ.b0(271778342);
                    Object objQ4 = c7639sQ.Q();
                    if (objQ4 == c6536oI) {
                        objQ4 = new YS0(interfaceC6123mk1, 13);
                        c7639sQ.l0(objQ4);
                    }
                    c7639sQ.r(false);
                    C3639dU c3639dU = (C3639dU) wu;
                    FT ft4 = ft;
                    a(xs2, str2, (InterfaceC0035Ai0) objQ4, new C7081qK0(c3639dU, ft4, context, 5), new C2397Xb(c3639dU, ft4, xs2, context, interfaceC6123mk1, 14), c7639sQ, 392);
                }
                c7639sQ.r(false);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 27);
        }
    }

    public static final void e(InterfaceC0035Ai0 interfaceC0035Ai0, Q2 q2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-574644804);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(q2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(-1669196340);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = T03.h("", H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            Q93.a(interfaceC0035Ai0, ZF2.m(-676329980, c7639sQ, new C1354Na0(q2, interfaceC6123mk1, 1)), null, ZF2.m(-1958502266, c7639sQ, new C5933m3(12, interfaceC0035Ai0)), null, OO.i, ZF2.m(413206601, c7639sQ, new C7808t3(interfaceC6123mk1, 23)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, (i3 & 14) | 1772592, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6737p3(interfaceC0035Ai0, q2, i, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0145  */
    /* JADX WARN: Code duplicated, block: B:15:0x015a A[LOOP:0: B:13:0x0154->B:15:0x015a, LOOP_END] */
    public static final void f(C5625ku c5625ku, InterfaceC0035Ai0 interfaceC0035Ai0, C7081qK0 c7081qK0, C7639sQ c7639sQ, int i) {
        C7639sQ c7639sQ2;
        ArrayList arrayList;
        Iterator it;
        Object obj;
        C7639sQ c7639sQ3 = c7639sQ;
        c7639sQ3.d0(1260323323);
        c7639sQ3.b0(1855072251);
        long j = c5625ku.a;
        boolean zF = c7639sQ3.f(j);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (zF || objQ == c6536oI) {
            objQ = AbstractC6820pM.i(new C5911ly1("name", c5625ku.b), new C5911ly1("type", c5625ku.c), new C5911ly1("location", c5625ku.d), new C5911ly1("audience", c5625ku.e), new C5911ly1("services", AbstractC6552oM.Q(c5625ku.f, ", ", null, null, null, 62)), new C5911ly1("usps", AbstractC6552oM.Q(c5625ku.g, ", ", null, null, null, 62)), new C5911ly1("tone", c5625ku.h), new C5911ly1("offers", AbstractC6552oM.Q(c5625ku.i, "; ", null, null, null, 62)), new C5911ly1("faqs", AbstractC6552oM.Q(c5625ku.j, "; ", null, null, null, 62)), new C5911ly1("pillars", AbstractC6552oM.Q(c5625ku.m, ", ", null, null, null, 62)), new C5911ly1("platforms", AbstractC6552oM.Q(c5625ku.l, ", ", null, null, null, 62)), new C5911ly1("language", c5625ku.n), new C5911ly1("handle", c5625ku.k), new C5911ly1("phone", c5625ku.o), new C5911ly1("website", c5625ku.p));
            C7639sQ c7639sQ4 = c7639sQ;
            c7639sQ4.l0(objQ);
            c7639sQ2 = c7639sQ4;
        } else {
            c7639sQ2 = c7639sQ3;
        }
        List list = (List) objQ;
        c7639sQ2.r(false);
        c7639sQ2.b0(1855093848);
        boolean zF2 = c7639sQ2.f(j);
        Object objQ2 = c7639sQ.Q();
        if (zF2) {
            arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(T03.h(((C5911ly1) it.next()).P, H53.Y));
            }
            c7639sQ2.l0(arrayList);
            obj = arrayList;
        } else {
            obj = objQ2;
            if (objQ2 == c6536oI) {
                arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(T03.h(((C5911ly1) it.next()).P, H53.Y));
                }
                c7639sQ2.l0(arrayList);
                obj = arrayList;
            }
        }
        List list2 = (List) obj;
        c7639sQ2.r(false);
        Q93.a(interfaceC0035Ai0, ZF2.m(-1882594125, c7639sQ2, new Z6(c5625ku, list, c7081qK0, list2, 9)), null, ZF2.m(276489969, c7639sQ2, new C5933m3(13, interfaceC0035Ai0)), null, OO.m, ZF2.m(-779851186, c7639sQ2, new C7085qL0(list, list2, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i >> 3) & 14) | 1772592, 0, 16276);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) c5625ku, interfaceC0035Ai0, (InterfaceC0347Di0) c7081qK0, i, 29);
        }
    }

    public static final void g(String str, String str2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(812467393);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String upperCase = str.toUpperCase(Locale.ROOT);
            ZA2 za2P = C6536oI.P();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(upperCase, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, (i3 >> 3) & 14, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, AbstractC7156qc1.c));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7352rL0(i, 2, str, str2);
        }
    }

    public static final void h(NM nm, C5625ku c5625ku, List list, C9644zu c9644zu, FT ft, C7639sQ c7639sQ, int i) {
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        C2527Yh1 c2527Yh1;
        boolean z;
        C6536oI c6536oI;
        boolean z2;
        C6536oI c6536oI2;
        InterfaceC6123mk1 interfaceC6123mk3;
        InterfaceC6123mk1 interfaceC6123mk4;
        c7639sQ.d0(1659453515);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI3 = C6300nQ.a;
        if (objQ == c6536oI3) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        c7639sQ.b0(590442702);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI3) {
            objQ2 = T03.h(null, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(590444989, c7639sQ, false);
        if (objI == c6536oI3) {
            objI = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(590446926, c7639sQ, false);
        if (objI2 == c6536oI3) {
            objI2 = T03.h(null, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(590449114, c7639sQ, false);
        if (objI3 == c6536oI3) {
            objI3 = T03.h("", h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(590450820, c7639sQ, false);
        if (objI4 == c6536oI3) {
            objI4 = T03.h(Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("use_for_personal_social", false)), h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI4;
        c7639sQ.r(false);
        AbstractC2904ai3.a(AbstractC5952m63.i(R.string.toolsui_mkt_ai_callout, c7639sQ), null, EnumC4567gx.O, c7639sQ, 384, 2);
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        float f = AbstractC7156qc1.d;
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f));
        if (c5625ku == null) {
            c7639sQ.b0(1124370947);
            interfaceC6123mk1 = interfaceC6123mk5;
            AbstractC4743hb3.b(d.d(c2527Yh2, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(2043395926, c7639sQ, new C3698dh(interfaceC6123mk6, 14)), c7639sQ, 12582918, 126);
            c7639sQ.r(false);
            z = false;
            c2527Yh1 = c2527Yh2;
            interfaceC6123mk2 = interfaceC6123mk6;
        } else {
            interfaceC6123mk1 = interfaceC6123mk5;
            c7639sQ.b0(1125094580);
            interfaceC6123mk2 = interfaceC6123mk6;
            c2527Yh1 = c2527Yh2;
            AbstractC4743hb3.b(d.d(c2527Yh2, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(-1859046241, c7639sQ, new C0858Ig((Object) c5625ku, (Object) interfaceC6123mk1, (Object) interfaceC6123mk6, 14)), c7639sQ, 12582918, 126);
            AbstractC4743hb3.b(AbstractC9355yo2.f(c2527Yh1, f, c7639sQ, c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(-1500031786, c7639sQ, new M4(3, interfaceC6123mk8, context)), c7639sQ, 12582918, 126);
            AbstractC4743hb3.b(AbstractC9355yo2.f(c2527Yh1, f, c7639sQ, c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(-776741353, c7639sQ, new M4(4, interfaceC6123mk9, context)), c7639sQ, 12582918, 126);
            z = false;
            c7639sQ.r(false);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C2527Yh1 c2527Yh3 = c2527Yh1;
            if (!((c5625ku == null || ((C5625ku) obj).a != c5625ku.a) ? z : true)) {
                arrayList.add(obj);
            }
            c2527Yh1 = c2527Yh3;
        }
        C2527Yh1 c2527Yh4 = c2527Yh1;
        c7639sQ.b0(590646526);
        if (!arrayList.isEmpty()) {
            String strD = PU1.d(c2527Yh4, AbstractC7156qc1.d, c7639sQ, R.string.toolsui_mkt_other_businesses, c7639sQ);
            ZA2 za2P = C6536oI.P();
            C4506gi.a.a();
            c6536oI = c6536oI3;
            DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
            c2527Yh4 = c2527Yh4;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh4, AbstractC7156qc1.b));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC4743hb3.b(a.q(d.d(c2527Yh4, 1.0f), 0.0f, 0.0f, 0.0f, AbstractC7156qc1.b, 7), null, null, 0L, null, 0.0f, null, ZF2.m(-1466217793, c7639sQ, new C8880x3((C5625ku) it.next(), (C3639dU) wu, c9644zu, interfaceC6123mk7, 15)), c7639sQ, 12582918, 126);
            }
            z2 = false;
        } else {
            c6536oI = c6536oI3;
            z2 = z;
        }
        c7639sQ.r(z2);
        c7639sQ.b0(590693677);
        if (c5625ku != null) {
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh4, AbstractC7156qc1.d));
            AbstractC6905pf3.c(new PW0(c5625ku, interfaceC6123mk7, 2), null, false, null, null, null, null, null, null, ZF2.m(2039423259, c7639sQ, new C3410cd(c5625ku, 14)), c7639sQ, 805306368, 510);
        }
        InterfaceC6123mk1 interfaceC6123mk10 = interfaceC6123mk2;
        if (((Boolean) AbstractC6494o8.h(c7639sQ, false, 590703225, interfaceC6123mk10)).booleanValue()) {
            c7639sQ.b0(590704303);
            Object objQ3 = c7639sQ.Q();
            c6536oI2 = c6536oI;
            if (objQ3 == c6536oI2) {
                objQ3 = new YS0(interfaceC6123mk10, 11);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            e((InterfaceC0035Ai0) objQ3, new Q2((C3639dU) wu, interfaceC6123mk10, c9644zu, context, interfaceC6123mk1, 9), c7639sQ, 6);
        } else {
            c6536oI2 = c6536oI;
        }
        c7639sQ.r(false);
        C5625ku c5625ku2 = (C5625ku) interfaceC6123mk1.getValue();
        c7639sQ.b0(590730607);
        if (c5625ku2 != null) {
            c7639sQ.b0(-2049388404);
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == c6536oI2) {
                interfaceC6123mk3 = interfaceC6123mk1;
                objQ4 = new YS0(interfaceC6123mk3, 7);
                c7639sQ.l0(objQ4);
            } else {
                interfaceC6123mk3 = interfaceC6123mk1;
            }
            c7639sQ.r(false);
            f(c5625ku2, (InterfaceC0035Ai0) objQ4, new C7081qK0((C3639dU) wu, interfaceC6123mk3, c9644zu), c7639sQ, 56);
        }
        c7639sQ.r(false);
        C5625ku c5625ku3 = (C5625ku) interfaceC6123mk7.getValue();
        if (c5625ku3 != null) {
            c7639sQ.b0(-2049381614);
            Object objQ5 = c7639sQ.Q();
            if (objQ5 == c6536oI2) {
                interfaceC6123mk4 = interfaceC6123mk7;
                objQ5 = new YS0(interfaceC6123mk4, 8);
                c7639sQ.l0(objQ5);
            } else {
                interfaceC6123mk4 = interfaceC6123mk7;
            }
            c7639sQ.r(false);
            Q93.a((InterfaceC0035Ai0) objQ5, ZF2.m(804529502, c7639sQ, new C3945ed((C3639dU) wu, interfaceC6123mk4, c9644zu, c5625ku3, ft, context, 7)), null, ZF2.m(1891489052, c7639sQ, new C7808t3(interfaceC6123mk4, 22)), null, ZF2.m(-1316518694, c7639sQ, new K(c5625ku3, 20)), OO.f, null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc(nm, c5625ku, list, c9644zu, ft, i, 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    public static final void i(NM nm, C5625ku c5625ku, List list, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        long j;
        boolean z;
        String str;
        char c2;
        Object obj;
        c7639sQ.d0(1783319707);
        c7639sQ.b0(1924156224);
        if (c5625ku == null) {
            A03.d(AbstractC5952m63.i(R.string.toolsui_mkt_add_business_first, c7639sQ), null, null, c7639sQ, 0);
            c7639sQ.r(false);
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new SW0(nm, c5625ku, list, interfaceC0139Bi0, i, 0);
                return;
            }
            return;
        }
        c7639sQ.r(false);
        String strI = AbstractC5952m63.i(R.string.toolsui_mkt_due_header, c7639sQ);
        c7639sQ.b0(1924162034);
        boolean zG = c7639sQ.g(list) | c7639sQ.g(strI);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                j = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                XS xs = (XS) next;
                if (xs.o > 0) {
                    if (xs.n != EnumC8723wT.V) {
                        arrayList.add(next);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                XS xs2 = (XS) obj2;
                if (xs2.n == EnumC8723wT.U) {
                    str = strI;
                    long j2 = xs2.o;
                    if (j2 > j) {
                        if (j2 > jCurrentTimeMillis) {
                            c2 = 2;
                        } else if (xs2.s >= j2) {
                            c2 = 5;
                        } else {
                            c2 = jCurrentTimeMillis - j2 > 7200000 ? (char) 4 : (char) 3;
                        }
                    }
                    if (c2 != 3 || c2 == 4 || c2 == 5) {
                        arrayList2.add(obj2);
                    }
                    strI = str;
                    j = 0;
                } else {
                    str = strI;
                }
                c2 = 1;
                if (c2 != 3) {
                    arrayList2.add(obj2);
                } else {
                    arrayList2.add(obj2);
                }
                strI = str;
                j = 0;
            }
            String str2 = strI;
            List listB0 = AbstractC6552oM.b0(arrayList, AbstractC6552oM.t0(arrayList2));
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listB0) {
                if (((XS) obj3).o >= jCurrentTimeMillis - 86400000) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            z = true;
            if (!arrayList2.isEmpty()) {
                arrayList4.add(new C6211n5(str2, "h:overdue", true));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(new C5943m5((XS) it2.next()));
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj4 : arrayList3) {
                String str3 = b.format(new Date(((XS) obj4).o));
                Object arrayList5 = linkedHashMap.get(str3);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap.put(str3, arrayList5);
                }
                ((List) arrayList5).add(obj4);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str4 = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                arrayList4.add(new C6211n5(str4, "h:".concat(str4), false));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(new C5943m5((XS) it3.next()));
                }
            }
            c7639sQ.l0(arrayList4);
            obj = arrayList4;
        } else {
            z = true;
            obj = objQ;
        }
        List list3 = (List) obj;
        c7639sQ.r(false);
        c7639sQ.b0(1924164938);
        if (list3.isEmpty()) {
            A03.d(AbstractC5952m63.i(R.string.toolsui_mkt_cal_empty, c7639sQ), null, null, c7639sQ, 0);
            c7639sQ.r(false);
            BO1 bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new SW0(nm, c5625ku, list, interfaceC0139Bi0, i, 1);
                return;
            }
            return;
        }
        c7639sQ.r(false);
        String strI2 = AbstractC5952m63.i(R.string.toolsui_mkt_cal_note, c7639sQ);
        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
        C4506gi.a.a();
        DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
        InterfaceC3170bi1 interfaceC3170bi1A = nm.a(c2527Yh1, true);
        Ki3 ki3 = AbstractC8255ui.a;
        Zg3.a(interfaceC3170bi1A, null, null, false, AbstractC8255ui.g(AbstractC7156qc1.b), null, null, false, new C6942po0(list3, interfaceC0139Bi0, 1), c7639sQ, 24576, 238);
        BO1 bo1V3 = c7639sQ.v();
        if (bo1V3 != null) {
            bo1V3.d = new SW0(nm, c5625ku, list, interfaceC0139Bi0, i, 2);
        }
    }

    public static final void j(XS xs, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-498046402);
        AbstractC4743hb3.b(d.d(C2527Yh1.b, 1.0f), new C1458Oa0(24, interfaceC0139Bi0, xs), null, 0L, null, 0.0f, null, ZF2.m(1749750926, c7639sQ, new C3410cd(xs, 16)), c7639sQ, 12582918, 124);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(xs, interfaceC0139Bi0, i, 27);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(NM nm, C5625ku c5625ku, List list, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC6123mk1 interfaceC6123mk1;
        int i3 = 1;
        c7639sQ.d0(960342106);
        c7639sQ.b0(-1672924679);
        if (c5625ku == null) {
            A03.d(AbstractC5952m63.i(R.string.toolsui_mkt_add_business_first, c7639sQ), null, null, c7639sQ, 0);
            c7639sQ.r(false);
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new SW0(nm, c5625ku, list, interfaceC0139Bi0, i, 3);
                return;
            }
            return;
        }
        Object objI = AbstractC9355yo2.i(-1672920953, c7639sQ, false);
        Object obj = C6300nQ.a;
        if (objI == obj) {
            objI = T03.h(null, H53.Y);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        c7639sQ.r(false);
        Object obj2 = (EnumC8723wT) interfaceC6123mk2.getValue();
        c7639sQ.b0(-1672918644);
        boolean zG = c7639sQ.g(obj2) | c7639sQ.g(list);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == obj) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                XS xs = (XS) obj3;
                if (xs.c()) {
                    if (((EnumC8723wT) interfaceC6123mk2.getValue()) != null) {
                        if (xs.n == ((EnumC8723wT) interfaceC6123mk2.getValue())) {
                        }
                    }
                    arrayList.add(obj3);
                }
            }
            objQ = AbstractC6552oM.k0(arrayList, new C6793pF0(12));
            c7639sQ.l0(objQ);
        }
        List list2 = (List) objQ;
        c7639sQ.r(false);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC9058xh3.b(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
        Ki3 ki3 = AbstractC8255ui.a;
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC7156qc1.b), C8289uq0.X, c7639sQ, 6);
        int i4 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
        InterfaceC5228jQ.g.getClass();
        InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(interfaceC0035Ai0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
            AbstractC6494o8.n(i4, c7639sQ, i4, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        boolean z = ((EnumC8723wT) interfaceC6123mk2.getValue()) == null;
        c7639sQ.b0(-181272058);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == obj) {
            objQ2 = new YS0(interfaceC6123mk2, 12);
            c7639sQ.l0(objQ2);
        }
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk3 = interfaceC6123mk2;
        Object obj4 = obj;
        IH.d(z, (InterfaceC0035Ai0) objQ2, OO.n, null, false, null, null, null, null, null, null, null, c7639sQ, 432, 0, 4088);
        c7639sQ.b0(-181268139);
        for (EnumC8723wT enumC8723wT : EnumC8723wT.X) {
            if ((list instanceof Collection) && list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    XS xs2 = (XS) it.next();
                    if (xs2.c() && xs2.n == enumC8723wT) {
                        i2 += i3;
                        if (i2 < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
            }
            int i5 = ((EnumC8723wT) interfaceC6123mk3.getValue()) == enumC8723wT ? i3 : 0;
            c7639sQ.b0(1239293154);
            boolean zG2 = c7639sQ.g(enumC8723wT);
            Object objQ3 = c7639sQ.Q();
            Object obj5 = obj4;
            if (zG2 || objQ3 == obj5) {
                interfaceC6123mk1 = interfaceC6123mk3;
                objQ3 = new C1458Oa0(25, enumC8723wT, interfaceC6123mk1);
                c7639sQ.l0(objQ3);
            } else {
                interfaceC6123mk1 = interfaceC6123mk3;
            }
            c7639sQ.r(false);
            IH.d(i5, (InterfaceC0035Ai0) objQ3, ZF2.m(-1785610847, c7639sQ, new YW0(enumC8723wT, i2, 0)), null, false, null, null, null, null, null, null, null, c7639sQ, 384, 0, 4088);
            interfaceC6123mk3 = interfaceC6123mk1;
            obj4 = obj5;
            i3 = 1;
        }
        c7639sQ.r(false);
        c7639sQ.r(true);
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
        c7639sQ.b0(-1672891736);
        if (list2.isEmpty()) {
            A03.d(AbstractC5952m63.i(R.string.toolsui_mkt_content_empty, c7639sQ), null, null, c7639sQ, 0);
            c7639sQ.r(false);
            BO1 bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new SW0(nm, c5625ku, list, interfaceC0139Bi0, i, 4);
                return;
            }
            return;
        }
        c7639sQ.r(false);
        InterfaceC3170bi1 interfaceC3170bi1A = nm.a(c2527Yh1, true);
        Ki3 ki4 = AbstractC8255ui.a;
        Zg3.a(interfaceC3170bi1A, null, null, false, AbstractC8255ui.g(AbstractC7156qc1.b), null, null, false, new C6942po0(list2, interfaceC0139Bi0, 2), c7639sQ, 24576, 238);
        BO1 bo1V3 = c7639sQ.v();
        if (bo1V3 != null) {
            bo1V3.d = new SW0(nm, c5625ku, list, interfaceC0139Bi0, i, 5);
        }
    }

    public static final void l(String str, String str2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-293929999);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (AbstractC8011tn2.o(str2)) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7352rL0(i, 3, str, str2);
                    return;
                }
                return;
            }
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(c2527Yh1, 0.0f, 2, 1);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(str, d.p(c2527Yh1, 84), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, (i3 & 14) | 48, 0, 65528);
            ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, (i3 >> 3) & 14, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C7352rL0(i, 4, str, str2);
        }
    }

    public static final void m(NM nm, C5625ku c5625ku, C7639sQ c7639sQ, int i) {
        Context context;
        Object obj;
        float f;
        boolean z;
        c7639sQ.d0(225939355);
        c7639sQ.b0(486138339);
        if (c5625ku == null) {
            A03.d(AbstractC5952m63.i(R.string.toolsui_mkt_add_business_first, c7639sQ), null, null, c7639sQ, 0);
            c7639sQ.r(false);
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C8692wL0(nm, c5625ku, i, 2);
                return;
            }
            return;
        }
        c7639sQ.r(false);
        Context context2 = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        Object objQ = c7639sQ.Q();
        Object obj2 = C6300nQ.a;
        if (objQ == obj2) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        c7639sQ.b0(486144742);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == obj2) {
            objQ2 = C5991mF2.g.y(context2);
            c7639sQ.l0(objQ2);
        }
        C5991mF2 c5991mF2 = (C5991mF2) objQ2;
        c7639sQ.r(false);
        A03.e(c7639sQ, new C4455gX0(c5991mF2, null), UG2.a);
        InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c5991mF2.f, c7639sQ);
        Object obj3 = (List) interfaceC6123mk1F.getValue();
        c7639sQ.b0(486151506);
        boolean zG = c7639sQ.g(obj3);
        long j = c5625ku.a;
        boolean zF = zG | c7639sQ.f(j);
        Object objQ3 = c7639sQ.Q();
        if (zF || objQ3 == obj2) {
            List list = (List) interfaceC6123mk1F.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : list) {
                Context context3 = context2;
                if (((C4385gF2) obj4).b == j) {
                    arrayList.add(obj4);
                }
                context2 = context3;
            }
            context = context2;
            c7639sQ.l0(arrayList);
            obj = arrayList;
        } else {
            context = context2;
            obj = objQ3;
        }
        List list2 = (List) obj;
        c7639sQ.r(false);
        c7639sQ.b0(486154678);
        boolean zF2 = c7639sQ.f(j);
        Object objQ4 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (zF2 || objQ4 == obj2) {
            objQ4 = T03.h(c5625ku.p, h53);
            c7639sQ.l0(objQ4);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ4;
        c7639sQ.r(false);
        c7639sQ.b0(486157002);
        boolean zF3 = c7639sQ.f(j);
        Object objQ5 = c7639sQ.Q();
        if (zF3 || objQ5 == obj2) {
            objQ5 = T03.h("", h53);
            c7639sQ.l0(objQ5);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ5;
        Object objI = AbstractC9355yo2.i(486158944, c7639sQ, false);
        if (objI == obj2) {
            objI = T03.h(Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("trends_daily", false)), h53);
            c7639sQ.l0(objI);
        }
        c7639sQ.r(false);
        AbstractC2904ai3.a(AbstractC5952m63.i(R.string.toolsui_mkt_research_callout, c7639sQ), null, EnumC4567gx.O, c7639sQ, 384, 2);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        float f2 = AbstractC7156qc1.d;
        Context context4 = context;
        AbstractC4743hb3.b(AbstractC9355yo2.f(c2527Yh1, f2, c7639sQ, c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(-1201165493, c7639sQ, new C0858Ig((Object) interfaceC6123mk1, (Object) context, (Object) c5625ku, 15, false)), c7639sQ, 12582918, 126);
        AbstractC4743hb3.b(AbstractC9355yo2.f(c2527Yh1, f2, c7639sQ, c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(-935096702, c7639sQ, new M4(5, interfaceC6123mk2, context4)), c7639sQ, 12582918, 126);
        AbstractC4743hb3.b(AbstractC9355yo2.f(c2527Yh1, f2, c7639sQ, c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(-1758778173, c7639sQ, new M4(context4, (InterfaceC6123mk1) objI)), c7639sQ, 12582918, 126);
        String strD = PU1.d(c2527Yh1, f2, c7639sQ, R.string.toolsui_mkt_saved_ideas, c7639sQ);
        ZA2 za2P = C6536oI.P();
        C4506gi.a.a();
        DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.b));
        c7639sQ.b0(486277346);
        if (list2.isEmpty()) {
            A03.d(AbstractC5952m63.j(R.string.toolsui_mkt_ideas_empty, new Object[]{AbstractC5952m63.i(R.string.toolsui_mkt_find_ideas, c7639sQ)}, c7639sQ), null, null, c7639sQ, 0);
            c7639sQ.r(false);
            BO1 bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new C8692wL0(nm, c5625ku, i, 3);
                return;
            }
            return;
        }
        c7639sQ.r(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (C4385gF2 c4385gF2 : AbstractC6552oM.l0(list2, 30)) {
            c7639sQ.Z(-1052787398, Long.valueOf(c4385gF2.a));
            int i2 = (int) ((jCurrentTimeMillis - c4385gF2.h) / 86400000);
            if (i2 >= 7) {
                z = true;
                f = 1.0f;
            } else {
                f = 1.0f;
                z = false;
            }
            AbstractC4743hb3.b(a.q(d.d(c2527Yh1, f), 0.0f, 0.0f, 0.0f, AbstractC7156qc1.b, 7), null, null, 0L, null, 0.0f, null, ZF2.m(340420951, c7639sQ, new C4991iX0(c4385gF2, z, i2, context4, (C3639dU) wu, c5991mF2)), c7639sQ, 12582918, 126);
            c7639sQ.r(false);
        }
        BO1 bo1V3 = c7639sQ.v();
        if (bo1V3 != null) {
            bo1V3.d = new C8692wL0(nm, c5625ku, i, 4);
        }
    }

    public static final void n(EnumC8723wT enumC8723wT, C7639sQ c7639sQ, int i) {
        int i2;
        long j;
        c7639sQ.d0(1439435611);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC8723wT) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int iOrdinal = enumC8723wT.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                C4506gi.a.a();
                j = C4506gi.c().q;
            } else if (iOrdinal == 2) {
                C4506gi.a.a();
                j = C4506gi.c().k;
            } else if (iOrdinal == 3) {
                C4506gi.a.a();
                j = C4506gi.c().m;
            } else {
                if (iOrdinal != 4) {
                    throw new C6288nN();
                }
                C4506gi.a.a();
                j = C4506gi.c().n;
            }
            DA2.b(AbstractC5952m63.i(p(enumC8723wT), c7639sQ).toUpperCase(Locale.ROOT), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.P(), c7639sQ, 0, 0, 65530);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new YW0(enumC8723wT, i, 1);
        }
    }

    public static final int o(YS ys) {
        int iOrdinal = ys.ordinal();
        if (iOrdinal == 0) {
            return R.string.toolsui_mkt_kind_post;
        }
        if (iOrdinal == 1) {
            return R.string.toolsui_mkt_kind_reel;
        }
        if (iOrdinal == 2) {
            return R.string.toolsui_mkt_kind_carousel;
        }
        if (iOrdinal == 3) {
            return R.string.toolsui_mkt_kind_story;
        }
        if (iOrdinal == 4) {
            return R.string.toolsui_mkt_kind_blog;
        }
        if (iOrdinal == 5) {
            return R.string.toolsui_mkt_kind_email;
        }
        throw new C6288nN();
    }

    public static final int p(EnumC8723wT enumC8723wT) {
        int iOrdinal = enumC8723wT.ordinal();
        if (iOrdinal == 0) {
            return R.string.toolsui_mkt_status_draft;
        }
        if (iOrdinal == 1) {
            return R.string.toolsui_mkt_status_review;
        }
        if (iOrdinal == 2) {
            return R.string.toolsui_mkt_status_approved;
        }
        if (iOrdinal == 3) {
            return R.string.toolsui_mkt_status_scheduled;
        }
        if (iOrdinal == 4) {
            return R.string.toolsui_mkt_status_published;
        }
        throw new C6288nN();
    }

    public static final String q(EnumC4438gT enumC4438gT, C7639sQ c7639sQ) {
        int i;
        int i2;
        String strC;
        c7639sQ.b0(205496521);
        int iOrdinal = enumC4438gT.ordinal();
        if (iOrdinal != 6) {
            if (iOrdinal != 7) {
                c7639sQ.b0(-823172341);
                c7639sQ.r(false);
                strC = enumC4438gT.P;
            } else {
                i = -823174219;
                i2 = R.string.toolsui_mkt_kind_email;
            }
            c7639sQ.r(false);
            return strC;
        }
        i = -823176652;
        i2 = R.string.toolsui_mkt_p_website;
        strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
        c7639sQ.r(false);
        return strC;
    }
}
