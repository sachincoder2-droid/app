package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: pY2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6871pY2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C4696hQ1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ C5498kQ1 R;
    public final /* synthetic */ InterfaceC2469Xt S;
    public final /* synthetic */ C5498kQ1 T;
    public final /* synthetic */ C5498kQ1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6871pY2(C4696hQ1 c4696hQ1, long j, C5498kQ1 c5498kQ1, C3349cO1 c3349cO1, C5498kQ1 c5498kQ2, C5498kQ1 c5498kQ3) {
        super(2);
        this.P = c4696hQ1;
        this.Q = j;
        this.R = c5498kQ1;
        this.S = c3349cO1;
        this.T = c5498kQ2;
        this.U = c5498kQ3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws IOException {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue == 1) {
            C4696hQ1 c4696hQ1 = this.P;
            if (c4696hQ1.O) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            c4696hQ1.O = true;
            if (jLongValue < this.Q) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            C5498kQ1 c5498kQ1 = this.R;
            long jY = c5498kQ1.O;
            InterfaceC2469Xt interfaceC2469Xt = this.S;
            if (jY == 4294967295L) {
                jY = interfaceC2469Xt.Y();
            }
            c5498kQ1.O = jY;
            C5498kQ1 c5498kQ2 = this.T;
            c5498kQ2.O = c5498kQ2.O == 4294967295L ? interfaceC2469Xt.Y() : 0L;
            C5498kQ1 c5498kQ3 = this.U;
            c5498kQ3.O = c5498kQ3.O == 4294967295L ? interfaceC2469Xt.Y() : 0L;
        }
        return UG2.a;
    }
}
