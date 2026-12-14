package defpackage;

/* JADX INFO: renamed from: ga, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4466ga extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6366nf0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4466ga(C6366nf0 c6366nf0, int i) {
        super(1);
        this.P = i;
        this.Q = c6366nf0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                Boolean boolI = N83.i((C0751Hf0) obj, this.Q.a);
                return Boolean.valueOf(boolI != null ? boolI.booleanValue() : true);
            default:
                Boolean boolI2 = N83.i((C0751Hf0) obj, this.Q.a);
                return Boolean.valueOf(boolI2 != null ? boolI2.booleanValue() : true);
        }
    }
}
