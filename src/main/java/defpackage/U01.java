package defpackage;

import android.content.Context;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class U01 extends AbstractC4710hU {
    public Context R;
    public String S;
    public MayaAccessibilityService T;
    public long U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C2713a11 W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U01(C2713a11 c2713a11, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.W = c2713a11;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return this.W.h(this, null, null);
    }
}
