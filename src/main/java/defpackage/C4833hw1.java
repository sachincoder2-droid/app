package defpackage;

/* JADX INFO: renamed from: hw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4833hw1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ C1703Qj1 R;
    public final /* synthetic */ C1041Jz2 S;
    public final /* synthetic */ E92 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4833hw1(boolean z, boolean z2, C1703Qj1 c1703Qj1, C1041Jz2 c1041Jz2, E92 e92) {
        super(2);
        this.P = z;
        this.Q = z2;
        this.R = c1703Qj1;
        this.S = c1041Jz2;
        this.T = e92;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C4565gw1.a.a(this.P, this.Q, this.R, null, this.S, this.T, 0.0f, 0.0f, c7639sQ, 100663296, 200);
        }
        return UG2.a;
    }
}
