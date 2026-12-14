package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: f71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4081f71 extends AbstractC4710hU {
    public MayaForegroundService R;
    public C5706lB1 S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4081f71(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return MayaForegroundService.H0(this, this.U, null);
    }
}
