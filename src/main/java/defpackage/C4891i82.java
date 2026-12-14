package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: i82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4891i82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4891i82(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4891i82) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4891i82(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Context context = this.S;
        List listA = Df3.a(context);
        List listO = AbstractC0094Ax.o("\\s+", 0, AbstractC5868ln2.s0(this.T).toString());
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listO) {
            if (((String) obj2).length() > 0) {
                arrayList.add(obj2);
            }
        }
        String strQ = AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
        if (strQ.length() >= 2) {
            List listSingletonList = Collections.singletonList(strQ);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : listA) {
                if (!AbstractC8011tn2.n((String) obj3, strQ)) {
                    arrayList2.add(obj3);
                }
            }
            listA = AbstractC6552oM.l0(AbstractC6552oM.c0(arrayList2, listSingletonList), 8);
        }
        try {
            context.getApplicationContext().getSharedPreferences("maya_settings_search", 0).edit().putString("recent", new JSONArray((Collection) listA).toString()).apply();
        } catch (Throwable unused) {
        }
        return listA;
    }
}
