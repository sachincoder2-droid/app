package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Ka0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1043Ka0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1043Ka0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1043Ka0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1043Ka0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        Object nu3;
        Gg3.i(obj);
        Context context = this.S;
        PackageManager packageManager = context.getPackageManager();
        Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
        Set setD = F73.d(context);
        String packageName = context.getPackageName();
        try {
            nu1 = packageManager.queryIntentActivities(intentAddCategory, 0);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Q50.O;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        Iterable iterable = (Iterable) nu1;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
        }
        List listC = AbstractC6552oM.C(arrayList);
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj3 : listC) {
            if (!AbstractC0731Ha0.a((String) obj3, packageName, setD)) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (String str : arrayList2) {
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                try {
                    nu3 = D53.k(packageManager.getApplicationIcon(applicationInfo));
                } catch (Throwable th2) {
                    nu3 = new NU1(th2);
                }
                if (nu3 instanceof NU1) {
                    nu3 = null;
                }
                Bitmap bitmap = (Bitmap) nu3;
                nu2 = new C3970ei(str, packageManager.getApplicationLabel(applicationInfo).toString(), bitmap != null ? new C6613ob(bitmap) : null);
            } catch (Throwable th3) {
                nu2 = new NU1(th3);
            }
            C3970ei c3970ei = (C3970ei) (nu2 instanceof NU1 ? null : nu2);
            if (c3970ei != null) {
                arrayList3.add(c3970ei);
            }
        }
        return arrayList3;
    }
}
