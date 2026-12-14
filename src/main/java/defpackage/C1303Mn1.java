package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Mn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1303Mn1 extends N implements SD0 {
    public static final C1303Mn1 P = new C1303Mn1(Rg3.X);

    @Override // defpackage.SD0
    public final XG F(C5181jE0 c5181jE0) {
        return C1407Nn1.O;
    }

    @Override // defpackage.SD0
    public final Object O(InterfaceC4174fU interfaceC4174fU) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.SD0
    public final InterfaceC8062u00 U(InterfaceC0139Bi0 interfaceC0139Bi0) {
        return C1407Nn1.O;
    }

    @Override // defpackage.SD0
    public final CancellationException V() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.SD0
    public final boolean c() {
        return true;
    }

    @Override // defpackage.SD0
    public final boolean d() {
        return false;
    }

    @Override // defpackage.SD0
    public final void g(CancellationException cancellationException) {
    }

    @Override // defpackage.SD0
    public final SD0 getParent() {
        return null;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.SD0
    public final InterfaceC8062u00 y(boolean z, boolean z2, C3663da c3663da) {
        return C1407Nn1.O;
    }
}
