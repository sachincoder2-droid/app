package defpackage;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.a;
import java.util.List;

/* JADX INFO: renamed from: n12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6194n12 extends H20 implements InterfaceC0376Dp1, InterfaceC0127Bf0, OF0, InterfaceC5941m42 {
    public InterfaceC0820Hw1 l0;
    public C6060mX m0;
    public final C1923Sm1 n0;
    public final Y02 o0;
    public final C6060mX p0;
    public final C9141y12 q0;
    public final C3784e12 r0;
    public final WS s0;
    public C9009xX1 t0;
    public C5926m12 u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6194n12(InterfaceC1425Ns interfaceC1425Ns, C6060mX c6060mX, C1703Qj1 c1703Qj1, EnumC1855Rv1 enumC1855Rv1, InterfaceC0820Hw1 interfaceC0820Hw1, InterfaceC6462o12 interfaceC6462o12, boolean z, boolean z2) {
        super(C7677sZ1.d0, z, c1703Qj1, enumC1855Rv1);
        Z02 z02 = a.a;
        this.l0 = interfaceC0820Hw1;
        this.m0 = c6060mX;
        C1923Sm1 c1923Sm1 = new C1923Sm1();
        this.n0 = c1923Sm1;
        Y02 y02 = new Y02();
        y02.b0 = z;
        Q0(y02);
        this.o0 = y02;
        C6060mX c6060mX2 = new C6060mX(new YW(new C2659Zo1(a.c)));
        this.p0 = c6060mX2;
        InterfaceC0820Hw1 interfaceC0820Hw2 = this.l0;
        C6060mX c6060mX3 = this.m0;
        C9141y12 c9141y12 = new C9141y12(interfaceC6462o12, interfaceC0820Hw2, c6060mX3 == null ? c6060mX2 : c6060mX3, enumC1855Rv1, z2, c1923Sm1);
        this.q0 = c9141y12;
        C3784e12 c3784e12 = new C3784e12(c9141y12, z);
        this.r0 = c3784e12;
        WS ws = new WS(enumC1855Rv1, c9141y12, z2, interfaceC1425Ns);
        Q0(ws);
        this.s0 = ws;
        Q0(new C2235Vm1(c3784e12, c1923Sm1));
        Q0(new C0751Hf0());
        C1010Js c1010Js = new C1010Js();
        c1010Js.b0 = ws;
        Q0(c1010Js);
        Q0(new C1790Rf0(new C8006tm1(this, 21)));
    }

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void I0() {
        N73.c(this, new C4956iO1(this, 6));
    }

    @Override // defpackage.H20, defpackage.CJ1
    public final void L(C7613sJ1 c7613sJ1, EnumC7881tJ1 enumC7881tJ1, long j) {
        long j2;
        List list = c7613sJ1.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((Boolean) this.e0.k((C9489zJ1) list.get(i))).booleanValue()) {
                super.L(c7613sJ1, enumC7881tJ1, j);
                break;
            }
        }
        if (enumC7881tJ1 == EnumC7881tJ1.P && AbstractC7693sc3.d(c7613sJ1.d, 6)) {
            List list2 = c7613sJ1.a;
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!(!((C9489zJ1) list2.get(i2)).b())) {
                    return;
                }
            }
            GY gy = S03.h(this).f0;
            C1935Sp1 c1935Sp1 = new C1935Sp1(0L);
            int size3 = list2.size();
            int i3 = 0;
            while (true) {
                j2 = c1935Sp1.a;
                if (i3 >= size3) {
                    break;
                }
                c1935Sp1 = new C1935Sp1(C1935Sp1.i(j2, ((C9489zJ1) list2.get(i3)).j));
                i3++;
            }
            AbstractC5030if3.f(E0(), null, 0, new C5390k12(this, C1935Sp1.j(-gy.C(64), j2), null), 3);
            int size4 = list2.size();
            for (int i4 = 0; i4 < size4; i4++) {
                ((C9489zJ1) list2.get(i4)).a();
            }
        }
    }

    @Override // defpackage.InterfaceC0376Dp1
    public final void O() {
        N73.c(this, new C4956iO1(this, 6));
    }

    @Override // defpackage.InterfaceC5941m42
    public final void P(C5137j42 c5137j42) {
        if (this.f0 && (this.t0 == null || this.u0 == null)) {
            this.t0 = new C9009xX1(this, 1);
            this.u0 = new C5926m12(this, null);
        }
        C9009xX1 c9009xX1 = this.t0;
        if (c9009xX1 != null) {
            InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
            c5137j42.f(AbstractC4871i42.d, new I0(null, c9009xX1));
        }
        C5926m12 c5926m12 = this.u0;
        if (c5926m12 != null) {
            InterfaceC2777aF0[] interfaceC2777aF0Arr2 = AbstractC8084u42.a;
            c5137j42.f(AbstractC4871i42.e, c5926m12);
        }
    }

    @Override // defpackage.InterfaceC0127Bf0
    public final void X(InterfaceC9313yf0 interfaceC9313yf0) {
        interfaceC9313yf0.b(false);
    }

    @Override // defpackage.H20
    public final Object X0(F20 f20, InterfaceC4174fU interfaceC4174fU) {
        EnumC8802wk1 enumC8802wk1 = EnumC8802wk1.P;
        C9141y12 c9141y12 = this.q0;
        Object objE = c9141y12.e(enumC8802wk1, new C4052f12(f20, c9141y12, null), interfaceC4174fU);
        return objE == XU.O ? objE : UG2.a;
    }

    @Override // defpackage.OF0
    public final boolean Y(KeyEvent keyEvent) {
        long jA;
        if (!this.f0) {
            return false;
        }
        if ((!C3580dF0.a(AbstractC7864tF0.g(keyEvent), C3580dF0.l) && !C3580dF0.a(Fg3.a(keyEvent.getKeyCode()), C3580dF0.k)) || !Bg3.b(AbstractC7864tF0.h(keyEvent), 2) || keyEvent.isCtrlPressed()) {
            return false;
        }
        boolean z = this.q0.d == EnumC1855Rv1.O;
        WS ws = this.s0;
        if (z) {
            int i = (int) (ws.j0 & 4294967295L);
            jA = R73.a(0.0f, C3580dF0.a(Fg3.a(keyEvent.getKeyCode()), C3580dF0.k) ? i : -i);
        } else {
            int i2 = (int) (ws.j0 >> 32);
            jA = R73.a(C3580dF0.a(Fg3.a(keyEvent.getKeyCode()), C3580dF0.k) ? i2 : -i2, 0.0f);
        }
        AbstractC5030if3.f(E0(), null, 0, new C4856i12(this, jA, null), 3);
        return true;
    }

    @Override // defpackage.H20
    public final void Y0(long j) {
    }

    @Override // defpackage.H20
    public final void Z0(long j) {
        AbstractC5030if3.f(this.n0.c(), null, 0, new C4320g12(this, j, null), 3);
    }

    @Override // defpackage.H20
    public final boolean a1() {
        C9141y12 c9141y12 = this.q0;
        if (!c9141y12.a.b()) {
            InterfaceC0820Hw1 interfaceC0820Hw1 = c9141y12.b;
            if (!(interfaceC0820Hw1 != null ? interfaceC0820Hw1.i() : false)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.OF0
    public final boolean o(KeyEvent keyEvent) {
        return false;
    }
}
