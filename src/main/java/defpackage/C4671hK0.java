package defpackage;

/* JADX INFO: renamed from: hK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4671hK0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5205jK0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4671hK0(C5205jK0 c5205jK0, int i) {
        super(1);
        this.P = i;
        this.Q = c5205jK0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                SJ0 sj0 = (SJ0) this.Q.b0.a();
                int iA = sj0.a();
                int i = 0;
                while (i < iA) {
                    if (sj0.getKey(i).equals(obj)) {
                        return Integer.valueOf(i);
                    }
                    i++;
                }
                i = -1;
                return Integer.valueOf(i);
            default:
                int iIntValue = ((Number) obj).intValue();
                C5205jK0 c5205jK0 = this.Q;
                SJ0 sj1 = (SJ0) c5205jK0.b0.a();
                if (iIntValue >= 0 && iIntValue < sj1.a()) {
                    AbstractC5030if3.f(c5205jK0.E0(), null, 0, new C4939iK0(c5205jK0, iIntValue, null), 3);
                    return Boolean.TRUE;
                }
                StringBuilder sbH = AbstractC6079mb1.h("Can't scroll to index ", iIntValue, ", it is out of bounds [0, ");
                sbH.append(sj1.a());
                sbH.append(')');
                throw new IllegalArgumentException(sbH.toString().toString());
        }
    }
}
