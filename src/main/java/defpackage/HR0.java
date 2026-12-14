package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class HR0 extends FR0 implements InterfaceC2299Wc1 {
    public final AbstractC0472En1 Z;
    public LinkedHashMap b0;
    public InterfaceC2877ad1 d0;
    public long a0 = 0;
    public final IR0 c0 = new IR0(this);
    public final LinkedHashMap e0 = new LinkedHashMap();

    public HR0(AbstractC0472En1 abstractC0472En1) {
        this.Z = abstractC0472En1;
    }

    public static final void N0(HR0 hr0, InterfaceC2877ad1 interfaceC2877ad1) {
        UG2 ug2;
        LinkedHashMap linkedHashMap;
        if (interfaceC2877ad1 != null) {
            hr0.getClass();
            hr0.q0(Mf3.a(interfaceC2877ad1.b(), interfaceC2877ad1.a()));
            ug2 = UG2.a;
        } else {
            ug2 = null;
        }
        if (ug2 == null) {
            hr0.q0(0L);
        }
        if (!AbstractC2894ag3.b(hr0.d0, interfaceC2877ad1) && interfaceC2877ad1 != null && ((((linkedHashMap = hr0.b0) != null && !linkedHashMap.isEmpty()) || (!interfaceC2877ad1.c().isEmpty())) && !AbstractC2894ag3.b(interfaceC2877ad1.c(), hr0.b0))) {
            hr0.Z.Z.l0.s.f0.g();
            LinkedHashMap linkedHashMap2 = hr0.b0;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                hr0.b0 = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(interfaceC2877ad1.c());
        }
        hr0.d0 = interfaceC2877ad1;
    }

    @Override // defpackage.FR0
    public final FR0 E0() {
        AbstractC0472En1 abstractC0472En1 = this.Z.b0;
        if (abstractC0472En1 != null) {
            return abstractC0472En1.X0();
        }
        return null;
    }

    @Override // defpackage.FR0
    public final InterfaceC7876tI0 F0() {
        return this.c0;
    }

    @Override // defpackage.FR0
    public final boolean G0() {
        return this.d0 != null;
    }

    @Override // defpackage.FR0
    public final HI0 H0() {
        return this.Z.Z;
    }

    @Override // defpackage.FR0
    public final InterfaceC2877ad1 I0() {
        InterfaceC2877ad1 interfaceC2877ad1 = this.d0;
        if (interfaceC2877ad1 != null) {
            return interfaceC2877ad1;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.".toString());
    }

    @Override // defpackage.FR0
    public final FR0 J0() {
        AbstractC0472En1 abstractC0472En1 = this.Z.c0;
        if (abstractC0472En1 != null) {
            return abstractC0472En1.X0();
        }
        return null;
    }

    @Override // defpackage.FR0
    public final long K0() {
        return this.a0;
    }

    @Override // defpackage.FR0
    public final void M0() {
        p0(this.a0, 0.0f, null);
    }

    public void O0() {
        I0().d();
    }

    public final void P0(long j) {
        if (!WB0.a(this.a0, j)) {
            this.a0 = j;
            AbstractC0472En1 abstractC0472En1 = this.Z;
            MI0 mi0 = abstractC0472En1.Z.l0.s;
            if (mi0 != null) {
                mi0.E0();
            }
            FR0.L0(abstractC0472En1);
        }
        if (this.V) {
            return;
        }
        x0(new C4916iE1(I0(), this));
    }

    public final long Q0(HR0 hr0, boolean z) {
        long jC = 0;
        for (HR0 hr0X0 = this; !hr0X0.equals(hr0); hr0X0 = hr0X0.Z.c0.X0()) {
            if (!hr0X0.T || !z) {
                jC = WB0.c(jC, hr0X0.a0);
            }
        }
        return jC;
    }

    @Override // defpackage.GY
    public final float a() {
        return this.Z.a();
    }

    @Override // defpackage.JC0
    public final EnumC8144uI0 getLayoutDirection() {
        return this.Z.Z.g0;
    }

    @Override // defpackage.AbstractC4380gE1, defpackage.InterfaceC2299Wc1
    public final Object i() {
        return this.Z.i();
    }

    @Override // defpackage.GY
    public final float p() {
        return this.Z.p();
    }

    @Override // defpackage.AbstractC4380gE1
    public final void p0(long j, float f, InterfaceC0139Bi0 interfaceC0139Bi0) {
        P0(j);
        if (this.U) {
            return;
        }
        O0();
    }

    @Override // defpackage.FR0, defpackage.JC0
    public final boolean u() {
        return true;
    }
}
