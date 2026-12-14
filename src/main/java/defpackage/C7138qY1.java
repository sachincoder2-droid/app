package defpackage;

/* JADX INFO: renamed from: qY1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7138qY1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7138qY1(long j, boolean z, boolean z2, int i) {
        super(2);
        this.P = j;
        this.Q = z;
        this.R = z2;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.S | 1);
        boolean z = this.Q;
        boolean z2 = this.R;
        AbstractC5307jh3.k(this.P, z, z2, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
