package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class YS0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YS0(InterfaceC6123mk1 interfaceC6123mk1, int i) {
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
                return ug2;
            case 1:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                return ug2;
            case 2:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 3:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 4:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                return ug2;
            case 5:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 6:
                Map map = AbstractC5257jX0.a;
                interfaceC6123mk1.setValue(Boolean.TRUE);
                return ug2;
            case 7:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case 8:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case 9:
                Map map2 = AbstractC5257jX0.a;
                interfaceC6123mk1.setValue(null);
                return ug2;
            case 10:
                Map map3 = AbstractC5257jX0.a;
                interfaceC6123mk1.setValue(Boolean.TRUE);
                return ug2;
            case 11:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 12:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case TYPE_UINT32_VALUE:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case TYPE_ENUM_VALUE:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case TYPE_SFIXED32_VALUE:
                Boolean bool = (Boolean) interfaceC6123mk1.getValue();
                bool.booleanValue();
                return bool;
            case 16:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case TYPE_SINT32_VALUE:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case TYPE_SINT64_VALUE:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                return ug2;
            case 20:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case 21:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case 22:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case 23:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case 25:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 26:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                return ug2;
            case 27:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 28:
                interfaceC6123mk1.setValue(null);
                return ug2;
            default:
                interfaceC6123mk1.setValue(null);
                return ug2;
        }
    }
}
