package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.ByteArrayOutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ZW0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ZW0(int i, List list) {
        super(1);
        this.P = i;
        this.Q = list;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 1:
                return Long.valueOf(((J91) this.Q.get(((Number) obj).intValue())).a);
            case 2:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 3:
                return ((C0854If) this.Q.get(((Number) obj).intValue())).a;
            case 4:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 5:
                return ((AbstractC6978px0) this.Q.get(((Number) obj).intValue())).b();
            case 6:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 7:
                return (CharSequence) this.Q.get(((Number) obj).intValue());
            case 8:
                C0464El1 c0464El1 = (C0464El1) obj;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(96000);
                InterfaceC0041Aj2 interfaceC0041Aj2B = C9335yj2.a;
                for (C5351js1 c5351js1 : this.Q) {
                    interfaceC0041Aj2B = c0464El1.b(c5351js1.a, c5351js1.b, new K(byteArrayOutputStream, 26));
                    if ((interfaceC0041Aj2B instanceof C8799wj2) || (interfaceC0041Aj2B instanceof C9067xj2)) {
                        return new C5911ly1(interfaceC0041Aj2B, byteArrayOutputStream.toByteArray());
                    }
                }
                return new C5911ly1(interfaceC0041Aj2B, byteArrayOutputStream.toByteArray());
            case 9:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 10:
                return ((EnumC3218bu0) this.Q.get(((Number) obj).intValue())).O;
            case 11:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 12:
                return ((EnumC0400Dv1) this.Q.get(((Number) obj).intValue())).O;
            case TYPE_UINT32_VALUE:
                this.Q.get(((Number) obj).intValue());
                return null;
            case TYPE_ENUM_VALUE:
                return ((EnumC1543Ov1) this.Q.get(((Number) obj).intValue())).O;
            case TYPE_SFIXED32_VALUE:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 16:
                return Long.valueOf(((Number) this.Q.get(((Number) obj).intValue())).longValue());
            case TYPE_SINT32_VALUE:
                this.Q.get(((Number) obj).intValue());
                return null;
            case TYPE_SINT64_VALUE:
                int iIntValue = ((Number) obj).intValue();
                Integer numValueOf = Integer.valueOf(iIntValue);
                Object obj2 = this.Q.get(iIntValue);
                E00 e00 = (E00) obj2;
                return e00.b + ":" + e00.e + ":" + numValueOf.intValue();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 20:
                C6009mK0 c6009mK0 = (C6009mK0) obj;
                List list = this.Q;
                if (list.isEmpty()) {
                    C6009mK0.i(c6009mK0, null, AbstractC4154fP.a, 3);
                }
                c6009mK0.j(list.size(), new ZW0(18, list), new ZW0(19, list), new JN(new C4557gu1(2, list), true, -1091073711));
                return UG2.a;
            case 21:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 22:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                List list2 = this.Q;
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    AbstractC4112fE1.g(abstractC4112fE1, (AbstractC4380gE1) list2.get(i), 0, 0);
                }
                return UG2.a;
            case 23:
                return "r:".concat((String) this.Q.get(((Number) obj).intValue()));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 25:
                return ((W52) this.Q.get(((Number) obj).intValue())).a;
            case 26:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 27:
                AbstractC4112fE1 abstractC4112fE2 = (AbstractC4112fE1) obj;
                List list3 = this.Q;
                int size2 = list3.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    AbstractC4112fE1.d(abstractC4112fE2, (AbstractC4380gE1) list3.get(i2), 0, 0);
                }
                return UG2.a;
            case 28:
                return Long.valueOf(((QO0) this.Q.get(((Number) obj).intValue())).a);
            default:
                this.Q.get(((Number) obj).intValue());
                return null;
        }
    }
}
