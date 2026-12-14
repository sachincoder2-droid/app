package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;

/* JADX INFO: renamed from: e82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3819e82 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3819e82(InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
        switch (this.P) {
            case 0:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                interfaceC6123mk1.setValue(bool);
                break;
            case 2:
                C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 3:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                interfaceC6123mk1.setValue(bool2);
                break;
            case 4:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                interfaceC6123mk1.setValue(bool3);
                break;
            case 5:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 6:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 7:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 8:
                String str = (String) obj;
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                interfaceC6123mk1.setValue(AbstractC5868ln2.p0(2, sb.toString()));
                break;
            case 9:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                interfaceC6123mk1.setValue(bool4);
                break;
            case 10:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                interfaceC6123mk1.setValue(bool5);
                break;
            case 11:
                Boolean bool6 = (Boolean) obj;
                bool6.booleanValue();
                interfaceC6123mk1.setValue(bool6);
                break;
            case 12:
                Boolean bool7 = (Boolean) obj;
                bool7.booleanValue();
                interfaceC6123mk1.setValue(bool7);
                break;
            case TYPE_UINT32_VALUE:
                Boolean bool8 = (Boolean) obj;
                bool8.booleanValue();
                interfaceC6123mk1.setValue(bool8);
                break;
            case TYPE_ENUM_VALUE:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case TYPE_SFIXED32_VALUE:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 16:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case TYPE_SINT32_VALUE:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case TYPE_SINT64_VALUE:
                ArrayList arrayList = AbstractC6827pN2.a;
                interfaceC6123mk1.setValue((String) obj);
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 20:
                Boolean bool9 = (Boolean) obj;
                if (bool9.booleanValue()) {
                    C9238yN2 c9238yN2 = C9238yN2.a;
                    C9238yN2.d();
                } else {
                    C9238yN2 c9238yN3 = C9238yN2.a;
                    C9238yN2.o();
                }
                interfaceC6123mk1.setValue(bool9);
                break;
            case 21:
                Bf3.d(interfaceC6123mk1, ((Number) obj).floatValue());
                break;
            case 22:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 23:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                interfaceC6123mk1.setValue(AbstractC5868ln2.p0(1500, (String) obj));
                break;
            case 25:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 26:
                interfaceC6123mk1.setValue((String) obj);
                break;
            default:
                interfaceC6123mk1.setValue((String) obj);
                break;
        }
        return ug2;
    }
}
