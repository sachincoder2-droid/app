package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: cU1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3373cU1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C4176fU1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3373cU1(C4176fU1 c4176fU1, String str, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c4176fU1;
        this.U = str;
        this.V = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3373cU1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3373cU1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C4176fU1 c4176fU1 = this.T;
                String str = this.U;
                boolean z = this.V;
                this.S = 1;
                if (C4176fU1.a(c4176fU1, str, z, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String str2 = this.T.i;
            if (str2 != null) {
                this.T.d.d(str2, "failed", "Research beech me ruk gayi: " + e2.getMessage());
            }
            this.T.g.i(Boolean.FALSE, this.U, "Research beech me ruk gayi: " + e2.getMessage());
        }
        return UG2.a;
    }
}
