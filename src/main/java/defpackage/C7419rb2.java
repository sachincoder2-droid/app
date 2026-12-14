package defpackage;

import com.google.crypto.tink.subtle.Base64;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: rb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7419rb2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7419rb2(String str, int i) {
        super(1);
        this.P = i;
        this.Q = str;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws JSONException {
        YQ2 yq2;
        boolean z = false;
        int i = 1;
        UG2 ug2 = UG2.a;
        String str = this.Q;
        switch (this.P) {
            case 0:
                ((JSONObject) obj).put("name", str);
                return ug2;
            case 1:
                return Boolean.valueOf(AbstractC8011tn2.n(((C2608Zb2) obj).a, str));
            case 2:
                return Boolean.valueOf(AbstractC8011tn2.n(((C2608Zb2) obj).a, AbstractC5868ln2.s0(str).toString()));
            case 3:
                return C5286jd2.a((C5286jd2) obj, null, null, null, this.Q, null, null, false, 0, false, null, null, null, 0L, 32751);
            case 4:
                return C5286jd2.a((C5286jd2) obj, null, AbstractC5868ln2.s0(str).toString(), null, null, null, null, false, 0, false, null, null, null, 0L, 32763);
            case 5:
                return C5286jd2.a((C5286jd2) obj, null, null, AbstractC5868ln2.s0(str).toString(), null, null, null, false, 0, false, null, null, null, 0L, 32759);
            case 6:
                return Boolean.valueOf(AbstractC8011tn2.n(((C5286jd2) obj).a, str));
            case 7:
                AbstractC8084u42.e((C5137j42) obj, str);
                return ug2;
            case 8:
                AbstractC8084u42.e((C5137j42) obj, str);
                return ug2;
            case 9:
                C2493Xz c2493Xz = (C2493Xz) obj;
                String strD = AbstractC7837t83.d(str);
                int i2 = 7;
                if (strD.length() != 0) {
                    String strD2 = AbstractC7837t83.d(c2493Xz.b);
                    String strD3 = AbstractC7837t83.d(c2493Xz.c);
                    if (!strD2.equals(strD)) {
                        if (strD3.equals(strD)) {
                            i = 2;
                        } else if (AbstractC8011tn2.u(strD2, strD, false)) {
                            i = 3;
                        } else if (AbstractC8011tn2.u(strD3, strD, false)) {
                            i = 4;
                        } else if (AbstractC5868ln2.x(strD2, strD, false)) {
                            i = 5;
                        } else {
                            i = AbstractC5868ln2.x(strD3, strD, false) ? 6 : 7;
                        }
                    }
                    i2 = i;
                }
                return new MZ1(c2493Xz, i2);
            case 10:
                AbstractC8084u42.e((C5137j42) obj, str);
                return ug2;
            case 11:
                AbstractC8084u42.e((C5137j42) obj, str);
                return ug2;
            case 12:
                AbstractC8084u42.e((C5137j42) obj, str);
                return ug2;
            case TYPE_UINT32_VALUE:
                AbstractC8084u42.e((C5137j42) obj, str);
                return ug2;
            case TYPE_ENUM_VALUE:
                return str;
            case TYPE_SFIXED32_VALUE:
                return C8289uq0.t((String) obj, str);
            case 16:
                InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
                ((C5137j42) obj).f(C7548s42.D, str);
                return ug2;
            case TYPE_SINT32_VALUE:
                return Boolean.valueOf(AbstractC2894ag3.b(((C5911ly1) obj).O, str));
            case TYPE_SINT64_VALUE:
                return Boolean.valueOf(AbstractC2894ag3.b(((C5911ly1) obj).O, str));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.valueOf(AbstractC2894ag3.b(((C5911ly1) obj).O, str));
            default:
                ZQ2 zq2 = (ZQ2) obj;
                String strI = Yf3.i(str);
                if (strI.length() != 0) {
                    String string = AbstractC5868ln2.s0(AbstractC5868ln2.X("id ", strI)).toString();
                    if (string.length() > 0) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= string.length()) {
                                Long lK = AbstractC7743sn2.k(string);
                                if (lK != null && lK.longValue() == zq2.a) {
                                    z = true;
                                }
                            } else if (Character.isDigit(string.charAt(i3))) {
                                i3++;
                            } else {
                                yq2 = zq2.b;
                                if (strI.equals(Yf3.i(yq2.O)) || AbstractC8011tn2.r(strI, " ", "", false).equals(AbstractC8011tn2.r(yq2.O, "_", "", false)) || AbstractC5868ln2.x(Yf3.i(zq2.c), strI, false) || AbstractC5868ln2.x(Yf3.i(zq2.d), strI, false) || AbstractC5868ln2.x(Yf3.i(zq2.e), strI, false)) {
                                    z = true;
                                }
                            }
                        }
                    } else {
                        yq2 = zq2.b;
                        if (strI.equals(Yf3.i(yq2.O))) {
                            z = true;
                        } else {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
