package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class B61 extends AbstractC4710hU {
    public MayaForegroundService R;
    public C4074f6 S;
    public C3809e62 T;
    public boolean U;
    public /* synthetic */ Object V;
    public final /* synthetic */ MayaForegroundService W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B61(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.W = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return MayaForegroundService.x0(this.W, false, false, this);
    }
}
