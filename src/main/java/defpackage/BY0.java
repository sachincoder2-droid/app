package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class BY0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BY0() {
        super(1);
        this.P = 5;
        this.Q = "_display_name";
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws JSONException {
        boolean z = true;
        UG2 ug2 = UG2.a;
        String str = this.Q;
        switch (this.P) {
            case 0:
                return Boolean.valueOf(YZ1.a((AccessibilityNodeInfo) obj).equals(str));
            case 1:
                C5060im1 c5060im1 = (C5060im1) obj;
                c5060im1.a("home");
                c5060im1.c = -1;
                c5060im1.e = false;
                c5060im1.e = AbstractC2894ag3.b(str, "home");
                c5060im1.f = false;
                c5060im1.b = true;
                return ug2;
            case 2:
                C3307cE c3307cE = (C3307cE) obj;
                if (!c3307cE.a) {
                    str = "user";
                }
                return AbstractC7055qD2.k(str, ": \"", AbstractC5868ln2.p0(140, c3307cE.b), "\"");
            case 3:
                C3307cE c3307cE2 = (C3307cE) obj;
                if (c3307cE2.a) {
                    str = "Maya";
                }
                StringBuilder sbI = AbstractC6079mb1.i(str, ": ");
                sbI.append(c3307cE2.b);
                return sbI.toString();
            case 4:
                return C7409rZ1.a((C7409rZ1) obj, 0L, 0L, 0L, 0, "deferred: " + str, 0L, 0L, System.currentTimeMillis(), false, false, 0, 0, 128767);
            case 5:
                return NK.h(new StringBuilder(), str, " LIKE ?");
            case 6:
                return Boolean.valueOf(AbstractC5868ln2.x(str, (String) obj, false));
            case 7:
                return C6718oz0.o((String) obj, str);
            case 8:
                C5137j42 c5137j42 = (C5137j42) obj;
                InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
                C8352v42 c8352v42 = C7548s42.d;
                InterfaceC2777aF0[] interfaceC2777aF0Arr2 = AbstractC8084u42.a;
                InterfaceC2777aF0 interfaceC2777aF0 = interfaceC2777aF0Arr2[2];
                c8352v42.a(c5137j42, str);
                C8352v42 c8352v43 = C7548s42.n;
                InterfaceC2777aF0 interfaceC2777aF1 = interfaceC2777aF0Arr2[9];
                c8352v43.a(c5137j42, Float.valueOf(0.0f));
                return ug2;
            case 9:
                AbstractC8084u42.e((C5137j42) obj, str);
                return ug2;
            case 10:
                AbstractC8084u42.e((C5137j42) obj, str);
                return ug2;
            case 11:
                AbstractC8084u42.e((C5137j42) obj, str);
                return ug2;
            case 12:
                return KA1.a((KA1) obj, 0L, null, this.Q, 0, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 8388543);
            case TYPE_UINT32_VALUE:
                return KA1.a((KA1) obj, 0L, null, this.Q, 0, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 8388543);
            case TYPE_ENUM_VALUE:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                EB0 eb0 = (EB0) c5911ly1.O;
                String str2 = (String) c5911ly1.P;
                if (eb0 != EB0.P || (C8770wd3.N(C4133fJ2.b.get(), str) && !FB0.d(str2))) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case TYPE_SFIXED32_VALUE:
                int iIntValue = ((Number) obj).intValue();
                List list = KH1.a;
                return KH1.p("friend.add", iIntValue, new C5911ly1("to", str));
            case 16:
                int iIntValue2 = ((Number) obj).intValue();
                List list2 = KH1.a;
                return KH1.p("invite.cancel", iIntValue2, new C5911ly1("invite", str));
            case TYPE_SINT32_VALUE:
                int iIntValue3 = ((Number) obj).intValue();
                List list3 = KH1.a;
                return KH1.p("room.chat_request", iIntValue3, new C5911ly1("room", str));
            case TYPE_SINT64_VALUE:
                int iIntValue4 = ((Number) obj).intValue();
                List list4 = KH1.a;
                return KH1.p("room.leave", iIntValue4, new C5911ly1("room", str));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                int iIntValue5 = ((Number) obj).intValue();
                List list5 = KH1.a;
                return KH1.p("profile.set", iIntValue5, new C5911ly1("name", str));
            case 20:
                int iIntValue6 = ((Number) obj).intValue();
                List list6 = KH1.a;
                return KH1.v("friend.remove", iIntValue6, str, new C5911ly1[0]);
            case 21:
                int iIntValue7 = ((Number) obj).intValue();
                List list7 = KH1.a;
                return KH1.p("room.start", iIntValue7, new C5911ly1("room", str));
            case 22:
                int iIntValue8 = ((Number) obj).intValue();
                List list8 = KH1.a;
                return KH1.v("unblock", iIntValue8, str, new C5911ly1[0]);
            case 23:
                Set set = AbstractC4676hL1.a;
                return Boolean.valueOf(AbstractC4676hL1.c(str, ((C4408gL1) obj).c));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C4408gL1 c4408gL1 = (C4408gL1) obj;
                Set set2 = AbstractC4676hL1.a;
                return new C5911ly1(c4408gL1, Double.valueOf(AbstractC4676hL1.e(str, c4408gL1.c)));
            case 25:
                return Boolean.valueOf(AbstractC2894ag3.b(((C9529zT1) obj).a, str));
            case 26:
                return Boolean.valueOf(((String) obj).equalsIgnoreCase(AbstractC5868ln2.s0(str).toString()));
            case 27:
                return Boolean.valueOf(AbstractC8011tn2.n(((J91) obj).b, str));
            case 28:
                AbstractC8084u42.e((C5137j42) obj, str);
                return ug2;
            default:
                ((JSONObject) obj).put("name", str);
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BY0(String str, int i) {
        super(1);
        this.P = i;
        this.Q = str;
    }
}
