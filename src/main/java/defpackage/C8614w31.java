package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: w31, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8614w31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8614w31(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8614w31) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8614w31(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        H53 h53 = C0835Ia0.b;
        MayaForegroundService mayaForegroundService = this.S;
        long j = h53.m(mayaForegroundService.getApplicationContext()).a.getLong("watch_started_at", 0L);
        List listD = AbstractC4857i13.d(mayaForegroundService.getApplicationContext());
        ArrayList<C8124uD0> arrayList = new ArrayList();
        for (Object obj2 : listD) {
            C8124uD0 c8124uD0 = (C8124uD0) obj2;
            if (AbstractC2894ag3.b(c8124uD0.e, "watchman") && c8124uD0.b >= j) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        for (C8124uD0 c8124uD1 : arrayList) {
            arrayList2.add(new JR2(c8124uD1.b, c8124uD1.d));
        }
        TimeZone timeZone = TimeZone.getDefault();
        if (arrayList2.isEmpty()) {
            return "Watchman ke saamne ab tak koi nahi aaya.";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map = new HashMap();
        for (JR2 jr2 : AbstractC6552oM.k0(arrayList2, new O92(26))) {
            String string = AbstractC5868ln2.s0(jr2.b).toString();
            ArrayList<String> arrayList3 = new ArrayList();
            if (string.length() == 0 || AbstractC8011tn2.u(string, "Unknown face", false)) {
                arrayList3.add("anjaan");
            }
            String string2 = AbstractC5868ln2.s0(AbstractC5868ln2.X("+", AbstractC5868ln2.s0(AbstractC5868ln2.X("Unknown face", string)).toString())).toString();
            if (string2.length() > 0) {
                List listE0 = AbstractC5868ln2.e0(string2, new String[]{","});
                ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(listE0, 10));
                Iterator it = listE0.iterator();
                while (it.hasNext()) {
                    AbstractC0094Ax.w((String) it.next(), arrayList4);
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : arrayList4) {
                    if (((String) obj3).length() > 0) {
                        arrayList5.add(obj3);
                    }
                }
                AbstractC8159uM.u(arrayList5, arrayList3);
            }
            for (String str : arrayList3) {
                Integer num = (Integer) linkedHashMap.get(str);
                if (num == null) {
                    num = 0;
                }
                linkedHashMap.put(str, Integer.valueOf(num.intValue() + 1));
                map.put(str, Long.valueOf(jr2.a));
            }
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("h:mm a", Locale.US);
        simpleDateFormat.setTimeZone(timeZone);
        return AbstractC6079mb1.e("Watchman ne dekha: ", AbstractC6552oM.Q(linkedHashMap.entrySet(), ", ", null, null, new C2080Tz2(15, simpleDateFormat, map), 30), ".");
    }
}
