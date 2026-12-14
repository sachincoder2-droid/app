package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class Y81 extends AbstractC4710hU {
    public MayaForegroundService R;
    public Object S;
    public Object T;
    public C6724p01 U;
    public long V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MayaForegroundService X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y81(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        GD0 gd0 = MayaForegroundService.T5;
        return this.X.d4(this);
    }
}
