package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KD1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ InterfaceC0139Bi0 P;
    public final /* synthetic */ char Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KD1(InterfaceC0139Bi0 interfaceC0139Bi0, char c) {
        super(0);
        this.P = interfaceC0139Bi0;
        this.Q = c;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        this.P.k(Character.valueOf(this.Q));
        return UG2.a;
    }
}
