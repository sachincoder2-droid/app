package defpackage;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;

/* JADX INFO: renamed from: s3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7540s3 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7540s3(InterfaceC6123mk1 interfaceC6123mk1, int i) {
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
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                interfaceC6123mk1.setValue(bool);
                break;
            case 1:
                interfaceC6123mk1.setValue((List) obj);
                break;
            case 2:
                interfaceC6123mk1.setValue((InterfaceC9080xn) obj);
                break;
            case 3:
                interfaceC6123mk1.setValue((InterfaceC9080xn) obj);
                break;
            case 4:
                Configuration configuration = new Configuration((Configuration) obj);
                EQ eq = AndroidCompositionLocals_androidKt.a;
                interfaceC6123mk1.setValue(configuration);
                break;
            case 5:
                C1381Nh.O.f((String) obj);
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 6:
                C0105Az2 c0105Az2 = (C0105Az2) obj;
                interfaceC6123mk1.setValue(c0105Az2.c ? c0105Az2.b : c0105Az2.a);
                break;
            case 7:
                List list = (List) obj;
                if (interfaceC6123mk1 != null) {
                    interfaceC6123mk1.setValue(list);
                }
                break;
            case 8:
                String strP0 = AbstractC5868ln2.p0(24, (String) obj);
                C9476zG0 c9476zG0 = AbstractC1629Pr.a;
                interfaceC6123mk1.setValue(strP0);
                break;
            case 9:
                String strP1 = AbstractC5868ln2.p0(32, (String) obj);
                C9476zG0 c9476zG1 = AbstractC1629Pr.a;
                interfaceC6123mk1.setValue(strP1);
                break;
            case 10:
                String strP2 = AbstractC5868ln2.p0(32, (String) obj);
                C9476zG0 c9476zG2 = AbstractC1629Pr.a;
                interfaceC6123mk1.setValue(strP2);
                break;
            case 11:
                String strP3 = AbstractC5868ln2.p0(32, (String) obj);
                C9476zG0 c9476zG3 = AbstractC1629Pr.a;
                interfaceC6123mk1.setValue(strP3);
                break;
            case 12:
                String strP4 = AbstractC5868ln2.p0(32, (String) obj);
                C9476zG0 c9476zG4 = AbstractC1629Pr.a;
                interfaceC6123mk1.setValue(strP4);
                break;
            case TYPE_UINT32_VALUE:
                String strP5 = AbstractC5868ln2.p0(32, (String) obj);
                C9476zG0 c9476zG5 = AbstractC1629Pr.a;
                interfaceC6123mk1.setValue(strP5);
                break;
            case TYPE_ENUM_VALUE:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                interfaceC6123mk1.setValue(bool2);
                break;
            case TYPE_SFIXED32_VALUE:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                interfaceC6123mk1.setValue(bool3);
                break;
            case 16:
                interfaceC6123mk1.setValue(Boolean.valueOf(((Number) obj).intValue() == 0));
                break;
            case TYPE_SINT32_VALUE:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case TYPE_SINT64_VALUE:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                interfaceC6123mk1.setValue(bool4);
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 20:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 21:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 22:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 23:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                interfaceC6123mk1.setValue(bool5);
                break;
            case 25:
                interfaceC6123mk1.setValue((String) obj);
                break;
            case 26:
                Boolean bool6 = (Boolean) obj;
                bool6.booleanValue();
                interfaceC6123mk1.setValue(bool6);
                break;
            case 27:
                Boolean bool7 = (Boolean) obj;
                bool7.booleanValue();
                interfaceC6123mk1.setValue(bool7);
                break;
            case 28:
                Boolean bool8 = (Boolean) obj;
                bool8.booleanValue();
                interfaceC6123mk1.setValue(bool8);
                break;
            default:
                interfaceC6123mk1.setValue((String) obj);
                break;
        }
        return ug2;
    }
}
