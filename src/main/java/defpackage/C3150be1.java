package defpackage;

import java.io.File;

/* JADX INFO: renamed from: be1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3150be1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3685de1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC0659Gi0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3150be1(C3685de1 c3685de1, String str, String str2, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3685de1;
        this.U = str;
        this.V = str2;
        this.W = interfaceC0659Gi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3150be1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3150be1(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            File fileC = new T00(this.T.a).c(this.U);
            if (fileC == null) {
                return null;
            }
            if (fileC.length() > 15728640) {
                return new C0020Ae1("file too big");
            }
            String name = fileC.getName();
            byte[] bArrK = AbstractC3946ed0.k(fileC);
            this.S = 1;
            obj = this.T.a(name, "", bArrK, this.V, this.W, this);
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
