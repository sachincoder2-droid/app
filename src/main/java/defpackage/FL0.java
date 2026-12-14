package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class FL0 {
    public static final Map a;
    public static final SimpleDateFormat b;

    static {
        NK0 nk0 = NK0.R;
        NK0 nk1 = NK0.S;
        C5911ly1 c5911ly1 = new C5911ly1(nk0, nk1);
        NK0 nk2 = NK0.T;
        a = PU0.g(c5911ly1, new C5911ly1(nk1, nk2), new C5911ly1(nk2, NK0.U));
        b = new SimpleDateFormat("EEE d MMM", Locale.ENGLISH);
    }

    public static final void a(InterfaceC0035Ai0 interfaceC0035Ai0, Q2 q2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(2006615404);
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
            List listI = AbstractC6820pM.i(Integer.valueOf(R.string.toolsui_mkt_f_name), Integer.valueOf(R.string.toolsui_mkt_p_phone), Integer.valueOf(R.string.toolsui_leads_f_need), Integer.valueOf(R.string.toolsui_leads_l_budget), Integer.valueOf(R.string.toolsui_leads_f_urgency), Integer.valueOf(R.string.toolsui_leads_f_source));
            c7639sQ.b0(1642396793);
            Object objQ = c7639sQ.Q();
            Object obj = objQ;
            if (objQ == C6300nQ.a) {
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
                Iterator it = listI.iterator();
                while (it.hasNext()) {
                    ((Number) it.next()).intValue();
                    arrayList.add(T03.h("", H53.Y));
                }
                c7639sQ.l0(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            c7639sQ.r(false);
            Q93.a(interfaceC0035Ai0, ZF2.m(-1436921420, c7639sQ, new S8(17, list, q2)), null, ZF2.m(492010806, c7639sQ, new C5933m3(11, interfaceC0035Ai0)), null, IO.c, ZF2.m(1237925497, c7639sQ, new C7085qL0(listI, list, 0)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, (i3 & 14) | 1772592, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6737p3(interfaceC0035Ai0, q2, i, 2);
        }
    }

    public static final void b(JK0 jk0, MK0 mk0, InterfaceC0035Ai0 interfaceC0035Ai0, C7081qK0 c7081qK0, DL0 dl0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-671782772);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(1074460977);
        long j = jk0.a;
        boolean zF = c7639sQ.f(j);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        H53 h53 = H53.Y;
        if (zF || objQ == c6536oI) {
            objQ = T03.h("", h53);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        c7639sQ.r(false);
        c7639sQ.b0(1074463092);
        boolean zF2 = c7639sQ.f(j);
        Object objQ2 = c7639sQ.Q();
        if (zF2 || objQ2 == c6536oI) {
            objQ2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ2);
        }
        c7639sQ.r(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Q93.a(interfaceC0035Ai0, ZF2.m(382055124, c7639sQ, new C8156uL0(jk0, context, interfaceC0035Ai0, c7081qK0, jCurrentTimeMillis)), null, ZF2.m(745521622, c7639sQ, new C8424vL0((InterfaceC6123mk1) objQ2, dl0, interfaceC0035Ai0)), null, ZF2.m(1108988120, c7639sQ, new S8(18, jk0, mk0)), ZF2.m(1290721369, c7639sQ, new CH(jk0, jCurrentTimeMillis, interfaceC6123mk1, c7081qK0, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i >> 6) & 14) | 1772592, 0, 16276);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc((Object) jk0, (Object) mk0, (Object) interfaceC0035Ai0, (HH0) c7081qK0, (InterfaceC0035Ai0) dl0, i, 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:102:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:108:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:112:0x0431  */
    /* JADX WARN: Code duplicated, block: B:113:0x044b  */
    /* JADX WARN: Code duplicated, block: B:116:0x049e  */
    /* JADX WARN: Code duplicated, block: B:118:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:121:0x04de  */
    /* JADX WARN: Code duplicated, block: B:124:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:125:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:128:0x0507  */
    /* JADX WARN: Code duplicated, block: B:134:0x0521  */
    /* JADX WARN: Code duplicated, block: B:136:0x052b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0543  */
    /* JADX WARN: Code duplicated, block: B:143:0x058e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0599  */
    /* JADX WARN: Code duplicated, block: B:152:0x0514 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0516 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:? A[LOOP:1: B:126:0x0501->B:154:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x025b  */
    /* JADX WARN: Code duplicated, block: B:76:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:80:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:85:0x0319  */
    /* JADX WARN: Code duplicated, block: B:90:0x032e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0330  */
    /* JADX WARN: Code duplicated, block: B:94:0x033f  */
    /* JADX WARN: Code duplicated, block: B:95:0x034c  */
    /* JADX WARN: Code duplicated, block: B:99:0x039c  */
    public static final void c(NM nm, C5625ku c5625ku, C7639sQ c7639sQ, int i) {
        WU wu;
        C2801aL0 c2801aL0;
        Object obj;
        boolean z;
        MP mp;
        Object objQ;
        boolean z2;
        C2801aL0 c2801aL1;
        C3118bX1 c3118bX1B;
        int i2;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        boolean z3;
        Object objQ2;
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        C2974b0 c2974b0K;
        NM nm2;
        Object obj2;
        Context context;
        C6536oI c6536oI;
        C7639sQ c7639sQ2;
        Long l;
        long jLongValue;
        Iterator it;
        Object obj3;
        JK0 jk0;
        Object objQ3;
        C7639sQ c7639sQ3;
        Object next;
        BO1 bo1V;
        Object objQ4;
        NK0 nk0;
        boolean z4;
        boolean zG;
        Object objQ5;
        InterfaceC6123mk1 interfaceC6123mk3;
        c7639sQ.d0(1560758051);
        c7639sQ.b0(-591721349);
        if (c5625ku == null) {
            A03.d(AbstractC5952m63.i(R.string.toolsui_mkt_add_business_first, c7639sQ), null, null, c7639sQ, 0);
            c7639sQ.r(false);
            BO1 bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new C8692wL0(nm, c5625ku, i, 0);
                return;
            }
            return;
        }
        c7639sQ.r(false);
        Context context2 = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        Object objQ6 = c7639sQ.Q();
        C6536oI c6536oI2 = C6300nQ.a;
        if (objQ6 == c6536oI2) {
            objQ6 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu2 = ((DQ) objQ6).O;
        c7639sQ.b0(-591715141);
        Object objQ7 = c7639sQ.Q();
        if (objQ7 == c6536oI2) {
            objQ7 = C2801aL0.i.k(context2);
            c7639sQ.l0(objQ7);
        }
        C2801aL0 c2801aL2 = (C2801aL0) objQ7;
        c7639sQ.r(false);
        A03.e(c7639sQ, new C8960xL0(c2801aL2, null), UG2.a);
        InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c2801aL2.f, c7639sQ);
        long jCurrentTimeMillis = System.currentTimeMillis();
        c7639sQ.b0(-591708635);
        Object objQ8 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ8 == c6536oI2) {
            objQ8 = T03.h(null, h53);
            c7639sQ.l0(objQ8);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objQ8;
        Object objI = AbstractC9355yo2.i(-591706656, c7639sQ, false);
        if (objI == c6536oI2) {
            objI = T03.h(null, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(-591704774, c7639sQ, false);
        if (objI2 == c6536oI2) {
            objI2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(-591697465, c7639sQ, false);
        if (objI3 == c6536oI2) {
            objI3 = BX0.b(context2);
            c7639sQ.l0(objI3);
        }
        LK0 lk0 = (LK0) objI3;
        c7639sQ.r(false);
        List list = (List) interfaceC6123mk1F.getValue();
        c7639sQ.b0(-591695394);
        boolean zG2 = c7639sQ.g(list);
        long j = c5625ku.a;
        boolean zF = zG2 | c7639sQ.f(j);
        Object objQ9 = c7639sQ.Q();
        if (zF || objQ9 == c6536oI2) {
            List list2 = (List) interfaceC6123mk1F.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C2801aL0 c2801aL3 = c2801aL2;
                Object next2 = it2.next();
                Iterator it3 = it2;
                WU wu3 = wu2;
                if (((JK0) next2).b == j) {
                    arrayList.add(next2);
                }
                c2801aL2 = c2801aL3;
                it2 = it3;
                wu2 = wu3;
            }
            wu = wu2;
            c2801aL0 = c2801aL2;
            c7639sQ.l0(arrayList);
            obj = arrayList;
        } else {
            wu = wu2;
            c2801aL0 = c2801aL2;
            obj = objQ9;
        }
        List list3 = (List) obj;
        c7639sQ.r(false);
        NK0 nk1 = (NK0) interfaceC6123mk4.getValue();
        c7639sQ.b0(-591692179);
        boolean zG3 = c7639sQ.g(nk1) | c7639sQ.g(list3);
        Object objQ10 = c7639sQ.Q();
        if (zG3 || objQ10 == c6536oI2) {
            ArrayList<JK0> arrayList2 = new ArrayList();
            for (Object obj4 : list3) {
                JK0 jk1 = (JK0) obj4;
                if (((NK0) interfaceC6123mk4.getValue()) != null) {
                    if (jk1.k == ((NK0) interfaceC6123mk4.getValue())) {
                        arrayList2.add(obj4);
                    }
                } else if (!jk1.k.a()) {
                    arrayList2.add(obj4);
                }
            }
            ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
            for (JK0 jk2 : arrayList2) {
                arrayList3.add(new C5911ly1(jk2, AbstractC6915ph3.b(jk2, c5625ku, jCurrentTimeMillis, lk0)));
            }
            objQ10 = AbstractC6552oM.k0(arrayList3, new C0002Aa(new C0002Aa(new EL0(0, jCurrentTimeMillis), 12), 13));
            c7639sQ.l0(objQ10);
        }
        List list4 = (List) objQ10;
        c7639sQ.r(false);
        Ki3 ki3 = AbstractC8255ui.a;
        float f = AbstractC7156qc1.b;
        C7184qi c7184qiG = AbstractC8255ui.g(f);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        C1309Mp c1309Mp = C8289uq0.X;
        C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(c7184qiG, c1309Mp, c7639sQ, 6);
        int i3 = c7639sQ.P;
        AB1 ab1N2 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z5 = c7639sQ.a instanceof InterfaceC5041ii;
        if (!z5) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp2 = C4962iQ.f;
        Ve3.g(c7639sQ, mp2, c3118bX1B2);
        MP mp3 = C4962iQ.e;
        Ve3.g(c7639sQ, mp3, ab1N2);
        MP mp4 = C4962iQ.g;
        if (!c7639sQ.O) {
            z = z5;
            if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
            }
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
            String strI = AbstractC5952m63.i(R.string.toolsui_leads_add, c7639sQ);
            c7639sQ.b0(1131785224);
            objQ = c7639sQ.Q();
            if (objQ == c6536oI2) {
                objQ = new C1151Lb0(interfaceC6123mk6, 20);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            z2 = z;
            c2801aL1 = c2801aL0;
            AbstractC3248c11.a(strI, (InterfaceC0035Ai0) objQ, null, null, false, 0L, c7639sQ, 48, 60);
            AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_leads_export, c7639sQ), new E0(context2, 27), null, null, !list3.isEmpty(), 0L, c7639sQ, 0, 44);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
            InterfaceC3170bi1 interfaceC3170bi1B = AbstractC9058xh3.b(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f), c1309Mp, c7639sQ, 6);
            i2 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            if (z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp2, c3118bX1B);
            Ve3.g(c7639sQ, mp3, ab1N);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
            if (((NK0) interfaceC6123mk4.getValue()) == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            c7639sQ.b0(1131800328);
            objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI2) {
                interfaceC6123mk1 = interfaceC6123mk4;
                objQ2 = new C1151Lb0(interfaceC6123mk1, 21);
                c7639sQ.l0(objQ2);
            } else {
                interfaceC6123mk1 = interfaceC6123mk4;
            }
            c7639sQ.r(false);
            interfaceC6123mk2 = interfaceC6123mk1;
            IH.d(z3, (InterfaceC0035Ai0) objQ2, ZF2.m(293338669, c7639sQ, new C9216yI0(1, list3)), null, false, null, null, null, null, null, null, null, c7639sQ, 432, 0, 4088);
            c7639sQ.b0(1131806353);
            C5954m70 c5954m70 = NK0.Y;
            c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
            while (c2974b0K.hasNext()) {
                nk0 = (NK0) c2974b0K.next();
                if (((NK0) interfaceC6123mk2.getValue()) == nk0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c7639sQ.b0(231726820);
                zG = c7639sQ.g(nk0);
                objQ5 = c7639sQ.Q();
                if (!zG || objQ5 == c6536oI2) {
                    interfaceC6123mk3 = interfaceC6123mk2;
                    objQ5 = new C1458Oa0(14, nk0, interfaceC6123mk3);
                    c7639sQ.l0(objQ5);
                } else {
                    interfaceC6123mk3 = interfaceC6123mk2;
                }
                c7639sQ.r(false);
                IH.d(z4, (InterfaceC0035Ai0) objQ5, ZF2.m(53207640, c7639sQ, new S8(19, nk0, list3)), null, false, null, null, null, null, null, null, null, c7639sQ, 384, 0, 4088);
                interfaceC6123mk2 = interfaceC6123mk3;
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
            if (list4.isEmpty()) {
                c7639sQ.b0(-1161046206);
                A03.d(AbstractC5952m63.i(R.string.toolsui_leads_empty, c7639sQ), null, null, c7639sQ, 0);
                c7639sQ.r(false);
                nm2 = nm;
                obj2 = null;
            } else {
                c7639sQ.b0(-1160912069);
                InterfaceC3170bi1 interfaceC3170bi1A = nm.a(c2527Yh1, true);
                Ki3 ki4 = AbstractC8255ui.a;
                nm2 = nm;
                obj2 = null;
                Zg3.a(interfaceC3170bi1A, null, null, false, AbstractC8255ui.g(AbstractC7156qc1.b), null, null, false, new C5283jd(list4, interfaceC6123mk5, jCurrentTimeMillis, 3), c7639sQ, 24576, 238);
                c7639sQ.r(false);
            }
            c7639sQ.b0(-591578633);
            if (((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
                c7639sQ.b0(-591576950);
                objQ4 = c7639sQ.Q();
                if (objQ4 == c6536oI2) {
                    objQ4 = new C1151Lb0(interfaceC6123mk6, 22);
                    c7639sQ.l0(objQ4);
                }
                c7639sQ.r(false);
                context = context2;
                c6536oI = c6536oI2;
                C7639sQ c7639sQ4 = c7639sQ;
                a((InterfaceC0035Ai0) objQ4, new Q2((C3639dU) wu, interfaceC6123mk6, c2801aL1, c5625ku, context, 8), c7639sQ4, 6);
                c7639sQ2 = c7639sQ4;
            } else {
                context = context2;
                c6536oI = c6536oI2;
                c7639sQ2 = c7639sQ;
            }
            c7639sQ2.r(false);
            l = (Long) interfaceC6123mk5.getValue();
            if (l == null) {
                jLongValue = l.longValue();
                it = ((List) interfaceC6123mk1F.getValue()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj3 = null;
                        break;
                    }
                    next = it.next();
                    if (((JK0) next).a == jLongValue) {
                        obj3 = next;
                        break;
                    }
                }
                jk0 = (JK0) obj3;
                c7639sQ2.b0(-591566704);
                if (jk0 == null) {
                    interfaceC6123mk5.setValue(null);
                    c7639sQ3 = c7639sQ2;
                } else {
                    MK0 mk0B = AbstractC6915ph3.b(jk0, c5625ku, jCurrentTimeMillis, lk0);
                    c7639sQ2.b0(1131895270);
                    objQ3 = c7639sQ.Q();
                    if (objQ3 == c6536oI) {
                        objQ3 = new C1151Lb0(interfaceC6123mk5, 23);
                        c7639sQ2.l0(objQ3);
                    }
                    c7639sQ2.r(false);
                    C3639dU c3639dU = (C3639dU) wu;
                    c7639sQ3 = c7639sQ2;
                    b(jk0, mk0B, (InterfaceC0035Ai0) objQ3, new C7081qK0(c3639dU, c2801aL1, context, 1), new DL0(0, jLongValue, c3639dU, interfaceC6123mk5, c2801aL1, context), c7639sQ, 456);
                }
                c7639sQ3.r(false);
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C8692wL0(nm2, c5625ku, i, 1);
            }
        }
        z = z5;
        AbstractC6494o8.n(i3, c7639sQ, i3, mp4);
        mp = C4962iQ.d;
        Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
        String strI2 = AbstractC5952m63.i(R.string.toolsui_leads_add, c7639sQ);
        c7639sQ.b0(1131785224);
        objQ = c7639sQ.Q();
        if (objQ == c6536oI2) {
            objQ = new C1151Lb0(interfaceC6123mk6, 20);
            c7639sQ.l0(objQ);
        }
        c7639sQ.r(false);
        z2 = z;
        c2801aL1 = c2801aL0;
        AbstractC3248c11.a(strI2, (InterfaceC0035Ai0) objQ, null, null, false, 0L, c7639sQ, 48, 60);
        AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_leads_export, c7639sQ), new E0(context2, 27), null, null, !list3.isEmpty(), 0L, c7639sQ, 0, 44);
        c7639sQ.r(true);
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
        InterfaceC3170bi1 interfaceC3170bi1B2 = AbstractC9058xh3.b(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f), c1309Mp, c7639sQ, 6);
        i2 = c7639sQ.P;
        ab1N = c7639sQ.n();
        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
        if (z2) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp2, c3118bX1B);
        Ve3.g(c7639sQ, mp3, ab1N);
        if (c7639sQ.O) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
        } else {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
        }
        Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
        if (((NK0) interfaceC6123mk4.getValue()) == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        c7639sQ.b0(1131800328);
        objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI2) {
            interfaceC6123mk1 = interfaceC6123mk4;
            objQ2 = new C1151Lb0(interfaceC6123mk1, 21);
            c7639sQ.l0(objQ2);
        } else {
            interfaceC6123mk1 = interfaceC6123mk4;
        }
        c7639sQ.r(false);
        interfaceC6123mk2 = interfaceC6123mk1;
        IH.d(z3, (InterfaceC0035Ai0) objQ2, ZF2.m(293338669, c7639sQ, new C9216yI0(1, list3)), null, false, null, null, null, null, null, null, null, c7639sQ, 432, 0, 4088);
        c7639sQ.b0(1131806353);
        C5954m70 c5954m71 = NK0.Y;
        c2974b0K = AbstractC0707Gu0.k(c5954m71, c5954m71);
        while (c2974b0K.hasNext()) {
            nk0 = (NK0) c2974b0K.next();
            if (((NK0) interfaceC6123mk2.getValue()) == nk0) {
                z4 = true;
            } else {
                z4 = false;
            }
            c7639sQ.b0(231726820);
            zG = c7639sQ.g(nk0);
            objQ5 = c7639sQ.Q();
            if (zG) {
                interfaceC6123mk3 = interfaceC6123mk2;
                objQ5 = new C1458Oa0(14, nk0, interfaceC6123mk3);
                c7639sQ.l0(objQ5);
            } else {
                interfaceC6123mk3 = interfaceC6123mk2;
                objQ5 = new C1458Oa0(14, nk0, interfaceC6123mk3);
                c7639sQ.l0(objQ5);
            }
            c7639sQ.r(false);
            IH.d(z4, (InterfaceC0035Ai0) objQ5, ZF2.m(53207640, c7639sQ, new S8(19, nk0, list3)), null, false, null, null, null, null, null, null, null, c7639sQ, 384, 0, 4088);
            interfaceC6123mk2 = interfaceC6123mk3;
        }
        c7639sQ.r(false);
        c7639sQ.r(true);
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
        if (list4.isEmpty()) {
            c7639sQ.b0(-1161046206);
            A03.d(AbstractC5952m63.i(R.string.toolsui_leads_empty, c7639sQ), null, null, c7639sQ, 0);
            c7639sQ.r(false);
            nm2 = nm;
            obj2 = null;
        } else {
            c7639sQ.b0(-1160912069);
            InterfaceC3170bi1 interfaceC3170bi1A2 = nm.a(c2527Yh1, true);
            Ki3 ki5 = AbstractC8255ui.a;
            nm2 = nm;
            obj2 = null;
            Zg3.a(interfaceC3170bi1A2, null, null, false, AbstractC8255ui.g(AbstractC7156qc1.b), null, null, false, new C5283jd(list4, interfaceC6123mk5, jCurrentTimeMillis, 3), c7639sQ, 24576, 238);
            c7639sQ.r(false);
        }
        c7639sQ.b0(-591578633);
        if (((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
            c7639sQ.b0(-591576950);
            objQ4 = c7639sQ.Q();
            if (objQ4 == c6536oI2) {
                objQ4 = new C1151Lb0(interfaceC6123mk6, 22);
                c7639sQ.l0(objQ4);
            }
            c7639sQ.r(false);
            context = context2;
            c6536oI = c6536oI2;
            C7639sQ c7639sQ5 = c7639sQ;
            a((InterfaceC0035Ai0) objQ4, new Q2((C3639dU) wu, interfaceC6123mk6, c2801aL1, c5625ku, context, 8), c7639sQ5, 6);
            c7639sQ2 = c7639sQ5;
        } else {
            context = context2;
            c6536oI = c6536oI2;
            c7639sQ2 = c7639sQ;
        }
        c7639sQ2.r(false);
        l = (Long) interfaceC6123mk5.getValue();
        if (l == null) {
            jLongValue = l.longValue();
            it = ((List) interfaceC6123mk1F.getValue()).iterator();
            while (true) {
                if (it.hasNext()) {
                    obj3 = null;
                    break;
                }
                next = it.next();
                if (((JK0) next).a == jLongValue) {
                    obj3 = next;
                    break;
                }
            }
            jk0 = (JK0) obj3;
            c7639sQ2.b0(-591566704);
            if (jk0 == null) {
                interfaceC6123mk5.setValue(null);
                c7639sQ3 = c7639sQ2;
            } else {
                MK0 mk0B2 = AbstractC6915ph3.b(jk0, c5625ku, jCurrentTimeMillis, lk0);
                c7639sQ2.b0(1131895270);
                objQ3 = c7639sQ.Q();
                if (objQ3 == c6536oI) {
                    objQ3 = new C1151Lb0(interfaceC6123mk5, 23);
                    c7639sQ2.l0(objQ3);
                }
                c7639sQ2.r(false);
                C3639dU c3639dU2 = (C3639dU) wu;
                c7639sQ3 = c7639sQ2;
                b(jk0, mk0B2, (InterfaceC0035Ai0) objQ3, new C7081qK0(c3639dU2, c2801aL1, context, 1), new DL0(0, jLongValue, c3639dU2, interfaceC6123mk5, c2801aL1, context), c7639sQ, 456);
            }
            c7639sQ3.r(false);
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8692wL0(nm2, c5625ku, i, 1);
        }
    }

    public static final void d(String str, String str2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1883917680);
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
                    bo1V.d = new C7352rL0(i, 0, str, str2);
                    return;
                }
                return;
            }
            String upperCase = str.toUpperCase(Locale.ROOT);
            ZA2 za2P = C6536oI.P();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(upperCase, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, (i3 >> 3) & 14, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, AbstractC7156qc1.b));
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C7352rL0(i, 1, str, str2);
        }
    }

    public static final void e(C7081qK0 c7081qK0, long j, JK0 jk0, NK0 nk0) {
        long j2 = nk0 == NK0.S ? j : jk0.o;
        long j3 = nk0.a() ? 0L : jk0.p;
        StringBuilder sbB = AbstractC2868ab2.b("Stage: ", jk0.k.P, " -> ");
        sbB.append(nk0.P);
        c7081qK0.k(JK0.a(jk0, 0L, 0L, null, null, null, null, null, null, null, null, nk0, AbstractC6552oM.d0(new KK0(j, sbB.toString()), jk0.l), 0L, 0L, j2, j3, 0, 78847));
    }

    public static final int f(NK0 nk0) {
        int iOrdinal = nk0.ordinal();
        if (iOrdinal == 0) {
            return R.string.toolsui_leads_stage_new;
        }
        if (iOrdinal == 1) {
            return R.string.toolsui_leads_stage_contacted;
        }
        if (iOrdinal == 2) {
            return R.string.toolsui_leads_stage_qualified;
        }
        if (iOrdinal == 3) {
            return R.string.toolsui_leads_stage_proposal;
        }
        if (iOrdinal == 4) {
            return R.string.toolsui_leads_stage_won;
        }
        if (iOrdinal == 5) {
            return R.string.toolsui_leads_stage_lost;
        }
        throw new C6288nN();
    }
}
