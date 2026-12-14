package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: r41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7279r41 extends AbstractC4710hU {
    public MayaForegroundService R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7279r41(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        GD0 gd0 = MayaForegroundService.T5;
        return this.T.z2(0L, false, this);
    }
}
