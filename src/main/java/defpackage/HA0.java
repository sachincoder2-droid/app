package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HA0 extends HR0 {
    @Override // defpackage.HR0
    public final void O0() {
        this.Z.Z.l0.s.G0();
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int X(int i) {
        AW2 aw2R = this.Z.Z.r();
        InterfaceC2611Zc1 interfaceC2611Zc1J = aw2R.j();
        HI0 hi0 = (HI0) aw2R.P;
        return interfaceC2611Zc1J.i((AbstractC0472En1) hi0.k0.d, hi0.l(), i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int Z(int i) {
        AW2 aw2R = this.Z.Z.r();
        InterfaceC2611Zc1 interfaceC2611Zc1J = aw2R.j();
        HI0 hi0 = (HI0) aw2R.P;
        return interfaceC2611Zc1J.b((AbstractC0472En1) hi0.k0.d, hi0.l(), i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int a0(int i) {
        AW2 aw2R = this.Z.Z.r();
        InterfaceC2611Zc1 interfaceC2611Zc1J = aw2R.j();
        HI0 hi0 = (HI0) aw2R.P;
        return interfaceC2611Zc1J.g((AbstractC0472En1) hi0.k0.d, hi0.l(), i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final AbstractC4380gE1 b(long j) {
        s0(j);
        AbstractC0472En1 abstractC0472En1 = this.Z;
        C8266uk1 c8266uk1V = abstractC0472En1.Z.v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                ((HI0) objArr[i2]).l0.s.W = 3;
                i2++;
            } while (i2 < i);
        }
        HI0 hi0 = abstractC0472En1.Z;
        HR0.N0(this, hi0.d0.f(this, hi0.l(), j));
        return this;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int e(int i) {
        AW2 aw2R = this.Z.Z.r();
        InterfaceC2611Zc1 interfaceC2611Zc1J = aw2R.j();
        HI0 hi0 = (HI0) aw2R.P;
        return interfaceC2611Zc1J.a((AbstractC0472En1) hi0.k0.d, hi0.l(), i);
    }

    @Override // defpackage.FR0
    public final int t0(C4012es0 c4012es0) {
        MI0 mi0 = this.Z.Z.l0.s;
        boolean z = mi0.X;
        II0 ii0 = mi0.f0;
        if (!z) {
            OI0 oi0 = mi0.m0;
            if (oi0.c == 2) {
                ii0.f = true;
                if (ii0.b) {
                    oi0.h = true;
                    oi0.i = true;
                }
            } else {
                ii0.g = true;
            }
        }
        HR0 hr0 = mi0.m().A0;
        if (hr0 != null) {
            hr0.V = true;
        }
        mi0.r();
        HR0 hr1 = mi0.m().A0;
        if (hr1 != null) {
            hr1.V = false;
        }
        Integer num = (Integer) ii0.i.get(c4012es0);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.e0.put(c4012es0, Integer.valueOf(iIntValue));
        return iIntValue;
    }
}
