package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class IC0 extends KC0 {
    public int b0;
    public boolean c0;

    @Override // defpackage.KC0
    public final long Q0(InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        int iA0 = this.b0 == 1 ? interfaceC2299Wc1.a0(C5772lS.i(j)) : interfaceC2299Wc1.e(C5772lS.i(j));
        if (iA0 < 0) {
            iA0 = 0;
        }
        if (iA0 >= 0) {
            return AbstractC5848li3.i(0, Reader.READ_DONE, iA0, iA0);
        }
        Bf3.r("height(" + iA0 + ") must be >= 0");
        throw null;
    }

    @Override // defpackage.KC0
    public final boolean R0() {
        return this.c0;
    }

    @Override // defpackage.KC0, defpackage.BI0
    public final int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return this.b0 == 1 ? interfaceC2299Wc1.a0(i) : interfaceC2299Wc1.e(i);
    }

    @Override // defpackage.KC0, defpackage.BI0
    public final int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return this.b0 == 1 ? interfaceC2299Wc1.a0(i) : interfaceC2299Wc1.e(i);
    }
}
