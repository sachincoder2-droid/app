package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Yg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2523Yg1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2627Zg1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ int V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2523Yg1(C2627Zg1 c2627Zg1, String str, int i, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2627Zg1;
        this.U = str;
        this.V = i;
        this.W = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2523Yg1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2523Yg1(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C2627Zg1 c2627Zg1 = this.T;
                String str = this.U;
                this.S = 1;
                LinkedHashSet linkedHashSet = C2627Zg1.u;
                if (c2627Zg1.n(str, this) == xu) {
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
            String str2 = this.T.m;
            if (str2 != null) {
                this.T.d.d(str2, "failed", "Mission beech me ruk gaya: " + e2.getMessage());
            }
            C2627Zg1 c2627Zg2 = this.T;
            C3004b6 c3004b6 = c2627Zg2.l;
            if (c3004b6 == null) {
                c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
            }
            C3004b6 c3004b6A = C3004b6.a(c3004b6, null, 5, AbstractC1329Mu.h("Error: ", e2.getMessage()), null, null, 51);
            c2627Zg2.l = c3004b6A;
            MayaForegroundService.T6.i(c3004b6A);
            this.T.g.k(new C1172Lg1(WD0.Y, AbstractC1329Mu.h("Mission beech me ruk gaya: ", e2.getMessage()), this.T.j, this.U, this.V, this.W, null));
        }
        return UG2.a;
    }
}
