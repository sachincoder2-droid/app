package defpackage;

/* JADX INFO: renamed from: ze, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9575ze extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ EnumC0226Ce Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9575ze(EnumC0226Ce enumC0226Ce, C5533kZ0 c5533kZ0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = enumC0226Ce;
        this.R = c5533kZ0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                Pa3.a(this.Q, (C5533kZ0) this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                Pa3.a(this.Q, (C5533kZ0) this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
