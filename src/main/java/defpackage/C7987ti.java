package defpackage;

/* JADX INFO: renamed from: ti, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7987ti extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C1309Mp Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7987ti(C1309Mp c1309Mp, int i) {
        super(2);
        this.P = i;
        this.Q = c1309Mp;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                return Integer.valueOf(this.Q.a(0, ((Number) obj).intValue()));
            default:
                return new WB0(Kf3.a(0, this.Q.a(0, (int) (4294967295L & ((C3568dC0) obj).a))));
        }
    }
}
