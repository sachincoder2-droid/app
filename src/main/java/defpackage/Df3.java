package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public abstract class Df3 {
    public static volatile XO2 a;

    public static List a(Context context) {
        Object nu1;
        Q50 q50 = Q50.O;
        try {
            String string = context.getApplicationContext().getSharedPreferences("maya_settings_search", 0).getString("recent", null);
            if (string == null) {
                return q50;
            }
            JSONArray jSONArray = new JSONArray(string);
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
            Iterator it = zb0O.iterator();
            while (((YB0) it).Q) {
                arrayList.add(jSONArray.getString(((TB0) it).a()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!AbstractC8011tn2.o((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            nu1 = AbstractC6552oM.l0(arrayList2, 8);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = q50;
        if (!(nu1 instanceof NU1)) {
            obj2 = nu1;
        }
        return (List) obj2;
    }

    public static final Object b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }
}
