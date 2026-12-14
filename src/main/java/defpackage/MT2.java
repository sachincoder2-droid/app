package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MT2 extends AbstractC4710hU {
    public QT2 R;
    public List S;
    public boolean T;
    public /* synthetic */ Object U;
    public final /* synthetic */ QT2 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MT2(QT2 qt2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = qt2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.d(null, false, 0, null, false, null, this);
    }
}
