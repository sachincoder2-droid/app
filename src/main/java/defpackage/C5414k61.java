package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: k61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5414k61 extends AbstractC4710hU {
    public MayaForegroundService R;
    public String S;
    public String T;
    public String U;
    public /* synthetic */ Object V;
    public final /* synthetic */ MayaForegroundService W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5414k61(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.W = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return MayaForegroundService.n0(this.W, null, null, this);
    }
}
