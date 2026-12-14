package defpackage;

/* JADX INFO: renamed from: gl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4519gl extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ C2240Vn2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4519gl(boolean z, String str, String str2, C2240Vn2 c2240Vn2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = z;
        this.V = str;
        this.W = str2;
        this.X = c2240Vn2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4519gl) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4519gl c4519gl = new C4519gl(this.U, this.V, this.W, this.X, interfaceC4174fU);
        c4519gl.T = obj;
        return c4519gl;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C2240Vn2 c2240Vn2 = this.X;
                boolean z = this.U;
                String str = this.V;
                String str2 = this.W;
                if (z) {
                    nu1 = new C7461rk0("", C7461rk0.p, 0, false, false, 60).c(str, str2);
                } else {
                    this.S = 1;
                    obj = c2240Vn2.o(str, str2, this);
                    if (obj == xu) {
                        return xu;
                    }
                }
                if (nu1 instanceof NU1) {
                    return null;
                }
                return nu1;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            nu1 = (String) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
