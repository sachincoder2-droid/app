package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class B41 extends AbstractC4710hU {
    public MayaForegroundService R;
    public C1172Lg1 S;
    public EnumC3210bs0 T;
    public String U;
    public TW0 V;
    public MayaForegroundService W;
    public /* synthetic */ Object X;
    public final /* synthetic */ MayaForegroundService Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B41(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return MayaForegroundService.c0(this.Y, null, null, this);
    }
}
