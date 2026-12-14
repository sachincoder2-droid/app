package defpackage;

import com.getmaya.android.ui.facelock.WatchmanActivity;

/* JADX INFO: loaded from: classes.dex */
public final class DR2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ WatchmanActivity T;
    public final /* synthetic */ IR2 U;
    public final /* synthetic */ byte[] V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DR2(WatchmanActivity watchmanActivity, IR2 ir2, byte[] bArr, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = watchmanActivity;
        this.U = ir2;
        this.V = bArr;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DR2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new DR2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (WatchmanActivity.n(this.T, this.U, this.V, this) == xu) {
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
