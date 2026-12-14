package defpackage;

/* JADX INFO: renamed from: tX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7935tX implements InterfaceC2299Wc1 {
    public final /* synthetic */ int O;
    public final InterfaceC2299Wc1 P;
    public final int Q;
    public final int R;

    public /* synthetic */ C7935tX(InterfaceC2299Wc1 interfaceC2299Wc1, int i, int i2, int i3) {
        this.O = i3;
        this.P = interfaceC2299Wc1;
        this.Q = i;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int X(int i) {
        switch (this.O) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.P.X(i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int Z(int i) {
        switch (this.O) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.P.Z(i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int a0(int i) {
        switch (this.O) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.P.a0(i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final AbstractC4380gE1 b(long j) {
        switch (this.O) {
            case 0:
                int i = this.R;
                int i2 = this.Q;
                InterfaceC2299Wc1 interfaceC2299Wc1 = this.P;
                if (i == 1) {
                    return new C4487ge0(i2 == 2 ? interfaceC2299Wc1.Z(C5772lS.h(j)) : interfaceC2299Wc1.X(C5772lS.h(j)), C5772lS.d(j) ? C5772lS.h(j) : 32767, 0);
                }
                return new C4487ge0(C5772lS.e(j) ? C5772lS.i(j) : 32767, i2 == 2 ? interfaceC2299Wc1.e(C5772lS.i(j)) : interfaceC2299Wc1.a0(C5772lS.i(j)), 0);
            case 1:
                int i3 = this.R;
                int i4 = this.Q;
                InterfaceC2299Wc1 interfaceC2299Wc2 = this.P;
                if (i3 == 1) {
                    return new C4487ge0(i4 == 2 ? interfaceC2299Wc2.Z(C5772lS.h(j)) : interfaceC2299Wc2.X(C5772lS.h(j)), C5772lS.d(j) ? C5772lS.h(j) : 32767, 1);
                }
                return new C4487ge0(C5772lS.e(j) ? C5772lS.i(j) : 32767, i4 == 2 ? interfaceC2299Wc2.e(C5772lS.i(j)) : interfaceC2299Wc2.a0(C5772lS.i(j)), 1);
            default:
                int i5 = this.R;
                int i6 = this.Q;
                InterfaceC2299Wc1 interfaceC2299Wc3 = this.P;
                if (i5 == 1) {
                    return new C4487ge0(i6 == 2 ? interfaceC2299Wc3.Z(C5772lS.h(j)) : interfaceC2299Wc3.X(C5772lS.h(j)), C5772lS.d(j) ? C5772lS.h(j) : 32767, 2);
                }
                return new C4487ge0(C5772lS.e(j) ? C5772lS.i(j) : 32767, i6 == 2 ? interfaceC2299Wc3.e(C5772lS.i(j)) : interfaceC2299Wc3.a0(C5772lS.i(j)), 2);
        }
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int e(int i) {
        switch (this.O) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.P.e(i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final Object i() {
        switch (this.O) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.P.i();
    }
}
