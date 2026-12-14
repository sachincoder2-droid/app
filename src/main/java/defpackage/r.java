package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class r extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        EnumC1695Qh1 enumC1695Qh1 = EnumC1695Qh1.O;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
        switch (this.P) {
            case 0:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 1:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 2:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                return ug2;
            case 3:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                return ug2;
            case 4:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 5:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case 6:
                interfaceC6123mk1.setValue(null);
                return ug2;
            case 7:
                interfaceC6123mk1.setValue(EnumC1695Qh1.R);
                return ug2;
            case 8:
                interfaceC6123mk1.setValue(enumC1695Qh1);
                return ug2;
            case 9:
                interfaceC6123mk1.setValue(enumC1695Qh1);
                return ug2;
            case 10:
                interfaceC6123mk1.setValue(enumC1695Qh1);
                return ug2;
            case 11:
                interfaceC6123mk1.setValue(enumC1695Qh1);
                return ug2;
            case 12:
                interfaceC6123mk1.setValue(EnumC1695Qh1.P);
                return ug2;
            case TYPE_UINT32_VALUE:
                interfaceC6123mk1.setValue(EnumC1695Qh1.Q);
                return ug2;
            case TYPE_ENUM_VALUE:
                interfaceC6123mk1.setValue(AbstractC5868ln2.B(1, (String) interfaceC6123mk1.getValue()));
                return ug2;
            case TYPE_SFIXED32_VALUE:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 16:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                return ug2;
            case TYPE_SINT32_VALUE:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case TYPE_SINT64_VALUE:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 20:
                if (interfaceC6123mk1 != null) {
                    return (List) interfaceC6123mk1.getValue();
                }
                return null;
            case 21:
                Set set = BrowserActivity.q0;
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 22:
                Set set2 = BrowserActivity.q0;
                interfaceC6123mk1.setValue(Boolean.TRUE);
                return ug2;
            case 23:
                BrowserActivity.p(interfaceC6123mk1, true);
                return ug2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                BrowserActivity.p(interfaceC6123mk1, false);
                return ug2;
            case 25:
                Set set3 = BrowserActivity.q0;
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 26:
                Set set4 = BrowserActivity.q0;
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 27:
                Set set5 = BrowserActivity.q0;
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            case 28:
                Set set6 = BrowserActivity.q0;
                interfaceC6123mk1.setValue(Boolean.FALSE);
                return ug2;
            default:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                return ug2;
        }
    }
}
