package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O91 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O91(InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        C2020Tk2 c2020Tk2;
        switch (this.P) {
            case 0:
                this.Q.setValue(null);
                break;
            case 1:
                this.Q.setValue(Boolean.TRUE);
                C7701se1 c7701se1 = C7701se1.a;
                C1887Sd1 c1887Sd1 = C1887Sd1.o;
                if (c1887Sd1.i.get() && (c2020Tk2 = c1887Sd1.k) != null) {
                    c2020Tk2.g(null);
                }
                break;
            case 2:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 3:
                this.Q.setValue(Boolean.FALSE);
                break;
            case 4:
                this.Q.setValue(null);
                break;
            case 5:
                this.Q.setValue(Boolean.FALSE);
                break;
            case 6:
                this.Q.setValue(Boolean.FALSE);
                break;
            case 7:
                List list = AbstractC7482rp1.a;
                this.Q.setValue(Boolean.TRUE);
                break;
            case 8:
                this.Q.setValue(Boolean.FALSE);
                break;
            case 9:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 10:
                this.Q.setValue(null);
                break;
            case 11:
                this.Q.setValue(0);
                break;
            case 12:
                InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                interfaceC6123mk1.setValue(Boolean.valueOf(true ^ ((Boolean) interfaceC6123mk1.getValue()).booleanValue()));
                break;
            case TYPE_UINT32_VALUE:
                this.Q.setValue(1);
                break;
            case TYPE_ENUM_VALUE:
                this.Q.setValue(Boolean.TRUE);
                break;
            case TYPE_SFIXED32_VALUE:
                this.Q.setValue(Boolean.FALSE);
                break;
            case 16:
                this.Q.setValue(0);
                break;
            case TYPE_SINT32_VALUE:
                this.Q.setValue(Boolean.FALSE);
                break;
            case TYPE_SINT64_VALUE:
                this.Q.setValue(Boolean.FALSE);
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 20:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 21:
                InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
                interfaceC6123mk2.setValue(AbstractC2894ag3.b((String) interfaceC6123mk2.getValue(), "back") ? "front" : "back");
                break;
            case 22:
                this.Q.setValue(null);
                break;
            case 23:
                InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
                interfaceC6123mk3.setValue(Boolean.valueOf(true ^ ((Boolean) interfaceC6123mk3.getValue()).booleanValue()));
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                this.Q.setValue(null);
                break;
            case 25:
                this.Q.setValue(Boolean.FALSE);
                break;
            case 26:
                this.Q.setValue(Boolean.FALSE);
                break;
            case 27:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 28:
                InterfaceC6123mk1 interfaceC6123mk4 = this.Q;
                interfaceC6123mk4.setValue(Boolean.valueOf(true ^ ((Boolean) interfaceC6123mk4.getValue()).booleanValue()));
                break;
            default:
                InterfaceC6123mk1 interfaceC6123mk5 = this.Q;
                interfaceC6123mk5.setValue(Boolean.valueOf(true ^ AbstractC4510gi3.h(interfaceC6123mk5)));
                break;
        }
        return UG2.a;
    }
}
