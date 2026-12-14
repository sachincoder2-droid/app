package defpackage;

import android.content.Intent;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class SP1 extends AbstractC4710hU {
    public ZP1 R;
    public MayaAccessibilityService S;
    public String T;
    public Object U;
    public Intent V;
    public boolean W;
    public /* synthetic */ Object X;
    public final /* synthetic */ ZP1 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SP1(ZP1 zp1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = zp1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.j(null, null, this);
    }
}
