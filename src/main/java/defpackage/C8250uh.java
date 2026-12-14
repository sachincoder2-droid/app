package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.time.format.DateTimeFormatter;

/* JADX INFO: renamed from: uh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8250uh extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C8322uy1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8250uh(int i, C8322uy1 c8322uy1) {
        super(0);
        this.P = i;
        this.Q = c8322uy1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        boolean z = false;
        UG2 ug2 = UG2.a;
        C8322uy1 c8322uy1 = this.Q;
        switch (this.P) {
            case 0:
                AbstractC6494o8.o(1, c8322uy1);
                return ug2;
            case 1:
                c8322uy1.i(3);
                return ug2;
            case 2:
                AbstractC4207fb3.l(c8322uy1);
                return ug2;
            case 3:
                AbstractC6494o8.o(1, c8322uy1);
                return ug2;
            case 4:
                AbstractC5307jh3.q(0, c8322uy1);
                return ug2;
            case 5:
                if (c8322uy1.h() != 0) {
                    AbstractC5307jh3.q(0, c8322uy1);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 6:
                AbstractC5307jh3.q(2, c8322uy1);
                return ug2;
            case 7:
                AbstractC5307jh3.q(3, c8322uy1);
                return ug2;
            case 8:
                AbstractC5307jh3.q(2, c8322uy1);
                return ug2;
            case 9:
                AbstractC5307jh3.q(3, c8322uy1);
                return ug2;
            case 10:
                c8322uy1.i(0);
                return ug2;
            case 11:
                c8322uy1.i(1);
                return ug2;
            case 12:
                c8322uy1.i(2);
                return ug2;
            case TYPE_UINT32_VALUE:
                c8322uy1.i(3);
                return ug2;
            case TYPE_ENUM_VALUE:
                Jh3.d(c8322uy1.h() + 1, c8322uy1);
                return ug2;
            case TYPE_SFIXED32_VALUE:
                AbstractC0762Hi.g(0, c8322uy1);
                return ug2;
            case 16:
                AbstractC0762Hi.g(1, c8322uy1);
                return ug2;
            case TYPE_SINT32_VALUE:
                AbstractC0762Hi.g(0, c8322uy1);
                return ug2;
            case TYPE_SINT64_VALUE:
                DateTimeFormatter dateTimeFormatter = AbstractC2331Wk1.a;
                AbstractC6494o8.o(1, c8322uy1);
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AbstractC6494o8.o(1, c8322uy1);
                return ug2;
            case 20:
                Za3.f(c8322uy1.h() + 1, c8322uy1);
                return ug2;
            case 21:
                Za3.f(c8322uy1.h() + 1, c8322uy1);
                return ug2;
            case 22:
                float f = AbstractC5693l82.a;
                AbstractC6494o8.o(1, c8322uy1);
                return ug2;
            case 23:
                AbstractC6494o8.o(1, c8322uy1);
                return ug2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                AbstractC6494o8.o(1, c8322uy1);
                return ug2;
            case 25:
                AbstractC6494o8.o(-1, c8322uy1);
                return ug2;
            case 26:
                C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
                AbstractC6494o8.o(1, c8322uy1);
                return ug2;
            case 27:
                C2175Ux1 c2175Ux2 = AbstractC1984Tb2.a;
                AbstractC1984Tb2.f(c8322uy1.h() + 1, c8322uy1);
                return ug2;
            case 28:
                AbstractC1984Tb2.f(c8322uy1.h() + 1, c8322uy1);
                return ug2;
            default:
                C2175Ux1 c2175Ux3 = AbstractC1984Tb2.a;
                AbstractC1984Tb2.f(c8322uy1.h() + 1, c8322uy1);
                return ug2;
        }
    }
}
