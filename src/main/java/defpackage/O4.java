package defpackage;

import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class O4 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O4(int i, int i2, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(2);
        this.P = i2;
        this.Q = interfaceC0035Ai0;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                L83.h((XZ0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 1:
                AbstractC4207fb3.c(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 2:
                AbstractC4207fb3.h(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 3:
                AbstractC4207fb3.i((XZ0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 4:
                M90.c((KZ0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 5:
                Nh3.a((C5533kZ0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 6:
                Nh3.a((C5533kZ0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 7:
                Nh3.b(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 8:
                Nh3.b(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 9:
                AbstractC8373v83.c(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 10:
                AbstractC8373v83.c(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 11:
                Ma3.a(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 12:
                Za3.c(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case TYPE_UINT32_VALUE:
                AbstractC6086mc3.d((TZ0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case TYPE_ENUM_VALUE:
                AbstractC6101mf3.a((KZ0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case TYPE_SFIXED32_VALUE:
                S32.d((C8518vh) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 16:
                S32.e((KZ0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case TYPE_SINT32_VALUE:
                AbstractC5312ji3.d(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case TYPE_SINT64_VALUE:
                AbstractC5312ji3.e(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AbstractC6235n93.a(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            default:
                AbstractC8229uc3.a(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
        }
        return UG2.a;
    }
}
