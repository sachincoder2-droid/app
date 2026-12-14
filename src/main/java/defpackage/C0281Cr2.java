package defpackage;

/* JADX INFO: renamed from: Cr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0281Cr2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0555Fi0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0281Cr2(long j, long j2, boolean z, JN jn, int i) {
        super(2);
        this.P = j;
        this.Q = j2;
        this.R = z;
        this.S = jn;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.T | 1);
        long j = this.Q;
        JN jn = (JN) this.S;
        AbstractC0385Dr2.c(this.P, j, this.R, jn, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
