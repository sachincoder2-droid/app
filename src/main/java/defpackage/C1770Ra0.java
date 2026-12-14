package defpackage;

import android.net.Uri;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Ra0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1770Ra0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1770Ra0(InterfaceC6123mk1 interfaceC6123mk1, int i) {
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
                return Boolean.valueOf(!((Set) interfaceC6123mk1.getValue()).contains(((C3970ei) obj).a));
            case 1:
                interfaceC6123mk1.setValue((InterfaceC0035Ai0) obj);
                return ug2;
            case 2:
                String strP0 = AbstractC5868ln2.p0(40, (String) obj);
                List list = AbstractC2190Vb0.b;
                interfaceC6123mk1.setValue(strP0);
                return ug2;
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                List list2 = AbstractC2190Vb0.b;
                interfaceC6123mk1.setValue(bool);
                return ug2;
            case 4:
                interfaceC6123mk1.setValue(AbstractC5868ln2.p0(20, (String) obj));
                return ug2;
            case 5:
                interfaceC6123mk1.setValue(AbstractC5868ln2.p0(40, (String) obj));
                return ug2;
            case 6:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 7:
                JI0 ji0 = (JI0) obj;
                if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    ji0.b();
                }
                return ug2;
            case 8:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 9:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    interfaceC6123mk1.setValue(uri);
                }
                return ug2;
            case 10:
                interfaceC6123mk1.setValue(Float.valueOf(C1935Sp1.f(((InterfaceC7876tI0) obj).g(0L))));
                return ug2;
            case 11:
                interfaceC6123mk1.setValue(Float.valueOf(C1935Sp1.f(((InterfaceC7876tI0) obj).g(0L))));
                return ug2;
            case 12:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case TYPE_UINT32_VALUE:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case TYPE_ENUM_VALUE:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case TYPE_SFIXED32_VALUE:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 16:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                interfaceC6123mk1.setValue(bool2);
                return ug2;
            case TYPE_SINT32_VALUE:
                String strP1 = AbstractC5868ln2.p0(400, (String) obj);
                Map map = FL0.a;
                interfaceC6123mk1.setValue(strP1);
                return ug2;
            case TYPE_SINT64_VALUE:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 20:
                interfaceC6123mk1.setValue((EnumC9099xr2) obj);
                return ug2;
            case 21:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 22:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 23:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                interfaceC6123mk1.setValue((Integer) obj);
                return ug2;
            case 25:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 26:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 27:
                String strP2 = AbstractC5868ln2.p0(120, (String) obj);
                Map map2 = AbstractC5257jX0.a;
                interfaceC6123mk1.setValue(strP2);
                return ug2;
            case 28:
                Map map3 = AbstractC5257jX0.a;
                interfaceC6123mk1.setValue((XS) obj);
                return ug2;
            default:
                Map map4 = AbstractC5257jX0.a;
                interfaceC6123mk1.setValue((XS) obj);
                return ug2;
        }
    }
}
