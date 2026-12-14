package defpackage;

/* JADX INFO: renamed from: tL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7888tL0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ JK0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7888tL0(C7081qK0 c7081qK0, long j, JK0 jk0, int i) {
        super(0);
        this.P = i;
        this.Q = c7081qK0;
        this.R = j;
        this.S = jk0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                FL0.e((C7081qK0) this.Q, this.R, this.S, NK0.V);
                break;
            case 1:
                FL0.e((C7081qK0) this.Q, this.R, this.S, NK0.W);
                break;
            default:
                FL0.e((C7081qK0) this.Q, this.R, this.S, NK0.S);
                break;
        }
        return UG2.a;
    }
}
