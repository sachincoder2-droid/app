package defpackage;

import org.json.JSONException;

/* JADX INFO: renamed from: l10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5656l10 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public int S;
    public final /* synthetic */ C6996q10 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5656l10(C6996q10 c6996q10, String str, String str2, String str3, String str4, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.T = c6996q10;
        this.U = str;
        this.V = str2;
        this.W = str3;
        this.X = str4;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String str = this.W;
        String str2 = this.X;
        return new C5656l10(this.T, this.U, this.V, str, str2, (InterfaceC4174fU) obj).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = C6996q10.d(this.T, this.U, this.V, this.W, this.X, this);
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
