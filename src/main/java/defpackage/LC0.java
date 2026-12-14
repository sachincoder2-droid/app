package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class LC0 extends KC0 {
    public int b0;
    public boolean c0;

    @Override // defpackage.KC0
    public final long Q0(InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        int iX = this.b0 == 1 ? interfaceC2299Wc1.X(C5772lS.h(j)) : interfaceC2299Wc1.Z(C5772lS.h(j));
        if (iX < 0) {
            iX = 0;
        }
        if (iX >= 0) {
            return AbstractC5848li3.i(iX, iX, 0, Reader.READ_DONE);
        }
        Bf3.r("width(" + iX + ") must be >= 0");
        throw null;
    }

    @Override // defpackage.KC0
    public final boolean R0() {
        return this.c0;
    }

    @Override // defpackage.KC0, defpackage.BI0
    public final int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return this.b0 == 1 ? interfaceC2299Wc1.X(i) : interfaceC2299Wc1.Z(i);
    }

    @Override // defpackage.KC0, defpackage.BI0
    public final int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return this.b0 == 1 ? interfaceC2299Wc1.X(i) : interfaceC2299Wc1.Z(i);
    }
}
