package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC8620w42 S;
    public C3644dV0 T;
    public String U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ InterfaceC8620w42 X;
    public final /* synthetic */ C3644dV0 Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VU0(C9424z42 c9424z42, C3644dV0 c3644dV0, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = c9424z42;
        this.Y = c3644dV0;
        this.Z = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((VU0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        VU0 vu0 = new VU0((C9424z42) this.X, this.Y, this.Z, interfaceC4174fU);
        vu0.W = obj;
        return vu0;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3644dV0 c3644dV0;
        String str;
        InterfaceC8620w42 interfaceC8620w42;
        InterfaceC8620w42 interfaceC8620w43;
        Throwable th;
        Object nu1;
        XU xu = XU.O;
        int i = this.V;
        Object obj2 = null;
        try {
            if (i == 0) {
                Gg3.i(obj);
                this.W = (WU) this.W;
                InterfaceC8620w42 interfaceC8620w44 = this.X;
                this.S = interfaceC8620w44;
                C3644dV0 c3644dV1 = this.Y;
                this.T = c3644dV1;
                String str2 = this.Z;
                this.U = str2;
                this.V = 1;
                C9424z42 c9424z42 = (C9424z42) interfaceC8620w44;
                if (c9424z42.a(this) == xu) {
                    return xu;
                }
                c3644dV0 = c3644dV1;
                str = str2;
                interfaceC8620w42 = c9424z42;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC8620w43 = (InterfaceC8620w42) this.W;
                    try {
                        Gg3.i(obj);
                        interfaceC8620w43 = interfaceC8620w43;
                        nu1 = (C0029Ag2) obj;
                        interfaceC8620w43 = interfaceC8620w43;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            nu1 = new NU1(th);
                            interfaceC8620w43 = interfaceC8620w43;
                        } finally {
                            ((C9424z42) interfaceC8620w43).c();
                        }
                    }
                    if (nu1 instanceof NU1) {
                        obj2 = nu1;
                    }
                    return (C0029Ag2) obj2;
                }
                str = this.U;
                c3644dV0 = this.T;
                InterfaceC8620w42 interfaceC8620w45 = this.S;
                Gg3.i(obj);
                interfaceC8620w42 = interfaceC8620w45;
            }
            this.W = interfaceC8620w42;
            this.S = null;
            this.T = null;
            this.U = null;
            this.V = 2;
            Object objG = c3644dV0.g(str, this);
            if (objG == xu) {
                return xu;
            }
            interfaceC8620w43 = interfaceC8620w42;
            obj = objG;
            nu1 = (C0029Ag2) obj;
            interfaceC8620w43 = interfaceC8620w43;
            if (nu1 instanceof NU1) {
                obj2 = nu1;
            }
            return (C0029Ag2) obj2;
        } catch (Throwable th3) {
            interfaceC8620w43 = interfaceC8620w42;
            th = th3;
            nu1 = new NU1(th);
            interfaceC8620w43 = interfaceC8620w43;
        }
    }
}
