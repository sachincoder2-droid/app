package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: renamed from: n91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6233n91 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6233n91(int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC6190n03.f(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 1:
                ((Number) obj2).intValue();
                AbstractC3518d13.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 2:
                ((Number) obj2).intValue();
                AbstractC3518d13.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 3:
                ((Number) obj2).intValue();
                AbstractC2331Wk1.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 4:
                ((Number) obj2).intValue();
                AbstractC9172y73.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 5:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(AbstractC5952m63.i(this.Q, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                break;
            case 6:
                ((Number) obj2).intValue();
                AbstractC4624h83.c(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 7:
                ((Number) obj2).intValue();
                AbstractC4624h83.f(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 8:
                ((Number) obj2).intValue();
                Xa3.b(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 9:
                ((Number) obj2).intValue();
                AbstractC6885pb3.f(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 10:
                ((Number) obj2).intValue();
                Ye3.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 11:
                ((Number) obj2).intValue();
                Kg3.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 12:
                ((Number) obj2).intValue();
                Kg3.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case TYPE_UINT32_VALUE:
                ((Number) obj2).intValue();
                AbstractC7718sh3.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case TYPE_ENUM_VALUE:
                ((Number) obj2).intValue();
                WW.b(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case TYPE_SFIXED32_VALUE:
                ((Number) obj2).intValue();
                AbstractC2983b13.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 16:
                ((Number) obj2).intValue();
                D63.b(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case TYPE_SINT32_VALUE:
                ((Number) obj2).intValue();
                AbstractC8051tx2.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case TYPE_SINT64_VALUE:
                ((Number) obj2).intValue();
                AbstractC8051tx2.n(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((Number) obj2).intValue();
                B93.b(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 20:
                ((Number) obj2).intValue();
                AbstractC3137bb3.n(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 21:
                ((Number) obj2).intValue();
                AbstractC3137bb3.g(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 22:
                ((Number) obj2).intValue();
                Qb3.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 23:
                ((Number) obj2).intValue();
                Bf3.c(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((Number) obj2).intValue();
                Lf3.b(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            case 25:
                ((Number) obj2).intValue();
                Lf3.b(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC7981tg3.b(Gf3.e(this.Q | 1), (C7639sQ) obj);
                break;
        }
        return UG2.a;
    }
}
