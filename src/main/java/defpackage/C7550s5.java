package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.subtle.Base64;
import java.util.Map;

/* JADX INFO: renamed from: s5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7550s5 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7550s5(Object obj, int i, int i2) {
        super(2);
        this.P = i2;
        this.R = obj;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws Throwable {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.Q | 1);
                W83.b((C5) this.R, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.Q | 1);
                BrowserActivity.o((BrowserActivity) this.R, (C7639sQ) obj, iE2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.Q | 1);
                AbstractC5307jh3.a((IE) this.R, (C7639sQ) obj, iE3);
                break;
            case 3:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.Q | 1);
                ((C5496kQ) this.R).a(iE4, (C7639sQ) obj);
                break;
            case 4:
                ((Number) obj2).intValue();
                int iE5 = Gf3.e(this.Q | 1);
                AbstractC7404rY0.c((C4901iA2) this.R, (C7639sQ) obj, iE5);
                break;
            case 5:
                ((Number) obj2).intValue();
                int iE6 = Gf3.e(this.Q | 1);
                AbstractC4321g13.a((VZ) this.R, (C7639sQ) obj, iE6);
                break;
            case 6:
                ((Number) obj2).intValue();
                int iE7 = Gf3.e(this.Q | 1);
                ((TZ) this.R).a(iE7, (C7639sQ) obj);
                break;
            case 7:
                ((Number) obj2).intValue();
                int iE8 = Gf3.e(this.Q | 1);
                AbstractC0419Ea0.c((YQ0) this.R, (C7639sQ) obj, iE8);
                break;
            case 8:
                ((Number) obj2).intValue();
                int iE9 = Gf3.e(this.Q | 1);
                ((H53) this.R).a(iE9, (C7639sQ) obj);
                break;
            case 9:
                ((Number) obj2).intValue();
                int iE10 = Gf3.e(this.Q | 1);
                ((BA0) this.R).a(iE10, (C7639sQ) obj);
                break;
            case 10:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C0991Jn0 c0991Jn0 = ((C5469kJ0) this.R).b.b;
                    int i = this.Q;
                    C9192yC0 c9192yC0I = c0991Jn0.i(i);
                    ((C4667hJ0) c9192yC0I.c).d.q(C6005mJ0.a, Integer.valueOf(i - c9192yC0I.a), c7639sQ, 6);
                }
                break;
            case 11:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C6277nK0 c6277nK0 = (C6277nK0) this.R;
                    C0991Jn0 c0991Jn1 = c6277nK0.b.a;
                    int i2 = this.Q;
                    C9192yC0 c9192yC0I2 = c0991Jn1.i(i2);
                    int i3 = i2 - c9192yC0I2.a;
                    ((C5741lK0) c9192yC0I2.c).c.q(c6277nK0.c, Integer.valueOf(i3), c7639sQ2, 0);
                }
                break;
            case 12:
                ((Number) obj2).intValue();
                int iE11 = Gf3.e(this.Q | 1);
                AbstractC9264yU0.i((Map) this.R, (C7639sQ) obj, iE11);
                break;
            case TYPE_UINT32_VALUE:
                ((Number) obj2).intValue();
                int iE12 = Gf3.e(this.Q | 1);
                AbstractC9264yU0.d((C3495cw2) this.R, (C7639sQ) obj, iE12);
                break;
            case TYPE_ENUM_VALUE:
                ((Number) obj2).intValue();
                int iE13 = Gf3.e(this.Q | 1);
                AbstractC9264yU0.f((EnumC3849eF2) this.R, (C7639sQ) obj, iE13);
                break;
            case TYPE_SFIXED32_VALUE:
                ((Number) obj2).intValue();
                int iE14 = Gf3.e(this.Q | 1);
                ((C8252uh1) this.R).a(iE14, (C7639sQ) obj);
                break;
            case 16:
                ((Number) obj2).intValue();
                int iE15 = Gf3.e(this.Q | 1);
                MD1.g((DD1) this.R, (C7639sQ) obj, iE15);
                break;
            case TYPE_SINT32_VALUE:
                ((Number) obj2).intValue();
                int iE16 = Gf3.e(this.Q | 1);
                AbstractC6622oc3.b((C5730lH1) this.R, (C7639sQ) obj, iE16);
                break;
            case TYPE_SINT64_VALUE:
                ((Number) obj2).intValue();
                int iE17 = Gf3.e(this.Q | 1);
                ((HJ1) this.R).a(iE17, (C7639sQ) obj);
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((Number) obj2).intValue();
                int iE18 = Gf3.e(this.Q | 1);
                Jg3.b((CR0) this.R, (C7639sQ) obj, iE18);
                break;
            case 20:
                ((Number) obj2).intValue();
                int iE19 = Gf3.e(this.Q | 1);
                ((LA2) this.R).a(iE19, (C7639sQ) obj);
                break;
            case 21:
                ((Number) obj2).intValue();
                int iE20 = Gf3.e(this.Q | 1);
                AbstractC8462vU2.a((AbstractC4811hr) this.R, (C7639sQ) obj, iE20);
                break;
            default:
                ((Number) obj2).intValue();
                int iE21 = Gf3.e(this.Q | 1);
                AbstractC8462vU2.c((C4275fr) this.R, (C7639sQ) obj, iE21);
                break;
        }
        return UG2.a;
    }
}
