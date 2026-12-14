package defpackage;

/* JADX INFO: renamed from: rD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7320rD0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int[] Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7320rD0(int[] iArr, int i) {
        super(1);
        this.P = i;
        this.Q = iArr;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return Integer.valueOf(this.Q[((Number) obj).intValue()]);
            default:
                long j = ((C3568dC0) obj).a;
                int[] iArr = this.Q;
                iArr[0] = (int) (j >> 32);
                iArr[1] = (int) (j & 4294967295L);
                return UG2.a;
        }
    }
}
