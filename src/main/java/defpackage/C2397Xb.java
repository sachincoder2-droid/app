package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: Xb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2397Xb extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2397Xb(C9633zr0 c9633zr0, String str, String str2, String str3, JSONObject jSONObject) {
        super(0);
        this.P = 8;
        this.Q = c9633zr0;
        this.T = str;
        this.R = str2;
        this.S = str3;
        this.U = jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [Hi0] */
    /* JADX WARN: Type inference failed for: r4v0, types: [fU] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        String string;
        String str;
        String str2;
        String str3 = "";
        ?? r4 = 0;
        string = null;
        String string2 = null;
        switch (this.P) {
            case 0:
                ((HJ1) this.Q).k((InterfaceC0035Ai0) this.R, (KJ1) this.S, (String) this.T, (EnumC8144uI0) this.U);
                return UG2.a;
            case 1:
                AbstractC5030if3.f((WU) this.Q, null, 0, new C1717Qn((Context) this.R, (CG2) this.S, (C8322uy1) this.T, (InterfaceC6123mk1) this.U, null), 3);
                return UG2.a;
            case 2:
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
                String string3 = AbstractC5868ln2.s0((String) interfaceC6123mk1.getValue()).toString();
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.S;
                Uri uri = (Uri) interfaceC6123mk2.getValue();
                Context context = (Context) this.Q;
                if (uri != null) {
                    GD0 gd0 = MayaForegroundService.T5;
                    GD0.G(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.SEND_FILE").putExtra("extra_file_uri", uri.toString()).putExtra("extra_text", string3));
                } else if (((Boolean) ((InterfaceC6123mk1) this.T).getValue()).booleanValue() && string3.length() > 0) {
                    GD0 gd1 = MayaForegroundService.T5;
                    GD0.G(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.VOICE_REPLY_PREPARE").putExtra("extra_text", string3));
                } else if (string3.length() > 0) {
                    GD0 gd2 = MayaForegroundService.T5;
                    GD0.G(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.CHAT_TEXT").putExtra("extra_text", string3));
                }
                interfaceC6123mk1.setValue("");
                interfaceC6123mk2.setValue(null);
                ((InterfaceC6123mk1) this.U).setValue("");
                return UG2.a;
            case 3:
                int iH = ((C8322uy1) this.R).h();
                if (iH == 0) {
                    r4 = 0;
                } else if (iH == 1) {
                    r4 = 1;
                }
                Boolean bool = (Boolean) ((InterfaceC6123mk1) this.S).getValue();
                bool.booleanValue();
                List list = O60.k;
                Integer numValueOf = Integer.valueOf(F63.d((int) ((Number) ((InterfaceC6123mk1) this.T).getValue()).floatValue()));
                Boolean bool2 = (Boolean) ((InterfaceC6123mk1) this.U).getValue();
                bool2.booleanValue();
                ((InterfaceC0763Hi0) this.Q).q(r4, bool, numValueOf, bool2);
                return UG2.a;
            case 4:
                AbstractC5030if3.f((WU) this.Q, null, 0, new C4134fK((HK) this.R, (C3064bK) this.S, (Context) this.T, (C8322uy1) this.U, null), 3);
                return UG2.a;
            case 5:
                ((Context) this.Q).getSharedPreferences("maya_faces", 0).edit().putLong("consent_v1", System.currentTimeMillis()).apply();
                List list2 = AbstractC2190Vb0.b;
                ((InterfaceC6123mk1) this.T).setValue(Boolean.TRUE);
                ((InterfaceC6123mk1) this.U).setValue(null);
                AbstractC6500o90.a.i((C6232n90) this.S);
                ((InterfaceC0035Ai0) this.R).a();
                return UG2.a;
            case 6:
                ED0 ed0 = (ED0) this.Q;
                V93.d((WU) this.T, (InterfaceC6123mk1) this.U, AbstractC1329Mu.h("inv:", ed0.a), new C4((C5730lH1) this.S, ed0, (TZ0) ((InterfaceC0035Ai0) this.R), null, 2));
                return UG2.a;
            case 7:
                ((InterfaceC6123mk1) this.Q).setValue(Boolean.FALSE);
                V93.d((WU) this.T, (InterfaceC6123mk1) this.U, "name", new C4883i7((C5730lH1) this.S, (String) ((InterfaceC6123mk1) this.R).getValue(), r4, 7));
                return UG2.a;
            case 8:
                KT1 kt1 = new KT1();
                kt1.f(((String) this.T) + ((String) this.R));
                ((C9633zr0) this.Q).getClass();
                String str4 = (String) this.S;
                if (!AbstractC8011tn2.o(str4)) {
                    kt1.c.g("X-Maya-Key", str4);
                }
                JSONObject jSONObject = (JSONObject) this.U;
                if (jSONObject != null && (string = jSONObject.toString()) != null) {
                    str3 = string;
                }
                C0432Ed1 c0432Ed1D = C9633zr0.d;
                Charset charset = SD.a;
                if (c0432Ed1D != null) {
                    Charset charsetA = c0432Ed1D.a(null);
                    if (charsetA == null) {
                        Pattern pattern = C0432Ed1.d;
                        c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                    } else {
                        charset = charsetA;
                    }
                }
                byte[] bytes = str3.getBytes(charset);
                int length = bytes.length;
                AbstractC5471kJ2.c(bytes.length, 0, length);
                kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
                return kt1.a();
            case 9:
                ((InterfaceC6123mk1) this.S).setValue(Boolean.FALSE);
                ((InterfaceC6123mk1) this.T).setValue(null);
                C7191qj1.n((Context) this.Q, true, null, 8);
                ((InterfaceC6123mk1) this.U).setValue(Boolean.TRUE);
                return UG2.a;
            case 10:
                C4545gr1 c4545gr1 = C4545gr1.a;
                C4545gr1.b((Context) this.Q, "");
                ((InterfaceC6123mk1) this.S).setValue(null);
                ((InterfaceC6123mk1) this.T).setValue(Boolean.FALSE);
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.U;
                interfaceC6123mk3.setValue(Integer.valueOf(Ve3.b(interfaceC6123mk3) + 1));
                ((InterfaceC0035Ai0) this.R).a();
                return UG2.a;
            case 11:
                C0950Jd c0950JdA = ((U9) ((InterfaceC6268nI) this.Q)).a();
                if (c0950JdA != null && (str = c0950JdA.O) != null) {
                    string2 = AbstractC5868ln2.s0(str).toString();
                }
                str3 = string2 != null ? string2 : "";
                C3639dU c3639dU = AbstractC1698Qi0.a;
                StringBuilder sbB = AbstractC2868ab2.b("KEYGUIDE pasted via=button shape=", Dg3.m(str3), " from=");
                sbB.append((String) this.T);
                AbstractC1698Qi0.b((Context) this.R, sbB.toString());
                int length2 = str3.length();
                InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) this.U;
                if (length2 == 0) {
                    interfaceC6123mk4.setValue(Boolean.TRUE);
                } else {
                    interfaceC6123mk4.setValue(Boolean.FALSE);
                    ((C7328rF0) this.S).a.setValue(str3);
                }
                return UG2.a;
            case 12:
                if (((AtomicBoolean) this.Q).compareAndSet(false, true)) {
                    AbstractC5030if3.f((WU) this.S, null, 0, new JF0((C2397Xb) ((InterfaceC0035Ai0) this.R), (Context) this.T, (InterfaceC6123mk1) this.U, null), 3);
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) this.R;
                if (!((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                    interfaceC6123mk5.setValue(Boolean.TRUE);
                    ((InterfaceC6123mk1) this.S).setValue(null);
                    AbstractC5030if3.f((WU) this.Q, null, 0, new NP0((C5730lH1) this.T, (FW1) this.U, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.S, null), 3);
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                AbstractC5030if3.f((WU) this.Q, null, 0, new C3919eX0((FT) this.R, (XS) this.S, (Context) this.T, null), 3);
                ((InterfaceC6123mk1) this.U).setValue(null);
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                C8201uW1 c8201uW1 = (C8201uW1) this.Q;
                if (c8201uW1 != null && (str2 = c8201uW1.a) != null) {
                    ((C3166bh2) this.R).put(str2, Boolean.TRUE);
                    AbstractC5030if3.f((WU) this.S, null, 0, new C3923eY0((C3166bh2) this.T, str2, (C5730lH1) this.U, (C3166bh2) this.R, null), 3);
                }
                return UG2.a;
            case 16:
                U7.n((WU) this.Q, (String) this.T, (C3454cm1) this.S, (C5398k30) this.U, "home");
                EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) MayaForegroundService.k6.O.getValue();
                if (enumC5004ia1 == EnumC5004ia1.O || enumC5004ia1 == EnumC5004ia1.S) {
                    ((InterfaceC0035Ai0) this.R).a();
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                AbstractC5030if3.f((WU) this.Q, null, 0, new WA1((NR1) this.R, (C9185yA1) this.S, (Context) this.T, (InterfaceC6123mk1) this.U, null), 3);
                return UG2.a;
            case TYPE_SINT64_VALUE:
                AbstractC5030if3.f((WU) this.Q, null, 0, new DF1((C5730lH1) this.R, (String) this.T, (InterfaceC6123mk1) this.S, (InterfaceC6123mk1) this.U, null), 3);
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                String str5 = (String) ((InterfaceC6123mk1) this.R).getValue();
                S72 s72 = (S72) this.Q;
                s72.l().edit().putString("tavily_api_key", AbstractC5868ln2.s0(str5).toString()).apply();
                s72.l().edit().putString("brave_api_key", AbstractC5868ln2.s0((String) ((InterfaceC6123mk1) this.S).getValue()).toString()).apply();
                s72.l().edit().putString("serpapi_api_key", AbstractC5868ln2.s0((String) ((InterfaceC6123mk1) this.T).getValue()).toString()).apply();
                ((InterfaceC6123mk1) this.U).setValue(Boolean.TRUE);
                return UG2.a;
            case 20:
                C7328rF0 c7328rF0 = (C7328rF0) this.Q;
                C9126xy1 c9126xy1 = c7328rF0.f;
                if (!((Boolean) c9126xy1.getValue()).booleanValue() && c7328rF0.b()) {
                    c9126xy1.setValue(Boolean.TRUE);
                    AbstractC5030if3.f((WU) this.S, null, 0, new C4628h92((Context) this.T, (S72) this.U, (C7328rF0) this.Q, (C1591Ph1) ((InterfaceC0035Ai0) this.R), null), 3);
                }
                return UG2.a;
            case 21:
                C4714hV c4714hV = (C4714hV) this.Q;
                ((InterfaceC6123mk1) this.S).setValue(c4714hV.a);
                ((InterfaceC6123mk1) this.T).setValue(Boolean.FALSE);
                AbstractC5030if3.f((WU) this.R, null, 0, new C2220Vi2((S72) this.U, c4714hV, null), 3);
                return UG2.a;
            case 22:
                ((InterfaceC6123mk1) this.R).setValue("");
                ((InterfaceC6123mk1) this.S).setValue(new C5911ly1((String) this.T, (String) this.Q));
                Bf3.k((InterfaceC6123mk1) this.U, true);
                return UG2.a;
            case 23:
                C9238yN2 c9238yN2 = C9238yN2.a;
                C9238yN2.m0(((Float) this.Q).floatValue());
                Bf3.d((InterfaceC6123mk1) this.R, C9238yN2.q);
                ((InterfaceC6123mk1) this.S).setValue(Float.valueOf(C9238yN2.A()));
                Bf3.e((InterfaceC6123mk1) this.T, 0.0f);
                ((InterfaceC6123mk1) this.U).setValue(C9238yN2.z());
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                Bf3.k((InterfaceC6123mk1) this.R, false);
                ((InterfaceC6123mk1) this.S).setValue(null);
                InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) this.T;
                if (((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
                    interfaceC6123mk6.setValue(Boolean.FALSE);
                    ((InterfaceC6123mk1) this.U).setValue(((CG2) this.Q).a(new Object[0], R.string.settings_voice_guardian_stays_off));
                }
                return UG2.a;
            case 25:
                List<String> list3 = (List) this.Q;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    for (String str6 : list3) {
                        ((QT2) this.R).getClass();
                        int iA = QT2.a((MayaAccessibilityService) this.S, (String) this.T, str6);
                        Integer num = (Integer) ((Map) this.U).get(str6);
                        if (iA >= (num != null ? num.intValue() : 1)) {
                            return null;
                        }
                    }
                }
                return Boolean.TRUE;
            case 26:
                ((InterfaceC0139Bi0) this.Q).k(C9529zT1.a((C9529zT1) this.R, null, AbstractC5868ln2.s0((String) ((InterfaceC6123mk1) this.S).getValue()).toString(), AbstractC5868ln2.s0((String) ((InterfaceC6123mk1) this.T).getValue()).toString(), AbstractC5868ln2.s0((String) ((InterfaceC6123mk1) this.U).getValue()).toString(), null, 0L, null, 233));
                return UG2.a;
            default:
                InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) this.U;
                Context context2 = (Context) this.T;
                C3952ee1 c3952ee1 = (C3952ee1) this.S;
                AbstractC5030if3.f((WU) this.Q, null, 0, new C5259jX2(context2, c3952ee1, interfaceC6123mk7, null), 3);
                ((C2628Zg2) this.R).remove(c3952ee1);
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2397Xb(C7328rF0 c7328rF0, C3639dU c3639dU, Context context, S72 s72, C1591Ph1 c1591Ph1) {
        super(0);
        this.P = 20;
        this.Q = c7328rF0;
        this.S = c3639dU;
        this.T = context;
        this.U = s72;
        this.R = c1591Ph1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2397Xb(C7121qU0 c7121qU0, WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30) {
        super(0);
        this.P = 16;
        this.R = c7121qU0;
        this.Q = wu;
        this.T = str;
        this.S = c3454cm1;
        this.U = c5398k30;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2397Xb(Object obj, Object obj2, HH0 hh0, Object obj3, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = obj;
        this.S = obj2;
        this.R = hh0;
        this.T = obj3;
        this.U = interfaceC6123mk1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2397Xb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        super(0);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
        this.U = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2397Xb(Object obj, Object obj2, String str, Object obj3, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.T = str;
        this.S = obj3;
        this.U = interfaceC6123mk1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2397Xb(String str, String str2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = 22;
        this.T = str;
        this.Q = str2;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
    }
}
