package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class AP2 {
    public static final LinkedHashMap a = new LinkedHashMap();

    public static FP2 a(String str, String str2) {
        FP2 fp2;
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            b();
            K42 k42 = K42.a;
            fp2 = (FP2) linkedHashMap.get(K42.i(str, str2));
        }
        return fp2;
    }

    public static void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = a;
        Set setEntrySet = linkedHashMap.entrySet();
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (jCurrentTimeMillis - ((FP2) ((Map.Entry) obj).getValue()).f > 600000) {
                arrayList.add(obj);
            }
        }
        for (Map.Entry entry : arrayList) {
            linkedHashMap.remove(entry.getKey());
            ((FP2) entry.getValue()).a.delete();
        }
    }

    public static void c(String str, String str2, FP2 fp2) {
        File file;
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            try {
                b();
                K42 k42 = K42.a;
                FP2 fp3 = (FP2) linkedHashMap.remove(K42.i(str, str2));
                if (fp3 != null && !AbstractC2894ag3.b(fp3.a, fp2.a)) {
                    fp3.a.delete();
                }
                linkedHashMap.put(K42.i(str, str2), fp2);
                while (true) {
                    LinkedHashMap linkedHashMap2 = a;
                    if (linkedHashMap2.size() > 4) {
                        FP2 fp4 = (FP2) linkedHashMap2.remove(AbstractC6552oM.H(linkedHashMap2.keySet()));
                        if (fp4 != null && (file = fp4.a) != null) {
                            file.delete();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(String str, String str2) {
        File file;
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            K42 k42 = K42.a;
            FP2 fp2 = (FP2) linkedHashMap.remove(K42.i(str, str2));
            if (fp2 != null && (file = fp2.a) != null) {
                file.delete();
            }
        }
    }
}
