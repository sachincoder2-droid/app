package defpackage;

/* JADX INFO: renamed from: sU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7655sU extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4901iA2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7655sU(C4901iA2 c4901iA2, int i) {
        super(1);
        this.P = i;
        this.Q = c4901iA2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return new P2(this.Q, 5);
            default:
                long j = ((C1935Sp1) obj).a;
                this.Q.t();
                return UG2.a;
        }
    }
}
