package defpackage;

/* JADX INFO: renamed from: Sr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1942Sr0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1942Sr0(int i, long j, boolean z) {
        super(2);
        this.P = j;
        this.Q = z;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.R | 1);
        AbstractC2670Zr0.a(this.P, this.Q, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
