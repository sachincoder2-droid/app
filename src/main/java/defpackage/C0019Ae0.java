package defpackage;

/* JADX INFO: renamed from: Ae0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0019Ae0 extends KZ1 {
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0019Ae0(PU pu, InterfaceC4174fU interfaceC4174fU, int i) {
        super(interfaceC4174fU, pu);
        this.S = i;
    }

    @Override // defpackage.C5181jE0
    public final boolean K(Throwable th) {
        switch (this.S) {
            case 0:
                if (th instanceof VG) {
                    return true;
                }
                return B(th);
            default:
                return false;
        }
    }
}
