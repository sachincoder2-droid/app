package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class R8 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ R8(String str, int i) {
        super(1);
        this.P = i;
        this.Q = str;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0213  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Object nu1;
        String str = "";
        boolean z = false;
        UG2 ug2 = UG2.a;
        String str2 = this.Q;
        switch (this.P) {
            case 0:
                InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
                C8352v42 c8352v42 = C7548s42.d;
                InterfaceC2777aF0 interfaceC2777aF0 = AbstractC8084u42.a[2];
                c8352v42.a((C5137j42) obj, str2);
                return ug2;
            case 1:
                AbstractC8084u42.e((C5137j42) obj, str2);
                return ug2;
            case 2:
                AbstractC8084u42.e((C5137j42) obj, str2);
                return ug2;
            case 3:
                String str3 = (String) obj;
                Set set = AbstractC1454Nz0.a;
                if (str3 != null && !AbstractC8011tn2.o(str3) && (str3.equals(str2) || AbstractC1454Nz0.a.contains(str3))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                String str4 = (String) obj;
                Set set2 = AbstractC1454Nz0.a;
                if (str4 != null && !AbstractC8011tn2.o(str4) && (str4.equals(str2) || AbstractC1454Nz0.a.contains(str4))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                AbstractC8084u42.e((C5137j42) obj, str2);
                return ug2;
            case 6:
                C5137j42 c5137j42 = (C5137j42) obj;
                if (str2.length() > 0) {
                    AbstractC8084u42.e(c5137j42, str2);
                }
                return ug2;
            case 7:
                C2792aJ c2792aJ = (C2792aJ) obj;
                String str5 = str;
                if (c2792aJ.c.length() > 0) {
                    str5 = " " + str2;
                }
                return NK.h(new StringBuilder(), c2792aJ.a, str5);
            case 8:
                return Boolean.valueOf(T93.a(((C3971ei0) obj).b).equals(str2));
            case 9:
                Map map = AbstractC8538vl1.a;
                return Boolean.valueOf(AbstractC8538vl1.k(AbstractC8538vl1.q(str2), AbstractC8538vl1.q(T93.a(((C3971ei0) obj).b)), false));
            case 10:
                String strA = T93.a(((C3971ei0) obj).b);
                return Boolean.valueOf(AbstractC5868ln2.l0(strA, ' ', strA).equals(str2));
            case 11:
                String str6 = ((C3971ei0) obj).b;
                if (!AbstractC8011tn2.u(T93.a(str6), str2, false)) {
                    Map map2 = AbstractC8538vl1.a;
                    z = AbstractC8538vl1.i(AbstractC8538vl1.q(str2), AbstractC8538vl1.q(T93.a(str6)));
                }
                return Boolean.valueOf(z);
            case 12:
                C3971ei0 c3971ei0 = (C3971ei0) obj;
                List<String> listD0 = AbstractC5868ln2.d0(str2, new char[]{' '}, 0, 6);
                if (listD0.isEmpty()) {
                    z = true;
                } else {
                    for (String str7 : listD0) {
                        if (str7.length() <= 0 || !AbstractC5868ln2.x(T93.a(c3971ei0.b), str7, false)) {
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case TYPE_UINT32_VALUE:
                int iIntValue = ((Number) obj).intValue();
                C2238Vn0 c2238Vn0 = C2238Vn0.a;
                C2238Vn0.c(str2, new C1302Mn0(iIntValue));
                return ug2;
            case TYPE_ENUM_VALUE:
                AbstractC8084u42.e((C5137j42) obj, str2);
                return ug2;
            case TYPE_SFIXED32_VALUE:
                AbstractC8084u42.e((C5137j42) obj, str2);
                return ug2;
            case 16:
                AbstractC8084u42.e((C5137j42) obj, str2);
                return ug2;
            case TYPE_SINT32_VALUE:
                AbstractC8084u42.e((C5137j42) obj, str2);
                return ug2;
            case TYPE_SINT64_VALUE:
                AbstractC8084u42.e((C5137j42) obj, str2);
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AbstractC8084u42.e((C5137j42) obj, str2);
                return ug2;
            case 20:
                AbstractC8084u42.e((C5137j42) obj, str2);
                return ug2;
            case 21:
                C5137j42 c5137j43 = (C5137j42) obj;
                AbstractC8084u42.e(c5137j43, str2);
                AbstractC8084u42.g(c5137j43, 5);
                return ug2;
            case 22:
                C8853wx0 c8853wx0 = (C8853wx0) obj;
                ConcurrentHashMap.KeySetView keySetView = AbstractC9121xx0.a;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : c8853wx0.b) {
                    if (!AbstractC2894ag3.b(((C7513rx0) obj2).a, str2)) {
                        arrayList.add(obj2);
                    }
                }
                return C8853wx0.a(c8853wx0, arrayList);
            case 23:
                C8853wx0 c8853wx1 = (C8853wx0) obj;
                ConcurrentHashMap.KeySetView keySetView2 = AbstractC9121xx0.a;
                EnumC8049tx0 enumC8049tx0 = EnumC8049tx0.FELL_BACK;
                List<C7513rx0> list = c8853wx1.b;
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
                for (C7513rx0 c7513rx0 : list) {
                    if (AbstractC2894ag3.b(c7513rx0.a, str2)) {
                        c7513rx0 = new C7513rx0(c7513rx0.a, c7513rx0.b, c7513rx0.c, c7513rx0.d, c7513rx0.e, c7513rx0.f, c7513rx0.g, enumC8049tx0);
                    }
                    arrayList2.add(c7513rx0);
                }
                return C8853wx0.a(c8853wx1, arrayList2);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C5137j42 c5137j44 = (C5137j42) obj;
                AbstractC8084u42.e(c5137j44, str2);
                AbstractC8084u42.g(c5137j44, 5);
                return ug2;
            case 25:
                String strValueOf = String.valueOf(System.currentTimeMillis() / 1000.0d);
                C5911ly1 c5911ly1 = new C5911ly1("X-Ops-Device", str2);
                C5911ly1 c5911ly2 = new C5911ly1("X-Ops-Ts", strValueOf);
                Charset charset = SD.a;
                byte[] bytes = ((String) obj).getBytes(charset);
                String strD = AbstractC7291r63.d("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
                String str8 = str;
                if (strD.length() != 0) {
                    try {
                        Mac mac = Mac.getInstance("HmacSHA256");
                        mac.init(new SecretKeySpec(strD.getBytes(charset), "HmacSHA256"));
                        mac.update(strValueOf.getBytes(charset));
                        mac.update((byte) 46);
                        mac.update(bytes);
                        nu1 = AbstractC0450Ei.D(mac.doFinal(), "", null, null, C7872tH0.h0, 30);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Object obj3 = str;
                    if (!(nu1 instanceof NU1)) {
                        obj3 = nu1;
                    }
                    str8 = (String) obj3;
                    break;
                }
                return PU0.g(c5911ly1, c5911ly2, new C5911ly1("X-Ops-Sig", str8));
            case 26:
                AbstractC8084u42.e((C5137j42) obj, str2);
                return ug2;
            case 27:
                AbstractC8084u42.e((C5137j42) obj, str2);
                return ug2;
            case 28:
                return Boolean.valueOf(AbstractC8011tn2.n(((C2837aU0) obj).b, AbstractC5868ln2.s0(str2).toString()));
            default:
                return Boolean.valueOf(AbstractC8011tn2.n(((C2837aU0) obj).b, str2));
        }
    }
}
