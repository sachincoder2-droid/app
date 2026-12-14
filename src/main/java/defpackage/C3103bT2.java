package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: bT2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3103bT2 extends AbstractC4710hU {
    public Object R;
    public Object S;
    public Object T;
    public String U;
    public AccessibilityNodeInfo V;
    public boolean W;
    public /* synthetic */ Object X;
    public final /* synthetic */ ET2 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3103bT2(ET2 et2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = et2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.e(this, null, false);
    }
}
