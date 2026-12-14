package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.Set;

/* JADX INFO: renamed from: Lo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1202Lo extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1202Lo(int i, Object obj, InterfaceC0347Di0 interfaceC0347Di0, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = i;
        this.S = obj;
        this.T = interfaceC0347Di0;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        UG2 ug2 = UG2.a;
        int i = this.R;
        Object obj3 = this.T;
        Object obj4 = this.S;
        int i2 = this.Q;
        int i3 = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i3) {
            case 0:
                String str = (String) obj4;
                AbstractC9301yc3.e(str, i2, (String) obj3, c7639sQ, Gf3.e(i | 1));
                break;
            case 1:
                int iE = Gf3.e(i | 1);
                Set set = BrowserActivity.q0;
                ((BrowserActivity) obj4).l(i2, (InterfaceC0035Ai0) obj3, c7639sQ, iE);
                break;
            case 2:
                AbstractC5307jh3.i(i2, (A1) ((InterfaceC0139Bi0) obj4), (InterfaceC0035Ai0) obj3, c7639sQ, Gf3.e(i | 1));
                break;
            case 3:
                ((C5469kJ0) obj4).c(i2, obj3, c7639sQ, Gf3.e(i | 1));
                break;
            case 4:
                ((C6277nK0) obj4).c(i2, obj3, c7639sQ, Gf3.e(i | 1));
                break;
            case 5:
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) obj4;
                AbstractC7718sh3.f(i2, interfaceC3170bi1, (C2209Vg) ((InterfaceC0139Bi0) obj3), c7639sQ, Gf3.e(i | 1));
                break;
            case 6:
                AbstractC5693l82.c((InterfaceC0035Ai0) obj4, (InterfaceC3170bi1) obj3, c7639sQ, Gf3.e(i2 | 1), i);
                break;
            default:
                AbstractC3548d73.a((InterfaceC3170bi1) obj4, (InterfaceC0555Fi0) obj3, c7639sQ, Gf3.e(i2 | 1), i);
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1202Lo(Object obj, int i, Object obj2, int i2, int i3) {
        super(2);
        this.P = i3;
        this.S = obj;
        this.Q = i;
        this.T = obj2;
        this.R = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1202Lo(Object obj, Object obj2, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.S = obj;
        this.T = obj2;
        this.Q = i;
        this.R = i2;
    }
}
