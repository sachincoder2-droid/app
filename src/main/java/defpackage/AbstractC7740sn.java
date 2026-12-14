package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: sn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7740sn {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static void a(Context context, C3724dn c3724dn) {
        Iterator it = b(context, c3724dn).iterator();
        while (it.hasNext()) {
            File[] fileArrListFiles = ((File) it.next()).listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (AbstractC8011tn2.l(file.getName(), ".mp4", false)) {
                        try {
                            file.delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
        a.clear();
    }

    public static ArrayList b(Context context, C3724dn c3724dn) {
        File file = new File(context.getFilesDir(), "avatar_pack");
        String str = c3724dn.a;
        File file2 = new File(file, str);
        File externalFilesDir = context.getExternalFilesDir(null);
        return AbstractC0450Ei.A(new File[]{file2, externalFilesDir != null ? new File(new File(externalFilesDir, "avatar_pack"), str) : null});
    }

    public static File c(Context context, C3724dn c3724dn, EnumC3991en enumC3991en) {
        StringBuilder sb = new StringBuilder();
        sb.append(c3724dn.a);
        sb.append("/");
        String str = enumC3991en.O;
        sb.append(str);
        String string = sb.toString();
        ConcurrentHashMap concurrentHashMap = a;
        File file = (File) concurrentHashMap.get(string);
        if (file != null) {
            if (file.isFile()) {
                return file;
            }
        }
        Iterator it = b(context, c3724dn).iterator();
        while (it.hasNext()) {
            File file2 = new File((File) it.next(), AbstractC3708dj.j(str, ".mp4"));
            if (file2.isFile() && file2.length() > 0) {
                concurrentHashMap.put(string, file2);
                return file2;
            }
        }
        return null;
    }

    public static LinkedHashSet d(Context context, C3724dn c3724dn) {
        File[] fileArrListFiles;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (File file : b(context, c3724dn)) {
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile() && file2.length() > 0 && AbstractC8011tn2.l(file2.getName(), ".mp4", false)) {
                        String strZ = AbstractC5868ln2.Z(file2.getName(), ".mp4");
                        EnumC3991en.S.getClass();
                        if (C7191qj1.p(strZ) != null) {
                            linkedHashSet.add(strZ);
                        }
                    }
                }
            }
        }
        return linkedHashSet;
    }

    public static boolean e(Set set) {
        C7191qj1 c7191qj1 = EnumC3991en.S;
        return set.contains("idle");
    }
}
