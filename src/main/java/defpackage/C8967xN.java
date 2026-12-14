package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: xN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8967xN {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final Bundle g = new Bundle();
    public final /* synthetic */ AbstractActivityC9503zN h;

    public C8967xN(AbstractActivityC9503zN abstractActivityC9503zN) {
        this.h = abstractActivityC9503zN;
    }

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        L2 l2 = (L2) this.e.get(str);
        if ((l2 != null ? l2.a : null) != null) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(str)) {
                l2.a.a(l2.b.l(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new G2(intent, i2));
        return true;
    }

    public final void b(int i, I2 i2, Object obj) {
        Bundle bundle;
        AbstractActivityC9503zN abstractActivityC9503zN = this.h;
        C3514d1 c3514d1J = i2.j(abstractActivityC9503zN, obj);
        if (c3514d1J != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC6157mt(this, i, c3514d1J, 3));
            return;
        }
        Intent intentG = i2.g(obj);
        if (intentG.getExtras() != null && intentG.getExtras().getClassLoader() == null) {
            intentG.setExtrasClassLoader(abstractActivityC9503zN.getClassLoader());
        }
        if (intentG.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = intentG.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentG.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if (!"androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentG.getAction())) {
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentG.getAction())) {
                abstractActivityC9503zN.startActivityForResult(intentG, i, bundle);
                return;
            }
            C4907iC0 c4907iC0 = (C4907iC0) intentG.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                abstractActivityC9503zN.startIntentSenderForResult(c4907iC0.O, i, c4907iC0.P, c4907iC0.Q, c4907iC0.R, 0, bundle);
                return;
            } catch (IntentSender.SendIntentException e) {
                new Handler(Looper.getMainLooper()).post(new RunnableC6157mt(this, i, e, 4));
                return;
            }
        }
        String[] stringArrayExtra = intentG.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < stringArrayExtra.length; i3++) {
            if (TextUtils.isEmpty(stringArrayExtra[i3])) {
                throw new IllegalArgumentException(NK.h(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i3], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i3));
            }
        }
        int size = hashSet.size();
        String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
        if (size > 0) {
            if (size == stringArrayExtra.length) {
                return;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < stringArrayExtra.length; i5++) {
                if (!hashSet.contains(Integer.valueOf(i5))) {
                    strArr[i4] = stringArrayExtra[i5];
                    i4++;
                }
            }
        }
        A2.b(abstractActivityC9503zN, stringArrayExtra, i);
    }

    public final void c(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : new C2828aS(new C1187Lk0(0, C7792t.U, new D7()))) {
            int iIntValue = number.intValue();
            LinkedHashMap linkedHashMap2 = this.a;
            if (!linkedHashMap2.containsKey(Integer.valueOf(iIntValue))) {
                int iIntValue2 = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue2), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue2));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void d(String str) {
        Integer num;
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Objects.toString(linkedHashMap.get(str));
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            Objects.toString((G2) AbstractC5297jf3.f(str, bundle));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        M2 m2 = (M2) linkedHashMap2.get(str);
        if (m2 != null) {
            ArrayList arrayList = m2.b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m2.a.f((InterfaceC5485kN0) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
