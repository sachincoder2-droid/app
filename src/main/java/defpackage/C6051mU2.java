package defpackage;

import org.json.JSONException;

/* JADX INFO: renamed from: mU2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6051mU2 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public int S;
    public final /* synthetic */ C7658sU2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6051mU2(C7658sU2 c7658sU2, String str, String str2, String str3, boolean z, boolean z2, boolean z3, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.T = c7658sU2;
        this.U = str;
        this.V = str2;
        this.W = str3;
        this.X = z;
        this.Y = z2;
        this.Z = z3;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z = this.Y;
        boolean z2 = this.Z;
        return new C6051mU2(this.T, this.U, this.V, this.W, this.X, z, z2, (InterfaceC4174fU) obj).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            if (ZS1.c(this.T.i, this.U)) {
                return AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Ye screenshot '"), this.V, "' ko abhi bheji hi thi — dobara nahi bhej rahi (repeat rok diya)."), true);
            }
            this.S = 1;
            obj = C7658sU2.d(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
