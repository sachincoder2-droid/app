package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LD1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ char P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LD1(char c) {
        super(2);
        this.P = c;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            MD1.j(0, c7639sQ, String.valueOf(this.P));
        }
        return UG2.a;
    }
}
