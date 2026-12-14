package defpackage;

import android.content.Context;
import java.util.ListIterator;

/* JADX INFO: renamed from: dX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3654dX2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ C2628Zg2 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C3952ee1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3654dX2(C3639dU c3639dU, C2628Zg2 c2628Zg2, InterfaceC6123mk1 interfaceC6123mk1, Context context, C3952ee1 c3952ee1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.Q = c3639dU;
        this.R = c2628Zg2;
        this.S = interfaceC6123mk1;
        this.T = context;
        this.U = c3952ee1;
        this.V = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                Context context = this.T;
                C3952ee1 c3952ee1 = this.U;
                AbstractC5030if3.f(this.Q, null, 0, new C3386cX2(context, c3952ee1, null), 3);
                AbstractC8159uM.w(this.R, new C2316Wg2(c3952ee1, 18), true);
                InterfaceC6123mk1 interfaceC6123mk1 = this.S;
                if (Qg3.f(interfaceC6123mk1) > 0) {
                    interfaceC6123mk1.setValue(Integer.valueOf(((Number) interfaceC6123mk1.getValue()).intValue() - 1));
                }
                this.V.setValue(null);
                break;
            default:
                String string = AbstractC5868ln2.s0((String) this.S.getValue()).toString();
                if (string.length() > 0) {
                    Context context2 = this.T;
                    C3952ee1 c3952ee2 = this.U;
                    int i = 0;
                    AbstractC5030if3.f(this.Q, null, 0, new C8474vX2(context2, c3952ee2, string, null), 3);
                    C2628Zg2 c2628Zg2 = this.R;
                    ListIterator listIterator = c2628Zg2.listIterator();
                    while (true) {
                        C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                        if (!c2042Tq0.hasNext()) {
                            i = -1;
                        } else if (((C3952ee1) c2042Tq0.next()).a != c3952ee2.a) {
                            i++;
                        }
                    }
                    int i2 = i;
                    if (i2 >= 0) {
                        c2628Zg2.set(i2, C3952ee1.a((C3952ee1) c2628Zg2.get(i2), 0L, string, null, 0L, null, 0, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262141));
                    }
                }
                this.V.setValue(null);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3654dX2(C3639dU c3639dU, C2628Zg2 c2628Zg2, Context context, C3952ee1 c3952ee1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.Q = c3639dU;
        this.R = c2628Zg2;
        this.T = context;
        this.U = c3952ee1;
        this.S = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
    }
}
