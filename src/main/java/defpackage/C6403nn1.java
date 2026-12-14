package defpackage;

/* JADX INFO: renamed from: nn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6403nn1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ float P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6403nn1(float f, float f2, float f3, long j, long j2) {
        super(1);
        this.P = f;
        this.Q = f2;
        this.R = f3;
        this.S = j;
        this.T = j2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float f = this.P;
        long jA = AbstractC6923pj1.a(interfaceC2990b30.C(f), interfaceC2990b30.C(f));
        float fC = interfaceC2990b30.C(this.Q);
        float fMax = Math.max(interfaceC2990b30.C(this.R), 0.1f);
        AbstractC7296r73.a(interfaceC2990b30, R73.a(fC, fC), jA, this.S, fMax);
        float f2 = -fC;
        AbstractC7296r73.a(interfaceC2990b30, R73.a(f2, f2), jA, this.T, fMax);
        return UG2.a;
    }
}
