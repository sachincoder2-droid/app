package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: rp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7482rp1 {
    public static final List a = AbstractC6820pM.i(new C5911ly1("is hafte", Integer.valueOf(R.string.toolsui_num_this_week)), new C5911ly1("pichhle hafte", Integer.valueOf(R.string.toolsui_num_last_week)), new C5911ly1("is mahine", Integer.valueOf(R.string.toolsui_num_this_month)), new C5911ly1("pichhle mahine", Integer.valueOf(R.string.toolsui_num_last_month)));

    public static final void a(String str, InterfaceC0035Ai0 interfaceC0035Ai0, C3261c4 c3261c4, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-545991842);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c3261c4) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C5954m70 c5954m70 = EnumC8408vH0.b0;
            c7639sQ.b0(-1274375366);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            H53 h53 = H53.Y;
            Object obj2 = objQ;
            if (objQ == obj) {
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(c5954m70, 10));
                C2974b0 c2974b0 = new C2974b0(c5954m70, 0);
                while (c2974b0.hasNext()) {
                    arrayList.add(T03.h("", h53));
                }
                c7639sQ.l0(arrayList);
                obj2 = arrayList;
            }
            List list = (List) obj2;
            Object objI = AbstractC9355yo2.i(-1274373238, c7639sQ, false);
            if (objI == obj) {
                objI = T03.h("", h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-1274371638, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = T03.h("", h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
            c7639sQ.r(false);
            Q93.a(interfaceC0035Ai0, ZF2.m(1773958054, c7639sQ, new QZ(c5954m70, list, interfaceC6123mk2, c3261c4, interfaceC6123mk1, 5)), null, ZF2.m(1339452456, c7639sQ, new C5933m3(21, interfaceC0035Ai0)), null, ZF2.m(904946858, c7639sQ, new C2237Vn(str, 8)), ZF2.m(-1459789589, c7639sQ, new Z6(c5954m70, interfaceC6123mk2, interfaceC6123mk1, list, 14)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i3 >> 3) & 14) | 1772592, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01((Object) str, interfaceC0035Ai0, (InterfaceC0347Di0) c3261c4, i, 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x053b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0593 A[LOOP:1: B:112:0x058d->B:114:0x0593, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:119:0x061b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0626  */
    /* JADX WARN: Code duplicated, block: B:124:0x0648  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    public static final void b(NM nm, C5625ku c5625ku, C7639sQ c7639sQ, int i) {
        Object obj;
        Object obj2;
        C2527Yh1 c2527Yh1;
        boolean z;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        List list;
        EH0 eh0;
        BO1 bo1V;
        Object objQ;
        InterfaceC6123mk1 interfaceC6123mk1;
        Object obj7;
        int i2;
        int i3 = 6;
        c7639sQ.d0(1711181641);
        c7639sQ.b0(-553109112);
        if (c5625ku == null) {
            A03.d(AbstractC5952m63.i(R.string.toolsui_mkt_add_business_first, c7639sQ), null, null, c7639sQ, 0);
            c7639sQ.r(false);
            BO1 bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new C8692wL0(nm, c5625ku, i, i3);
                return;
            }
            return;
        }
        c7639sQ.r(false);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        Object objQ2 = c7639sQ.Q();
        Object obj8 = C6300nQ.a;
        Object objJ = objQ2;
        if (objQ2 == obj8) {
            objJ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objJ).O;
        c7639sQ.b0(-553102905);
        Object objQ3 = c7639sQ.Q();
        Object obj9 = objQ3;
        if (objQ3 == obj8) {
            Object objD = EH0.i.d(context);
            c7639sQ.l0(objD);
            obj9 = objD;
        }
        EH0 eh1 = (EH0) obj9;
        c7639sQ.r(false);
        A03.e(c7639sQ, new C6679op1(eh1, null), UG2.a);
        InterfaceC6123mk1 interfaceC6123mk1F = I2.f(eh1.f, c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(eh1.h, c7639sQ);
        long jCurrentTimeMillis = System.currentTimeMillis();
        c7639sQ.b0(-553094387);
        Object objQ4 = c7639sQ.Q();
        H53 h53 = H53.Y;
        Object obj10 = objQ4;
        if (objQ4 == obj8) {
            Object objH = T03.h("is mahine", h53);
            c7639sQ.l0(objH);
            obj10 = objH;
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj10;
        Object objI = AbstractC9355yo2.i(-553092505, c7639sQ, false);
        Object obj11 = objI;
        if (objI == obj8) {
            Object objH2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objH2);
            obj11 = objH2;
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj11;
        Object objI2 = AbstractC9355yo2.i(-553090777, c7639sQ, false);
        if (objI2 == obj8) {
            Object objH3 = T03.h(Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("weekly_summary", false)), h53);
            c7639sQ.l0(objH3);
            obj = objH3;
        } else {
            obj = objI2;
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj;
        Object objI3 = AbstractC9355yo2.i(-553088063, c7639sQ, false);
        Object obj12 = objI3;
        if (objI3 == obj8) {
            Object objH4 = T03.h(BX0.d(context), h53);
            c7639sQ.l0(objH4);
            obj12 = objH4;
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) obj12;
        c7639sQ.r(false);
        Object obj13 = (List) interfaceC6123mk1F.getValue();
        c7639sQ.b0(-553085589);
        boolean zG = c7639sQ.g(obj13);
        InterfaceC6123mk1 interfaceC6123mk6 = interfaceC6123mk3;
        long j = c5625ku.a;
        boolean zF = zG | c7639sQ.f(j);
        Object objQ5 = c7639sQ.Q();
        Object obj14 = objQ5;
        if (zF || objQ5 == obj8) {
            List list2 = (List) interfaceC6123mk1F.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Iterator it2 = it;
                if (((C6801pH0) next).b == j) {
                    arrayList.add(next);
                }
                it = it2;
            }
            c7639sQ.l0(arrayList);
            obj14 = arrayList;
        }
        List list3 = (List) obj14;
        c7639sQ.r(false);
        Object obj15 = (String) interfaceC6123mk2.getValue();
        c7639sQ.b0(-553082786);
        boolean zG2 = c7639sQ.g(obj15);
        Object objQ6 = c7639sQ.Q();
        Object obj16 = objQ6;
        if (zG2 || objQ6 == obj8) {
            List list4 = C6533oH0.a;
            Object objC = C6533oH0.c(jCurrentTimeMillis, (String) interfaceC6123mk2.getValue());
            c7639sQ.l0(objC);
            obj16 = objC;
        }
        C5911ly1 c5911ly1 = (C5911ly1) obj16;
        c7639sQ.r(false);
        if (c5911ly1 == null) {
            BO1 bo1V3 = c7639sQ.v();
            if (bo1V3 != null) {
                bo1V3.d = new C8692wL0(nm, c5625ku, i, 7);
                return;
            }
            return;
        }
        c7639sQ.b0(-553080054);
        boolean zG3 = c7639sQ.g(c5911ly1);
        Object objQ7 = c7639sQ.Q();
        Object obj17 = c5911ly1.P;
        Object obj18 = c5911ly1.O;
        Object obj19 = objQ7;
        if (zG3 || objQ7 == obj8) {
            List list5 = C6533oH0.a;
            Object objD2 = C6533oH0.d(((Number) obj18).longValue(), ((Number) obj17).longValue());
            c7639sQ.l0(objD2);
            obj19 = objD2;
        }
        C5911ly1 c5911ly2 = (C5911ly1) obj19;
        c7639sQ.r(false);
        c7639sQ.b0(-553077228);
        boolean zG4 = c7639sQ.g(list3) | c7639sQ.g(c5911ly1);
        Object objQ8 = c7639sQ.Q();
        if (zG4 || objQ8 == obj8) {
            Object objI4 = C8140uH0.i(list3, ((Number) obj18).longValue(), ((Number) obj17).longValue());
            c7639sQ.l0(objI4);
            obj2 = objI4;
        } else {
            obj2 = objQ8;
        }
        C7604sH0 c7604sH0 = (C7604sH0) obj2;
        c7639sQ.r(false);
        c7639sQ.b0(-553074060);
        boolean zG5 = c7639sQ.g(list3) | c7639sQ.g(c5911ly1);
        Object objQ9 = c7639sQ.Q();
        Object obj20 = objQ9;
        if (zG5 || objQ9 == obj8) {
            Object objI5 = C8140uH0.i(list3, ((Number) c5911ly2.O).longValue(), ((Number) c5911ly2.P).longValue());
            c7639sQ.l0(objI5);
            obj20 = objI5;
        }
        C7604sH0 c7604sH1 = (C7604sH0) obj20;
        c7639sQ.r(false);
        Object obj21 = (AX0) interfaceC6123mk5.getValue();
        c7639sQ.b0(-553068399);
        boolean zG6 = c7639sQ.g(obj21) | c7639sQ.g(c7604sH0) | c7639sQ.g(c7604sH1);
        Object objQ10 = c7639sQ.Q();
        Object obj22 = objQ10;
        if (zG6 || objQ10 == obj8) {
            Object objA = C8140uH0.a(c7604sH0, c7604sH1, BX0.a(context));
            c7639sQ.l0(objA);
            obj22 = objA;
        }
        List list6 = (List) obj22;
        c7639sQ.r(false);
        String strI = AbstractC5952m63.i(R.string.toolsui_num_no_data, c7639sQ);
        EH0 eh2 = eh1;
        Object obj23 = obj8;
        AbstractC2904ai3.a(AbstractC5952m63.j(R.string.toolsui_num_callout, new Object[]{strI}, c7639sQ), null, EnumC4567gx.O, c7639sQ, 384, 2);
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, AbstractC7156qc1.d));
        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC9058xh3.b(c2527Yh2, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
        Ki3 ki3 = AbstractC8255ui.a;
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC7156qc1.b), C8289uq0.X, c7639sQ, 6);
        int i4 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
        InterfaceC5228jQ.g.getClass();
        InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
        InterfaceC6123mk1 interfaceC6123mk7 = interfaceC6123mk5;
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
        c7639sQ.b0(-1892428441);
        for (C5911ly1 c5911ly3 : a) {
            String str = (String) c5911ly3.O;
            int iIntValue = ((Number) c5911ly3.P).intValue();
            boolean zB = AbstractC2894ag3.b((String) interfaceC6123mk2.getValue(), str);
            c7639sQ.b0(-297018282);
            boolean zG7 = c7639sQ.g(str);
            Object objQ11 = c7639sQ.Q();
            if (zG7 || objQ11 == obj23) {
                i2 = 1;
                objQ11 = new C0527Fb0(str, interfaceC6123mk2, i2);
                c7639sQ.l0(objQ11);
            } else {
                i2 = 1;
            }
            c7639sQ.r(false);
            IH.d(zB, (InterfaceC0035Ai0) objQ11, ZF2.m(1076537911, c7639sQ, new C6233n91(iIntValue, 5)), null, false, null, null, null, null, null, null, null, c7639sQ, 384, 0, 4088);
            interfaceC6123mk7 = interfaceC6123mk7;
            interfaceC6123mk2 = interfaceC6123mk2;
            obj23 = obj23;
            interfaceC6123mk6 = interfaceC6123mk6;
            list6 = list6;
        }
        InterfaceC6123mk1 interfaceC6123mk8 = interfaceC6123mk2;
        Object obj24 = obj23;
        List list7 = list6;
        InterfaceC6123mk1 interfaceC6123mk9 = interfaceC6123mk7;
        InterfaceC6123mk1 interfaceC6123mk10 = interfaceC6123mk6;
        c7639sQ.r(false);
        int i5 = 1;
        c7639sQ.r(true);
        AbstractC4743hb3.b(AbstractC9355yo2.f(c2527Yh2, AbstractC7156qc1.c, c7639sQ, c2527Yh2, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(-1621545223, c7639sQ, new C7798t1(c5911ly1, c7604sH0, strI, c5625ku, c7604sH1, interfaceC6123mk1F2, interfaceC6123mk10, context, interfaceC6123mk8)), c7639sQ, 12582918, 126);
        c7639sQ.b0(-552945204);
        if (!list7.isEmpty()) {
            c2527Yh1 = c2527Yh2;
            z = false;
            AbstractC4743hb3.b(AbstractC9355yo2.f(c2527Yh1, AbstractC7156qc1.d, c7639sQ, c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(1805040715, c7639sQ, new C6947pp1(false ? 1 : 0, list7)), c7639sQ, 12582918, 126);
        } else {
            c2527Yh1 = c2527Yh2;
            z = false;
        }
        c7639sQ.r(z);
        float f = AbstractC7156qc1.d;
        AbstractC4743hb3.b(AbstractC9355yo2.f(c2527Yh1, f, c7639sQ, c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(-1378777232, c7639sQ, new M4(7, interfaceC6123mk4, context)), c7639sQ, 12582918, 126);
        int i6 = 8;
        AbstractC4743hb3.b(AbstractC9355yo2.f(c2527Yh1, f, c7639sQ, c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(-1319556495, c7639sQ, new M4(i6, interfaceC6123mk9, context)), c7639sQ, 12582918, 126);
        c7639sQ.b0(-552864564);
        boolean zG8 = c7639sQ.g(list3) | c7639sQ.g(c5911ly1);
        Object objQ12 = c7639sQ.Q();
        if (!zG8) {
            obj3 = obj24;
            if (objQ12 != obj3) {
                obj4 = obj3;
                obj6 = objQ12;
            }
            list = (List) obj6;
            c7639sQ.r(z);
            c7639sQ.b0(-552858936);
            if (!list.isEmpty()) {
                String strD = PU1.d(c2527Yh1, AbstractC7156qc1.d, c7639sQ, R.string.toolsui_num_entries, c7639sQ);
                ZA2 za2P = C6536oI.P();
                C4506gi.a.a();
                DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.b));
                for (C6801pH0 c6801pH0 : AbstractC6552oM.l0(list, 40)) {
                    c7639sQ.Z(-1892225156, Long.valueOf(c6801pH0.a));
                    EH0 eh3 = eh2;
                    AbstractC4743hb3.b(a.q(d.d(c2527Yh1, 1.0f), 0.0f, 0.0f, 0.0f, AbstractC7156qc1.b, 7), null, null, 0L, null, 0.0f, null, ZF2.m(666117606, c7639sQ, new C0858Ig(c6801pH0, (C3639dU) wu, eh3, 17)), c7639sQ, 12582918, 126);
                    c7639sQ.r(z);
                    eh2 = eh3;
                }
            }
            eh0 = eh2;
            c7639sQ.r(z);
            if (((Boolean) interfaceC6123mk10.getValue()).booleanValue()) {
                List list8 = C6533oH0.a;
                String strA = C6533oH0.a(((Number) obj18).longValue(), ((Number) obj17).longValue());
                c7639sQ.b0(-552814569);
                objQ = c7639sQ.Q();
                if (objQ == obj4) {
                    interfaceC6123mk1 = interfaceC6123mk10;
                    Object o91 = new O91(interfaceC6123mk1, i6);
                    c7639sQ.l0(o91);
                    obj7 = o91;
                } else {
                    interfaceC6123mk1 = interfaceC6123mk10;
                    obj7 = objQ;
                }
                c7639sQ.r(z);
                a(strA, (InterfaceC0035Ai0) obj7, new C3261c4((C3639dU) wu, interfaceC6123mk1, eh0, c5625ku, c5911ly1), c7639sQ, 48);
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C8692wL0(nm, c5625ku, i, 5);
            }
        }
        obj3 = obj24;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj25 : list3) {
            C6801pH0 c6801pH1 = (C6801pH0) obj25;
            if (c6801pH1.f >= ((Number) obj18).longValue()) {
                obj5 = obj3;
                if (c6801pH1.g <= ((Number) obj17).longValue()) {
                    arrayList2.add(obj25);
                }
            } else {
                obj5 = obj3;
            }
            obj3 = obj5;
        }
        obj4 = obj3;
        Object objK0 = AbstractC6552oM.k0(arrayList2, new C9086xo1(i5));
        c7639sQ.l0(objK0);
        obj6 = objK0;
        list = (List) obj6;
        c7639sQ.r(z);
        c7639sQ.b0(-552858936);
        if (!list.isEmpty()) {
            String strD2 = PU1.d(c2527Yh1, AbstractC7156qc1.d, c7639sQ, R.string.toolsui_num_entries, c7639sQ);
            ZA2 za2P2 = C6536oI.P();
            C4506gi.a.a();
            DA2.b(strD2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P2, c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.b));
            while (r0.hasNext()) {
                c7639sQ.Z(-1892225156, Long.valueOf(c6801pH0.a));
                EH0 eh4 = eh2;
                AbstractC4743hb3.b(a.q(d.d(c2527Yh1, 1.0f), 0.0f, 0.0f, 0.0f, AbstractC7156qc1.b, 7), null, null, 0L, null, 0.0f, null, ZF2.m(666117606, c7639sQ, new C0858Ig(c6801pH0, (C3639dU) wu, eh4, 17)), c7639sQ, 12582918, 126);
                c7639sQ.r(z);
                eh2 = eh4;
            }
        }
        eh0 = eh2;
        c7639sQ.r(z);
        if (((Boolean) interfaceC6123mk10.getValue()).booleanValue()) {
            List list9 = C6533oH0.a;
            String strA2 = C6533oH0.a(((Number) obj18).longValue(), ((Number) obj17).longValue());
            c7639sQ.b0(-552814569);
            objQ = c7639sQ.Q();
            if (objQ == obj4) {
                interfaceC6123mk1 = interfaceC6123mk10;
                Object o92 = new O91(interfaceC6123mk1, i6);
                c7639sQ.l0(o92);
                obj7 = o92;
            } else {
                interfaceC6123mk1 = interfaceC6123mk10;
                obj7 = objQ;
            }
            c7639sQ.r(z);
            a(strA2, (InterfaceC0035Ai0) obj7, new C3261c4((C3639dU) wu, interfaceC6123mk1, eh0, c5625ku, c5911ly1), c7639sQ, 48);
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8692wL0(nm, c5625ku, i, 5);
        }
    }

    public static final void c(String str, String str2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1779961651);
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
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(d.d(C2527Yh1.b, 1.0f), 0.0f, AbstractC7156qc1.a, 1);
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
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long j = C4506gi.c().q;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(str, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, i3 & 14, 0, 65528);
            ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, (i3 >> 3) & 14, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7352rL0(i, 5, str, str2);
        }
    }

    public static final void d(String str, String str2, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1436222273);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(d.d(C2527Yh1.b, 1.0f), 0.0f, AbstractC7156qc1.a, 1);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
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
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long j = C4506gi.c().q;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(str, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, i3 & 14, 0, 65528);
            c7639sQ.b0(-1452043772);
            int i5 = i3 & 896;
            boolean z = i5 == 256;
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (z || objQ == c6536oI) {
                objQ = new C4863i3(15, interfaceC0139Bi0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC6905pf3.c((InterfaceC0035Ai0) objQ, null, false, null, null, null, null, null, null, AbstractC3084bP.c, c7639sQ, 805306368, 510);
            ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, (i3 >> 3) & 14, 0, 65530);
            c7639sQ.b0(-1452037629);
            boolean z2 = i5 == 256;
            Object objQ2 = c7639sQ.Q();
            if (z2 || objQ2 == c6536oI) {
                objQ2 = new C4863i3(16, interfaceC0139Bi0);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            AbstractC6905pf3.c((InterfaceC0035Ai0) objQ2, null, false, null, null, null, null, null, null, AbstractC3084bP.d, c7639sQ, 805306368, 510);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(str, str2, interfaceC0139Bi0, i, 9);
        }
    }

    public static final int e(EnumC8408vH0 enumC8408vH0) {
        switch (enumC8408vH0.ordinal()) {
            case 0:
                return R.string.toolsui_num_m_reach;
            case 1:
                return R.string.toolsui_num_m_impressions;
            case 2:
                return R.string.toolsui_num_m_engagement;
            case 3:
                return R.string.toolsui_num_m_sessions;
            case 4:
                return R.string.toolsui_num_m_leads;
            case 5:
                return R.string.toolsui_num_m_conversions;
            case 6:
                return R.string.toolsui_num_m_spend;
            case 7:
                return R.string.toolsui_num_m_revenue;
            default:
                throw new C6288nN();
        }
    }
}
