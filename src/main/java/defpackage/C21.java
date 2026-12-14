package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class C21 extends AbstractC4710hU {
    public MayaForegroundService R;
    public C7409rZ1 S;
    public String T;
    public Context U;
    public C7409rZ1 V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ MayaForegroundService Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        GD0 gd0 = MayaForegroundService.T5;
        return this.Y.T1(null, null, this);
    }
}
