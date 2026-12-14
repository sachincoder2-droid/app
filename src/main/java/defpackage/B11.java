package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class B11 extends AbstractC4710hU {
    public MayaForegroundService R;
    public List S;
    public String T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaForegroundService V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B11(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return MayaForegroundService.b(this.V, null, this);
    }
}
