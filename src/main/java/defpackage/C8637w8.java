package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.net.Uri;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: w8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8637w8 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8637w8(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        super(0);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
        this.Q = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:9:0x0049  */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        String str;
        InterfaceC5587kk1 interfaceC5587kk1I;
        int i = 0;
        switch (this.P) {
            case 0:
                Context context = (Context) this.R;
                EnumC2427Xi1 enumC2427Xi1 = (EnumC2427Xi1) this.S;
                SharedPreferences.Editor editorD = AbstractC0094Ax.d(0, context, "maya_agentic");
                editorD.putString("live_voice_model", enumC2427Xi1.O);
                editorD.apply();
                K7.d.a();
                EnumC2427Xi1 enumC2427Xi2 = AbstractC2531Yi1.a;
                AbstractC2531Yi1.a = enumC2427Xi1;
                ((InterfaceC6123mk1) this.T).setValue((EnumC2427Xi1) this.S);
                ((InterfaceC0035Ai0) this.Q).a();
                return UG2.a;
            case 1:
                ((ZZ) this.R).h((InterfaceC0035Ai0) this.Q, (WZ) this.S, (EnumC8144uI0) this.T);
                return UG2.a;
            case 2:
                ((InterfaceC6123mk1) this.T).setValue(Boolean.FALSE);
                ((InterfaceC6123mk1) this.Q).setValue(Boolean.TRUE);
                C2017Tk c2017Tk = (C2017Tk) this.S;
                AbstractC6494o8.p(c2017Tk.a, "support_setup_done", true);
                AbstractC6494o8.p(c2017Tk.a, "support_enabled", true);
                C7833t8.i((Context) this.R);
                return UG2.a;
            case 3:
                AbstractC5030if3.f((WU) this.S, null, 0, new C1925Sn((CG2) this.Q, (Context) this.R, (InterfaceC6123mk1) this.T, null), 3);
                return UG2.a;
            case 4:
                C9476zG0 c9476zG0 = AbstractC1629Pr.a;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.T;
                String str2 = (String) interfaceC6123mk1.getValue();
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.S;
                ((InterfaceC6123mk1) this.Q).setValue(new C5911ly1(str2, (String) interfaceC6123mk2.getValue()));
                ((InterfaceC0555Fi0) this.R).j((String) interfaceC6123mk1.getValue(), (String) interfaceC6123mk2.getValue());
                return UG2.a;
            case 5:
                if (((C1668Qa2) this.R) != null) {
                    str = "";
                } else {
                    Set set = BrowserActivity.q0;
                    str = ((M01) ((InterfaceC2232Vl2) this.S).getValue()).a;
                }
                Set set2 = BrowserActivity.q0;
                ((InterfaceC6123mk1) this.T).setValue(str);
                ((InterfaceC6123mk1) this.Q).setValue(Boolean.TRUE);
                return UG2.a;
            case 6:
                ((InterfaceC6123mk1) this.T).setValue((C3064bK) this.R);
                ((InterfaceC6123mk1) this.S).setValue(Boolean.FALSE);
                ((InterfaceC6123mk1) this.Q).setValue(Q50.O);
                return UG2.a;
            case 7:
                LJ lj = (LJ) this.S;
                String str3 = ((JJ) this.Q).b;
                synchronized (lj) {
                    try {
                        KJ kjB = lj.b();
                        List list = kjB.a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (!AbstractC2894ag3.b(((JJ) obj).b, str3)) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.size() != kjB.a.size()) {
                            lj.e(KJ.b(kjB, arrayList, null, 2));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Context context2 = (Context) this.R;
                Toast.makeText(context2, AbstractC8765wc3.h(context2, R.string.toolsui_code_forgotten, new Object[0]), 0).show();
                Jh3.d(((C8322uy1) this.T).h() + 1, (C8322uy1) this.T);
                return UG2.a;
            case 8:
                AbstractC3946ed0.h(((C4410gM) this.R).d(((C3064bK) this.S).a));
                ((InterfaceC6123mk1) this.T).setValue(null);
                C8322uy1 c8322uy1 = (C8322uy1) this.Q;
                Jh3.d(c8322uy1.h() + 1, c8322uy1);
                return UG2.a;
            case 9:
                List list2 = (List) ((InterfaceC6123mk1) this.T).getValue();
                int iF = PU0.f(AbstractC7088qM.r(list2, 10));
                if (iF < 16) {
                    iF = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
                for (Object obj2 : list2) {
                    FS fs = (FS) obj2;
                    linkedHashMap.put(fs.a + fs.b, obj2);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = ((C2628Zg2) this.S).iterator();
                while (true) {
                    C2042Tq0 c2042Tq0 = (C2042Tq0) it;
                    if (!c2042Tq0.hasNext()) {
                        ((InterfaceC0139Bi0) this.R).k(arrayList2);
                        ((InterfaceC0035Ai0) this.Q).a();
                        return UG2.a;
                    }
                    FS fs2 = (FS) linkedHashMap.get((String) c2042Tq0.next());
                    C9465zD1 c9465zD1 = fs2 != null ? new C9465zD1(fs2.a, AbstractC6384ni3.c(fs2.b)) : null;
                    if (c9465zD1 != null) {
                        arrayList2.add(c9465zD1);
                    }
                }
                break;
            case 10:
                if (!((C3875eM0) this.R).b()) {
                    ((C0335Df0) this.S).b();
                }
                C8593vz0 c8593vz0 = (C8593vz0) this.Q;
                if (!AG0.a(c8593vz0.d, 7) && !AG0.a(c8593vz0.d, 8) && (interfaceC5587kk1I = ((C0006Ab) this.T).i()) != null) {
                    ((C3398ca2) interfaceC5587kk1I).n(UG2.a);
                }
                return Boolean.TRUE;
            case 11:
                T00 t00 = (T00) this.S;
                t00.getClass();
                File file = (File) this.Q;
                Intent intentAddFlags = new Intent("android.intent.action.EDIT").setDataAndType(t00.j(file), T00.d(file)).addFlags(268435459);
                Context context3 = (Context) this.R;
                if (intentAddFlags.resolveActivity(context3.getPackageManager()) != null) {
                    try {
                        context3.startActivity(intentAddFlags);
                        break;
                    } catch (Throwable unused) {
                    }
                } else {
                    ((InterfaceC6123mk1) this.T).setValue(file);
                    Toast.makeText(context3, AbstractC8765wc3.h(context3, R.string.settings_safety_docs_no_editor, new Object[0]), 1).show();
                }
                return UG2.a;
            case 12:
                ((T00) this.R).getClass();
                File file2 = (File) this.S;
                if (file2.exists()) {
                    file2.delete();
                }
                ((InterfaceC6123mk1) this.T).setValue(null);
                AbstractC6494o8.o(1, (C8322uy1) this.Q);
                return UG2.a;
            case TYPE_UINT32_VALUE:
                AbstractC5030if3.f((WU) this.S, null, 0, new C4090f90((Context) this.R, (C8124uD0) this.Q, (C8322uy1) this.T, null), 3);
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C1404Nm2 c1404Nm2 = (C1404Nm2) this.R;
                AbstractC2190Vb0.d((XZ0) ((InterfaceC0035Ai0) this.Q), (InterfaceC6123mk1) this.T, (InterfaceC6123mk1) this.S, new C6232n90(1, AbstractC2894ag3.b(c1404Nm2.c, "boss") ? "" : c1404Nm2.b, c1404Nm2.c, true));
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                XI1 xi1 = (XI1) this.R;
                V93.d((WU) this.Q, (InterfaceC6123mk1) this.T, AbstractC1329Mu.h("unblock:", xi1.a), new C4883i7((C5730lH1) this.S, xi1, null, 6));
                return UG2.a;
            case 16:
                KT1 kt1 = new KT1();
                kt1.f(((String) this.S) + ((String) this.Q));
                ((C9633zr0) this.R).getClass();
                String str4 = (String) this.T;
                if (!AbstractC8011tn2.o(str4)) {
                    kt1.c.g("X-Maya-Key", str4);
                }
                kt1.b();
                return kt1.a();
            case TYPE_SINT32_VALUE:
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.T;
                String string = AbstractC5868ln2.s0((String) interfaceC6123mk3.getValue()).toString();
                InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) this.Q;
                Uri uri = (Uri) interfaceC6123mk4.getValue();
                if (uri != null) {
                    ((InterfaceC0555Fi0) this.R).j(uri, string);
                } else if (string.length() > 0) {
                    ((InterfaceC0139Bi0) this.S).k(string);
                }
                interfaceC6123mk3.setValue("");
                interfaceC6123mk4.setValue(null);
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C4545gr1 c4545gr1 = C4545gr1.a;
                C7345rJ1.a.a(this.R);
                SD0 sd0 = (SD0) ((InterfaceC6123mk1) this.T).getValue();
                if (sd0 != null) {
                    sd0.g(null);
                }
                ((InterfaceC6123mk1) this.S).setValue(Boolean.FALSE);
                ((InterfaceC6123mk1) this.Q).setValue(new C7758sr1("cancelled", null));
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C9184yA0 c9184yA0 = (C9184yA0) this.S;
                if (!AbstractC2894ag3.b(this.R, c9184yA0.O)) {
                    Object obj3 = this.R;
                    c9184yA0.O = obj3;
                    Object obj4 = this.Q;
                    c9184yA0.P = obj4;
                    c9184yA0.S = new C1856Rv2((C8916xA0) this.T, c9184yA0.Q, obj3, obj4, null);
                    c9184yA0.W.b.setValue(Boolean.TRUE);
                    c9184yA0.T = false;
                    c9184yA0.U = true;
                } else if (!AbstractC2894ag3.b(this.Q, c9184yA0.P)) {
                    Object obj5 = this.R;
                    c9184yA0.O = obj5;
                    Object obj6 = this.Q;
                    c9184yA0.P = obj6;
                    c9184yA0.S = new C1856Rv2((C8916xA0) this.T, c9184yA0.Q, obj5, obj6, null);
                    c9184yA0.W.b.setValue(Boolean.TRUE);
                    c9184yA0.T = false;
                    c9184yA0.U = true;
                }
                return UG2.a;
            case 20:
                InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) this.T;
                if (!AbstractC4911iD0.b(interfaceC6123mk5)) {
                    interfaceC6123mk5.setValue(Boolean.TRUE);
                    C7180qh0 c7180qh0 = (C7180qh0) this.R;
                    c7180qh0.b = c7180qh0.a;
                    C6517oD0 c6517oD0 = (C6517oD0) this.S;
                    if (!c6517oD0.r) {
                        c6517oD0.r = true;
                        boolean z = c6517oD0.o && !c6517oD0.p && !c6517oD0.q && c6517oD0.u;
                        if (z && c6517oD0.l) {
                            try {
                                MediaPlayer mediaPlayer = c6517oD0.i;
                                if (mediaPlayer != null) {
                                    mediaPlayer.start();
                                }
                                break;
                            } catch (Throwable unused2) {
                            }
                        }
                        if (z) {
                            if (c6517oD0.x) {
                                C6517oD0.b(c6517oD0.g);
                            }
                            if (c6517oD0.z) {
                                C6517oD0.b(c6517oD0.h);
                            }
                        } else {
                            c6517oD0.e();
                        }
                    }
                    ((InterfaceC0035Ai0) this.Q).a();
                }
                return UG2.a;
            case 21:
                GD0 gd0 = MayaForegroundService.T5;
                String string2 = ((JSONObject) this.S).toString();
                Context context4 = (Context) this.R;
                Intent intentPutExtra = new Intent(context4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.SHARED_AUDIO").putExtra("extra_audio_items", string2).putExtra("extra_text", (String) this.Q);
                String str5 = (String) this.T;
                if (str5 == null) {
                    str5 = "";
                }
                GD0.G(context4, intentPutExtra.putExtra("extra_source_pkg", str5));
                return UG2.a;
            case 22:
                InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) this.T;
                Double dI = AbstractC7475rn2.i((String) interfaceC6123mk6.getValue());
                if (dI != null) {
                    InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) this.S;
                    Double dI2 = AbstractC7475rn2.i((String) interfaceC6123mk7.getValue());
                    if (dI2 != null) {
                        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) this.Q;
                        ((InterfaceC0659Gi0) this.R).i(AbstractC5868ln2.s0((String) interfaceC6123mk8.getValue()).toString(), dI, dI2);
                        interfaceC6123mk8.setValue("");
                        interfaceC6123mk6.setValue("");
                        interfaceC6123mk7.setValue("");
                    }
                }
                return UG2.a;
            case 23:
                C5625ku c5625ku = (C5625ku) this.R;
                for (Object obj7 : (List) this.S) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    String str6 = (String) ((C5911ly1) obj7).O;
                    String str7 = (String) ((InterfaceC6123mk1) ((List) this.T).get(i)).getValue();
                    AbstractC6101mf3 abstractC6101mf3A = AbstractC6369nf3.a(c5625ku, str6, str7, AbstractC8011tn2.o(str7) ? 3 : 1);
                    C4019eu c4019eu = abstractC6101mf3A instanceof C4019eu ? (C4019eu) abstractC6101mf3A : null;
                    if (c4019eu != null) {
                        c5625ku = c4019eu.a;
                    }
                    i = i2;
                }
                ((InterfaceC0139Bi0) this.Q).k(c5625ku);
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                List<C5020id2> list3 = (List) this.S;
                ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(list3, 10));
                for (C5020id2 c5020id2 : list3) {
                    Integer numValueOf = Integer.valueOf(c5020id2.b);
                    int i3 = c5020id2.b;
                    Boolean bool = (Boolean) ((C3166bh2) this.Q).get(Integer.valueOf(i3));
                    Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : c5020id2.g);
                    String str8 = (String) ((C3166bh2) this.T).get(Integer.valueOf(i3));
                    if (str8 == null) {
                        str8 = c5020id2.d;
                    }
                    arrayList3.add(new C7866tF2(numValueOf, boolValueOf, str8));
                }
                ((InterfaceC0139Bi0) this.R).k(arrayList3);
                return UG2.a;
            case 25:
                ((InterfaceC6123mk1) this.T).setValue(null);
                ((InterfaceC6123mk1) this.S).setValue(null);
                ((InterfaceC6123mk1) this.Q).setValue((C5286jd2) this.R);
                return UG2.a;
            case 26:
                AbstractC5030if3.f((WU) this.S, null, 0, new C8376v91((C0853Ie2) this.Q, (C5286jd2) this.T, (Context) this.R, null), 3);
                return UG2.a;
            case 27:
                C4724hX1 c4724hX1 = (C4724hX1) this.R;
                long j = ((J91) this.S).a;
                synchronized (c4724hX1.b) {
                    List listD = c4724hX1.d();
                    if (AbstractC8159uM.w(listD, new C1873Sa(17, j), true)) {
                        c4724hX1.e(listD);
                    }
                    break;
                }
                AbstractC8159uM.w((C2628Zg2) this.Q, new N91((J91) this.S, 0), true);
                ((InterfaceC6123mk1) this.T).setValue(null);
                return UG2.a;
            case 28:
                return new C9069xk0((String) this.R, ((C5412k6) this.S).i, (String) this.Q, (String) this.T);
            default:
                C6343na2 c6343na2 = (C6343na2) this.R;
                EnumC6611oa2 enumC6611oa2 = (EnumC6611oa2) ((C9126xy1) c6343na2.c.g).getValue();
                EnumC6611oa2 enumC6611oa3 = EnumC6611oa2.P;
                WU wu = (WU) this.S;
                if (enumC6611oa2 != enumC6611oa3) {
                    AbstractC5030if3.f(wu, null, 0, new C9592zh1(c6343na2, null), 3).U(new D7(6, (InterfaceC0035Ai0) this.Q));
                } else if (c6343na2.c.f().a.containsKey(EnumC6611oa2.Q)) {
                    AbstractC5030if3.f(wu, null, 0, new C9056xh1((C2505Yc) this.T, null), 3);
                    AbstractC5030if3.f(wu, null, 0, new C9324yh1(c6343na2, null), 3);
                } else {
                    AbstractC5030if3.f(wu, null, 0, new C9592zh1(c6343na2, null), 3).U(new D7(6, (InterfaceC0035Ai0) this.Q));
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8637w8(C3639dU c3639dU, C0853Ie2 c0853Ie2, C5286jd2 c5286jd2, Context context) {
        super(0);
        this.P = 26;
        this.S = c3639dU;
        this.Q = c0853Ie2;
        this.T = c5286jd2;
        this.R = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8637w8(C3639dU c3639dU, Context context, C8124uD0 c8124uD0, C8322uy1 c8322uy1) {
        super(0);
        this.P = 13;
        this.S = c3639dU;
        this.R = context;
        this.Q = c8124uD0;
        this.T = c8322uy1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8637w8(ZZ zz, InterfaceC0035Ai0 interfaceC0035Ai0, WZ wz, EnumC8144uI0 enumC8144uI0) {
        super(0);
        this.P = 1;
        this.R = zz;
        this.Q = interfaceC0035Ai0;
        this.S = wz;
        this.T = enumC8144uI0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8637w8(InterfaceC6123mk1 interfaceC6123mk1, C2017Tk c2017Tk, Context context, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.P = 2;
        this.T = interfaceC6123mk1;
        this.S = c2017Tk;
        this.R = context;
        this.Q = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8637w8(C1404Nm2 c1404Nm2, XZ0 xz0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.P = 14;
        this.R = c1404Nm2;
        this.Q = xz0;
        this.T = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8637w8(Object obj, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, int i) {
        super(0);
        this.P = i;
        this.R = obj;
        this.T = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.Q = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8637w8(Object obj, Object obj2, Context context, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.S = obj;
        this.Q = obj2;
        this.R = context;
        this.T = interfaceC6123mk1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8637w8(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(0);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.Q = obj3;
        this.T = obj4;
    }
}
