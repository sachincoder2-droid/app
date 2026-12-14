package defpackage;

import androidx.compose.material3.a;

/* JADX INFO: loaded from: classes.dex */
public final class DB2 extends AbstractC2902ai1 implements BI0 {
    public C1703Qj1 b0;
    public boolean c0;
    public boolean d0;
    public C2505Yc e0;
    public C2505Yc f0;
    public float g0;
    public float h0;

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void I0() {
        AbstractC5030if3.f(E0(), null, 0, new CB2(this, null), 3);
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        float f;
        boolean z = (interfaceC2299Wc1.e(C5772lS.i(j)) == 0 || interfaceC2299Wc1.Z(C5772lS.h(j)) == 0) ? false : true;
        if (this.d0) {
            f = AbstractC1005Jq2.a;
        } else {
            f = (z || this.c0) ? a.a : a.b;
        }
        float fC = interfaceC3145bd1.C(f);
        C2505Yc c2505Yc = this.f0;
        int iFloatValue = (int) (c2505Yc != null ? ((Number) c2505Yc.d()).floatValue() : fC);
        if (!(iFloatValue >= 0 && iFloatValue >= 0)) {
            Bf3.r("width(" + iFloatValue + ") and height(" + iFloatValue + ") must be >= 0");
            throw null;
        }
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(AbstractC5848li3.i(iFloatValue, iFloatValue, iFloatValue, iFloatValue));
        float fC2 = interfaceC3145bd1.C((a.d - interfaceC3145bd1.B0(fC)) / 2.0f);
        float fC3 = interfaceC3145bd1.C((a.c - a.a) - a.e);
        boolean z2 = this.d0;
        if (z2 && this.c0) {
            fC2 = fC3 - interfaceC3145bd1.C(AbstractC1005Jq2.e);
        } else if (z2 && !this.c0) {
            fC2 = interfaceC3145bd1.C(AbstractC1005Jq2.e);
        } else if (this.c0) {
            fC2 = fC3;
        }
        C2505Yc c2505Yc2 = this.f0;
        Float f2 = c2505Yc2 != null ? (Float) c2505Yc2.e.getValue() : null;
        if (f2 == null || f2.floatValue() != fC) {
            AbstractC5030if3.f(E0(), null, 0, new AB2(this, fC, null), 3);
        }
        C2505Yc c2505Yc3 = this.e0;
        Float f3 = c2505Yc3 != null ? (Float) c2505Yc3.e.getValue() : null;
        if (f3 == null || f3.floatValue() != fC2) {
            AbstractC5030if3.f(E0(), null, 0, new BB2(this, fC2, null), 3);
        }
        if (Float.isNaN(this.h0) && Float.isNaN(this.g0)) {
            this.h0 = fC;
            this.g0 = fC2;
        }
        return interfaceC3145bd1.q(iFloatValue, iFloatValue, R50.O, new C8086u5(abstractC4380gE1B, this, fC2, 5));
    }
}
