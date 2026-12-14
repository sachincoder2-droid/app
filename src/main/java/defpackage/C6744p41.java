package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: p41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6744p41 extends AbstractC4710hU {
    public C7844tA0 R;
    public S72 S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6744p41(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        GD0 gd0 = MayaForegroundService.T5;
        return this.U.w2(null, this);
    }
}
