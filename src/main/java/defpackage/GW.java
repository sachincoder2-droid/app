package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class GW extends AbstractC4710hU {
    public Object R;
    public Object S;
    public Serializable T;
    public C5766lQ1 U;
    public boolean V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ PW Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GW(PW pw, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = pw;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return PW.e(this.Y, false, this);
    }
}
