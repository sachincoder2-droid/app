package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: g91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4359g91 extends AbstractC4710hU {
    public MayaForegroundService R;
    public C9140y11 S;
    public C3937eb1 T;
    public int U;
    public long V;
    public long W;
    public /* synthetic */ Object X;
    public final /* synthetic */ MayaForegroundService Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4359g91(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        GD0 gd0 = MayaForegroundService.T5;
        return this.Y.h4(null, this);
    }
}
