package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;

/* JADX INFO: renamed from: Xa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2393Xa extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2393Xa(int i, List list) {
        super(1);
        this.P = i;
        this.Q = list;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        switch (this.P) {
            case 0:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                List list = this.Q;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    AbstractC4112fE1.f(abstractC4112fE1, (AbstractC4380gE1) list.get(i), 0, 0);
                }
                return UG2.a;
            case 1:
                AbstractC4112fE1 abstractC4112fE2 = (AbstractC4112fE1) obj;
                List list2 = this.Q;
                int iF = AbstractC6820pM.f(list2);
                if (iF >= 0) {
                    int i2 = 0;
                    while (true) {
                        AbstractC4112fE1.f(abstractC4112fE2, (AbstractC4380gE1) list2.get(i2), 0, 0);
                        if (i2 != iF) {
                            i2++;
                        }
                    }
                }
                return UG2.a;
            case 2:
                AbstractC4112fE1 abstractC4112fE3 = (AbstractC4112fE1) obj;
                List list3 = this.Q;
                int size2 = list3.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC4112fE1.d(abstractC4112fE3, (AbstractC4380gE1) list3.get(i3), 0, 0);
                }
                return UG2.a;
            case 3:
                AbstractC4112fE1 abstractC4112fE4 = (AbstractC4112fE1) obj;
                List list4 = this.Q;
                int size3 = list4.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    AbstractC4112fE1.f(abstractC4112fE4, (AbstractC4380gE1) list4.get(i4), 0, 0);
                }
                return UG2.a;
            case 4:
                return Long.valueOf(((C3747dt) this.Q.get(((Number) obj).intValue())).a);
            case 5:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 6:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                float fB = C2088Ub2.b(interfaceC2990b30.d());
                int i5 = 0;
                for (Object obj4 : this.Q) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    C0675Gm0.y(interfaceC2990b30, ((Number) obj4).intValue(), R73.a(i5 * fB * 0.6f, 0.0f), fB, 0.0f, 0.0f, 0.0f, 0.0f, 240);
                    i5 = i6;
                }
                return UG2.a;
            case 7:
                FS fs = (FS) this.Q.get(((Number) obj).intValue());
                return fs.a + fs.b;
            case 8:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 9:
                return Boolean.valueOf(this.Q.contains((String) obj));
            case 10:
                return ((C3970ei) this.Q.get(((Number) obj).intValue())).a;
            case 11:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 12:
                int iIntValue = ((Number) obj).intValue();
                return (iIntValue + 1) + ": " + this.Q.get(iIntValue);
            case TYPE_UINT32_VALUE:
                int iIntValue2 = ((Number) obj).intValue();
                return iIntValue2 + ": " + this.Q.get(iIntValue2 - 1);
            case TYPE_ENUM_VALUE:
                int iIntValue3 = ((Number) obj).intValue();
                return iIntValue3 + ": " + this.Q.get(iIntValue3 - 1);
            case TYPE_SFIXED32_VALUE:
                List list5 = this.Q;
                int size4 = list5.size();
                for (int i7 = 0; i7 < size4; i7++) {
                    ((InterfaceC0139Bi0) list5.get(i7)).k(obj);
                }
                return UG2.a;
            case 16:
                InterfaceC2990b30 interfaceC2990b31 = (InterfaceC2990b30) obj;
                long j = C0247Cj0.M;
                AbstractC6885pb3.k(interfaceC2990b31, 1.0f, 1.0f, 76.0f, 76.0f, 8.0f, j);
                AbstractC6885pb3.k(interfaceC2990b31, 4.0f, 4.0f, 28.0f, 28.0f, 5.0f, C0247Cj0.D);
                AbstractC6885pb3.k(interfaceC2990b31, 46.0f, 4.0f, 28.0f, 28.0f, 5.0f, C0247Cj0.E);
                AbstractC6885pb3.k(interfaceC2990b31, 4.0f, 46.0f, 28.0f, 28.0f, 5.0f, C0247Cj0.F);
                AbstractC6885pb3.k(interfaceC2990b31, 46.0f, 46.0f, 28.0f, 28.0f, 5.0f, C0247Cj0.G);
                AbstractC6885pb3.m(interfaceC2990b31, 18.0f, 18.0f, 6.0f, j);
                AbstractC6885pb3.m(interfaceC2990b31, 60.0f, 18.0f, 6.0f, j);
                AbstractC6885pb3.m(interfaceC2990b31, 18.0f, 60.0f, 6.0f, j);
                AbstractC6885pb3.m(interfaceC2990b31, 60.0f, 60.0f, 6.0f, j);
                for (C5911ly1 c5911ly1 : this.Q) {
                    InterfaceC2990b30.Q(interfaceC2990b31, (InterfaceC0620Fy1) c5911ly1.O, ((C8427vM) c5911ly1.P).a, null, 60);
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                this.Q.get(((Number) obj).intValue());
                return null;
            case TYPE_SINT64_VALUE:
                return ((C7745so0) this.Q.get(((Number) obj).intValue())).a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 20:
                return Boolean.valueOf(AbstractC2894ag3.b(((C6414nq0) obj).a, this.Q));
            case 21:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 22:
                return (CharSequence) this.Q.get(((Number) obj).intValue());
            case 23:
                return Long.valueOf(((JK0) ((C5911ly1) this.Q.get(((Number) obj).intValue())).O).a);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                this.Q.get(((Number) obj).intValue());
                return null;
            case 25:
                int iIntValue4 = ((Number) obj).intValue();
                if (iIntValue4 >= 0) {
                    List list6 = this.Q;
                    if (iIntValue4 <= AbstractC6820pM.f(list6)) {
                        obj2 = list6.get(iIntValue4);
                    } else {
                        obj2 = "?";
                    }
                } else {
                    obj2 = "?";
                }
                return (CharSequence) obj2;
            case 26:
                int iIntValue5 = ((Number) obj).intValue();
                if (iIntValue5 >= 0) {
                    List list7 = this.Q;
                    if (iIntValue5 <= AbstractC6820pM.f(list7)) {
                        obj3 = list7.get(iIntValue5);
                    } else {
                        obj3 = "?";
                    }
                } else {
                    obj3 = "?";
                }
                return (CharSequence) obj3;
            case 27:
                return C3640dU0.g0.k(this.Q.get(((Number) obj).intValue()));
            case 28:
                this.Q.get(((Number) obj).intValue());
                return null;
            default:
                return Long.valueOf(((XS) this.Q.get(((Number) obj).intValue())).a);
        }
    }
}
