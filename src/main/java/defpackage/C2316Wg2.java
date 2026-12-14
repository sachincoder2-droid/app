package defpackage;

import android.content.Intent;
import android.os.Build;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.tapsend.TapSendActivity;
import com.google.crypto.tink.subtle.Base64;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Wg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2316Wg2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2316Wg2(Object obj, int i) {
        super(1);
        this.P = i;
        this.Q = obj;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x012d  */
    /* JADX WARN: Code duplicated, block: B:38:0x015b  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws JSONException {
        long j;
        float f;
        Intent intent = null;
        switch (this.P) {
            case 0:
                if (obj instanceof AbstractC4526gm2) {
                    ((AbstractC4526gm2) obj).g(4);
                }
                ((C5319jk1) this.Q).a(obj);
                return UG2.a;
            case 1:
                C3701dh2 c3701dh2 = (C3701dh2) this.Q;
                if (!c3701dh2.h) {
                    synchronized (c3701dh2.f) {
                        C3433ch2 c3433ch2 = c3701dh2.i;
                        Object obj2 = c3433ch2.b;
                        int i = c3433ch2.d;
                        C2431Xj1 c2431Xj1 = c3433ch2.c;
                        if (c2431Xj1 == null) {
                            c2431Xj1 = new C2431Xj1();
                            c3433ch2.c = c2431Xj1;
                            c3433ch2.f.i(obj2, c2431Xj1);
                        }
                        c3433ch2.c(obj, i, obj2, c2431Xj1);
                    }
                }
                return UG2.a;
            case 2:
                String strConcat = "com.instagram.android:id/".concat("search_tab");
                ((C1488Oh2) this.Q).getClass();
                return C1488Oh2.d((MayaAccessibilityService) obj, strConcat);
            case 3:
                InterfaceC2300Wc2 interfaceC2300Wc2 = (InterfaceC2300Wc2) ((AD1) this.Q).b.get((String) obj);
                if (interfaceC2300Wc2 != null) {
                    return interfaceC2300Wc2.a();
                }
                return null;
            case 4:
                ZB0 zb0 = (ZB0) obj;
                return ((CharSequence) this.Q).subSequence(zb0.O, zb0.P + 1).toString();
            case 5:
                Throwable th = (Throwable) obj;
                C3204bq2 c3204bq2 = (C3204bq2) this.Q;
                InterfaceC2077Tz interfaceC2077Tz = c3204bq2.Q;
                if (interfaceC2077Tz != null) {
                    interfaceC2077Tz.o(th);
                }
                c3204bq2.Q = null;
                return UG2.a;
            case 6:
                EnumC3746ds2 enumC3746ds2 = (EnumC3746ds2) obj;
                Set set = TapSendActivity.n0;
                TapSendActivity tapSendActivity = (TapSendActivity) this.Q;
                Object value = tapSendActivity.l().c.O.getValue();
                C4562gv2 c4562gv2 = value instanceof C4562gv2 ? (C4562gv2) value : null;
                if (c4562gv2 != null) {
                    switch (enumC3746ds2.ordinal()) {
                        case 0:
                        case 8:
                            tapSendActivity.l().g();
                            tapSendActivity.finish();
                            break;
                        case 1:
                            tapSendActivity.l().h();
                            break;
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                            int iOrdinal = enumC3746ds2.ordinal();
                            if (iOrdinal == 2) {
                                intent = new Intent("android.settings.NFC_SETTINGS");
                            } else if (iOrdinal == 3) {
                                intent = Build.VERSION.SDK_INT >= 29 ? new Intent("android.settings.panel.action.WIFI") : new Intent("android.settings.WIFI_SETTINGS");
                            } else if (iOrdinal == 4) {
                                intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                            } else if (iOrdinal == 6) {
                                intent = new Intent("android.settings.INTERNAL_STORAGE_SETTINGS");
                            }
                            if (intent != null && !AbstractC6761p73.d(tapSendActivity, intent)) {
                                AbstractC6761p73.d(tapSendActivity, new Intent("android.settings.SETTINGS"));
                            }
                            break;
                        case 5:
                            AbstractC0493Es2 abstractC0493Es2 = c4562gv2.a;
                            C9371ys2 c9371ys2 = abstractC0493Es2 instanceof C9371ys2 ? (C9371ys2) abstractC0493Es2 : null;
                            if (c9371ys2 != null) {
                                tapSendActivity.m0.f(c9371ys2.b);
                            }
                            break;
                        case 7:
                            tapSendActivity.m();
                            break;
                    }
                }
                return UG2.a;
            case 7:
                int iIntValue = ((Number) obj).intValue();
                C1029Jw2 c1029Jw2 = (C1029Jw2) this.Q;
                return AbstractC1258Mc0.h(c1029Jw2.a, c1029Jw2.i.e + iIntValue, "l", ":");
            case 8:
                return C8289uq0.t((String) obj, ((C6180my2) this.Q).b);
            case 9:
                float[] fArr = ((C7672sY0) obj).a;
                InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) this.Q;
                if (interfaceC7876tI0.J()) {
                    Sg3.f(interfaceC7876tI0).O(interfaceC7876tI0, fArr);
                }
                return UG2.a;
            case 10:
                float fFloatValue = ((Number) obj).floatValue();
                C4365gA2 c4365gA2 = (C4365gA2) this.Q;
                float fH = c4365gA2.a.h() + fFloatValue;
                C8054ty1 c8054ty1 = c4365gA2.b;
                float fH2 = c8054ty1.h();
                C8054ty1 c8054ty2 = c4365gA2.a;
                if (fH > fH2) {
                    fFloatValue = c8054ty1.h() - c8054ty2.h();
                } else if (fH < 0.0f) {
                    fFloatValue = -c8054ty2.h();
                }
                c8054ty2.i(c8054ty2.h() + fFloatValue);
                return Float.valueOf(fFloatValue);
            case 11:
                C5802lZ1 c5802lZ1 = (C5802lZ1) this.Q;
                return AbstractC6111mh3.d((UY1) obj, c5802lZ1.f, c5802lZ1.g);
            case 12:
                String str = ((C6255nE2) obj).a;
                ((C7326rE2) this.Q).getClass();
                return C7326rE2.w(str);
            case TYPE_UINT32_VALUE:
                return new P2((C4961iP2) this.Q, 17);
            case TYPE_ENUM_VALUE:
                byte[] bArr = (byte[]) obj;
                ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.Q;
                synchronized (byteArrayOutputStream) {
                    byteArrayOutputStream.write(bArr);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                C4973iS2 c4973iS2 = (C4973iS2) obj;
                String strA = c4973iS2.a();
                if (AbstractC8011tn2.o(strA)) {
                    strA = AbstractC5868ln2.p0(40, c4973iS2.v);
                }
                String string = AbstractC5868ln2.s0(strA.replace('\"', '\'').replace('\n', ' ')).toString();
                Set set2 = AbstractC0015Ad0.a;
                String str2 = AbstractC0015Ad0.a(c4973iS2, (GS2) this.Q).a() ? " FINAL" : "";
                StringBuilder sb = new StringBuilder("#");
                AbstractC0094Ax.s(c4973iS2.a, " \"", string, "\"", sb);
                sb.append(str2);
                return sb.toString();
            case 16:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                C8279un2 c8279un2 = new C8279un2(4.0f, 0.0f, 0, 0, null, 30);
                C4506gi.a.a();
                long j2 = C4506gi.c().l;
                float fD = C2088Ub2.d(interfaceC2990b30.d());
                float fB = C2088Ub2.b(interfaceC2990b30.d());
                float f2 = fD / 2.0f;
                float f3 = fB / 2.0f;
                float fMin = (Math.min(fD, fB) / 2.0f) * 0.8f;
                C4275fr c4275fr = (C4275fr) this.Q;
                String str3 = c4275fr.a;
                switch (str3.hashCode()) {
                    case -1360216880:
                        j = j2;
                        if (!str3.equals("circle")) {
                            InterfaceC2990b30.e0(interfaceC2990b30, j, R73.a(f2 - fMin, f3 - (0.7f * fMin)), AbstractC4986iW.a(2 * fMin, 1.4f * fMin), 0.0f, c8279un2, 104);
                        } else {
                            interfaceC2990b30.G(j, fMin, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(f2, f3), 1.0f, (120 & 16) != 0 ? C6892pd0.a : c8279un2, null, 3);
                        }
                        break;
                    case 3321844:
                        if (!str3.equals("line")) {
                            j = j2;
                            InterfaceC2990b30.e0(interfaceC2990b30, j, R73.a(f2 - fMin, f3 - (0.7f * fMin)), AbstractC4986iW.a(2 * fMin, 1.4f * fMin), 0.0f, c8279un2, 104);
                        } else {
                            f = f2 + fMin;
                            interfaceC2990b30.y(j2, R73.a(f2 - fMin, f3), R73.a(f, f3), 4.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                            if (AbstractC2894ag3.b(c4275fr.a, "arrow")) {
                                float f4 = f - (0.3f * fMin);
                                float f5 = fMin * 0.25f;
                                interfaceC2990b30.y(j2, R73.a(f, f3), R73.a(f4, f3 - f5), 4.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                                interfaceC2990b30.y(j2, R73.a(f, f3), R73.a(f4, f3 + f5), 4.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                            }
                        }
                        break;
                    case 93090825:
                        if (!str3.equals("arrow")) {
                            j = j2;
                            InterfaceC2990b30.e0(interfaceC2990b30, j, R73.a(f2 - fMin, f3 - (0.7f * fMin)), AbstractC4986iW.a(2 * fMin, 1.4f * fMin), 0.0f, c8279un2, 104);
                        } else {
                            f = f2 + fMin;
                            interfaceC2990b30.y(j2, R73.a(f2 - fMin, f3), R73.a(f, f3), 4.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                            if (AbstractC2894ag3.b(c4275fr.a, "arrow")) {
                                float f6 = f - (0.3f * fMin);
                                float f7 = fMin * 0.25f;
                                interfaceC2990b30.y(j2, R73.a(f, f3), R73.a(f6, f3 - f7), 4.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                                interfaceC2990b30.y(j2, R73.a(f, f3), R73.a(f6, f3 + f7), 4.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                            }
                        }
                        break;
                    case 1497762312:
                        if (!str3.equals("triangle")) {
                            j = j2;
                            InterfaceC2990b30.e0(interfaceC2990b30, j, R73.a(f2 - fMin, f3 - (0.7f * fMin)), AbstractC4986iW.a(2 * fMin, 1.4f * fMin), 0.0f, c8279un2, 104);
                        } else {
                            C1461Ob c1461ObA = AbstractC7148qa3.a();
                            c1461ObA.i(f2, f3 - fMin);
                            float f8 = f3 + fMin;
                            c1461ObA.h(f2 - fMin, f8);
                            c1461ObA.h(f2 + fMin, f8);
                            c1461ObA.e();
                            InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA, j2, c8279un2, 52);
                        }
                        break;
                    default:
                        j = j2;
                        InterfaceC2990b30.e0(interfaceC2990b30, j, R73.a(f2 - fMin, f3 - (0.7f * fMin)), AbstractC4986iW.a(2 * fMin, 1.4f * fMin), 0.0f, c8279un2, 104);
                        break;
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                List list = (List) ((HashMap) this.Q).get(Long.valueOf(((C3952ee1) obj).a));
                return list == null ? Q50.O : list;
            case TYPE_SINT64_VALUE:
                return Boolean.valueOf(((C3952ee1) obj).a == ((C3952ee1) this.Q).a);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.valueOf(((JJ2) ((C5911ly1) obj).O).a == ((JJ2) this.Q).a);
            default:
                JSONObject jSONObject = ((JSONArray) this.Q).getJSONObject(((Number) obj).intValue());
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("statistics");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                return AbstractC1329Mu.j(AbstractC0094Ax.n("• ", jSONObject.getJSONObject("snippet").optString("title"), " — ", jSONObjectOptJSONObject.optString("viewCount", "0"), " views, "), jSONObjectOptJSONObject.optString("likeCount", "0"), " likes, ", jSONObjectOptJSONObject.optString("commentCount", "0"), " comments");
        }
    }
}
