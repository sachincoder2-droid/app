package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: qk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7193qk implements InterfaceC9576ze0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;

    public C7193qk(WU wu, Context context) {
        this.O = 0;
        this.P = context;
    }

    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        boolean z;
        List list;
        List list2;
        int size = 0;
        switch (this.O) {
            case 0:
                AH2 ah2 = (AH2) obj;
                boolean z2 = ah2 instanceof C9214yH2;
                UG2 ug2 = UG2.a;
                try {
                    if (!z2) {
                        if ((ah2 instanceof C8946xH2) && AbstractC7055qD2.f(((C8946xH2) ah2).a)) {
                            z = false;
                        }
                        return ug2;
                    }
                    z = ((C9214yH2) ah2).a.a.e;
                    SharedPreferences sharedPreferences = C2017Tk.b.o(this.P).a;
                    if (sharedPreferences.getBoolean("support_granted", false) != z) {
                        sharedPreferences.edit().putBoolean("support_granted", z).apply();
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("SUPPORT pack ".concat(z ? "present" : "gone"));
                    }
                    break;
                } catch (Throwable unused) {
                }
                return ug2;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    C3775e c3775e = C3775e.a;
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
                    if (AbstractC2894ag3.b(mayaAccessibilityService2 != null ? mayaAccessibilityService2.k() : null, "com.instagram.android")) {
                        C4428gQ1 c4428gQ1 = C4428gQ1.a;
                        if (C4428gQ1.d(this.P) || C4428gQ1.c(this.P)) {
                            c4428gQ1.h(this.P);
                        }
                    }
                } else {
                    C4428gQ1.a.i("Maya is off");
                }
                return UG2.a;
            default:
                C3179bk1 c3179bk1 = (C3179bk1) obj;
                Context context = this.P;
                try {
                    Set<Map.Entry> setEntrySet = c3179bk1.a().entrySet();
                    int iF = PU0.f(AbstractC7088qM.r(setEntrySet, 10));
                    if (iF < 16) {
                        iF = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
                    for (Map.Entry entry : setEntrySet) {
                        linkedHashMap.put(((C3066bK1) entry.getKey()).a, entry.getValue());
                    }
                    if (AbstractC3707di3.b < 0) {
                        String str = X53.b(new File(context.getApplicationContext().getFilesDir(), "settings_mirror.json"), C5395k22.d0).a;
                        C2739a62 c2739a62A = str != null ? AbstractC3707di3.a(str) : null;
                        if (c2739a62A != null && (list2 = c2739a62A.a) != null) {
                            size = list2.size();
                        }
                        AbstractC3707di3.b = size;
                    }
                    int i = AbstractC3707di3.b;
                    int size2 = linkedHashMap.size();
                    if (size2 > 0 && (i < 20 || size2 * 2 >= i)) {
                        String strB = AbstractC3707di3.b(linkedHashMap, System.currentTimeMillis());
                        if (Bb3.o(new File(context.getApplicationContext().getFilesDir(), "settings_mirror.json"), strB)) {
                            C2739a62 c2739a62A2 = AbstractC3707di3.a(strB);
                            AbstractC3707di3.b = (c2739a62A2 == null || (list = c2739a62A2.a) == null) ? AbstractC3707di3.b : list.size();
                        }
                    } else if (!linkedHashMap.isEmpty()) {
                        File file2 = AbstractC3806e6.a;
                        AbstractC3806e6.c("SETTINGS mirror kept: the store shrank old=" + AbstractC3707di3.b + " new=" + linkedHashMap.size());
                    }
                } catch (Throwable unused2) {
                }
                Object objB = R03.b(3000L, interfaceC4174fU);
                return objB == XU.O ? objB : UG2.a;
        }
    }

    public /* synthetic */ C7193qk(Context context, int i) {
        this.O = i;
        this.P = context;
    }
}
