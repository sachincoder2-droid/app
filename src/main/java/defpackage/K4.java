package defpackage;

import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes.dex */
public final class K4 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K4(int i, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(0);
        this.P = i;
        this.Q = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.Q;
        switch (this.P) {
            case 0:
                interfaceC0035Ai0.a();
                return ug2;
            case 1:
                interfaceC0035Ai0.a();
                return ug2;
            case 2:
                interfaceC0035Ai0.a();
                return ug2;
            case 3:
                interfaceC0035Ai0.a();
                return ug2;
            case 4:
                AbstractC6078mb0.a();
                interfaceC0035Ai0.a();
                return ug2;
            case 5:
                try {
                    return (List) interfaceC0035Ai0.a();
                } catch (SSLPeerUnverifiedException unused) {
                    return Q50.O;
                }
            case 6:
                interfaceC0035Ai0.a();
                return ug2;
            case 7:
                interfaceC0035Ai0.a();
                return ug2;
            case 8:
                interfaceC0035Ai0.a();
                return ug2;
            case 9:
                interfaceC0035Ai0.a();
                return Boolean.TRUE;
            case 10:
                interfaceC0035Ai0.a();
                return Boolean.TRUE;
            case 11:
                interfaceC0035Ai0.a();
                return Boolean.TRUE;
            case 12:
                interfaceC0035Ai0.a();
                return ug2;
            case TYPE_UINT32_VALUE:
                File file = (File) interfaceC0035Ai0.a();
                if (AbstractC3946ed0.i(file).equals("preferences_pb")) {
                    String str = C0516Ey1.P;
                    return C7057qE0.t(file.getAbsoluteFile());
                }
                throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
            case TYPE_ENUM_VALUE:
                return Float.valueOf(AbstractC9316yf3.h(((Number) interfaceC0035Ai0.a()).floatValue(), 0.0f, 1.0f));
            case TYPE_SFIXED32_VALUE:
                interfaceC0035Ai0.a();
                return ug2;
            case 16:
                AbstractC6078mb0.b();
                interfaceC0035Ai0.a();
                return ug2;
            case TYPE_SINT32_VALUE:
                interfaceC0035Ai0.a();
                return ug2;
            case TYPE_SINT64_VALUE:
                interfaceC0035Ai0.a();
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC0035Ai0.a();
                return ug2;
            case 20:
                interfaceC0035Ai0.a();
                return ug2;
            case 21:
                interfaceC0035Ai0.a();
                return ug2;
            case 22:
                interfaceC0035Ai0.a();
                return ug2;
            case 23:
                interfaceC0035Ai0.a();
                return ug2;
            default:
                interfaceC0035Ai0.a();
                return ug2;
        }
    }
}
