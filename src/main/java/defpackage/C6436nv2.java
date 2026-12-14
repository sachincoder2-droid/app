package defpackage;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Process;
import com.getmaya.android.tapsend.TapShareActivity;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: nv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6436nv2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ TapShareActivity T;
    public final /* synthetic */ C5230jQ1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6436nv2(TapShareActivity tapShareActivity, C5230jQ1 c5230jQ1, Context context, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = tapShareActivity;
        this.U = c5230jQ1;
        this.V = context;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6436nv2 c6436nv2 = (C6436nv2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6436nv2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6436nv2 c6436nv2 = new C6436nv2(this.T, this.U, this.V, this.W, interfaceC4174fU);
        c6436nv2.S = obj;
        return c6436nv2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        Object nu1;
        Object nu2;
        String authority;
        Object nu3;
        Gg3.i(obj);
        TapShareActivity tapShareActivity = this.T;
        List list = tapShareActivity.k0;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Uri uri = (Uri) next;
            SecureRandom secureRandom = C0713Gv2.a;
            if (AbstractC2894ag3.b(uri.getScheme(), "content") && (authority = uri.getAuthority()) != null) {
                Context context = this.V;
                if (!AbstractC8011tn2.u(authority, context.getPackageName(), false)) {
                    try {
                        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
                        nu3 = providerInfoResolveContentProvider != null ? providerInfoResolveContentProvider.packageName : null;
                    } catch (Throwable th) {
                        nu3 = new NU1(th);
                    }
                    i = !AbstractC2894ag3.b((String) (nu3 instanceof NU1 ? null : nu3), context.getPackageName()) ? 1 : 0;
                }
            }
            if (i != 0) {
                arrayList.add(next);
            }
        }
        tapShareActivity.l0 = arrayList;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            try {
                nu2 = tapShareActivity.getContentResolver().getType((Uri) it2.next());
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            boolean z = nu2 instanceof NU1;
            Object obj2 = nu2;
            if (z) {
                obj2 = null;
            }
            String str = (String) obj2;
            if (str == null) {
                str = this.W;
            }
            arrayList2.add(str);
        }
        tapShareActivity.m0 = arrayList2;
        List<Uri> list2 = tapShareActivity.l0;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            int i2 = 0;
            for (Uri uri2 : list2) {
                SecureRandom secureRandom2 = C0713Gv2.a;
                try {
                    nu1 = Boolean.valueOf(tapShareActivity.checkUriPermission(uri2, Process.myPid(), Process.myUid(), 1) == 0);
                } catch (Throwable th3) {
                    nu1 = new NU1(th3);
                }
                Boolean bool = Boolean.FALSE;
                boolean z2 = nu1 instanceof NU1;
                Object obj3 = nu1;
                if (z2) {
                    obj3 = bool;
                }
                if (((Boolean) obj3).booleanValue() && (i2 = i2 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
            i = i2;
        }
        this.U.O = i;
        return UG2.a;
    }
}
