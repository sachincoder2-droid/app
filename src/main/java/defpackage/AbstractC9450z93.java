package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Typeface;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: z93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9450z93 {
    public static void a(Context context) {
        Object nu1;
        int i;
        int i2;
        List listSingletonList;
        File file = new File(context.getExternalFilesDir(null), "agent_trace.log");
        if (file.exists()) {
            long length = file.length();
            if (length == 0) {
                return;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("maya_ops_rawlog", 0);
            long j = sharedPreferences.getLong("sent_to", 0L);
            long j2 = j <= length ? j : 0L;
            if (j2 == length) {
                return;
            }
            long jMax = Math.max(j2, length - 100000);
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.skip(jMax);
                    nu1 = new String(AbstractC9048xf3.g(fileInputStream), SD.a);
                    AbstractC8254uh3.a(fileInputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                nu1 = new NU1(th3);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            String str = (String) nu1;
            if (str == null) {
                return;
            }
            if (AbstractC8011tn2.o(str)) {
                sharedPreferences.edit().putLong("sent_to", length).apply();
                return;
            }
            C4561gv1 c4561gv1G = C4561gv1.g.g(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (str.length() <= 20000) {
                i2 = 0;
                listSingletonList = Collections.singletonList(str);
            } else {
                ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder(20256);
                HE2 he2R = AbstractC5868ln2.R(str);
                Iterator it = he2R.a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = 6;
                        i2 = 0;
                        break;
                    }
                    String str2 = (String) he2R.b.k(it.next());
                    Iterator it2 = it;
                    if (str2.length() + sb.length() + 1 <= 20000 || sb.length() <= 0) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                        AbstractC3708dj.q(sb, arrayList, 0);
                    }
                    sb.append(str2);
                    sb.append('\n');
                    i = 6;
                    if (arrayList.size() >= 6) {
                        break;
                    } else {
                        it = it2;
                    }
                }
                listSingletonList = arrayList;
                if (sb.length() > 0) {
                    int size = arrayList.size();
                    listSingletonList = arrayList;
                    if (size < i) {
                        arrayList.add(sb.toString());
                        listSingletonList = arrayList;
                    }
                }
            }
            int i3 = i2;
            for (Object obj : listSingletonList) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                c4561gv1G.a(new C3223bv1(jCurrentTimeMillis + ((long) i3), "rawlog", "trace", (Boolean) null, Collections.singletonMap("chunk", (String) obj), 24));
                i3 = i4;
                jMax = jMax;
            }
            sharedPreferences.edit().putLong("sent_to", length).apply();
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("OPS rawlog spooled " + str.length() + "B from=" + jMax + " len=" + length);
        }
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0107  */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    public static C1033Jx2 b(Context context) {
        Object nu1;
        Object nu2;
        Boolean boolValueOf;
        Object nu3;
        Boolean boolValueOf2;
        Object nu4;
        Boolean bool;
        boolean z;
        boolean z2;
        boolean z3;
        PackageManager packageManager = context.getPackageManager();
        try {
            nu1 = packageManager.getPackageInfo("com.termux", 4100);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) instanceof PackageManager.NameNotFoundException) {
            return new C1033Jx2();
        }
        Boolean bool2 = null;
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        PackageInfo packageInfo = (PackageInfo) nu1;
        if (packageInfo == null) {
            try {
                context.getPackageManager().getPackageInfo("com.termux", 0);
                nu2 = Boolean.TRUE;
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Object obj = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj;
            }
            if (!((Boolean) nu2).booleanValue()) {
                return new C1033Jx2();
            }
        }
        if (packageInfo != null) {
            PermissionInfo[] permissionInfoArr = packageInfo.permissions;
            if (permissionInfoArr == null) {
                z3 = false;
                break;
            }
            int length = permissionInfoArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z3 = false;
                    break;
                }
                if (AbstractC2894ag3.b(permissionInfoArr[i].name, "com.termux.permission.RUN_COMMAND")) {
                    z3 = true;
                    break;
                }
                i++;
            }
            boolValueOf = Boolean.valueOf(z3);
        } else {
            boolValueOf = null;
        }
        try {
            nu3 = packageManager.getPermissionInfo("com.termux.permission.RUN_COMMAND", 0);
        } catch (Throwable th3) {
            nu3 = new NU1(th3);
        }
        boolean z4 = !(nu3 instanceof NU1);
        if (packageInfo != null) {
            ServiceInfo[] serviceInfoArr = packageInfo.services;
            if (serviceInfoArr == null) {
                z2 = false;
                break;
            }
            int length2 = serviceInfoArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    z2 = false;
                    break;
                }
                if (AbstractC2894ag3.b(serviceInfoArr[i2].name, "com.termux.app.RunCommandService")) {
                    z2 = true;
                    break;
                }
                i2++;
            }
            boolValueOf2 = Boolean.valueOf(z2);
        } else {
            boolValueOf2 = null;
        }
        try {
            nu4 = Build.VERSION.SDK_INT >= 30 ? packageManager.getInstallSourceInfo("com.termux").getInstallingPackageName() : packageManager.getInstallerPackageName("com.termux");
        } catch (Throwable th4) {
            nu4 = new NU1(th4);
        }
        if (nu4 instanceof NU1) {
            nu4 = null;
        }
        String str = (String) nu4;
        String str2 = str == null ? "" : str;
        String str3 = packageInfo != null ? packageInfo.versionName : null;
        String str4 = str3 == null ? "" : str3;
        if (!z4 && !AbstractC2894ag3.b(boolValueOf, Boolean.TRUE)) {
            Boolean bool3 = Boolean.FALSE;
            if (AbstractC2894ag3.b(boolValueOf, bool3)) {
                bool = bool3;
            }
            if (context.checkSelfPermission("com.termux.permission.RUN_COMMAND") == 0) {
                z = true;
            } else {
                z = false;
            }
            return new C1033Jx2(true, str4, str2, bool, boolValueOf2, z);
        }
        bool2 = Boolean.TRUE;
        bool = bool2;
        if (context.checkSelfPermission("com.termux.permission.RUN_COMMAND") == 0) {
            z = true;
        } else {
            z = false;
        }
        return new C1033Jx2(true, str4, str2, bool, boolValueOf2, z);
    }

    public static EnumC2746a8 c(String str) {
        String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(str).toString(), '/');
        for (EnumC2746a8 enumC2746a8 : EnumC2746a8.values()) {
            if (AbstractC2894ag3.b(enumC2746a8.P, strV0)) {
                return enumC2746a8;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    public static final Object d(int i, Object obj, C6586oU1 c6586oU1, C1794Rg0 c1794Rg0, int i2) {
        boolean z;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        int i3 = 1;
        if ((C1482Og0.a(i, 1) || C1482Og0.a(i, 2)) && !AbstractC2894ag3.b(c6586oU1.b, c1794Rg0)) {
            C1794Rg0 c1794Rg1 = C1794Rg0.R;
            if (c1794Rg0.compareTo(c1794Rg1) < 0 || AbstractC2894ag3.c(c6586oU1.b.O, c1794Rg1.O) >= 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        boolean z2 = (C1482Og0.a(i, 1) || C1482Og0.a(i, 3)) && !C1378Ng0.a(i2, c6586oU1.c);
        if (!z2 && !z) {
            return obj;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return C4925iG2.a.a((Typeface) obj, z ? c1794Rg0.O : c6586oU1.b.O, z2 ? C1378Ng0.a(i2, 1) : C1378Ng0.a(c6586oU1.c, 1));
        }
        boolean z3 = z2 && C1378Ng0.a(i2, 1);
        if (z3 && z) {
            i3 = 3;
        } else if (!z) {
            i3 = z3 ? 2 : 0;
        }
        return Typeface.create((Typeface) obj, i3);
    }
}
