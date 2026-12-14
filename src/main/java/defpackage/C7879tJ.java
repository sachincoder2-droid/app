package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;

/* JADX INFO: renamed from: tJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7879tJ extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7879tJ(InterfaceC6123mk1 interfaceC6123mk1, int i) {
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
                interfaceC6123mk1.setValue(Q50.O);
                break;
            case 1:
                interfaceC6123mk1.setValue(null);
                break;
            case 2:
                interfaceC6123mk1.setValue(null);
                break;
            case 3:
                interfaceC6123mk1.setValue(null);
                break;
            case 4:
                interfaceC6123mk1.setValue(null);
                break;
            case 5:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 6:
                interfaceC6123mk1.setValue(null);
                break;
            case 7:
                interfaceC6123mk1.setValue(null);
                break;
            case 8:
                interfaceC6123mk1.setValue(null);
                break;
            case 9:
                interfaceC6123mk1.setValue(null);
                break;
            case 10:
                interfaceC6123mk1.setValue(null);
                break;
            case 11:
                interfaceC6123mk1.setValue(null);
                break;
            case 12:
                interfaceC6123mk1.setValue(ug2);
                break;
            case TYPE_UINT32_VALUE:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case TYPE_ENUM_VALUE:
                interfaceC6123mk1.setValue(null);
                break;
            case TYPE_SFIXED32_VALUE:
                interfaceC6123mk1.setValue(null);
                break;
            case 16:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case TYPE_SINT32_VALUE:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case TYPE_SINT64_VALUE:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC6123mk1.setValue(Integer.valueOf(((Number) interfaceC6123mk1.getValue()).intValue() != 0 ? 0 : 1));
                break;
            case 20:
                interfaceC6123mk1.setValue(Boolean.valueOf(true ^ ((Boolean) interfaceC6123mk1.getValue()).booleanValue()));
                break;
            case 21:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 22:
                interfaceC6123mk1.setValue(null);
                break;
            case 23:
                interfaceC6123mk1.setValue(null);
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case 25:
                List list = AbstractC2190Vb0.b;
                interfaceC6123mk1.setValue(Boolean.valueOf(true ^ ((Boolean) interfaceC6123mk1.getValue()).booleanValue()));
                break;
            case 26:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case 27:
                interfaceC6123mk1.setValue(null);
                break;
            case 28:
                List list2 = AbstractC2190Vb0.b;
                interfaceC6123mk1.setValue(null);
                break;
            default:
                interfaceC6123mk1.setValue(null);
                break;
        }
        return ug2;
    }
}
