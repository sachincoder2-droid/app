package defpackage;

/* JADX INFO: renamed from: ct1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3482ct1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ long R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3482ct1(long j, boolean z, boolean z2) {
        super(1);
        float f = AbstractC7231qt1.a;
        this.P = z;
        this.Q = z2;
        this.R = j;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        if (this.P && this.Q) {
            float fB = C2088Ub2.b(interfaceC2990b30.d()) / 2.0f;
            for (int i = 1; i < 4; i++) {
                float f = i;
                float fC = (interfaceC2990b30.C(AbstractC7231qt1.n) * f) / 3.0f;
                float f2 = (-fC) / 2.0f;
                float f3 = (fC / 2.0f) + fB;
                InterfaceC2990b30.d0(interfaceC2990b30, C8427vM.b(0.16f / f, this.R), R73.a(f2, f2), AbstractC4986iW.a(C2088Ub2.d(interfaceC2990b30.d()) + fC, C2088Ub2.b(interfaceC2990b30.d()) + fC), AbstractC6923pj1.a(f3, f3), new C8279un2(fC, 0.0f, 0, 0, null, 30), 224);
            }
        }
        return UG2.a;
    }
}
