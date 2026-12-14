package defpackage;

/* JADX INFO: renamed from: vJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8417vJ1 extends AbstractC2902ai1 implements InterfaceC3047bF2, CJ1, InterfaceC9247yQ {
    public InterfaceC8685wJ1 b0;
    public boolean c0;
    public boolean d0;

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        S0();
    }

    @Override // defpackage.CJ1
    public final void L(C7613sJ1 c7613sJ1, EnumC7881tJ1 enumC7881tJ1, long j) {
        if (enumC7881tJ1 == EnumC7881tJ1.P) {
            if (AbstractC7693sc3.d(c7613sJ1.d, 4)) {
                this.d0 = true;
                R0();
            } else if (AbstractC7693sc3.d(c7613sJ1.d, 5)) {
                S0();
            }
        }
    }

    public final void Q0() {
        InterfaceC8685wJ1 interfaceC8685wJ1;
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        Wb3.f(this, new C0524Fa1(c5766lQ1, 3));
        C8417vJ1 c8417vJ1 = (C8417vJ1) c5766lQ1.O;
        if (c8417vJ1 == null || (interfaceC8685wJ1 = c8417vJ1.b0) == null) {
            interfaceC8685wJ1 = this.b0;
        }
        InterfaceC8953xJ1 interfaceC8953xJ1 = (InterfaceC8953xJ1) AbstractC3974ei3.a(this, CQ.s);
        if (interfaceC8953xJ1 != null) {
            C5002ia c5002ia = (C5002ia) interfaceC8953xJ1;
            if (interfaceC8685wJ1 == null) {
                InterfaceC8685wJ1.a.getClass();
                interfaceC8685wJ1 = X53.a;
            }
            C0626Ga.a.a(c5002ia.a, interfaceC8685wJ1);
        }
    }

    public final void R0() {
        C4696hQ1 c4696hQ1 = new C4696hQ1();
        c4696hQ1.O = true;
        if (!this.c0) {
            Wb3.g(this, new C4591h20(c4696hQ1, 1));
        }
        if (c4696hQ1.O) {
            Q0();
        }
    }

    public final void S0() {
        UG2 ug2;
        InterfaceC8953xJ1 interfaceC8953xJ1;
        if (this.d0) {
            this.d0 = false;
            if (this.a0) {
                C5766lQ1 c5766lQ1 = new C5766lQ1();
                Wb3.f(this, new C0524Fa1(c5766lQ1, 1));
                C8417vJ1 c8417vJ1 = (C8417vJ1) c5766lQ1.O;
                if (c8417vJ1 != null) {
                    c8417vJ1.Q0();
                    ug2 = UG2.a;
                } else {
                    ug2 = null;
                }
                if (ug2 != null || (interfaceC8953xJ1 = (InterfaceC8953xJ1) AbstractC3974ei3.a(this, CQ.s)) == null) {
                    return;
                }
                InterfaceC8685wJ1.a.getClass();
                C0626Ga.a.a(((C5002ia) interfaceC8953xJ1).a, X53.a);
            }
        }
    }

    @Override // defpackage.CJ1
    public final void m0() {
        S0();
    }

    @Override // defpackage.InterfaceC3047bF2
    public final /* bridge */ /* synthetic */ Object s() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }
}
