package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class XA2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ YA2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ XA2(YA2 ya2, int i) {
        super(1);
        this.P = i;
        this.Q = ya2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d9  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        GY gy;
        GA2 ga2;
        GA2 ga3;
        switch (this.P) {
            case 0:
                List list = (List) obj;
                YA2 ya2 = this.Q;
                C7251qy1 c7251qy1Q0 = ya2.Q0();
                ZA2 za2 = ya2.c0;
                InterfaceC9499zM interfaceC9499zM = ya2.i0;
                ZA2 za2F = ZA2.f(za2, interfaceC9499zM != null ? interfaceC9499zM.a() : C8427vM.h, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                EnumC8144uI0 enumC8144uI0 = c7251qy1Q0.o;
                if (enumC8144uI0 == null || (gy = c7251qy1Q0.i) == null) {
                    ga2 = null;
                } else {
                    C0950Jd c0950Jd = new C0950Jd(6, c7251qy1Q0.a, null);
                    if (c7251qy1Q0.j == null || c7251qy1Q0.n == null) {
                        ga2 = null;
                    } else {
                        long jB = C5772lS.b(c7251qy1Q0.p, 0, 0, 0, 0, 10);
                        Q50 q50 = Q50.O;
                        int i = c7251qy1Q0.f;
                        boolean z = c7251qy1Q0.e;
                        int i2 = c7251qy1Q0.d;
                        InterfaceC7175qg0 interfaceC7175qg0 = c7251qy1Q0.c;
                        ga2 = new GA2(new FA2(c0950Jd, za2F, q50, i, z, i2, gy, enumC8144uI0, interfaceC7175qg0, jB), new C7994tj1(new C8890x5(c0950Jd, za2F, q50, gy, interfaceC7175qg0), jB, c7251qy1Q0.f, Ma3.m(c7251qy1Q0.d, 2)), c7251qy1Q0.l);
                    }
                }
                if (ga2 != null) {
                    list.add(ga2);
                    ga3 = ga2;
                } else {
                    ga3 = null;
                }
                return Boolean.valueOf(ga3 != null);
            case 1:
                String str = ((C0950Jd) obj).O;
                YA2 ya3 = this.Q;
                WA2 wa2 = ya3.m0;
                if (wa2 == null) {
                    WA2 wa3 = new WA2(ya3.b0, str);
                    C7251qy1 c7251qy1 = new C7251qy1(str, ya3.c0, ya3.d0, ya3.e0, ya3.f0, ya3.g0, ya3.h0);
                    c7251qy1.c(ya3.Q0().i);
                    wa3.d = c7251qy1;
                    ya3.m0 = wa3;
                } else if (!AbstractC2894ag3.b(str, wa2.b)) {
                    wa2.b = str;
                    C7251qy1 c7251qy2 = wa2.d;
                    if (c7251qy2 != null) {
                        ZA2 za3 = ya3.c0;
                        InterfaceC7175qg0 interfaceC7175qg1 = ya3.d0;
                        int i3 = ya3.e0;
                        boolean z2 = ya3.f0;
                        int i4 = ya3.g0;
                        int i5 = ya3.h0;
                        c7251qy2.a = str;
                        c7251qy2.b = za3;
                        c7251qy2.c = interfaceC7175qg1;
                        c7251qy2.d = i3;
                        c7251qy2.e = z2;
                        c7251qy2.f = i4;
                        c7251qy2.g = i5;
                        c7251qy2.j = null;
                        c7251qy2.n = null;
                        c7251qy2.o = null;
                        c7251qy2.q = -1;
                        c7251qy2.r = -1;
                        c7251qy2.p = AbstractC5848li3.i(0, 0, 0, 0);
                        c7251qy2.l = Mf3.a(0, 0);
                        c7251qy2.k = false;
                        UG2 ug2 = UG2.a;
                    }
                }
                AbstractC6820pM.g(ya3);
                Ug3.d(ya3);
                B53.a(ya3);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                YA2 ya4 = this.Q;
                WA2 wa4 = ya4.m0;
                if (wa4 == null) {
                    return Boolean.FALSE;
                }
                wa4.c = zBooleanValue;
                AbstractC6820pM.g(ya4);
                Ug3.d(ya4);
                B53.a(ya4);
                return Boolean.TRUE;
        }
    }
}
