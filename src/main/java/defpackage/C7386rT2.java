package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: renamed from: rT2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7386rT2 extends AbstractC4710hU {
    public ET2 R;
    public MayaAccessibilityService S;
    public String T;
    public Object U;
    public AccessibilityNodeInfo V;
    public C5766lQ1 W;
    public boolean X;
    public boolean Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ ET2 b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7386rT2(ET2 et2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.b0 = et2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.a0 = obj;
        this.c0 |= Integer.MIN_VALUE;
        return this.b0.K(null, null, false, false, this);
    }
}
