package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class MB extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MB(InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
        switch (this.P) {
            case 0:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 1:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case 2:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case 3:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 4:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 5:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 6:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case 7:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case 8:
                interfaceC6123mk1.setValue(Boolean.valueOf(!((Boolean) interfaceC6123mk1.getValue()).booleanValue()));
                break;
            case 9:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 10:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 11:
                interfaceC6123mk1.setValue(null);
                break;
            case 12:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case TYPE_UINT32_VALUE:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case TYPE_ENUM_VALUE:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case TYPE_SFIXED32_VALUE:
                interfaceC6123mk1.setValue(null);
                break;
            case 16:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case TYPE_SINT32_VALUE:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                C9203yF c9203yF = C9203yF.a;
                C9203yF.i(new C6528oG(1, 1, null));
                break;
            case TYPE_SINT64_VALUE:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 20:
                AbstractC5307jh3.v(interfaceC6123mk1, true);
                break;
            case 21:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case 22:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                C9203yF c9203yF2 = C9203yF.a;
                C9203yF.i(new C6528oG(1, 2, null));
                break;
            case 23:
                AbstractC5307jh3.v(interfaceC6123mk1, true);
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 25:
                AbstractC5307jh3.v(interfaceC6123mk1, true);
                break;
            case 26:
                AbstractC5307jh3.v(interfaceC6123mk1, true);
                break;
            case 27:
                AbstractC5307jh3.v(interfaceC6123mk1, false);
                break;
            case 28:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            default:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
        }
        return ug2;
    }
}
