package defpackage;

/* JADX INFO: renamed from: pc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6886pc extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6886pc(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, int i) {
        super(2);
        this.S = interfaceC3170bi1;
        this.R = interfaceC0035Ai0;
        this.Q = z;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC7951ta3.c(Gf3.e(this.T | 1), c7639sQ, this.R, this.S, this.Q);
                break;
            default:
                AbstractC4624h83.i(Gf3.e(this.T | 1), c7639sQ, this.R, this.S, this.Q);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6886pc(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, int i) {
        super(2);
        this.Q = z;
        this.R = interfaceC0035Ai0;
        this.S = interfaceC3170bi1;
        this.T = i;
    }
}
