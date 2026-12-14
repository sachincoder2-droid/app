package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class P81 extends AbstractC4710hU {
    public MayaForegroundService R;
    public Context S;
    public C4561gv1 T;
    public List U;
    public List V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MayaForegroundService X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P81(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return MayaForegroundService.o1(this.X, this);
    }
}
