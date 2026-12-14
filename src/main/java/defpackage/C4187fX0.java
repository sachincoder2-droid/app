package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: fX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4187fX0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4187fX0(InterfaceC6123mk1 interfaceC6123mk1, int i) {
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
                String strP0 = AbstractC5868ln2.p0(120, (String) obj);
                Map map = AbstractC5257jX0.a;
                interfaceC6123mk1.setValue(strP0);
                return ug2;
            case 1:
                String strP1 = AbstractC5868ln2.p0(200, (String) obj);
                Map map2 = AbstractC5257jX0.a;
                interfaceC6123mk1.setValue(strP1);
                return ug2;
            case 2:
                String strP2 = AbstractC5868ln2.p0(300, (String) obj);
                Map map3 = AbstractC5257jX0.a;
                interfaceC6123mk1.setValue(strP2);
                return ug2;
            case 3:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 4:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 5:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 6:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 7:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 8:
                String str = (String) interfaceC6123mk1.getValue();
                if (str != null) {
                    C2544Yl2 c2544Yl2 = C7950ta2.c;
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, str);
                }
                return new P2(str, 13);
            case 9:
                String strP3 = AbstractC5868ln2.p0(60, (String) obj);
                List list = AbstractC7482rp1.a;
                interfaceC6123mk1.setValue(strP3);
                return ug2;
            case 10:
                String strP4 = AbstractC5868ln2.p0(30, (String) obj);
                List list2 = AbstractC7482rp1.a;
                interfaceC6123mk1.setValue(strP4);
                return ug2;
            case 11:
                long j = ((C1935Sp1) obj).a;
                interfaceC6123mk1.setValue(Boolean.TRUE);
                return ug2;
            case 12:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                interfaceC6123mk1.setValue(bool);
                return ug2;
            case TYPE_UINT32_VALUE:
                interfaceC6123mk1.setValue(((C5359ju1) obj).b);
                return ug2;
            case TYPE_ENUM_VALUE:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case TYPE_SFIXED32_VALUE:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case 16:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case TYPE_SINT32_VALUE:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case TYPE_SINT64_VALUE:
                interfaceC6123mk1.setValue((String) obj);
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC6123mk1.setValue(AbstractC5868ln2.p0(520, (String) obj));
                return ug2;
            case 20:
                interfaceC6123mk1.setValue(AbstractC5868ln2.p0(520, (String) obj));
                return ug2;
            case 21:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                interfaceC6123mk1.setValue(bool2);
                return ug2;
            case 22:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                interfaceC6123mk1.setValue(bool3);
                return ug2;
            case 23:
                interfaceC6123mk1.setValue(Float.valueOf(((Number) obj).floatValue()));
                return ug2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                interfaceC6123mk1.setValue(Float.valueOf(((Number) obj).floatValue()));
                return ug2;
            case 25:
                interfaceC6123mk1.setValue(Integer.valueOf(AbstractC7404rY0.l(((Number) obj).floatValue())));
                return ug2;
            case 26:
                interfaceC6123mk1.setValue((EnumC8344v3) obj);
                return ug2;
            case 27:
                interfaceC6123mk1.setValue((R22) obj);
                return ug2;
            case 28:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                interfaceC6123mk1.setValue(bool4);
                return ug2;
            default:
                interfaceC6123mk1.setValue(AbstractC5868ln2.p0(80, (String) obj));
                return ug2;
        }
    }
}
