package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VR0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ long T;
    public final /* synthetic */ int U;
    public final /* synthetic */ C2505Yc V;
    public final /* synthetic */ C8590vy1 W;
    public final /* synthetic */ C8322uy1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VR0(long j, int i, C2505Yc c2505Yc, C8590vy1 c8590vy1, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = j;
        this.U = i;
        this.V = c2505Yc;
        this.W = c8590vy1;
        this.X = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((VR0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new VR0(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        C8322uy1 c8322uy1 = this.X;
        int i2 = this.U;
        long j = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            C3208br2 c3208br2 = XR0.a;
            c8322uy1.i(i2);
            if (i2 == 6) {
                C7190qj0.b(C7190qj0.a, EnumC8377v92.V, 0.0f, 6);
            }
            return ug2;
        }
        Gg3.i(obj);
        C3208br2 c3208br3 = XR0.a;
        C8590vy1 c8590vy1 = this.W;
        if (j == c8590vy1.h()) {
            c8322uy1.i(i2);
            return ug2;
        }
        c8590vy1.i(j);
        C7190qj0.b(C7190qj0.a, EnumC8377v92.U, 0.0f, 6);
        Float f = new Float(0.0f);
        this.S = 1;
        if (this.V.e(this, f) == xu) {
            return xu;
        }
        UR0 ur0 = new UR0(System.currentTimeMillis(), AbstractC9048xf3.b(j), this.V, this.X, null);
        this.S = 2;
        if (AbstractC8746wY2.h(ur0, this) == xu) {
            return xu;
        }
        C3208br2 c3208br4 = XR0.a;
        c8322uy1.i(i2);
        if (i2 == 6) {
            C7190qj0.b(C7190qj0.a, EnumC8377v92.V, 0.0f, 6);
        }
        return ug2;
    }
}
