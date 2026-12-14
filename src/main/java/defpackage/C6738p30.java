package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: p30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6738p30 extends AbstractC4710hU {
    public C7006q30 R;
    public String S;
    public String T;
    public JSONObject U;
    public String V;
    public K42 W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C7006q30 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6738p30(C7006q30 c7006q30, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = c7006q30;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return C7006q30.d(this.Y, null, null, false, this);
    }
}
