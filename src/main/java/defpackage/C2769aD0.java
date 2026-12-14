package defpackage;

/* JADX INFO: renamed from: aD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2769aD0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean[] Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ C7963td0 S;
    public final /* synthetic */ C6517oD0 T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2769aD0(boolean[] zArr, boolean z, C7963td0 c7963td0, C6517oD0 c6517oD0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = zArr;
        this.R = z;
        this.S = c7963td0;
        this.T = c6517oD0;
        this.U = interfaceC0035Ai0;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AbstractC4911iD0.e(this.Q, this.R, this.S, this.T, this.U, this.V, "skip");
                break;
            default:
                AbstractC4911iD0.e(this.Q, this.R, this.S, this.T, this.U, this.V, "back");
                break;
        }
        return UG2.a;
    }
}
