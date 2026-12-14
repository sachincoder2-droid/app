package defpackage;

/* JADX INFO: renamed from: oa1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6610oa1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3937eb1 Q;
    public final /* synthetic */ FM2 R;
    public final /* synthetic */ H7 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6610oa1(C3937eb1 c3937eb1, C9021xa1 c9021xa1, H7 h7, int i) {
        super(0);
        this.P = i;
        this.Q = c3937eb1;
        this.R = c9021xa1;
        this.S = h7;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.g0.N(new C6342na1((C9021xa1) this.R, this.S, 0));
                break;
            default:
                this.Q.g0.N(new C6342na1((C9021xa1) this.R, this.S, 1));
                break;
        }
        return UG2.a;
    }
}
