package defpackage;

/* JADX INFO: renamed from: od, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6623od extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ OE2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6623od(OE2 oe2, int i) {
        super(0);
        this.P = i;
        this.Q = oe2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                OE2 oe2 = this.Q;
                Object objC = oe2.c();
                Z60 z60 = Z60.Q;
                return Boolean.valueOf(objC == z60 && oe2.d.getValue() == z60);
            default:
                return Long.valueOf(this.Q.b());
        }
    }
}
