package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class OP1 extends AbstractC4710hU {
    public Object R;
    public Object S;
    public Object T;
    public AccessibilityNodeInfo U;
    public boolean V;
    public /* synthetic */ Object W;
    public final /* synthetic */ ZP1 X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OP1(ZP1 zp1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = zp1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.f(null, null, this);
    }
}
