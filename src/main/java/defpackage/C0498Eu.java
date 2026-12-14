package defpackage;

/* JADX INFO: renamed from: Eu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0498Eu extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2505Yc T;
    public final /* synthetic */ float U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ C0602Fu W;
    public final /* synthetic */ InterfaceC5173jC0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0498Eu(C2505Yc c2505Yc, float f, boolean z, C0602Fu c0602Fu, InterfaceC5173jC0 interfaceC5173jC0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2505Yc;
        this.U = f;
        this.V = z;
        this.W = c0602Fu;
        this.X = interfaceC5173jC0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0498Eu) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0498Eu(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC5173jC0 c7170qf0;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C2505Yc c2505Yc = this.T;
            float f = ((K10) c2505Yc.e.getValue()).O;
            float f2 = this.U;
            if (!K10.a(f, f2)) {
                if (this.V) {
                    float f3 = ((K10) c2505Yc.e.getValue()).O;
                    C0602Fu c0602Fu = this.W;
                    if (K10.a(f3, c0602Fu.b)) {
                        c7170qf0 = new BK1(0L);
                    } else if (K10.a(f3, c0602Fu.d)) {
                        c7170qf0 = new C7493rs0();
                    } else {
                        c7170qf0 = K10.a(f3, c0602Fu.c) ? new C7170qf0() : null;
                    }
                    this.S = 2;
                    if (L40.a(c2505Yc, f2, c7170qf0, this.X, this) == xu) {
                        return xu;
                    }
                } else {
                    K10 k10 = new K10(f2);
                    this.S = 1;
                    if (c2505Yc.e(this, k10) == xu) {
                        return xu;
                    }
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
