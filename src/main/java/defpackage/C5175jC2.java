package defpackage;

/* JADX INFO: renamed from: jC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5175jC2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5443kC2 Q;
    public final /* synthetic */ C7131qW2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5175jC2(C5443kC2 c5443kC2, C7131qW2 c7131qW2, int i) {
        super(1);
        this.P = i;
        this.Q = c5443kC2;
        this.R = c7131qW2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return C5443kC2.a(this.Q, (C4105fC2) obj, this.R);
            default:
                return C5443kC2.a(this.Q, (C4105fC2) obj, this.R);
        }
    }
}
