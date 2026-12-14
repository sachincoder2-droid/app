package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class II0 {
    public final InterfaceC3019b9 a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public InterfaceC3019b9 h;
    public final /* synthetic */ int j;
    public boolean b = true;
    public final HashMap i = new HashMap();

    public II0(InterfaceC3019b9 interfaceC3019b9, int i) {
        this.j = i;
        this.a = interfaceC3019b9;
    }

    public static final void a(II0 ii0, C4012es0 c4012es0, int i, AbstractC0472En1 abstractC0472En1) {
        ii0.getClass();
        float f = i;
        long jA = R73.a(f, f);
        while (true) {
            jA = ii0.b(abstractC0472En1, jA);
            abstractC0472En1 = abstractC0472En1.c0;
            if (abstractC0472En1.equals(ii0.a.m())) {
                break;
            } else if (ii0.c(abstractC0472En1).containsKey(c4012es0)) {
                float fD = ii0.d(abstractC0472En1, c4012es0);
                jA = R73.a(fD, fD);
            }
        }
        int iRound = Math.round(c4012es0 instanceof C4012es0 ? C1935Sp1.f(jA) : C1935Sp1.e(jA));
        HashMap map = ii0.i;
        if (map.containsKey(c4012es0)) {
            int iIntValue = ((Number) PU0.d(c4012es0, map)).intValue();
            C4012es0 c4012es1 = AbstractC2751a9.a;
            iRound = ((Number) c4012es0.a.j(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
        }
        map.put(c4012es0, Integer.valueOf(iRound));
    }

    public final long b(AbstractC0472En1 abstractC0472En1, long j) {
        switch (this.j) {
            case 0:
                QU1 qu1 = AbstractC0472En1.u0;
                return abstractC0472En1.s1(j, true);
            default:
                long j2 = abstractC0472En1.X0().a0;
                return C1935Sp1.i(R73.a((int) (j2 >> 32), (int) (j2 & 4294967295L)), j);
        }
    }

    public final Map c(AbstractC0472En1 abstractC0472En1) {
        switch (this.j) {
            case 0:
                return abstractC0472En1.I0().c();
            default:
                return abstractC0472En1.X0().I0().c();
        }
    }

    public final int d(AbstractC0472En1 abstractC0472En1, C4012es0 c4012es0) {
        switch (this.j) {
            case 0:
                return abstractC0472En1.c0(c4012es0);
            default:
                return abstractC0472En1.X0().c0(c4012es0);
        }
    }

    public final boolean e() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean f() {
        i();
        return this.h != null;
    }

    public final void g() {
        this.b = true;
        InterfaceC3019b9 interfaceC3019b9 = this.a;
        InterfaceC3019b9 interfaceC3019b9O = interfaceC3019b9.o();
        if (interfaceC3019b9O == null) {
            return;
        }
        if (this.c) {
            interfaceC3019b9O.Y();
        } else if (this.e || this.d) {
            interfaceC3019b9O.requestLayout();
        }
        if (this.f) {
            interfaceC3019b9.Y();
        }
        if (this.g) {
            interfaceC3019b9.requestLayout();
        }
        interfaceC3019b9O.c().g();
    }

    public final void h() {
        HashMap map = this.i;
        map.clear();
        I i = new I(this, 5);
        InterfaceC3019b9 interfaceC3019b9 = this.a;
        interfaceC3019b9.h(i);
        map.putAll(c(interfaceC3019b9.m()));
        this.b = false;
    }

    public final void i() {
        II0 ii0C;
        II0 ii0C2;
        boolean zE = e();
        InterfaceC3019b9 interfaceC3019b9 = this.a;
        if (!zE) {
            InterfaceC3019b9 interfaceC3019b9O = interfaceC3019b9.o();
            if (interfaceC3019b9O == null) {
                return;
            }
            interfaceC3019b9 = interfaceC3019b9O.c().h;
            if (interfaceC3019b9 == null || !interfaceC3019b9.c().e()) {
                InterfaceC3019b9 interfaceC3019b10 = this.h;
                if (interfaceC3019b10 == null || interfaceC3019b10.c().e()) {
                    return;
                }
                InterfaceC3019b9 interfaceC3019b9O2 = interfaceC3019b10.o();
                if (interfaceC3019b9O2 != null && (ii0C2 = interfaceC3019b9O2.c()) != null) {
                    ii0C2.i();
                }
                InterfaceC3019b9 interfaceC3019b9O3 = interfaceC3019b10.o();
                interfaceC3019b9 = (interfaceC3019b9O3 == null || (ii0C = interfaceC3019b9O3.c()) == null) ? null : ii0C.h;
            }
        }
        this.h = interfaceC3019b9;
    }
}
