package defpackage;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class YZ0 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YZ0(long j, WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30) {
        super(4);
        this.Q = j;
        this.R = wu;
        this.S = str;
        this.T = c3454cm1;
        this.U = c5398k30;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        switch (this.P) {
            case 0:
                ((Number) obj4).intValue();
                Qg3.b(this.Q, new TZ0((WU) this.R, (String) this.S, (C3454cm1) this.T, (C5398k30) this.U, 26), (C7639sQ) obj3, 0);
                break;
            case 1:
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
                    C2837aU0 c2837aU0 = (C2837aU0) ((List) this.S).get(iIntValue);
                    c7639sQ.b0(-1091209235);
                    Context context = (Context) this.T;
                    Qg3.c(c2837aU0, this.Q, new C7038q92(27, context, c2837aU0), new C1591Ph1((C3639dU) ((WU) this.R), (C2628Zg2) this.U, c2837aU0, context, 24), c7639sQ, 8);
                    c7639sQ.r(false);
                }
                break;
            default:
                GJ0 gj1 = (GJ0) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                C7639sQ c7639sQ2 = (C7639sQ) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = (c7639sQ2.g(gj1) ? 4 : 2) | iIntValue4;
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= c7639sQ2.e(iIntValue3) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C3952ee1 c3952ee1 = (C3952ee1) ((List) this.R).get(iIntValue3);
                    c7639sQ2.b0(-1090180996);
                    String str = ((SimpleDateFormat) this.S).format(new Date(c3952ee1.d));
                    c7639sQ2.b0(-35161833);
                    boolean zG = c7639sQ2.g(c3952ee1);
                    Object objQ = c7639sQ2.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (zG || objQ == c6536oI) {
                        objQ = new C7135qX2(c3952ee1, (InterfaceC6123mk1) this.T, 0);
                        c7639sQ2.l0(objQ);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ;
                    c7639sQ2.r(false);
                    c7639sQ2.b0(-35160296);
                    boolean zG2 = c7639sQ2.g(c3952ee1);
                    Object objQ2 = c7639sQ2.Q();
                    if (zG2 || objQ2 == c6536oI) {
                        objQ2 = new C7135qX2(c3952ee1, (InterfaceC6123mk1) this.U, 1);
                        c7639sQ2.l0(objQ2);
                    }
                    c7639sQ2.r(false);
                    Qg3.d(c3952ee1, this.Q, str, interfaceC0035Ai0, (InterfaceC0035Ai0) objQ2, c7639sQ2, 0);
                    c7639sQ2.r(false);
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YZ0(List list, long j, Context context, C3639dU c3639dU, C2628Zg2 c2628Zg2) {
        super(4);
        this.S = list;
        this.Q = j;
        this.T = context;
        this.R = c3639dU;
        this.U = c2628Zg2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YZ0(List list, long j, SimpleDateFormat simpleDateFormat, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(4);
        this.R = list;
        this.Q = j;
        this.S = simpleDateFormat;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
    }
}
