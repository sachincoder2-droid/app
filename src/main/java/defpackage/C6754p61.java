package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: p61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6754p61 extends AbstractC4710hU {
    public MayaForegroundService R;
    public C3937eb1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaForegroundService V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6754p61(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return MayaForegroundService.r0(this, null, this.V);
    }
}
