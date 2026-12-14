package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: hz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4845hz1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public List S;
    public int T;
    public final /* synthetic */ MayaAccessibilityService U;
    public final /* synthetic */ List V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4845hz1(MayaAccessibilityService mayaAccessibilityService, ArrayList arrayList, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaAccessibilityService;
        this.V = arrayList;
        this.W = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4845hz1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4845hz1(this.U, (ArrayList) this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            MayaAccessibilityService mayaAccessibilityService = this.U;
            List list = this.V;
            this.S = list;
            this.T = 1;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(this));
            c2181Uz.w();
            if (!mayaAccessibilityService.l(list, this.W, new MG0(c2181Uz, 1)) && c2181Uz.c()) {
                c2181Uz.l(Boolean.FALSE);
            }
            obj = c2181Uz.u();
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
