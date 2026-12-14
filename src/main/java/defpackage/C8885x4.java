package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: x4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8885x4 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8885x4(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8885x4) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8885x4(interfaceC4174fU, this.T, this.S);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [V50] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.HashSet] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Context context;
        Object hashSet;
        Gg3.i(obj);
        InterfaceC6123mk1 interfaceC6123mk1 = this.T;
        List list = (List) interfaceC6123mk1.getValue();
        int iF = PU0.f(AbstractC7088qM.r(list, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            context = this.S;
            if (!zHasNext) {
                break;
            }
            C3724dn c3724dn = (C3724dn) it.next();
            linkedHashMap.put(c3724dn.a, Boolean.valueOf(AbstractC7740sn.e(AbstractC7740sn.d(context, c3724dn))));
        }
        C1590Ph0 c1590Ph0 = C1590Ph0.a;
        List list2 = (List) interfaceC6123mk1.getValue();
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(((C3724dn) it2.next()).a);
        }
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_free_character", 0);
            hashSet = new HashSet();
            for (Object obj2 : arrayList) {
                String str = (String) obj2;
                if (sharedPreferences.getInt("tries_" + str, 0) > 0) {
                    if (AbstractC2894ag3.b(sharedPreferences.getString("result_" + str, ""), "done")) {
                        continue;
                    } else {
                        hashSet.add(obj2);
                    }
                }
            }
        } catch (Throwable unused) {
            hashSet = V50.O;
        }
        return new C5911ly1(linkedHashMap, hashSet);
    }
}
