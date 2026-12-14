package defpackage;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: rX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7402rX2 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ List Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ SimpleDateFormat S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ WU U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7402rX2(ArrayList arrayList, long j, SimpleDateFormat simpleDateFormat, InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, Context context, InterfaceC6123mk1 interfaceC6123mk2) {
        super(4);
        this.Q = arrayList;
        this.R = j;
        this.S = simpleDateFormat;
        this.T = interfaceC6123mk1;
        this.U = c3639dU;
        this.V = context;
        this.W = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        switch (this.P) {
            case 0:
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
                    C3952ee1 c3952ee1 = (C3952ee1) this.Q.get(iIntValue);
                    c7639sQ.b0(-1089012420);
                    AbstractC7534s13.b(c3952ee1, this.R, this.S.format(new Date(c3952ee1.d)), new C2397Xb((C3639dU) this.U, (C2628Zg2) this.W, c3952ee1, this.V, this.T, 27), c7639sQ, 0);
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
                    CL1 cl1 = (CL1) this.Q.get(iIntValue3);
                    c7639sQ2.b0(-1093065484);
                    AbstractC7534s13.e(cl1, this.R, this.S.format(new Date(cl1.e)), new C7038q92(25, cl1, this.T), new C1591Ph1((C3639dU) this.U, cl1, this.V, (InterfaceC6123mk1) this.W, 23), c7639sQ2, 8);
                    c7639sQ2.r(false);
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7402rX2(List list, long j, SimpleDateFormat simpleDateFormat, C3639dU c3639dU, C2628Zg2 c2628Zg2, Context context, InterfaceC6123mk1 interfaceC6123mk1) {
        super(4);
        this.Q = list;
        this.R = j;
        this.S = simpleDateFormat;
        this.U = c3639dU;
        this.W = c2628Zg2;
        this.V = context;
        this.T = interfaceC6123mk1;
    }
}
