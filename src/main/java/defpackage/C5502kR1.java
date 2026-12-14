package defpackage;

import java.util.List;

/* JADX INFO: renamed from: kR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5502kR1 extends AbstractC4710hU {
    public NR1 R;
    public String S;
    public String T;
    public List U;
    public String V;
    public /* synthetic */ Object W;
    public final /* synthetic */ NR1 X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5502kR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = nr1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return NR1.a(this, this.X, null);
    }
}
