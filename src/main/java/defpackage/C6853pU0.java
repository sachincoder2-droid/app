package defpackage;

import com.getmaya.android.MainActivity;

/* JADX INFO: renamed from: pU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6853pU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MainActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6853pU0(MainActivity mainActivity, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mainActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6853pU0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6853pU0(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WM0 wm0 = this.T.i0;
            if (wm0 == null) {
                wm0 = null;
            }
            this.S = 1;
            if (WM0.B(wm0, false, this, 3) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
