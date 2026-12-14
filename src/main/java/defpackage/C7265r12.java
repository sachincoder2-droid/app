package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: renamed from: r12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7265r12 extends AbstractC2902ai1 implements BI0 {
    public X02 b0;
    public boolean c0;
    public boolean d0;

    @Override // defpackage.BI0
    public final int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return this.d0 ? interfaceC2299Wc1.Z(Reader.READ_DONE) : interfaceC2299Wc1.Z(i);
    }

    @Override // defpackage.BI0
    public final int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return this.d0 ? interfaceC2299Wc1.X(Reader.READ_DONE) : interfaceC2299Wc1.X(i);
    }

    @Override // defpackage.BI0
    public final int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return this.d0 ? interfaceC2299Wc1.a0(i) : interfaceC2299Wc1.a0(Reader.READ_DONE);
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        Zg3.c(j, this.d0 ? EnumC1855Rv1.O : EnumC1855Rv1.P);
        boolean z = this.d0;
        int i = Reader.READ_DONE;
        int iH = z ? Integer.MAX_VALUE : C5772lS.h(j);
        if (this.d0) {
            i = C5772lS.i(j);
        }
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(C5772lS.b(j, 0, i, 0, iH, 5));
        int i2 = abstractC4380gE1B.O;
        int i3 = C5772lS.i(j);
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = abstractC4380gE1B.P;
        int iH2 = C5772lS.h(j);
        if (i4 > iH2) {
            i4 = iH2;
        }
        int i5 = abstractC4380gE1B.P - i4;
        int i6 = abstractC4380gE1B.O - i2;
        if (!this.d0) {
            i5 = i6;
        }
        X02 x02 = this.b0;
        C8322uy1 c8322uy1 = x02.d;
        C8322uy1 c8322uy2 = x02.a;
        c8322uy1.i(i5);
        AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
        InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
        AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
        try {
            if (c8322uy2.h() > i5) {
                c8322uy2.i(i5);
            }
            E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
            this.b0.b.i(this.d0 ? i4 : i2);
            return interfaceC3145bd1.q(i2, i4, R50.O, new C8269ul0(this, i5, abstractC4380gE1B, 3));
        } catch (Throwable th) {
            E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
            throw th;
        }
    }

    @Override // defpackage.BI0
    public final int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return this.d0 ? interfaceC2299Wc1.e(i) : interfaceC2299Wc1.e(Reader.READ_DONE);
    }
}
