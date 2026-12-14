package defpackage;

/* JADX INFO: renamed from: Te1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1995Te1 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ C2203Ve1 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1995Te1(C2203Ve1 c2203Ve1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = c2203Ve1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        Object objO = this.S.o(this);
        return objO == XU.O ? objO : new OU1(objO);
    }
}
