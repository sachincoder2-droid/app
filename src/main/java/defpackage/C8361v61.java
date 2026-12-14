package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: v61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8361v61 extends AbstractC4710hU {
    public MayaForegroundService R;
    public EnumC0871Ij0 S;
    public String T;
    public boolean U;
    public long V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MayaForegroundService X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8361v61(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return MayaForegroundService.t0(this.X, this);
    }
}
