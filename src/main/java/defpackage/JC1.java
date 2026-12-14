package defpackage;

import android.content.Intent;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class JC1 extends AbstractC4710hU {
    public Object R;
    public Object S;
    public Serializable T;
    public String U;
    public Intent V;
    public C5766lQ1 W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C3038bD1 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JC1(C3038bD1 c3038bD1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = c3038bD1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.m(null, null, this);
    }
}
