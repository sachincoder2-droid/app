package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Bz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0209Bz2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0313Cz2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0209Bz2(C0313Cz2 c0313Cz2, int i) {
        super(1);
        this.P = i;
        this.Q = c0313Cz2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        GA2 ga2;
        switch (this.P) {
            case 0:
                List list = (List) obj;
                C0313Cz2 c0313Cz2 = this.Q;
                GA2 ga3 = c0313Cz2.R0().n;
                if (ga3 != null) {
                    FA2 fa2 = ga3.a;
                    C0950Jd c0950Jd = fa2.a;
                    ZA2 za2 = c0313Cz2.c0;
                    InterfaceC9499zM interfaceC9499zM = c0313Cz2.m0;
                    ga2 = new GA2(new FA2(c0950Jd, ZA2.f(za2, interfaceC9499zM != null ? interfaceC9499zM.a() : C8427vM.h, 0L, null, null, null, 0L, null, 0, 0L, 16777214), fa2.c, fa2.d, fa2.e, fa2.f, fa2.g, fa2.h, fa2.i, fa2.j), ga3.b, ga3.c);
                    list.add(ga2);
                } else {
                    ga2 = null;
                }
                return Boolean.valueOf(ga2 != null);
            case 1:
                C0950Jd c0950Jd2 = (C0950Jd) obj;
                C0313Cz2 c0313Cz3 = this.Q;
                C0105Az2 c0105Az2 = c0313Cz3.r0;
                if (c0105Az2 == null) {
                    C0105Az2 c0105Az3 = new C0105Az2(c0313Cz3.b0, c0950Jd2);
                    C8530vj1 c8530vj1 = new C8530vj1(c0950Jd2, c0313Cz3.c0, c0313Cz3.d0, c0313Cz3.f0, c0313Cz3.g0, c0313Cz3.h0, c0313Cz3.i0, c0313Cz3.j0);
                    c8530vj1.c(c0313Cz3.R0().k);
                    c0105Az3.d = c8530vj1;
                    c0313Cz3.r0 = c0105Az3;
                } else if (!AbstractC2894ag3.b(c0950Jd2, c0105Az2.b)) {
                    c0105Az2.b = c0950Jd2;
                    C8530vj1 c8530vj2 = c0105Az2.d;
                    if (c8530vj2 != null) {
                        ZA2 za3 = c0313Cz3.c0;
                        InterfaceC7175qg0 interfaceC7175qg0 = c0313Cz3.d0;
                        int i = c0313Cz3.f0;
                        boolean z = c0313Cz3.g0;
                        int i2 = c0313Cz3.h0;
                        int i3 = c0313Cz3.i0;
                        List list2 = c0313Cz3.j0;
                        c8530vj2.a = c0950Jd2;
                        c8530vj2.b = za3;
                        c8530vj2.c = interfaceC7175qg0;
                        c8530vj2.d = i;
                        c8530vj2.e = z;
                        c8530vj2.f = i2;
                        c8530vj2.g = i3;
                        c8530vj2.h = list2;
                        c8530vj2.l = null;
                        c8530vj2.n = null;
                        c8530vj2.p = -1;
                        c8530vj2.o = -1;
                        UG2 ug2 = UG2.a;
                    }
                }
                AbstractC6820pM.g(c0313Cz3);
                Ug3.d(c0313Cz3);
                B53.a(c0313Cz3);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C0313Cz2 c0313Cz4 = this.Q;
                C0105Az2 c0105Az4 = c0313Cz4.r0;
                if (c0105Az4 == null) {
                    return Boolean.FALSE;
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = c0313Cz4.n0;
                if (interfaceC0139Bi0 != null) {
                    interfaceC0139Bi0.k(c0105Az4);
                }
                C0105Az2 c0105Az5 = c0313Cz4.r0;
                if (c0105Az5 != null) {
                    c0105Az5.c = zBooleanValue;
                }
                AbstractC6820pM.g(c0313Cz4);
                Ug3.d(c0313Cz4);
                B53.a(c0313Cz4);
                return Boolean.TRUE;
        }
    }
}
