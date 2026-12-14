package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: p51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6749p51 extends AbstractC4710hU {
    public MayaForegroundService R;
    public Object S;
    public Context T;
    public long U;
    public long V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MayaForegroundService X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6749p51(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return MayaForegroundService.h0(this.X, 0L, null, this);
    }
}
