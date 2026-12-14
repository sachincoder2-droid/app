package defpackage;

/* JADX INFO: renamed from: qe1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7166qe1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ double P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7166qe1(double d) {
        super(1);
        this.P = d;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        return Boolean.valueOf(((C6898pe1) obj).b >= this.P - 0.001d);
    }
}
