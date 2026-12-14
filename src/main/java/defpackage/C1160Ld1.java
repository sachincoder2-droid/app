package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ld1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1160Ld1 {
    public static final C1160Ld1 a = new C1160Ld1();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final C3639dU c = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));

    /* JADX WARN: Code duplicated, block: B:208:0x0cb7  */
    /* JADX WARN: Code duplicated, block: B:211:0x0cc4 A[LOOP:3: B:206:0x0cb1->B:211:0x0cc4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:282:0x0cc8 A[EDGE_INSN: B:282:0x0cc8->B:213:0x0cc8 BREAK  A[LOOP:3: B:206:0x0cb1->B:211:0x0cc4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x0cc6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:171:0x099c -> B:172:0x09ba). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:190:0x0bae -> B:191:0x0bd1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:262:0x0ef3 -> B:263:0x0efc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(android.content.Context r61, java.io.File r62, int r63, org.json.JSONObject r64, org.json.JSONArray r65, defpackage.C9024xb r66, defpackage.InterfaceC4174fU r67) {
        /*
            Method dump skipped, instruction units count: 3924
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1160Ld1.a(android.content.Context, java.io.File, int, org.json.JSONObject, org.json.JSONArray, xb, fU):java.lang.Object");
    }

    public static JSONObject b(Context context) throws JSONException {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        JSONObject jSONObject = new JSONObject();
        if (intentRegisterReceiver != null) {
            jSONObject.put("temp_c", ((double) intentRegisterReceiver.getIntExtra("temperature", 0)) / 10.0d);
            jSONObject.put("level", intentRegisterReceiver.getIntExtra("level", -1));
            jSONObject.put("plugged", intentRegisterReceiver.getIntExtra("plugged", 0));
        }
        return jSONObject;
    }

    public static final double c(float[] fArr, float[] fArr2) {
        Iterator it = new ZB0(0, fArr.length - 1, 1).iterator();
        double d = 0.0d;
        while (((YB0) it).Q) {
            int iA = ((TB0) it).a();
            d += ((double) fArr[iA]) * ((double) fArr2[iA]);
        }
        return d;
    }

    public static final JSONObject d(C4606h50 c4606h50, ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            c4606h50.getClass();
            arrayList3.add(Integer.valueOf(C0459Ek0.c(c4606h50.O, (z ? "task: search result | query: " : "title: none | text: ").concat(str)).length));
            long jNanoTime = System.nanoTime();
            if (z) {
                c4606h50.o0(str);
            } else {
                c4606h50.P(str);
            }
            arrayList2.add(Double.valueOf((System.nanoTime() - jNanoTime) / 1000000.0d));
        }
        return f(arrayList2, arrayList3);
    }

    public static double e(String str) {
        Object nu1;
        Object next;
        String str2;
        try {
            Iterator it = AbstractC3946ed0.l(new File("/proc/self/status")).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC8011tn2.u((String) next, str + ":", false));
            String str3 = (String) next;
            nu1 = Double.valueOf((str3 == null || (str2 = (String) AbstractC6552oM.L(1, new LQ1("\\s+").h(0, str3))) == null) ? -1.0d : Double.parseDouble(str2) / 1024.0d);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object objValueOf = Double.valueOf(-1.0d);
        if (nu1 instanceof NU1) {
            nu1 = objValueOf;
        }
        return ((Number) nu1).doubleValue();
    }

    public static JSONObject f(ArrayList arrayList, List list) throws JSONException {
        double dDoubleValue;
        List listJ0 = AbstractC6552oM.j0(arrayList);
        JSONObject jSONObjectPut = new JSONObject().put("n", listJ0.size()).put("mean_ms", listJ0.isEmpty() ? -1.0d : AbstractC6552oM.A(listJ0)).put("p50_ms", listJ0.isEmpty() ? -1.0d : ((Number) listJ0.get(listJ0.size() / 2)).doubleValue());
        if (listJ0.isEmpty()) {
            dDoubleValue = -1.0d;
        } else {
            int size = (listJ0.size() * 9) / 10;
            int size2 = listJ0.size() - 1;
            if (size > size2) {
                size = size2;
            }
            dDoubleValue = ((Number) listJ0.get(size)).doubleValue();
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("p90_ms", dDoubleValue).put("max_ms", listJ0.isEmpty() ? -1.0d : ((Number) AbstractC6552oM.R(listJ0)).doubleValue());
        if (list != null && (!list.isEmpty())) {
            Iterator it = list.iterator();
            double dIntValue = 0.0d;
            int i = 0;
            while (it.hasNext()) {
                dIntValue += (double) ((Number) it.next()).intValue();
                i++;
                if (i < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
            jSONObjectPut2.put("mean_tokens", i == 0 ? Double.NaN : dIntValue / ((double) i));
        }
        return jSONObjectPut2;
    }
}
