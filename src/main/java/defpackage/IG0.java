package defpackage;

import android.os.PowerManager;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class IG0 extends AbstractC4710hU {
    public Object R;
    public Object S;
    public PowerManager.WakeLock T;
    public MayaAccessibilityService U;
    public /* synthetic */ Object V;
    public final /* synthetic */ OG0 W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IG0(OG0 og0, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.W = og0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return this.W.c(null, this);
    }
}
