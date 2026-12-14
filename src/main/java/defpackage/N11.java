package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class N11 extends AbstractC4710hU {
    public MayaForegroundService R;
    public String S;
    public C9032xc2 T;
    public String U;
    public long V;
    public long W;
    public /* synthetic */ Object X;
    public final /* synthetic */ MayaForegroundService Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N11(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        GD0 gd0 = MayaForegroundService.T5;
        return this.Y.D1(null, this);
    }
}
