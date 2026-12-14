package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: h91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4627h91 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4627h91(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return MayaForegroundService.s1(this.S, null, null, this);
    }
}
