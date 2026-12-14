package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class X11 extends AbstractC4710hU {
    public MayaForegroundService R;
    public Object S;
    public String T;
    public String U;
    public String V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MayaForegroundService X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X11(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return MayaForegroundService.l(this.X, null, null, this);
    }
}
