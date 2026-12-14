package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: c91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3288c91 extends AbstractC4710hU {
    public MayaForegroundService R;
    public String S;
    public String T;
    public E32 U;
    public Object V;
    public long W;
    public long X;
    public long Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ MayaForegroundService a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3288c91(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.a0 = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.Z = obj;
        this.b0 |= Integer.MIN_VALUE;
        return MayaForegroundService.r1(this.a0, 0L, null, null, this);
    }
}
