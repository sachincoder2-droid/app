package defpackage;

/* JADX INFO: renamed from: si, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7719si extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ W8 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7719si() {
        super(2);
        this.P = 0;
        this.Q = C8289uq0.b0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                return Integer.valueOf(this.Q.a(0, ((Number) obj).intValue(), (EnumC8144uI0) obj2));
            default:
                int i = (int) (((C3568dC0) obj).a >> 32);
                return new WB0(Kf3.a(this.Q.a(0, i, (EnumC8144uI0) obj2), 0));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7719si(W8 w8) {
        super(2);
        this.P = 1;
        this.Q = w8;
    }
}
