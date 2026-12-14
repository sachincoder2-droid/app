package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AU extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C3875eM0 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ C8382vA2 S;
    public final /* synthetic */ C6775pA2 T;
    public final /* synthetic */ C8593vz0 U;
    public final /* synthetic */ InterfaceC2247Vp1 V;
    public final /* synthetic */ C4901iA2 W;
    public final /* synthetic */ WU X;
    public final /* synthetic */ C0490Es Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AU(C3875eM0 c3875eM0, boolean z, boolean z2, C8382vA2 c8382vA2, C6775pA2 c6775pA2, C8593vz0 c8593vz0, InterfaceC2247Vp1 interfaceC2247Vp1, C4901iA2 c4901iA2, WU wu, C0490Es c0490Es) {
        super(1);
        this.P = c3875eM0;
        this.Q = z;
        this.R = z2;
        this.S = c8382vA2;
        this.T = c6775pA2;
        this.U = c8593vz0;
        this.V = interfaceC2247Vp1;
        this.W = c4901iA2;
        this.X = wu;
        this.Y = c0490Es;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        HA2 ha2D;
        EnumC0647Gf0 enumC0647Gf0 = (EnumC0647Gf0) obj;
        C3875eM0 c3875eM0 = this.P;
        if (c3875eM0.b() != enumC0647Gf0.a()) {
            c3875eM0.f.setValue(Boolean.valueOf(enumC0647Gf0.a()));
            if (c3875eM0.b() && this.Q && !this.R) {
                AbstractC7404rY0.f(this.S, c3875eM0, this.T, this.U, this.V);
            } else {
                AbstractC7404rY0.e(c3875eM0);
            }
            if (enumC0647Gf0.a() && (ha2D = c3875eM0.d()) != null) {
                AbstractC5030if3.f(this.X, null, 0, new C9531zU(this.Y, this.T, this.P, ha2D, this.V, null), 3);
            }
            if (!enumC0647Gf0.a()) {
                this.W.g(null);
            }
        }
        return UG2.a;
    }
}
