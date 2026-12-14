package defpackage;

/* JADX INFO: renamed from: dd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3678dd extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3678dd(Object obj, int i) {
        super(1);
        this.P = i;
        this.Q = obj;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return Boolean.valueOf(AbstractC2894ag3.b(obj, this.Q));
            case 1:
                ((Number) obj).intValue();
                return this.Q;
            case 2:
                ((Number) obj).intValue();
                return this.Q;
            default:
                ((Number) obj).intValue();
                return this.Q;
        }
    }
}
