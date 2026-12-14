package defpackage;

/* JADX INFO: renamed from: ja, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5268ja extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5268ja(int i, int i2) {
        super(1);
        this.P = i2;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws Throwable {
        switch (this.P) {
            case 0:
                Boolean boolI = N83.i((C0751Hf0) obj, this.Q);
                return Boolean.valueOf(boolI != null ? boolI.booleanValue() : false);
            case 1:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                C0675Gm0.y(interfaceC2990b30, this.Q, 0L, C2088Ub2.d(interfaceC2990b30.d()), 0.0f, 0.0f, 0.0f, 0.0f, 240);
                return UG2.a;
            case 2:
                ((Number) obj).intValue();
                throw new IndexOutOfBoundsException(AbstractC3708dj.k(new StringBuilder("Collection doesn't contain element at index "), this.Q, '.'));
            default:
                Boolean boolI2 = N83.i((C0751Hf0) obj, this.Q);
                return Boolean.valueOf(boolI2 != null ? boolI2.booleanValue() : false);
        }
    }
}
