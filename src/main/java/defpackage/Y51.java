package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class Y51 extends AbstractC4710hU {
    public Object R;
    public Object S;
    public Object T;
    public Object U;
    public InterfaceC0460Ek1 V;
    public boolean W;
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ MayaForegroundService Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y51(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Z = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        GD0 gd0 = MayaForegroundService.T5;
        return this.Z.R2(null, false, 0L, this);
    }
}
