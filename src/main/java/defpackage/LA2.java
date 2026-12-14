package defpackage;

import androidx.compose.foundation.a;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class LA2 {
    public final C0950Jd a;
    public final C9126xy1 b = T03.h(null, H53.Y);
    public C0950Jd c;
    public final C2628Zg2 d;

    public LA2(C0950Jd c0950Jd) {
        C7192qj2 c7192qj2;
        this.a = c0950Jd;
        C0742Hd c0742Hd = new C0742Hd(c0950Jd);
        List listA = c0950Jd.a(c0950Jd.O.length());
        int size = listA.size();
        for (int i = 0; i < size; i++) {
            C0846Id c0846Id = (C0846Id) listA.get(i);
            MA2 ma2A = ((NN0) c0846Id.a).a();
            if (ma2A != null && (c7192qj2 = ma2A.a) != null) {
                c0742Hd.a(c7192qj2, c0846Id.b, c0846Id.c);
            }
        }
        this.c = c0742Hd.g();
        this.d = new C2628Zg2();
    }

    public final void a(int i, C7639sQ c7639sQ) {
        C1461Ob c1461ObK;
        char c;
        C7192qj2 c7192qj2;
        InterfaceC3170bi1 interfaceC3170bi1A;
        GA2 ga2;
        FA2 fa2;
        c7639sQ.d0(1154651354);
        int i2 = (i & 6) == 0 ? (c7639sQ.i(this) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Object obj = (C0426Ec) c7639sQ.l(CQ.p);
            C0950Jd c0950Jd = this.c;
            List listA = c0950Jd.a(c0950Jd.O.length());
            int size = listA.size();
            for (int i3 = 0; i3 < size; i3++) {
                C0846Id c0846Id = (C0846Id) listA.get(i3);
                C0950Jd c0950Jd2 = this.c;
                C9126xy1 c9126xy1 = this.b;
                GA2 ga3 = (GA2) c9126xy1.getValue();
                if (AbstractC2894ag3.b(c0950Jd2, (ga3 == null || (fa2 = ga3.a) == null) ? null : fa2.a) && (ga2 = (GA2) c9126xy1.getValue()) != null) {
                    int i4 = c0846Id.b;
                    int i5 = c0846Id.c;
                    c1461ObK = ga2.k(i4, i5);
                    int i6 = c0846Id.b;
                    C6298nP1 c6298nP1B = ga2.b(i6);
                    c1461ObK.m(R73.a(ga2.f(i6) == ga2.f(i5) ? Math.min(ga2.b(i5 - 1).a, c6298nP1B.a) : 0.0f, c6298nP1B.b) ^ (-9223372034707292160L));
                } else {
                    c1461ObK = null;
                }
                RF0 rf0 = c1461ObK != null ? new RF0(c1461ObK, 16) : null;
                InterfaceC3170bi1 interfaceC3170bi1 = C2527Yh1.b;
                if (rf0 != null && (interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1, rf0)) != null) {
                    interfaceC3170bi1 = interfaceC3170bi1A;
                }
                Object objQ = c7639sQ.Q();
                Object obj2 = C6300nQ.a;
                if (objQ == obj2) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                C1703Qj1 c1703Qj1 = (C1703Qj1) objQ;
                InterfaceC3170bi1 interfaceC3170bi1G = a.g(interfaceC3170bi1.k(new TA2(new HX(this, c0846Id.b, c0846Id.c))), c1703Qj1);
                InterfaceC8685wJ1.a.getClass();
                InterfaceC3170bi1 interfaceC3170bi1D = AbstractC8229uc3.d(interfaceC3170bi1G, X53.b);
                boolean zI = c7639sQ.i(this) | c7639sQ.g(c0846Id) | c7639sQ.i(obj);
                Object objQ2 = c7639sQ.Q();
                if (zI || objQ2 == obj2) {
                    objQ2 = new C0761Hh2(this, c0846Id, obj, 6);
                    c7639sQ.l0(objQ2);
                }
                AbstractC1837Rr.a(a.f(interfaceC3170bi1D, c1703Qj1, (InterfaceC0035Ai0) objQ2), c7639sQ, 0);
                NN0 nn0 = (NN0) c0846Id.a;
                MA2 ma2A = nn0.a();
                if (ma2A == null || (ma2A.a == null && ma2A.b == null && ma2A.c == null && ma2A.d == null)) {
                    c = 2;
                    c7639sQ.b0(1385942062);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(1384210340);
                    Object objQ3 = c7639sQ.Q();
                    if (objQ3 == obj2) {
                        objQ3 = new QN0();
                        c7639sQ.l0(objQ3);
                    }
                    QN0 qn0 = (QN0) objQ3;
                    Object objQ4 = c7639sQ.Q();
                    if (objQ4 == obj2) {
                        c7192qj2 = null;
                        objQ4 = new KA2(qn0, c1703Qj1, null);
                        c7639sQ.l0(objQ4);
                    } else {
                        c7192qj2 = null;
                    }
                    A03.e(c7639sQ, (InterfaceC0555Fi0) objQ4, c1703Qj1);
                    c = 2;
                    Boolean boolValueOf = Boolean.valueOf((qn0.a.h() & 2) != 0);
                    C8322uy1 c8322uy1 = qn0.a;
                    Boolean boolValueOf2 = Boolean.valueOf((c8322uy1.h() & 1) != 0);
                    Boolean boolValueOf3 = Boolean.valueOf((c8322uy1.h() & 4) != 0);
                    MA2 ma2A2 = nn0.a();
                    C7192qj2 c7192qj3 = ma2A2 != null ? ma2A2.a : c7192qj2;
                    MA2 ma2A3 = nn0.a();
                    C7192qj2 c7192qj4 = ma2A3 != null ? ma2A3.b : c7192qj2;
                    MA2 ma2A4 = nn0.a();
                    C7192qj2 c7192qj5 = ma2A4 != null ? ma2A4.c : c7192qj2;
                    MA2 ma2A5 = nn0.a();
                    Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, c7192qj3, c7192qj4, c7192qj5, ma2A5 != null ? ma2A5.d : c7192qj2};
                    boolean zI2 = c7639sQ.i(this) | c7639sQ.g(c0846Id);
                    Object objQ5 = c7639sQ.Q();
                    if (zI2 || objQ5 == obj2) {
                        objQ5 = new C0317Da2(this, c0846Id, qn0, 11);
                        c7639sQ.l0(objQ5);
                    }
                    b(objArr, (InterfaceC0139Bi0) objQ5, c7639sQ, (i2 << 6) & 896);
                    c7639sQ.r(false);
                }
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(this, i, 20);
        }
    }

    public final void b(Object[] objArr, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-2083052099);
        int i2 = (i & 48) == 0 ? (c7639sQ.i(interfaceC0139Bi0) ? 32 : 16) | i : i;
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(this) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        c7639sQ.Z(-416702999, Integer.valueOf(objArr.length));
        for (Object obj : objArr) {
            i2 |= c7639sQ.i(obj) ? 4 : 0;
        }
        c7639sQ.r(false);
        if ((i2 & 14) == 0) {
            i2 |= 2;
        }
        if ((i2 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C0724Gy1 c0724Gy1 = new C0724Gy1(2);
            ArrayList arrayList = c0724Gy1.O;
            arrayList.add(interfaceC0139Bi0);
            c0724Gy1.a(objArr);
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean zI = c7639sQ.i(this) | ((i2 & 112) == 32);
            Object objQ = c7639sQ.Q();
            if (zI || objQ == C6300nQ.a) {
                objQ = new C8284up(this, interfaceC0139Bi0, 1);
                c7639sQ.l0(objQ);
            }
            A03.c(array, (InterfaceC0139Bi0) objQ, c7639sQ);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01(this, objArr, interfaceC0139Bi0, i, 26);
        }
    }
}
