package defpackage;

import android.view.KeyEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class H extends AbstractC5260jY implements CJ1, OF0, InterfaceC6634of0, InterfaceC5941m42, InterfaceC3047bF2 {
    public static final C0675Gm0 u0 = new C0675Gm0(18);
    public C1703Qj1 d0;
    public InterfaceC3292cA0 e0;
    public String f0;
    public C6058mW1 g0;
    public boolean h0;
    public InterfaceC0035Ai0 i0;
    public final C1478Of0 k0;
    public C3738dq2 l0;
    public InterfaceC4458gY m0;
    public BK1 n0;
    public C7493rs0 o0;
    public C1703Qj1 r0;
    public boolean s0;
    public final C0675Gm0 t0;
    public final C1063Kf0 j0 = new C1063Kf0();
    public final LinkedHashMap p0 = new LinkedHashMap();
    public long q0 = 0;

    public H(C1703Qj1 c1703Qj1, InterfaceC3292cA0 interfaceC3292cA0, boolean z, String str, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.d0 = c1703Qj1;
        this.e0 = interfaceC3292cA0;
        this.f0 = str;
        this.g0 = c6058mW1;
        this.h0 = z;
        this.i0 = interfaceC0035Ai0;
        this.k0 = new C1478Of0(c1703Qj1);
        C1703Qj1 c1703Qj2 = this.d0;
        this.r0 = c1703Qj2;
        this.s0 = c1703Qj2 == null && this.e0 != null;
        this.t0 = u0;
    }

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void I0() {
        if (!this.s0) {
            W0();
        }
        if (this.h0) {
            Q0(this.j0);
            Q0(this.k0);
        }
    }

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        V0();
        if (this.r0 == null) {
            this.d0 = null;
        }
        InterfaceC4458gY interfaceC4458gY = this.m0;
        if (interfaceC4458gY != null) {
            R0(interfaceC4458gY);
        }
        this.m0 = null;
    }

    @Override // defpackage.CJ1
    public final void L(C7613sJ1 c7613sJ1, EnumC7881tJ1 enumC7881tJ1, long j) {
        long j2 = ((j >> 33) << 32) | (((j << 32) >> 33) & 4294967295L);
        this.q0 = R73.a((int) (j2 >> 32), (int) (j2 & 4294967295L));
        W0();
        if (this.h0 && enumC7881tJ1 == EnumC7881tJ1.P) {
            int i = c7613sJ1.d;
            if (AbstractC7693sc3.d(i, 4)) {
                AbstractC5030if3.f(E0(), null, 0, new E(this, null), 3);
            } else if (AbstractC7693sc3.d(i, 5)) {
                AbstractC5030if3.f(E0(), null, 0, new F(this, null), 3);
            }
        }
        if (this.l0 == null) {
            G g = new G(this, null);
            C7613sJ1 c7613sJ2 = AbstractC2456Xp2.a;
            C3738dq2 c3738dq2 = new C3738dq2(null, null, null, g);
            Q0(c3738dq2);
            this.l0 = c3738dq2;
        }
        C3738dq2 c3738dq3 = this.l0;
        if (c3738dq3 != null) {
            c3738dq3.L(c7613sJ1, enumC7881tJ1, j);
        }
    }

    @Override // defpackage.InterfaceC5941m42
    public final void P(C5137j42 c5137j42) {
        C6058mW1 c6058mW1 = this.g0;
        if (c6058mW1 != null) {
            AbstractC8084u42.g(c5137j42, c6058mW1.a);
        }
        String str = this.f0;
        C8864x c8864x = new C8864x(this, 0);
        InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
        c5137j42.f(AbstractC4871i42.b, new I0(str, c8864x));
        if (this.h0) {
            this.k0.P(c5137j42);
        } else {
            c5137j42.f(C7548s42.i, UG2.a);
        }
        T0(c5137j42);
    }

    public void T0(C5137j42 c5137j42) {
    }

    public abstract Object U0(C3738dq2 c3738dq2, InterfaceC4174fU interfaceC4174fU);

    public final void V0() {
        C1703Qj1 c1703Qj1 = this.d0;
        LinkedHashMap linkedHashMap = this.p0;
        if (c1703Qj1 != null) {
            BK1 bk1 = this.n0;
            if (bk1 != null) {
                c1703Qj1.b(new AK1(bk1));
            }
            C7493rs0 c7493rs0 = this.o0;
            if (c7493rs0 != null) {
                c1703Qj1.b(new C7761ss0(c7493rs0));
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                c1703Qj1.b(new AK1((BK1) it.next()));
            }
        }
        this.n0 = null;
        this.o0 = null;
        linkedHashMap.clear();
    }

    public final void W0() {
        InterfaceC3292cA0 interfaceC3292cA0;
        if (this.m0 == null && (interfaceC3292cA0 = this.e0) != null) {
            if (this.d0 == null) {
                this.d0 = new C1703Qj1();
            }
            this.k0.T0(this.d0);
            InterfaceC4458gY interfaceC4458gYB = interfaceC3292cA0.b(this.d0);
            Q0(interfaceC4458gYB);
            this.m0 = interfaceC4458gYB;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    public final void X0(C1703Qj1 c1703Qj1, InterfaceC3292cA0 interfaceC3292cA0, boolean z, String str, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        boolean z2;
        boolean z3;
        InterfaceC4458gY interfaceC4458gY;
        boolean z4 = false;
        if (AbstractC2894ag3.b(this.r0, c1703Qj1)) {
            z2 = false;
        } else {
            V0();
            this.r0 = c1703Qj1;
            this.d0 = c1703Qj1;
            z2 = true;
        }
        if (!AbstractC2894ag3.b(this.e0, interfaceC3292cA0)) {
            this.e0 = interfaceC3292cA0;
            z2 = true;
        }
        boolean z5 = this.h0;
        C1478Of0 c1478Of0 = this.k0;
        if (z5 != z) {
            InterfaceC4458gY interfaceC4458gY2 = this.j0;
            if (z) {
                Q0(interfaceC4458gY2);
                Q0(c1478Of0);
            } else {
                R0(interfaceC4458gY2);
                R0(c1478Of0);
                V0();
            }
            AbstractC6820pM.g(this);
            this.h0 = z;
        }
        if (!AbstractC2894ag3.b(this.f0, str)) {
            this.f0 = str;
            AbstractC6820pM.g(this);
        }
        if (!AbstractC2894ag3.b(this.g0, c6058mW1)) {
            this.g0 = c6058mW1;
            AbstractC6820pM.g(this);
        }
        this.i0 = interfaceC0035Ai0;
        boolean z6 = this.s0;
        C1703Qj1 c1703Qj2 = this.r0;
        if (z6 != (c1703Qj2 == null && this.e0 != null)) {
            if (c1703Qj2 == null && this.e0 != null) {
                z4 = true;
            }
            this.s0 = z4;
            z3 = (z4 || this.m0 != null) ? z2 : true;
        }
        if (z3 && ((interfaceC4458gY = this.m0) != null || !this.s0)) {
            if (interfaceC4458gY != null) {
                R0(interfaceC4458gY);
            }
            this.m0 = null;
            W0();
        }
        c1478Of0.T0(this.d0);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.OF0
    public final boolean Y(KeyEvent keyEvent) {
        int iG;
        BK1 bk1;
        int iG2;
        W0();
        boolean z = this.h0;
        LinkedHashMap linkedHashMap = this.p0;
        if (z) {
            int i = AbstractC4394gI.b;
            if (Bg3.b(AbstractC7864tF0.h(keyEvent), 2) && ((iG2 = (int) (AbstractC7864tF0.g(keyEvent) >> 32)) == 23 || iG2 == 66 || iG2 == 160)) {
                if (linkedHashMap.containsKey(new C3580dF0(Fg3.a(keyEvent.getKeyCode())))) {
                    return false;
                }
                BK1 bk2 = new BK1(this.q0);
                linkedHashMap.put(new C3580dF0(Fg3.a(keyEvent.getKeyCode())), bk2);
                if (this.d0 != null) {
                    AbstractC5030if3.f(E0(), null, 0, new C(this, bk2, null), 3);
                }
            } else {
                if (this.h0) {
                    return false;
                }
                int i2 = AbstractC4394gI.b;
                if (Bg3.b(AbstractC7864tF0.h(keyEvent), 1)) {
                    return false;
                }
                iG = (int) (AbstractC7864tF0.g(keyEvent) >> 32);
                if (iG == 23 && iG != 66 && iG != 160) {
                    return false;
                }
                bk1 = (BK1) linkedHashMap.remove(new C3580dF0(Fg3.a(keyEvent.getKeyCode())));
                if (bk1 != null && this.d0 != null) {
                    AbstractC5030if3.f(E0(), null, 0, new D(this, bk1, null), 3);
                }
                this.i0.a();
            }
        } else {
            if (this.h0) {
                return false;
            }
            int i3 = AbstractC4394gI.b;
            if (Bg3.b(AbstractC7864tF0.h(keyEvent), 1)) {
                return false;
            }
            iG = (int) (AbstractC7864tF0.g(keyEvent) >> 32);
            if (iG == 23) {
            }
            bk1 = (BK1) linkedHashMap.remove(new C3580dF0(Fg3.a(keyEvent.getKeyCode())));
            if (bk1 != null) {
                AbstractC5030if3.f(E0(), null, 0, new D(this, bk1, null), 3);
            }
            this.i0.a();
        }
        return true;
    }

    @Override // defpackage.InterfaceC6634of0
    public final void Z(EnumC0647Gf0 enumC0647Gf0) {
        if (enumC0647Gf0.a()) {
            W0();
        }
        if (this.h0) {
            this.k0.Z(enumC0647Gf0);
        }
    }

    @Override // defpackage.CJ1
    public final void m0() {
        C7493rs0 c7493rs0;
        C1703Qj1 c1703Qj1 = this.d0;
        if (c1703Qj1 != null && (c7493rs0 = this.o0) != null) {
            c1703Qj1.b(new C7761ss0(c7493rs0));
        }
        this.o0 = null;
        C3738dq2 c3738dq2 = this.l0;
        if (c3738dq2 != null) {
            c3738dq2.m0();
        }
    }

    @Override // defpackage.OF0
    public final boolean o(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.InterfaceC5941m42
    public final boolean q0() {
        return true;
    }

    @Override // defpackage.InterfaceC3047bF2
    public final Object s() {
        return this.t0;
    }
}
