package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class M11 extends AbstractC4710hU {
    public MayaForegroundService R;
    public EnumC0914Iu S;
    public String T;
    public C1018Ju U;
    public String V;
    public long W;
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ MayaForegroundService Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M11(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Z = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        GD0 gd0 = MayaForegroundService.T5;
        return this.Z.C1(null, 0, 0L, null, this);
    }
}
