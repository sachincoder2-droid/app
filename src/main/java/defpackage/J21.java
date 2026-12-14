package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class J21 extends AbstractC4710hU {
    public MayaForegroundService R;
    public C3937eb1 S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J21(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return MayaForegroundService.s(this, null, this.U);
    }
}
