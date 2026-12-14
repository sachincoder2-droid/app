package defpackage;

import android.view.View;
import com.getmaya.android.R;

/* JADX INFO: renamed from: xV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9002xV2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ HO1 T;
    public final /* synthetic */ View U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9002xV2(HO1 ho1, View view, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = ho1;
        this.U = view;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9002xV2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9002xV2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        HO1 ho1 = this.T;
        View view = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                this.S = 1;
                Object objE = AbstractC7301r83.e(ho1.r, new DO1(2, null), this);
                if (objE != xu) {
                    objE = ug2;
                }
                if (objE == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            if (FV2.b(view) == ho1) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            return ug2;
        } catch (Throwable th) {
            if (FV2.b(view) == ho1) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            throw th;
        }
    }
}
