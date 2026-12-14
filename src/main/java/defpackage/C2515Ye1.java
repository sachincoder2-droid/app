package defpackage;

/* JADX INFO: renamed from: Ye1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2515Ye1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2515Ye1(int i, boolean z, long j, InterfaceC0035Ai0 interfaceC0035Ai0, int i2) {
        super(2);
        this.P = i;
        this.Q = z;
        this.R = j;
        this.S = interfaceC0035Ai0;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.T | 1);
        long j = this.R;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.S;
        AbstractC7534s13.c(this.P, this.Q, j, interfaceC0035Ai0, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
