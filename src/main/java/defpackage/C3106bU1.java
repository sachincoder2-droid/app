package defpackage;

import java.util.List;

/* JADX INFO: renamed from: bU1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3106bU1 extends AbstractC4710hU {
    public C4176fU1 R;
    public String S;
    public VT1 T;
    public List U;
    public List V;
    public boolean W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C4176fU1 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3106bU1(C4176fU1 c4176fU1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = c4176fU1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return C4176fU1.a(this.Y, null, false, this);
    }
}
