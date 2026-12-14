package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class P22 extends AbstractC5260jY implements BI0, InterfaceC2722a30, InterfaceC7202qm0 {
    public Z22 d0;
    public final InterfaceC0139Bi0 e0 = null;
    public final C0313Cz2 f0;

    public P22(C0950Jd c0950Jd, ZA2 za2, InterfaceC7175qg0 interfaceC7175qg0, InterfaceC0139Bi0 interfaceC0139Bi0, int i, boolean z, int i2, int i3, List list, InterfaceC0139Bi0 interfaceC0139Bi1, Z22 z22, InterfaceC9499zM interfaceC9499zM) {
        this.d0 = z22;
        C0313Cz2 c0313Cz2 = new C0313Cz2(c0950Jd, za2, interfaceC7175qg0, interfaceC0139Bi0, i, z, i2, i3, list, interfaceC0139Bi1, z22, interfaceC9499zM, null);
        Q0(c0313Cz2);
        this.f0 = c0313Cz2;
        if (this.d0 == null) {
            throw new IllegalArgumentException("Do not use SelectionCapableStaticTextModifier unless selectionController != null".toString());
        }
    }

    @Override // defpackage.BI0
    public final int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return this.f0.b(jc0, interfaceC2299Wc1, i);
    }

    @Override // defpackage.BI0
    public final int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return this.f0.c(jc0, interfaceC2299Wc1, i);
    }

    @Override // defpackage.InterfaceC2722a30
    public final void e(JI0 ji0) {
        this.f0.e(ji0);
    }

    @Override // defpackage.BI0
    public final int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return this.f0.g(jc0, interfaceC2299Wc1, i);
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        return this.f0.h(interfaceC3145bd1, interfaceC2299Wc1, j);
    }

    @Override // defpackage.BI0
    public final int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return this.f0.i(jc0, interfaceC2299Wc1, i);
    }

    @Override // defpackage.InterfaceC7202qm0
    public final void v(AbstractC0472En1 abstractC0472En1) {
        Z22 z22 = this.d0;
        if (z22 != null) {
            z22.R = YJ1.g(z22.R, abstractC0472En1, null, 2);
            C9151y32 c9151y32 = (C9151y32) z22.P;
            c9151y32.a = false;
            InterfaceC0139Bi0 interfaceC0139Bi0 = c9151y32.e;
            if (interfaceC0139Bi0 != null) {
                interfaceC0139Bi0.k(Long.valueOf(z22.O));
            }
        }
    }
}
