package defpackage;

/* JADX INFO: renamed from: j02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5117j02 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5117j02(int i, boolean z, boolean z2, boolean z3) {
        super(2);
        this.P = z;
        this.Q = z2;
        this.R = z3;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.S | 1);
        boolean z = this.Q;
        boolean z2 = this.R;
        AbstractC7718sh3.h(this.P, z, z2, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
