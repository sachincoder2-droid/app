package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: sX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7670sX2 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ List P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ SimpleDateFormat R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7670sX2(List list, long j, SimpleDateFormat simpleDateFormat, InterfaceC6123mk1 interfaceC6123mk1) {
        super(4);
        this.P = list;
        this.Q = j;
        this.R = simpleDateFormat;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        GJ0 gj0 = (GJ0) obj;
        int iIntValue = ((Number) obj2).intValue();
        C7639sQ c7639sQ = (C7639sQ) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (c7639sQ.g(gj0) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= c7639sQ.e(iIntValue) ? 32 : 16;
        }
        if ((i & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C5911ly1 c5911ly1 = (C5911ly1) this.P.get(iIntValue);
            c7639sQ.b0(-1092367860);
            JJ2 jj2 = (JJ2) c5911ly1.O;
            int iIntValue3 = ((Number) c5911ly1.P).intValue();
            String str = this.R.format(new Date(jj2.e));
            c7639sQ.b0(-35235813);
            boolean zG = c7639sQ.g(jj2);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C7038q92(26, jj2, this.S);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC7534s13.d(jj2, iIntValue3, this.Q, str, (InterfaceC0035Ai0) objQ, c7639sQ, 0);
            c7639sQ.r(false);
        }
        return UG2.a;
    }
}
