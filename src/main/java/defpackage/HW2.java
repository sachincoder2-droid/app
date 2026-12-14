package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class HW2 extends AbstractC2902ai1 implements BI0 {
    public int b0;
    public boolean c0;
    public InterfaceC0555Fi0 d0;

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        int iK = this.b0 != 1 ? 0 : C5772lS.k(j);
        int iJ = this.b0 == 2 ? C5772lS.j(j) : 0;
        int i = this.b0;
        int iH = Reader.READ_DONE;
        int i2 = (i == 1 || !this.c0) ? C5772lS.i(j) : Integer.MAX_VALUE;
        if (this.b0 == 2 || !this.c0) {
            iH = C5772lS.h(j);
        }
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(AbstractC5848li3.a(iK, i2, iJ, iH));
        int i3 = AbstractC9316yf3.i(abstractC4380gE1B.O, C5772lS.k(j), C5772lS.i(j));
        int i4 = AbstractC9316yf3.i(abstractC4380gE1B.P, C5772lS.j(j), C5772lS.h(j));
        return interfaceC3145bd1.q(i3, i4, R50.O, new GW2(this, i3, abstractC4380gE1B, i4, interfaceC3145bd1));
    }
}
