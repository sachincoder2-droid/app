package defpackage;

/* JADX INFO: renamed from: kN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5484kN implements InterfaceC4174fU {
    public static final C5484kN P = new C5484kN(0);
    public static final C5484kN Q = new C5484kN(1);
    public final /* synthetic */ int O;

    public /* synthetic */ C5484kN(int i) {
        this.O = i;
    }

    private final void a(Object obj) {
    }

    @Override // defpackage.InterfaceC4174fU
    public final PU h() {
        switch (this.O) {
            case 0:
                throw new IllegalStateException("This continuation is already complete".toString());
            default:
                return O50.O;
        }
    }

    @Override // defpackage.InterfaceC4174fU
    public final void l(Object obj) {
        switch (this.O) {
            case 0:
                throw new IllegalStateException("This continuation is already complete".toString());
            default:
                return;
        }
    }

    public String toString() {
        switch (this.O) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }
}
