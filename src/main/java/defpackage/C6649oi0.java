package defpackage;

/* JADX INFO: renamed from: oi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6649oi0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5042ii0 Q;
    public final /* synthetic */ C5730lH1 R;
    public final /* synthetic */ WU S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6649oi0(C5042ii0 c5042ii0, C5730lH1 c5730lH1, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = c5042ii0;
        this.R = c5730lH1;
        this.S = c3639dU;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C5042ii0 c5042ii0 = this.Q;
                V93.d(this.S, this.T, AbstractC1329Mu.h("req:", c5042ii0.a), new C6381ni0(this.R, c5042ii0, null, 0));
                break;
            default:
                C5042ii0 c5042ii1 = this.Q;
                V93.d(this.S, this.T, AbstractC1329Mu.h("req:", c5042ii1.a), new C6381ni0(this.R, c5042ii1, null, 1));
                break;
        }
        return UG2.a;
    }
}
