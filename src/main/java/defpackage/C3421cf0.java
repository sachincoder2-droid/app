package defpackage;

/* JADX INFO: renamed from: cf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3421cf0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int[] Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3421cf0(int[] iArr, int i) {
        super(3);
        this.P = i;
        this.Q = iArr;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                int iIntValue = ((Number) obj2).intValue();
                ((Number) obj3).intValue();
                return Integer.valueOf(this.Q[iIntValue]);
            default:
                int iIntValue2 = ((Number) obj2).intValue();
                ((Number) obj3).intValue();
                return Integer.valueOf(this.Q[iIntValue2]);
        }
    }
}
