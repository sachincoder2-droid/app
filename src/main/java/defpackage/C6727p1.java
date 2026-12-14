package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: renamed from: p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6727p1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(YC yc, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, C5281jc2 c5281jc2, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = 20;
        this.S = yc;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.T = c5281jc2;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0608  */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() throws JSONException {
        C3064bK c3064bKI;
        Object nu1;
        C3064bK c3064bK;
        boolean z = true;
        boolean z2 = false;
        switch (this.P) {
            case 0:
                AbstractC4088f83.d((C3639dU) ((WU) this.Q), (InterfaceC6123mk1) this.V, (C8322uy1) this.T, new C6459o1(null, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.U, (Context) this.S));
                return UG2.a;
            case 1:
                ((InterfaceC6123mk1) this.R).setValue(Boolean.TRUE);
                AbstractC5030if3.f((WU) this.Q, null, 0, new C4402gK((HK) this.U, (C3064bK) this.V, (Context) this.S, (InterfaceC6123mk1) this.R, (C8322uy1) this.T, null), 3);
                return UG2.a;
            case 2:
                String str = ((C3064bK) this.Q).a;
                String str2 = (String) ((InterfaceC6123mk1) this.R).getValue();
                C4410gM c4410gM = (C4410gM) this.V;
                c4410gM.getClass();
                String string = AbstractC5868ln2.s0(str2).toString();
                if (!AbstractC8011tn2.o(string) && (c3064bKI = c4410gM.i(str)) != null) {
                    C3064bK c3064bKA = C3064bK.a(c3064bKI, string, null, null, System.currentTimeMillis(), null, null, null, null, null, null, 8125);
                    try {
                        c4410gM.r(c3064bKA);
                        nu1 = c3064bKA;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    boolean z3 = nu1 instanceof NU1;
                    Object obj = nu1;
                    if (z3) {
                        obj = null;
                    }
                    c3064bK = (C3064bK) obj;
                    break;
                } else {
                    c3064bK = null;
                }
                ((InterfaceC6123mk1) this.U).setValue(null);
                C8322uy1 c8322uy1 = (C8322uy1) this.T;
                Jh3.d(c8322uy1.h() + 1, c8322uy1);
                if (c3064bK == null) {
                    Context context = (Context) this.S;
                    Toast.makeText(context, AbstractC8765wc3.h(context, R.string.toolsui_code_rename_failed, new Object[0]), 0).show();
                }
                return UG2.a;
            case 3:
                String str3 = (String) ((InterfaceC6123mk1) this.R).getValue();
                ((T00) this.V).getClass();
                File file = (File) this.Q;
                if (file.isFile()) {
                    String strH = T00.h(AbstractC5868ln2.n0(str3, '.', str3));
                    if (AbstractC8011tn2.o(strH)) {
                        file = null;
                    } else {
                        File file2 = new File(file.getParentFile(), NK.g(strH, ".", AbstractC3946ed0.i(file)));
                        if (!AbstractC2894ag3.b(file2.getAbsolutePath(), file.getAbsolutePath())) {
                            if (!file2.exists() && file.renameTo(file2)) {
                                file = file2;
                            } else {
                                file = null;
                            }
                        }
                    }
                } else {
                    file = null;
                }
                ((InterfaceC6123mk1) this.U).setValue(null);
                AbstractC6494o8.o(1, (C8322uy1) this.T);
                if (file == null) {
                    Context context2 = (Context) this.S;
                    Toast.makeText(context2, AbstractC8765wc3.h(context2, R.string.settings_safety_docs_rename_failed, new Object[0]), 1).show();
                }
                return UG2.a;
            case 4:
                List list = AbstractC2190Vb0.b;
                ((InterfaceC6123mk1) this.R).setValue(null);
                WU wu = (WU) this.Q;
                AbstractC5030if3.f(wu, null, 0, new C0735Hb0((C1404Nm2) this.V, (C3639dU) wu, (C2628Zg2) this.T, (Context) this.S, (InterfaceC6123mk1) this.U, null), 3);
                return UG2.a;
            case 5:
                List list2 = AbstractC2190Vb0.b;
                ((InterfaceC6123mk1) this.R).setValue(Boolean.FALSE);
                WU wu2 = (WU) this.Q;
                AbstractC5030if3.f(wu2, null, 0, new C1358Nb0((Context) this.S, (InterfaceC6123mk1) this.U, (C3639dU) wu2, (C2628Zg2) this.T, (InterfaceC6123mk1) this.V, null), 3);
                return UG2.a;
            case 6:
                C4545gr1 c4545gr1 = C4545gr1.a;
                C4545gr1.b((Context) this.S, ((C0908Is1) this.Q).a.a);
                ((InterfaceC6123mk1) this.R).setValue(null);
                ((InterfaceC6123mk1) this.U).setValue(Boolean.FALSE);
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.V;
                interfaceC6123mk1.setValue(Integer.valueOf(Ve3.b(interfaceC6123mk1) + 1));
                ((InterfaceC0035Ai0) this.T).a();
                return UG2.a;
            case 7:
                boolean zO = AbstractC8011tn2.o((String) ((InterfaceC6123mk1) this.R).getValue());
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.U;
                if (zO) {
                    interfaceC6123mk2.setValue(AbstractC8765wc3.h((Context) this.S, R.string.shell_lic_enter_key_first, new Object[0]));
                } else {
                    ((InterfaceC6123mk1) this.V).setValue(Boolean.TRUE);
                    interfaceC6123mk2.setValue("");
                    AbstractC5030if3.f((WU) this.Q, null, 0, new C7624sM0((WM0) this.T, (Context) this.S, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.V, null), 3);
                }
                return UG2.a;
            case 8:
                C1109Kq2 c1109Kq2 = (C1109Kq2) this.T;
                ((InterfaceC0555Fi0) this.Q).j(c1109Kq2.a, c1109Kq2.b);
                ((InterfaceC6123mk1) this.R).setValue(Q50.O);
                ((InterfaceC6123mk1) this.U).setValue("");
                ((InterfaceC6123mk1) this.V).setValue(AbstractC8765wc3.h((Context) this.S, R.string.toolsui_market_added, c1109Kq2.a));
                return UG2.a;
            case 9:
                Map map = AbstractC5257jX0.a;
                ((InterfaceC6123mk1) this.R).setValue(null);
                AbstractC5030if3.f((WU) this.Q, null, 0, new OW0((C9644zu) this.U, (C5625ku) this.V, (FT) this.T, (Context) this.S, null), 3);
                return UG2.a;
            case 10:
                String str4 = ((C4205fb1) this.S).h;
                String strA = C3937eb1.a((EU) ((InterfaceC0035Ai0) this.T));
                Map map2 = AbstractC6822pM1.a;
                if (!(true ^ AbstractC6822pM1.a.isEmpty())) {
                    throw new C8411vI("<bundle>");
                }
                String strB = AbstractC2795aJ2.b(str4);
                String strC = (String) this.R;
                if (AbstractC8011tn2.o(strC)) {
                    strC = AbstractC6822pM1.c("memoryEmpty", new C5911ly1("callName", strB));
                }
                String strC2 = AbstractC6822pM1.c("localSessionNote", new C5911ly1("callName", strB));
                String strC3 = AbstractC8011tn2.o(strA) ? "" : AbstractC6822pM1.c("build", new C5911ly1("liveContext", strA), new C5911ly1("callName", strB));
                String strH2 = AbstractC1329Mu.h("[MEMORY]\n", AbstractC5868ln2.s0(strC).toString());
                String string2 = AbstractC5868ln2.s0((String) this.V).toString();
                String strG = string2.length() == 0 ? "" : AbstractC6136mn2.g(AbstractC6822pM1.c("historySection", new C5911ly1("callName", strB), new C5911ly1("history", string2)));
                String str5 = (String) this.U;
                List listI = AbstractC6820pM.i(strC2, strC3, strH2, strG, AbstractC8011tn2.o(str5) ? "" : AbstractC6822pM1.c("build2", new C5911ly1("callName", strB), new C5911ly1("recentConversation", str5)), (String) this.Q);
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
                Iterator it = listI.iterator();
                while (it.hasNext()) {
                    AbstractC0094Ax.w((String) it.next(), arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (((String) obj2).length() > 0) {
                        arrayList2.add(obj2);
                    }
                }
                return AbstractC6552oM.Q(arrayList2, "\n\n", null, null, null, 62);
            case 11:
                ((InterfaceC6123mk1) this.R).setValue(Boolean.FALSE);
                ((InterfaceC6123mk1) this.U).setValue(null);
                AbstractC5030if3.f((WU) this.Q, null, 0, new C1783Rd1(null, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.T, (Context) this.S), 3);
                return UG2.a;
            case 12:
                ((InterfaceC6123mk1) this.R).setValue(Boolean.FALSE);
                ((InterfaceC6123mk1) this.U).setValue(Boolean.TRUE);
                ((InterfaceC6123mk1) this.V).setValue("");
                AbstractC5030if3.f((WU) this.Q, null, 0, new C2343Wn1(null, (S72) this.T, (Context) this.S), 3);
                return UG2.a;
            case TYPE_UINT32_VALUE:
                if (true ^ AbstractC8011tn2.o((String) ((InterfaceC6123mk1) this.R).getValue())) {
                    ((InterfaceC6123mk1) this.U).setValue(Boolean.TRUE);
                    ((InterfaceC6123mk1) this.V).setValue("");
                    AbstractC5030if3.f((WU) this.Q, null, 0, new C6774pA1((NR1) this.T, (Context) this.S, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.U, null), 3);
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                Ma3.c((InterfaceC6123mk1) this.R, true);
                AbstractC5030if3.f((WU) this.Q, null, 0, new C7309rA1((C5124j2) this.S, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.T, null), 3);
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.R;
                boolean zC = MD1.c(interfaceC6123mk3);
                InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) this.T;
                InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) this.Q;
                InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) this.V;
                if (zC) {
                    MD1.i((InterfaceC0555Fi0) this.S, (InterfaceC6123mk1) this.U, interfaceC6123mk6, interfaceC6123mk5, interfaceC6123mk4);
                } else {
                    MD1.h(interfaceC6123mk6, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk3);
                }
                return UG2.a;
            case 16:
                InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) this.R;
                AbstractC2874ac3.c((WU) this.Q, (InterfaceC6123mk1) this.U, (C5730lH1) this.S, (String) this.T, interfaceC6123mk7, (InterfaceC6123mk1) this.V, (String) interfaceC6123mk7.getValue(), true);
                return UG2.a;
            case TYPE_SINT32_VALUE:
                String str6 = (String) ((InterfaceC6123mk1) this.R).getValue();
                ((InterfaceC6123mk1) this.U).setValue(Boolean.TRUE);
                AbstractC5030if3.f((WU) this.Q, null, 0, new WH1((C5730lH1) this.S, (FW1) this.T, str6, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.V, null), 3);
                return UG2.a;
            case TYPE_SINT64_VALUE:
                GX1 gx1 = (GX1) this.S;
                LX1 lx1 = gx1.P;
                LX1 lx2 = (LX1) this.U;
                if (lx1 != lx2) {
                    gx1.P = lx2;
                    z2 = true;
                }
                String str7 = gx1.Q;
                String str8 = (String) this.V;
                if (AbstractC2894ag3.b(str7, str8)) {
                    z = z2;
                } else {
                    gx1.Q = str8;
                }
                gx1.O = (InterfaceC3122bY1) this.R;
                gx1.R = this.Q;
                gx1.S = (Object[]) this.T;
                KX1 kx1 = gx1.T;
                if (kx1 != null && z) {
                    ((C2231Vl1) kx1).B();
                    gx1.T = null;
                    gx1.a();
                }
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AbstractC5030if3.f((WU) this.Q, null, 0, new C6621oc2((ArrayList) ((List) this.S), (C5281jc2) this.T, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.V, null), 3);
                return UG2.a;
            case 20:
                ((InterfaceC6123mk1) this.R).setValue(((YC) this.S).a);
                AbstractC5030if3.f((WU) this.Q, null, 0, new C6889pc2((C5281jc2) this.T, (YC) this.S, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.R, null), 3);
                return UG2.a;
            case 21:
                C0265Cn2 c0265Cn2 = (C0265Cn2) this.S;
                String str9 = c0265Cn2.a;
                InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) this.R;
                interfaceC6123mk8.setValue(str9);
                AbstractC5030if3.f((WU) this.Q, null, 0, new C2928ao2(c0265Cn2, (S72) this.V, (CG2) this.T, (InterfaceC6123mk1) this.U, interfaceC6123mk8, null), 3);
                return UG2.a;
            case 22:
                ((InterfaceC6123mk1) this.R).setValue(null);
                InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) this.U;
                List list3 = (List) interfaceC6123mk9.getValue();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = list3.iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    C0265Cn2 c0265Cn3 = (C0265Cn2) this.S;
                    if (!zHasNext) {
                        D63.f((S72) this.Q, interfaceC6123mk9, arrayList3);
                        InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) this.V;
                        interfaceC6123mk10.setValue(PU0.h(c0265Cn3.a, (Map) interfaceC6123mk10.getValue()));
                        ((InterfaceC6123mk1) this.T).setValue(null);
                        return UG2.a;
                    }
                    Object next = it2.next();
                    if (!AbstractC2894ag3.b(((C0265Cn2) next).a, c0265Cn3.a)) {
                        arrayList3.add(next);
                    }
                }
                break;
            case 23:
                C1199Ln0 c1199Ln0 = (C1199Ln0) this.V;
                ((Context) this.S).getApplicationContext().getSharedPreferences("maya_guardian_models", 0).edit().putString("chosen_model", c1199Ln0.a).apply();
                ((InterfaceC6123mk1) this.R).setValue(c1199Ln0.a);
                C9238yN2 c9238yN2 = C9238yN2.a;
                C9238yN2.O();
                ((InterfaceC6123mk1) this.U).setValue(((CG2) this.Q).a(new Object[]{(String) this.T}, R.string.settings_voice_guardian_using));
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                String string3 = AbstractC5868ln2.s0((String) ((InterfaceC6123mk1) this.R).getValue()).toString();
                if (string3.length() > 0) {
                    AbstractC5030if3.f((WU) this.Q, null, 0, new C9278yX2((Context) this.S, (CL1) this.T, string3, (InterfaceC6123mk1) this.U, null), 3);
                }
                ((InterfaceC6123mk1) this.V).setValue(null);
                return UG2.a;
            default:
                InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) this.R;
                Context context3 = (Context) this.S;
                JJ2 jj2 = (JJ2) this.T;
                AbstractC5030if3.f((WU) this.Q, null, 0, new AX2(context3, jj2, interfaceC6123mk11, null), 3);
                AbstractC8159uM.w((C2628Zg2) this.V, new C2316Wg2(jj2, 19), true);
                ((InterfaceC6123mk1) this.U).setValue(null);
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, HK hk, C3064bK c3064bK, Context context, C8322uy1 c8322uy1) {
        super(0);
        this.P = 1;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.U = hk;
        this.V = c3064bK;
        this.S = context;
        this.T = c8322uy1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C5730lH1 c5730lH1, FW1 fw1, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = 17;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.S = c5730lH1;
        this.T = fw1;
        this.V = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(0);
        this.P = 11;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.S = context;
        this.V = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, C1404Nm2 c1404Nm2, C2628Zg2 c2628Zg2, Context context, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.P = 4;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.V = c1404Nm2;
        this.T = c2628Zg2;
        this.S = context;
        this.U = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2, C2628Zg2 c2628Zg2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = 5;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = context;
        this.U = interfaceC6123mk2;
        this.T = c2628Zg2;
        this.V = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, CL1 cl1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = 24;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = context;
        this.T = cl1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(C3639dU c3639dU, C2628Zg2 c2628Zg2, Context context, JJ2 jj2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.P = 25;
        this.Q = c3639dU;
        this.V = c2628Zg2;
        this.S = context;
        this.T = jj2;
        this.R = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(C3639dU c3639dU, ArrayList arrayList, C5281jc2 c5281jc2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = 19;
        this.Q = c3639dU;
        this.S = arrayList;
        this.T = c5281jc2;
        this.R = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(WU wu, InterfaceC6123mk1 interfaceC6123mk1, C5124j2 c5124j2, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(0);
        this.P = 14;
        this.Q = wu;
        this.R = interfaceC6123mk1;
        this.S = c5124j2;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6727p1(WU wu, InterfaceC6123mk1 interfaceC6123mk1, Object obj, Object obj2, Object obj3, Context context, int i) {
        super(0);
        this.P = i;
        this.Q = wu;
        this.R = interfaceC6123mk1;
        this.U = obj;
        this.V = obj2;
        this.T = obj3;
        this.S = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(HV0 hv0, C1109Kq2 c1109Kq2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = 8;
        this.Q = hv0;
        this.T = c1109Kq2;
        this.S = context;
        this.R = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(InterfaceC6123mk1 interfaceC6123mk1, WU wu, InterfaceC6123mk1 interfaceC6123mk2, C5730lH1 c5730lH1, String str, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = 16;
        this.R = interfaceC6123mk1;
        this.Q = wu;
        this.U = interfaceC6123mk2;
        this.S = c5730lH1;
        this.T = str;
        this.V = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5) {
        super(0);
        this.P = 15;
        this.R = interfaceC6123mk1;
        this.S = interfaceC0555Fi0;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.Q = interfaceC6123mk4;
        this.T = interfaceC6123mk5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(C0265Cn2 c0265Cn2, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, S72 s72, CG2 cg2, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.P = 21;
        this.S = c0265Cn2;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.V = s72;
        this.T = cg2;
        this.U = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(Context context, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, WM0 wm0) {
        super(0);
        this.P = 7;
        this.S = context;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.T = wm0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(Context context, C1199Ln0 c1199Ln0, CG2 cg2, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.P = 23;
        this.S = context;
        this.V = c1199Ln0;
        this.Q = cg2;
        this.T = str;
        this.R = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6727p1(Context context, C0908Is1 c0908Is1, KF0 kf0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = 6;
        this.S = context;
        this.Q = c0908Is1;
        this.T = kf0;
        this.R = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6727p1(Object obj, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Object obj2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, int i) {
        super(0);
        this.P = i;
        this.S = obj;
        this.R = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.Q = obj2;
        this.V = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6727p1(Object obj, Object obj2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, int i) {
        super(0);
        this.P = i;
        this.V = obj;
        this.Q = obj2;
        this.S = context;
        this.R = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.T = c8322uy1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6727p1(Object obj, Object obj2, Object obj3, String str, Object obj4, Serializable serializable, int i) {
        super(0);
        this.P = i;
        this.S = obj;
        this.R = obj2;
        this.U = obj3;
        this.V = str;
        this.Q = obj4;
        this.T = serializable;
    }
}
