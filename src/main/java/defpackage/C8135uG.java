package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: uG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8135uG extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8135uG(int i, Object obj, Object obj2) {
        super(4);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        C1192Ll1 c1192Ll1;
        Object obj5 = null;
        switch (this.P) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                int iIntValue = ((Number) obj3).intValue();
                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                AbstractC5307jh3.v((InterfaceC6123mk1) this.R, false);
                AbstractC5030if3.f((WU) this.Q, null, 0, new C7867tG((Integer) obj, zBooleanValue, iIntValue, zBooleanValue2, null), 3);
                break;
            case 1:
                VV0.a((VV0) this.Q, (String) obj, (String) obj2, ((Number) obj3).doubleValue(), null, (Double) obj4, null, 96);
                GD0 gd0 = MayaForegroundService.T5;
                Context context = (Context) this.R;
                MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
                if (mayaForegroundService != null) {
                    mayaForegroundService.y3();
                } else {
                    GD0.G(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REARM_ALERTS"));
                }
                break;
            case 2:
                C4749hd c4749hd = (C4749hd) obj;
                C1192Ll1 c1192Ll2 = (C1192Ll1) obj2;
                C7639sQ c7639sQ = (C7639sQ) obj3;
                ((Number) obj4).intValue();
                List list = (List) ((InterfaceC2232Vl2) this.R).getValue();
                ListIterator listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    Object objPrevious = listIterator.previous();
                    if (AbstractC2894ag3.b(c1192Ll2, (C1192Ll1) objPrevious)) {
                        obj5 = objPrevious;
                        c1192Ll1 = (C1192Ll1) obj5;
                        if (c1192Ll1 != null) {
                            F63.a(c1192Ll1, (JX1) ((HX1) this.Q), ZF2.f(-1425390790, c7639sQ, new S8(25, c1192Ll1, c4749hd)), c7639sQ, 456);
                        }
                        break;
                    }
                }
                c1192Ll1 = (C1192Ll1) obj5;
                if (c1192Ll1 != null) {
                    F63.a(c1192Ll1, (JX1) ((HX1) this.Q), ZF2.f(-1425390790, c7639sQ, new S8(25, c1192Ll1, c4749hd)), c7639sQ, 456);
                }
                break;
            default:
                int iIntValue2 = ((Number) obj2).intValue();
                C7639sQ c7639sQ2 = (C7639sQ) obj3;
                int iIntValue3 = ((Number) obj4).intValue();
                if ((iIntValue3 & 112) == 0) {
                    iIntValue3 |= c7639sQ2.e(iIntValue2) ? 32 : 16;
                }
                if ((iIntValue3 & 721) == 144 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC8051tx2.k((C6172mw2) ((QO0) this.Q).j.get(iIntValue2), (ZA2) this.R, false, c7639sQ2, 392);
                }
                break;
        }
        return UG2.a;
    }
}
