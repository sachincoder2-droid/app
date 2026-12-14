package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.getmaya.android.R;
import java.io.File;
import java.security.KeyStore;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: Vg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2209Vg extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2209Vg(C5303jh c5303jh, InterfaceC0035Ai0 interfaceC0035Ai0, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, String str, String str2, String str3) {
        super(1);
        this.P = 1;
        this.T = c5303jh;
        this.U = interfaceC0035Ai0;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = context;
        this.V = str;
        this.W = str2;
        this.X = str3;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01a0  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Object next;
        C1929So c1929So;
        String strK;
        InterfaceC6123mk1 interfaceC6123mk1;
        Object nu1;
        JSONObject jSONObject;
        C1929So c1929So2;
        String str;
        Context context = this.S;
        InterfaceC6123mk1 interfaceC6123mk2 = this.R;
        UG2 ug2 = UG2.a;
        Object obj2 = this.V;
        Object obj3 = this.Q;
        Object obj4 = this.X;
        Object obj5 = this.U;
        Object obj6 = this.T;
        Object obj7 = this.W;
        switch (this.P) {
            case 0:
                int iOrdinal = ((EnumC0847Id0) obj).ordinal();
                if (iOrdinal == 0) {
                    AbstractC3137bb3.l((InterfaceC2142Up0) obj5, (C3639dU) ((WU) obj3), (InterfaceC0139Bi0) obj2, this.R, (Context) obj6, (InterfaceC6123mk1) obj7, "finger");
                } else {
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj4;
                    if (iOrdinal == 2) {
                        interfaceC6123mk3.setValue(AbstractC8765wc3.h(context, R.string.settings_safety_applock_finger_lockout, new Object[0]));
                    } else if (iOrdinal == 3) {
                        ((InterfaceC6123mk1) obj7).setValue(Boolean.TRUE);
                        interfaceC6123mk3.setValue(AbstractC8765wc3.h(context, R.string.settings_safety_applock_finger_new, new Object[0]));
                    } else if (iOrdinal == 4) {
                        interfaceC6123mk3.setValue(AbstractC8765wc3.h(context, R.string.settings_safety_applock_finger_unavailable, new Object[0]));
                    }
                }
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                interfaceC6123mk2.setValue(null);
                if (!zBooleanValue) {
                    AbstractC6494o8.p(((C5303jh) obj6).a, "fingerprint", false);
                    try {
                        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                        keyStore.load(null);
                        keyStore.deleteEntry("maya_applock_finger_v1");
                        break;
                    } catch (Throwable unused) {
                    }
                    ((InterfaceC0035Ai0) obj5).a();
                } else {
                    AbstractC5030if3.f((WU) obj3, null, 0, new C0654Gh(this.S, (String) obj2, (String) obj7, (String) obj4, this.R, (C5303jh) obj6, (InterfaceC0035Ai0) obj5, null), 3);
                }
                break;
            case 2:
                Uri uri = (Uri) obj;
                if (uri != null && ((Integer) interfaceC6123mk2.getValue()) == null) {
                    interfaceC6123mk2.setValue(Integer.valueOf(R.string.settings_safety_backup_restoring));
                    WU wu = (WU) obj3;
                    AbstractC5030if3.f(wu, null, 0, new C0682Go(this.S, uri, this.R, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj4, (C3639dU) wu, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj2, null), 3);
                }
                break;
            case 3:
                AbstractC6190n03.n((C3639dU) ((WU) obj3), (InterfaceC6123mk1) obj4, (InterfaceC6123mk1) obj2, new C4((C0853Ie2) obj6, (C4045f00) obj5, (String) obj, null, 5), new C3842eE(3, interfaceC6123mk2, (InterfaceC6123mk1) obj7, context));
                break;
            case 4:
                AbstractC6190n03.n((C3639dU) ((WU) obj3), (InterfaceC6123mk1) obj4, (InterfaceC6123mk1) obj2, new C4((C0853Ie2) obj6, (C5286jd2) obj5, (String) obj, null, 6), new C3842eE(4, interfaceC6123mk2, (InterfaceC6123mk1) obj7, context));
                break;
            case 5:
                Iterator it = ((List) obj).iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                        c1929So2 = (C1929So) next;
                        if (c1929So2.a.l() != 7) {
                        }
                    } else {
                        next = null;
                    }
                    c1929So = (C1929So) next;
                    if (c1929So != null && (strK = c1929So.a.k()) != null) {
                        interfaceC6123mk1 = this.R;
                        if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue() && !AbstractC8011tn2.o(strK)) {
                            try {
                                nu1 = new JSONObject(strK);
                            } catch (Throwable th) {
                                nu1 = new NU1(th);
                            }
                            if (nu1 instanceof NU1) {
                                nu1 = null;
                            }
                            jSONObject = (JSONObject) nu1;
                            if (jSONObject != null && jSONObject.optInt("maya_link", 0) == 1) {
                                String strJ = AbstractC0094Ax.j("server", jSONObject);
                                String strJ2 = AbstractC0094Ax.j("code", jSONObject);
                                Boolean bool = Boolean.TRUE;
                                interfaceC6123mk1.setValue(bool);
                                InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj7;
                                interfaceC6123mk4.setValue(bool);
                                Context context2 = this.S;
                                InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) obj4;
                                interfaceC6123mk5.setValue(AbstractC8765wc3.h(context2, R.string.toolsui_pc_linking, new Object[0]));
                                AbstractC5030if3.f((WU) obj3, null, 0, new C2810aN1((C5124j2) obj6, strJ, strJ2, context2, (KZ0) ((InterfaceC0035Ai0) obj5), interfaceC6123mk4, interfaceC6123mk5, (InterfaceC6123mk1) obj2, interfaceC6123mk1, null), 3);
                            }
                        }
                    }
                    break;
                } while (c1929So2.a.k() == null);
                c1929So = (C1929So) next;
                if (c1929So != null) {
                    interfaceC6123mk1 = this.R;
                    if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                        nu1 = new JSONObject(strK);
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        jSONObject = (JSONObject) nu1;
                        if (jSONObject != null) {
                            String strJ3 = AbstractC0094Ax.j("server", jSONObject);
                            String strJ4 = AbstractC0094Ax.j("code", jSONObject);
                            Boolean bool2 = Boolean.TRUE;
                            interfaceC6123mk1.setValue(bool2);
                            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) obj7;
                            interfaceC6123mk6.setValue(bool2);
                            Context context3 = this.S;
                            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) obj4;
                            interfaceC6123mk7.setValue(AbstractC8765wc3.h(context3, R.string.toolsui_pc_linking, new Object[0]));
                            AbstractC5030if3.f((WU) obj3, null, 0, new C2810aN1((C5124j2) obj6, strJ3, strJ4, context3, (KZ0) ((InterfaceC0035Ai0) obj5), interfaceC6123mk6, interfaceC6123mk7, (InterfaceC6123mk1) obj2, interfaceC6123mk1, null), 3);
                        }
                    }
                }
                break;
            case 6:
                List list = (List) obj;
                List list2 = (List) interfaceC6123mk2.getValue();
                String strC = P53.c(list);
                InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) obj7;
                InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) obj4;
                if (strC != null) {
                    AbstractC7718sh3.b(interfaceC6123mk8, interfaceC6123mk9, strC, EnumC4567gx.P);
                } else if (list2 == null) {
                    interfaceC6123mk2.setValue(list);
                    AbstractC7718sh3.b(interfaceC6123mk8, interfaceC6123mk9, AbstractC8765wc3.h(context, R.string.settings_safety_screenlock_note_confirm, new Object[0]), EnumC4567gx.O);
                } else {
                    boolean zEquals = list2.equals(list);
                    EnumC4567gx enumC4567gx = EnumC4567gx.Q;
                    if (zEquals) {
                        C4309fz1 c4309fz1 = C4309fz1.a;
                        String strC2 = P53.c(list);
                        if (strC2 == null) {
                            SharedPreferences sharedPreferencesR = c4309fz1.r(context);
                            if (sharedPreferencesR == null) {
                                strC2 = "This phone can't store the credential securely (its keystore isn't working), so the feature is off. Keeping a pattern or PIN unencrypted is not a trade worth making.";
                                str = strC2;
                            } else {
                                sharedPreferencesR.edit().putString("pattern", AbstractC6552oM.Q(list, "-", null, null, C2683Zu1.d0, 30)).putInt("fails", 0).apply();
                                C4309fz1.t(context, true);
                                File file = AbstractC3806e6.a;
                                AbstractC0094Ax.u("PATTERN saved (", list.size(), " dots)");
                                str = null;
                            }
                        } else {
                            str = strC2;
                        }
                        if (str != null) {
                            AbstractC7718sh3.b(interfaceC6123mk8, interfaceC6123mk9, str, enumC4567gx);
                        } else {
                            ((InterfaceC6123mk1) obj6).setValue(list);
                            interfaceC6123mk2.setValue(null);
                            ((InterfaceC6123mk1) obj5).setValue(Boolean.FALSE);
                            ((InterfaceC6123mk1) obj3).setValue(null);
                            AbstractC7718sh3.b(interfaceC6123mk8, interfaceC6123mk9, AbstractC8765wc3.h(context, R.string.settings_safety_screenlock_note_pattern_saved, new Object[0]), EnumC4567gx.O);
                        }
                    } else {
                        interfaceC6123mk2.setValue(null);
                        AbstractC7718sh3.b(interfaceC6123mk8, interfaceC6123mk9, AbstractC8765wc3.h(context, R.string.settings_safety_screenlock_note_mismatch, new Object[0]), enumC4567gx);
                    }
                }
                InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) obj2;
                interfaceC6123mk10.setValue(Integer.valueOf(((Number) interfaceC6123mk10.getValue()).intValue() + 1));
                break;
            default:
                List list3 = (List) obj;
                interfaceC6123mk2.setValue(Boolean.FALSE);
                if (list3.size() == 1) {
                    ((InterfaceC6123mk1) obj7).setValue(new C5911ly1(((C9465zD1) list3.get(0)).a, ((C9465zD1) list3.get(0)).b));
                    ((InterfaceC6123mk1) obj4).setValue(Boolean.TRUE);
                } else if (true ^ list3.isEmpty()) {
                    WU wu2 = (WU) obj3;
                    AbstractC5030if3.f(wu2, null, 0, new C2636Zi2(list3, this.S, (C6887pc0) obj6, (InterfaceC6123mk1) obj5, (C3639dU) wu2, (C2628Zg2) obj2, null), 3);
                }
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2209Vg(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context, C6887pc0 c6887pc0, InterfaceC6123mk1 interfaceC6123mk4, C2628Zg2 c2628Zg2) {
        super(1);
        this.P = 7;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.S = context;
        this.T = c6887pc0;
        this.U = interfaceC6123mk4;
        this.V = c2628Zg2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2209Vg(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6) {
        super(1);
        this.P = 2;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = context;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
        this.V = interfaceC6123mk6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2209Vg(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, Context context) {
        super(1);
        this.P = 6;
        this.S = context;
        this.R = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
        this.Q = interfaceC6123mk6;
        this.V = interfaceC6123mk7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2209Vg(C0853Ie2 c0853Ie2, Object obj, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, int i) {
        super(1);
        this.P = i;
        this.T = c0853Ie2;
        this.U = obj;
        this.R = interfaceC6123mk1;
        this.S = context;
        this.W = interfaceC6123mk2;
        this.Q = c3639dU;
        this.X = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2209Vg(Context context, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C5124j2 c5124j2, KZ0 kz0, InterfaceC6123mk1 interfaceC6123mk4) {
        super(1);
        this.P = 5;
        this.S = context;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.T = c5124j2;
        this.U = kz0;
        this.V = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2209Vg(Context context, InterfaceC2142Up0 interfaceC2142Up0, C3639dU c3639dU, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk1, Context context2, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(1);
        this.P = 0;
        this.S = context;
        this.U = interfaceC2142Up0;
        this.Q = c3639dU;
        this.V = interfaceC0139Bi0;
        this.R = interfaceC6123mk1;
        this.T = context2;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
    }
}
