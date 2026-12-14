package defpackage;

import android.app.NotificationManager;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: q81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7032q81 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7032q81(WU wu, String str, WM0 wm0, boolean z, C4077f62 c4077f62) {
        super(0);
        this.P = 0;
        this.Q = str;
        this.S = wm0;
        this.R = z;
        this.T = c4077f62;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object nu1;
        String str;
        String str2 = this.Q;
        Object obj = this.T;
        Object obj2 = this.S;
        boolean z = this.R;
        switch (this.P) {
            case 0:
                String str3 = this.Q;
                C4077f62 c4077f62 = (C4077f62) obj;
                try {
                    GB2 gb2U = ((WM0) obj2).u();
                    if (gb2U == null) {
                        gb2U = z ? GB2.Q : null;
                    }
                    nu1 = AbstractC2904ai3.p(str3, gb2U, c4077f62.a, c4077f62.b, c4077f62.c, c4077f62.e, c4077f62.d);
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                boolean z2 = nu1 instanceof NU1;
                Object obj3 = nu1;
                if (z2) {
                    obj3 = "";
                }
                return (String) obj3;
            case 1:
                List list = KH1.a;
                QF1 qf1 = (QF1) ((SF1) obj2);
                JSONObject jSONObjectOptJSONObject = qf1.a.optJSONObject("room");
                FW1 fw1Q = jSONObjectOptJSONObject != null ? KH1.q(jSONObjectOptJSONObject) : null;
                C5730lH1 c5730lH1 = (C5730lH1) obj;
                C0440Ef1 c0440Ef1 = c5730lH1.y;
                if (fw1Q == null || (str = fw1Q.a) == null) {
                    String strOptString = qf1.a.optString("room");
                    str = strOptString.length() == 0 ? null : strOptString;
                }
                LinkedHashMap linkedHashMap = c0440Ef1.a;
                ED0 ed0 = (ED0) linkedHashMap.get(str2);
                if (ed0 != null && !ed0.f.P) {
                    HD0 hd0 = z ? HD0.U : HD0.V;
                    if (str == null) {
                        str = ed0.g;
                    }
                    linkedHashMap.put(str2, ED0.a(ed0, null, null, false, null, null, hd0, str, 0L, 0L, null, 927));
                }
                try {
                    Object systemService = c5730lH1.a.getSystemService("notification");
                    NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                    if (notificationManager != null) {
                        notificationManager.cancel((str2.hashCode() & 1048575) + 61100000);
                    }
                    break;
                } catch (Throwable unused) {
                }
                if (fw1Q != null) {
                    c5730lH1.f(new EH1(fw1Q));
                }
                c5730lH1.C();
                return UG2.a;
            default:
                N92 n92Y = ((ET2) obj2).y((MayaAccessibilityService) obj, str2, z);
                if (!(n92Y instanceof L92)) {
                    return n92Y;
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7032q81(Object obj, Object obj2, String str, boolean z, int i) {
        super(0);
        this.P = i;
        this.S = obj;
        this.T = obj2;
        this.Q = str;
        this.R = z;
    }
}
