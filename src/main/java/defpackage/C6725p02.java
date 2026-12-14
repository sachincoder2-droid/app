package defpackage;

import java.util.List;

/* JADX INFO: renamed from: p02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6725p02 extends AbstractC4710hU {
    public Object R;
    public String S;
    public List T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C7260r02 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6725p02(C7260r02 c7260r02, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = c7260r02;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.b(null, null, this);
    }
}
