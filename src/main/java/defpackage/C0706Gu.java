package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: Gu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0706Gu extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0706Gu(long j, Object obj, InterfaceC0347Di0 interfaceC0347Di0, int i) {
        super(2);
        this.P = i;
        this.Q = j;
        this.R = obj;
        this.S = interfaceC0347Di0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC4227ff3.a(this.Q, ((C7334rG2) c7639sQ.l(AbstractC7602sG2.a)).m, ZF2.m(1327513942, c7639sQ, new S8(6, (InterfaceC1967Sx1) this.R, (InterfaceC0659Gi0) this.S)), c7639sQ, 384);
                }
                break;
            case 1:
                EnumC7059qE2 enumC7059qE2 = (EnumC7059qE2) obj;
                ((Boolean) obj2).getClass();
                if (enumC7059qE2 == EnumC7059qE2.R) {
                    ((FM2) this.R).p(0, System.currentTimeMillis() - this.Q, "agentic: no transcriber reachable", true);
                } else {
                    C5930m21 c5930m21 = ((C3937eb1) this.S).c;
                    J7 j7 = J7.Q;
                    String strName = enumC7059qE2.name();
                    MayaForegroundService mayaForegroundService = c5930m21.a;
                    AbstractC5030if3.f(mayaForegroundService.O, null, 0, new F41(mayaForegroundService, j7, strName, null), 3);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC2184Uz2.b(this.Q, (ZA2) this.R, (InterfaceC0555Fi0) this.S, c7639sQ2, 0);
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0706Gu(C9021xa1 c9021xa1, long j, C3937eb1 c3937eb1) {
        super(2);
        this.P = 1;
        this.R = c9021xa1;
        this.Q = j;
        this.S = c3937eb1;
    }
}
