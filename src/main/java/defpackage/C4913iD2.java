package defpackage;

/* JADX INFO: renamed from: iD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4913iD2 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ C6787pD2 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4913iD2(C6787pD2 c6787pD2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = c6787pD2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.h(this);
    }
}
