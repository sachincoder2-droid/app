package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PowerManager;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: p4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6742p4 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6742p4(NM nm, Context context) {
        super(1);
        this.P = 19;
        this.Q = context;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws JSONException {
        boolean zIsIgnoringBatteryOptimizations;
        EnumC9374yt1 enumC9374yt1;
        boolean z = true;
        switch (this.P) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                C8806wl1 c8806wl1 = C8806wl1.a;
                Context context = this.Q;
                c8806wl1.c(context);
                C6931pl1 c6931pl1 = C8806wl1.b;
                if (c6931pl1.b != zBooleanValue) {
                    c6931pl1.g(zBooleanValue);
                    C2544Yl2 c2544Yl2 = C8806wl1.c;
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, bool);
                    try {
                        context.getApplicationContext().getSharedPreferences("maya_name_only", 0).edit().putBoolean("on", zBooleanValue).remove("open_until").remove("open_boot").apply();
                        break;
                    } catch (Throwable unused) {
                    }
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("NAME setting ".concat(zBooleanValue ? "on" : "off"));
                    AbstractC3806e6.c("NAME mode " + (zBooleanValue ? "name" : "off") + " until=0 by=settings");
                    C8806wl1.d(System.currentTimeMillis());
                    try {
                        InterfaceC0035Ai0 interfaceC0035Ai0 = C8806wl1.h;
                        if (interfaceC0035Ai0 != null) {
                            interfaceC0035Ai0.a();
                        }
                        break;
                    } catch (Throwable unused2) {
                    }
                }
                return UG2.a;
            case 1:
                long jLongValue = ((Number) obj).longValue();
                SharedPreferences.Editor editorD = AbstractC0094Ax.d(0, this.Q, "maya_agentic");
                editorD.putLong("llm_stand_in_at", jLongValue);
                editorD.apply();
                K7.d.a();
                return UG2.a;
            case 2:
                C2221Vj c2221Vj = (C2221Vj) obj;
                SharedPreferences.Editor editorD2 = AbstractC0094Ax.d(0, this.Q, "maya_agentic");
                JSONObject jSONObjectPut = new JSONObject().put("model", c2221Vj.a).put("proved", c2221Vj.b).put("vision", c2221Vj.c).put("checked", c2221Vj.f);
                JSONArray jSONArray = new JSONArray();
                for (C2117Uj c2117Uj : c2221Vj.d) {
                    jSONArray.put(new JSONObject().put("id", c2117Uj.a).put("v", c2117Uj.b));
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("candidates", jSONArray);
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : c2221Vj.e.entrySet()) {
                    jSONObject.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
                }
                editorD2.putString("auto_free_pick", jSONObjectPut2.put("failed", jSONObject).toString()).apply();
                return UG2.a;
            case 3:
                int i = AbstractC9316yf3.i(((Number) obj).intValue(), 0, AbstractC8931xE.b.size() - 1);
                C8322uy1 c8322uy1 = AbstractC8931xE.c;
                c8322uy1.i(i);
                AbstractC0094Ax.d(0, this.Q, "chess_ui").putInt("board_theme", c8322uy1.h()).apply();
                return UG2.a;
            case 4:
                int iIntValue = ((Number) obj).intValue();
                C9126xy1 c9126xy1 = AbstractC8931xE.a;
                int i2 = AbstractC9316yf3.i(iIntValue, 0, 1);
                C8322uy1 c8322uy2 = AbstractC8931xE.d;
                c8322uy2.i(i2);
                AbstractC0094Ax.d(0, this.Q, "chess_ui").putInt("piece_set", c8322uy2.h()).apply();
                return UG2.a;
            case 5:
                if (((InterfaceC9080xn) obj) instanceof C8544vn) {
                    C1590Ph0 c1590Ph0 = C1590Ph0.a;
                    if (C1590Ph0.c(this.Q).b) {
                        throw new C0551Fh0();
                    }
                }
                return UG2.a;
            case 6:
                return new P2(this.Q, 8);
            case 7:
                GD0 gd0 = MayaForegroundService.T5;
                GD0.E(this.Q, (String) obj);
                return UG2.a;
            case 8:
                GD0 gd1 = MayaForegroundService.T5;
                GD0.E(this.Q, (String) obj);
                return UG2.a;
            case 9:
                GD0 gd2 = MayaForegroundService.T5;
                GD0.E(this.Q, (String) obj);
                return UG2.a;
            case 10:
                String str = (String) obj;
                C5746lL1 c5746lL1J = C5746lL1.h.j(this.Q);
                if (!AbstractC8011tn2.o(str)) {
                    synchronized (c5746lL1J.c) {
                        Map mapC = c5746lL1J.c();
                        DC2 dc2 = (DC2) ((LinkedHashMap) mapC).get(str);
                        mapC.put(str, new DC2((dc2 != null ? dc2.b : 0) + 1, (dc2 != null ? dc2.d : 0) + 1, dc2 != null ? dc2.e : 0, System.currentTimeMillis(), str));
                    }
                    AbstractC5030if3.f(c5746lL1J.e, null, 0, new EC2(c5746lL1J, null), 3);
                }
                return UG2.a;
            case 11:
                String str2 = (String) obj;
                C5746lL1 c5746lL1J2 = C5746lL1.h.j(this.Q);
                if (!AbstractC8011tn2.o(str2)) {
                    synchronized (c5746lL1J2.c) {
                        Map mapC2 = c5746lL1J2.c();
                        DC2 dc3 = (DC2) ((LinkedHashMap) mapC2).get(str2);
                        mapC2.put(str2, new DC2((dc3 != null ? dc3.b : 0) + 1, dc3 != null ? dc3.d : 0, dc3 != null ? dc3.e : 0, System.currentTimeMillis(), str2));
                    }
                    AbstractC5030if3.f(c5746lL1J2.e, null, 0, new EC2(c5746lL1J2, null), 3);
                }
                return UG2.a;
            case 12:
                Bundle bundle = (Bundle) obj;
                C3454cm1 c3454cm1A = R63.a(this.Q);
                if (bundle != null) {
                    bundle.setClassLoader(c3454cm1A.a.getClassLoader());
                    c3454cm1A.d = bundle.getBundle("android-support-nav:controller:navigatorState");
                    c3454cm1A.e = bundle.getParcelableArray("android-support-nav:controller:backStack");
                    LinkedHashMap linkedHashMap = c3454cm1A.n;
                    linkedHashMap.clear();
                    int[] intArray = bundle.getIntArray("android-support-nav:controller:backStackDestIds");
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("android-support-nav:controller:backStackIds");
                    if (intArray != null && stringArrayList != null) {
                        int length = intArray.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            c3454cm1A.m.put(Integer.valueOf(intArray[i3]), stringArrayList.get(i4));
                            i3++;
                            i4++;
                        }
                    }
                    ArrayList<String> stringArrayList2 = bundle.getStringArrayList("android-support-nav:controller:backStackStates");
                    if (stringArrayList2 != null) {
                        for (String str3 : stringArrayList2) {
                            Parcelable[] parcelableArray = bundle.getParcelableArray("android-support-nav:controller:backStackStates:" + str3);
                            if (parcelableArray != null) {
                                C8791wi c8791wi = new C8791wi(parcelableArray.length);
                                int i5 = 0;
                                while (i5 < parcelableArray.length) {
                                    int i6 = i5 + 1;
                                    try {
                                        c8791wi.h((C1399Nl1) parcelableArray[i5]);
                                        i5 = i6;
                                    } catch (ArrayIndexOutOfBoundsException e) {
                                        throw new NoSuchElementException(e.getMessage());
                                    }
                                }
                                linkedHashMap.put(str3, c8791wi);
                            }
                        }
                    }
                    c3454cm1A.f = bundle.getBoolean("android-support-nav:controller:deepLinkHandled");
                }
                return c3454cm1A;
            case TYPE_UINT32_VALUE:
                S60 s60 = (S60) obj;
                String strZ = C8770wd3.z(s60);
                String strB = s60.b();
                Context context2 = this.Q;
                InterfaceC8830wr1 interfaceC8830wr1T = C8770wd3.T(context2, strB, strZ);
                Double dK = C8770wd3.K(context2, s60.b(), strZ);
                double dMax = 0.5d;
                if (interfaceC8830wr1T instanceof C8562vr1) {
                    double d = ((C8562vr1) interfaceC8830wr1T).a;
                    if (d > 0.0d) {
                        dMax = Math.max(0.5d, d * 1.45d);
                    }
                } else if (interfaceC8830wr1T instanceof C8026tr1) {
                    C8026tr1 c8026tr1 = (C8026tr1) interfaceC8830wr1T;
                    boolean z2 = c8026tr1.d;
                    double d2 = c8026tr1.a;
                    if (z2) {
                        dMax = Math.max(0.5d, d2);
                    } else if (d2 > 0.0d) {
                        dMax = Math.max(0.5d, d2 * 1.45d);
                    }
                }
                return Double.valueOf(Math.max(dMax, dK != null ? dK.doubleValue() : 0.0d));
            case TYPE_ENUM_VALUE:
                S60 s61 = (S60) obj;
                String strZ2 = C8770wd3.z(s61);
                String strB2 = s61.b();
                Context context3 = this.Q;
                InterfaceC8830wr1 interfaceC8830wr1T2 = C8770wd3.T(context3, strB2, strZ2);
                Double dK2 = C8770wd3.K(context3, s61.b(), strZ2);
                if (!(interfaceC8830wr1T2 instanceof C8026tr1) && dK2 == null) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case TYPE_SFIXED32_VALUE:
                C2363Ws1 c2363Ws1 = C2363Ws1.a;
                AbstractC5030if3.f(C2363Ws1.g, null, 0, new C2155Us1(null, this.Q.getApplicationContext(), (String) obj), 3);
                return UG2.a;
            case 16:
                if (((EnumC0080At1) obj) == EnumC0080At1.O) {
                    Context context4 = this.Q;
                    try {
                        zIsIgnoringBatteryOptimizations = ((PowerManager) context4.getSystemService("power")).isIgnoringBatteryOptimizations(context4.getPackageName());
                    } catch (Exception unused3) {
                        zIsIgnoringBatteryOptimizations = true;
                    }
                    z = zIsIgnoringBatteryOptimizations ? false : true;
                    break;
                }
                return Boolean.valueOf(z);
            case TYPE_SINT32_VALUE:
                EnumC5721lF0 enumC5721lF0 = (EnumC5721lF0) obj;
                C2544Yl2 c2544Yl3 = C9106xt1.a;
                switch (enumC5721lF0) {
                    case OK:
                        enumC9374yt1 = EnumC9374yt1.KEY_OK;
                        break;
                    case WRONG_TEXT:
                    case NOT_ALLOWED:
                    case NO_INTERNET:
                    case BUSY:
                    case UNKNOWN:
                        enumC9374yt1 = null;
                        break;
                    case REJECTED:
                        enumC9374yt1 = EnumC9374yt1.KEY_BAD;
                        break;
                    default:
                        throw new C6288nN();
                }
                if (enumC9374yt1 != null) {
                    C9106xt1.f(this.Q, Collections.singletonList(new C0184Bt1(enumC9374yt1, null, 0, 6)), C0880Il1.p0, AbstractC1329Mu.h("KEY_", enumC5721lF0.name()));
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                Context context5 = this.Q;
                if (context5.getPackageManager().canRequestPackageInstalls()) {
                    C3770dy2 c3770dy2 = C3770dy2.a;
                    C3770dy2.e(context5, context5);
                }
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                try {
                    this.Q.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) obj)).addFlags(1).addFlags(268435456));
                    break;
                } catch (Throwable unused4) {
                }
                return UG2.a;
            default:
                Context context6 = this.Q;
                String strH = AbstractC8765wc3.h(context6, R.string.shell_lic_ref_share_message, (String) obj);
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", strH);
                try {
                    context6.startActivity(Intent.createChooser(intent, AbstractC8765wc3.h(context6, R.string.shell_lic_ref_share_title, new Object[0])).addFlags(268435456));
                    break;
                } catch (Throwable unused5) {
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6742p4(Context context, int i) {
        super(1);
        this.P = i;
        this.Q = context;
    }
}
