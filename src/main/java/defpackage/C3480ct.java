package defpackage;

import android.os.Handler;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: ct, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3480ct extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC2232Vl2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3480ct(InterfaceC2232Vl2 interfaceC2232Vl2, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC2232Vl2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                Set set = BrowserActivity.q0;
                return Float.valueOf(AbstractC9316yf3.i(((M01) this.Q.getValue()).d, 0, 100) / 100.0f);
            case 1:
                Boolean bool = (Boolean) ((InterfaceC6123mk1) this.Q).getValue();
                bool.booleanValue();
                return bool;
            case 2:
                return new C5201jJ0((InterfaceC0139Bi0) this.Q.getValue());
            case 3:
                return (SJ0) ((InterfaceC0035Ai0) this.Q.getValue()).a();
            case 4:
                return new C6009mK0((InterfaceC0139Bi0) this.Q.getValue());
            case 5:
                List list = (List) this.Q.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (AbstractC2894ag3.b(((C1192Ll1) obj).P.O, "composable")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            case 6:
                BV1 bv1 = BV1.a;
                boolean z = !((Boolean) ((InterfaceC6123mk1) this.Q).getValue()).booleanValue();
                C2544Yl2 c2544Yl2 = BV1.d;
                Boolean boolValueOf = Boolean.valueOf(z);
                c2544Yl2.getClass();
                c2544Yl2.j(null, boolValueOf);
                C1414Np0 c1414Np0 = BV1.l;
                if (c1414Np0 != null) {
                    c1414Np0.h = z;
                    Handler handler = c1414Np0.p;
                    if (handler != null) {
                        handler.post(new RunnableC1310Mp0(c1414Np0, 2));
                    }
                }
                return UG2.a;
            case 7:
                return (OV1) this.Q.getValue();
            case 8:
                return new C1935Sp1(((C1935Sp1) this.Q.getValue()).a);
            case 9:
                C0118Bd c0118Bd = AbstractC6472o32.a;
                return new C1935Sp1(((C1935Sp1) this.Q.getValue()).a);
            case 10:
                return Boolean.valueOf(((Number) this.Q.getValue()).floatValue() > 0.0f);
            default:
                return Boolean.valueOf(((Number) this.Q.getValue()).floatValue() > 0.0f);
        }
    }
}
