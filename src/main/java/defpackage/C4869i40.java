package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: i40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4869i40 {
    public static Boolean d = null;
    public static String e = null;
    public static boolean f = false;
    public static int g = -1;
    public static Boolean h;
    public static C7173qf3 l;
    public static Of3 m;
    public final Context a;
    public static final ThreadLocal i = new ThreadLocal();
    public static final C9565zc j = new C9565zc(7);
    public static final UF0 k = new UF0(17);
    public static final C6718oz0 b = new C6718oz0();
    public static final C8128uE0 c = new C8128uE0();

    public C4869i40(Context context) {
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (I73.c(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String.valueOf(declaredField.get(null));
            return 0;
        } catch (ClassNotFoundException unused) {
            return 0;
        } catch (Exception e2) {
            "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage()));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018c A[Catch: all -> 0x00e1, f40 -> 0x00e4, RemoteException -> 0x00e7, TryCatch #14 {RemoteException -> 0x00e7, f40 -> 0x00e4, all -> 0x00e1, blocks: (B:47:0x00b5, B:49:0x00d2, B:51:0x00da, B:59:0x00ea, B:60:0x00f1, B:48:0x00c4, B:66:0x00f8, B:73:0x0108, B:74:0x0111, B:75:0x0112, B:76:0x011b, B:80:0x0120, B:83:0x0123, B:85:0x012b, B:87:0x013e, B:89:0x0146, B:96:0x0175, B:98:0x017b, B:99:0x0184, B:100:0x018b, B:90:0x0157, B:91:0x015e, B:94:0x0162, B:95:0x016c, B:101:0x018c, B:102:0x0193, B:103:0x0194, B:104:0x019d, B:112:0x01ae), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0194 A[Catch: all -> 0x00e1, f40 -> 0x00e4, RemoteException -> 0x00e7, TryCatch #14 {RemoteException -> 0x00e7, f40 -> 0x00e4, all -> 0x00e1, blocks: (B:47:0x00b5, B:49:0x00d2, B:51:0x00da, B:59:0x00ea, B:60:0x00f1, B:48:0x00c4, B:66:0x00f8, B:73:0x0108, B:74:0x0111, B:75:0x0112, B:76:0x011b, B:80:0x0120, B:83:0x0123, B:85:0x012b, B:87:0x013e, B:89:0x0146, B:96:0x0175, B:98:0x017b, B:99:0x0184, B:100:0x018b, B:90:0x0157, B:91:0x015e, B:94:0x0162, B:95:0x016c, B:101:0x018c, B:102:0x0193, B:103:0x0194, B:104:0x019d, B:112:0x01ae), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:145:0x0219 A[Catch: all -> 0x0216, TryCatch #11 {all -> 0x0216, blocks: (B:5:0x002c, B:15:0x0054, B:141:0x020e, B:142:0x0215, B:145:0x0219, B:146:0x022c, B:147:0x022d, B:148:0x0257, B:113:0x01af, B:114:0x01b6, B:119:0x01be, B:120:0x01bf, B:121:0x01c6), top: B:170:0x002c, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0054 A[Catch: all -> 0x0216, TRY_LEAVE, TryCatch #11 {all -> 0x0216, blocks: (B:5:0x002c, B:15:0x0054, B:141:0x020e, B:142:0x0215, B:145:0x0219, B:146:0x022c, B:147:0x022d, B:148:0x0257, B:113:0x01af, B:114:0x01b6, B:119:0x01be, B:120:0x01bf, B:121:0x01c6), top: B:170:0x002c, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[Catch: all -> 0x019e, TryCatch #15 {all -> 0x019e, blocks: (B:22:0x0071, B:24:0x0077, B:25:0x0079), top: B:173:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x007c A[Catch: all -> 0x00f9, f40 -> 0x00fe, RemoteException -> 0x0103, TRY_ENTER, TryCatch #13 {RemoteException -> 0x0103, f40 -> 0x00fe, all -> 0x00f9, blocks: (B:21:0x0070, B:27:0x007c, B:30:0x0084, B:34:0x008a, B:36:0x0092, B:38:0x0096, B:39:0x00a4), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a A[Catch: all -> 0x00f9, f40 -> 0x00fe, RemoteException -> 0x0103, TRY_ENTER, TryCatch #13 {RemoteException -> 0x0103, f40 -> 0x00fe, all -> 0x00f9, blocks: (B:21:0x0070, B:27:0x007c, B:30:0x0084, B:34:0x008a, B:36:0x0092, B:38:0x0096, B:39:0x00a4), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0112 A[Catch: all -> 0x00e1, f40 -> 0x00e4, RemoteException -> 0x00e7, TryCatch #14 {RemoteException -> 0x00e7, f40 -> 0x00e4, all -> 0x00e1, blocks: (B:47:0x00b5, B:49:0x00d2, B:51:0x00da, B:59:0x00ea, B:60:0x00f1, B:48:0x00c4, B:66:0x00f8, B:73:0x0108, B:74:0x0111, B:75:0x0112, B:76:0x011b, B:80:0x0120, B:83:0x0123, B:85:0x012b, B:87:0x013e, B:89:0x0146, B:96:0x0175, B:98:0x017b, B:99:0x0184, B:100:0x018b, B:90:0x0157, B:91:0x015e, B:94:0x0162, B:95:0x016c, B:101:0x018c, B:102:0x0193, B:103:0x0194, B:104:0x019d, B:112:0x01ae), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0123 A[Catch: all -> 0x00e1, f40 -> 0x00e4, RemoteException -> 0x00e7, TryCatch #14 {RemoteException -> 0x00e7, f40 -> 0x00e4, all -> 0x00e1, blocks: (B:47:0x00b5, B:49:0x00d2, B:51:0x00da, B:59:0x00ea, B:60:0x00f1, B:48:0x00c4, B:66:0x00f8, B:73:0x0108, B:74:0x0111, B:75:0x0112, B:76:0x011b, B:80:0x0120, B:83:0x0123, B:85:0x012b, B:87:0x013e, B:89:0x0146, B:96:0x0175, B:98:0x017b, B:99:0x0184, B:100:0x018b, B:90:0x0157, B:91:0x015e, B:94:0x0162, B:95:0x016c, B:101:0x018c, B:102:0x0193, B:103:0x0194, B:104:0x019d, B:112:0x01ae), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x012b A[Catch: all -> 0x00e1, f40 -> 0x00e4, RemoteException -> 0x00e7, TryCatch #14 {RemoteException -> 0x00e7, f40 -> 0x00e4, all -> 0x00e1, blocks: (B:47:0x00b5, B:49:0x00d2, B:51:0x00da, B:59:0x00ea, B:60:0x00f1, B:48:0x00c4, B:66:0x00f8, B:73:0x0108, B:74:0x0111, B:75:0x0112, B:76:0x011b, B:80:0x0120, B:83:0x0123, B:85:0x012b, B:87:0x013e, B:89:0x0146, B:96:0x0175, B:98:0x017b, B:99:0x0184, B:100:0x018b, B:90:0x0157, B:91:0x015e, B:94:0x0162, B:95:0x016c, B:101:0x018c, B:102:0x0193, B:103:0x0194, B:104:0x019d, B:112:0x01ae), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x013e A[Catch: all -> 0x00e1, f40 -> 0x00e4, RemoteException -> 0x00e7, TryCatch #14 {RemoteException -> 0x00e7, f40 -> 0x00e4, all -> 0x00e1, blocks: (B:47:0x00b5, B:49:0x00d2, B:51:0x00da, B:59:0x00ea, B:60:0x00f1, B:48:0x00c4, B:66:0x00f8, B:73:0x0108, B:74:0x0111, B:75:0x0112, B:76:0x011b, B:80:0x0120, B:83:0x0123, B:85:0x012b, B:87:0x013e, B:89:0x0146, B:96:0x0175, B:98:0x017b, B:99:0x0184, B:100:0x018b, B:90:0x0157, B:91:0x015e, B:94:0x0162, B:95:0x016c, B:101:0x018c, B:102:0x0193, B:103:0x0194, B:104:0x019d, B:112:0x01ae), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0146 A[Catch: all -> 0x00e1, f40 -> 0x00e4, RemoteException -> 0x00e7, TryCatch #14 {RemoteException -> 0x00e7, f40 -> 0x00e4, all -> 0x00e1, blocks: (B:47:0x00b5, B:49:0x00d2, B:51:0x00da, B:59:0x00ea, B:60:0x00f1, B:48:0x00c4, B:66:0x00f8, B:73:0x0108, B:74:0x0111, B:75:0x0112, B:76:0x011b, B:80:0x0120, B:83:0x0123, B:85:0x012b, B:87:0x013e, B:89:0x0146, B:96:0x0175, B:98:0x017b, B:99:0x0184, B:100:0x018b, B:90:0x0157, B:91:0x015e, B:94:0x0162, B:95:0x016c, B:101:0x018c, B:102:0x0193, B:103:0x0194, B:104:0x019d, B:112:0x01ae), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0157 A[Catch: all -> 0x00e1, f40 -> 0x00e4, RemoteException -> 0x00e7, TryCatch #14 {RemoteException -> 0x00e7, f40 -> 0x00e4, all -> 0x00e1, blocks: (B:47:0x00b5, B:49:0x00d2, B:51:0x00da, B:59:0x00ea, B:60:0x00f1, B:48:0x00c4, B:66:0x00f8, B:73:0x0108, B:74:0x0111, B:75:0x0112, B:76:0x011b, B:80:0x0120, B:83:0x0123, B:85:0x012b, B:87:0x013e, B:89:0x0146, B:96:0x0175, B:98:0x017b, B:99:0x0184, B:100:0x018b, B:90:0x0157, B:91:0x015e, B:94:0x0162, B:95:0x016c, B:101:0x018c, B:102:0x0193, B:103:0x0194, B:104:0x019d, B:112:0x01ae), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x015f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0162 A[Catch: all -> 0x00e1, f40 -> 0x00e4, RemoteException -> 0x00e7, TryCatch #14 {RemoteException -> 0x00e7, f40 -> 0x00e4, all -> 0x00e1, blocks: (B:47:0x00b5, B:49:0x00d2, B:51:0x00da, B:59:0x00ea, B:60:0x00f1, B:48:0x00c4, B:66:0x00f8, B:73:0x0108, B:74:0x0111, B:75:0x0112, B:76:0x011b, B:80:0x0120, B:83:0x0123, B:85:0x012b, B:87:0x013e, B:89:0x0146, B:96:0x0175, B:98:0x017b, B:99:0x0184, B:100:0x018b, B:90:0x0157, B:91:0x015e, B:94:0x0162, B:95:0x016c, B:101:0x018c, B:102:0x0193, B:103:0x0194, B:104:0x019d, B:112:0x01ae), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x016c A[Catch: all -> 0x00e1, f40 -> 0x00e4, RemoteException -> 0x00e7, TryCatch #14 {RemoteException -> 0x00e7, f40 -> 0x00e4, all -> 0x00e1, blocks: (B:47:0x00b5, B:49:0x00d2, B:51:0x00da, B:59:0x00ea, B:60:0x00f1, B:48:0x00c4, B:66:0x00f8, B:73:0x0108, B:74:0x0111, B:75:0x0112, B:76:0x011b, B:80:0x0120, B:83:0x0123, B:85:0x012b, B:87:0x013e, B:89:0x0146, B:96:0x0175, B:98:0x017b, B:99:0x0184, B:100:0x018b, B:90:0x0157, B:91:0x015e, B:94:0x0162, B:95:0x016c, B:101:0x018c, B:102:0x0193, B:103:0x0194, B:104:0x019d, B:112:0x01ae), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x017b A[Catch: all -> 0x00e1, f40 -> 0x00e4, RemoteException -> 0x00e7, TryCatch #14 {RemoteException -> 0x00e7, f40 -> 0x00e4, all -> 0x00e1, blocks: (B:47:0x00b5, B:49:0x00d2, B:51:0x00da, B:59:0x00ea, B:60:0x00f1, B:48:0x00c4, B:66:0x00f8, B:73:0x0108, B:74:0x0111, B:75:0x0112, B:76:0x011b, B:80:0x0120, B:83:0x0123, B:85:0x012b, B:87:0x013e, B:89:0x0146, B:96:0x0175, B:98:0x017b, B:99:0x0184, B:100:0x018b, B:90:0x0157, B:91:0x015e, B:94:0x0162, B:95:0x016c, B:101:0x018c, B:102:0x0193, B:103:0x0194, B:104:0x019d, B:112:0x01ae), top: B:164:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0184 A[Catch: all -> 0x00e1, f40 -> 0x00e4, RemoteException -> 0x00e7, TryCatch #14 {RemoteException -> 0x00e7, f40 -> 0x00e4, all -> 0x00e1, blocks: (B:47:0x00b5, B:49:0x00d2, B:51:0x00da, B:59:0x00ea, B:60:0x00f1, B:48:0x00c4, B:66:0x00f8, B:73:0x0108, B:74:0x0111, B:75:0x0112, B:76:0x011b, B:80:0x0120, B:83:0x0123, B:85:0x012b, B:87:0x013e, B:89:0x0146, B:96:0x0175, B:98:0x017b, B:99:0x0184, B:100:0x018b, B:90:0x0157, B:91:0x015e, B:94:0x0162, B:95:0x016c, B:101:0x018c, B:102:0x0193, B:103:0x0194, B:104:0x019d, B:112:0x01ae), top: B:164:0x0070 }] */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x01b8: MOVE (r7 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]), block:B:116:0x01b8 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x020c: MOVE (r7 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]), block:B:140:0x020c */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:61:0x00f2
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static defpackage.C4869i40 c(android.content.Context r20, defpackage.InterfaceC4601h40 r21, java.lang.String r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4869i40.c(android.content.Context, h40, java.lang.String):i40");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0150  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b5 A[Catch: all -> 0x00d4, TryCatch #8 {all -> 0x00d4, blocks: (B:3:0x0002, B:63:0x00c9, B:65:0x00cf, B:72:0x00dc, B:104:0x0153, B:113:0x0162, B:128:0x01b5, B:129:0x01b8, B:124:0x01ae, B:70:0x00d8, B:131:0x01ba, B:4:0x0003, B:7:0x000a, B:8:0x0026, B:61:0x00c6, B:21:0x004a, B:44:0x00a0, B:47:0x00a3, B:54:0x00bb, B:62:0x00c8, B:60:0x00c1), top: B:145:0x0002, inners: #4, #13 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00af A[Catch: all -> 0x0037, TryCatch #11 {all -> 0x0037, blocks: (B:9:0x0027, B:11:0x0033, B:51:0x00b8, B:16:0x003c, B:18:0x0043, B:20:0x0049, B:25:0x004f, B:27:0x0053, B:30:0x005c, B:32:0x0064, B:35:0x006b, B:42:0x0097, B:43:0x009f, B:38:0x0072, B:40:0x0078, B:41:0x0089, B:46:0x00a2, B:49:0x00a5, B:50:0x00af, B:17:0x003f), top: B:146:0x0027, inners: #0 }] */
    public static int d(Context context, String str, boolean z) {
        Throwable th;
        RemoteException e2;
        int i2;
        Cursor cursor;
        try {
            synchronized (C4869i40.class) {
                Boolean bool = d;
                boolean z2 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        f(classLoader);
                                    } catch (C4065f40 unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!g(context)) {
                                        return 0;
                                    }
                                    if (f) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iE = e(context, str, z, true);
                                                String str2 = e;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderC = N03.c();
                                                    if (classLoaderC == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            AbstractC3797e40.b();
                                                            String str3 = e;
                                                            Je3.h(str3);
                                                            classLoaderC = AbstractC3797e40.a(str3, ClassLoader.getSystemClassLoader());
                                                        } else {
                                                            String str4 = e;
                                                            Je3.h(str4);
                                                            classLoaderC = new L13(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    f(classLoaderC);
                                                    declaredField.set(null, classLoaderC);
                                                    d = bool2;
                                                    return iE;
                                                }
                                                return iE;
                                            } catch (C4065f40 unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                d = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e3) {
                        e3.toString();
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return e(context, str, z, false);
                    } catch (C4065f40 e4) {
                        e4.getMessage();
                        return 0;
                    }
                }
                C7173qf3 c7173qf3H = h(context);
                if (c7173qf3H == null) {
                    return 0;
                }
                try {
                    Parcel parcelB = c7173qf3H.b(c7173qf3H.c(), 6);
                    int i3 = parcelB.readInt();
                    parcelB.recycle();
                    if (i3 >= 3) {
                        ThreadLocal threadLocal = i;
                        Dd3 dd3 = (Dd3) threadLocal.get();
                        if (dd3 != null && (cursor = dd3.a) != null) {
                            return cursor.getInt(0);
                        }
                        Cursor cursor3 = (Cursor) BinderC9626zp1.i(c7173qf3H.k(new BinderC9626zp1(context), str, z, ((Long) j.get()).longValue()));
                        if (cursor3 != null) {
                            try {
                                if (cursor3.moveToFirst()) {
                                    i2 = cursor3.getInt(0);
                                    if (i2 > 0) {
                                        Dd3 dd4 = (Dd3) threadLocal.get();
                                        if (dd4 == null || dd4.a != null) {
                                            z2 = false;
                                        } else {
                                            dd4.a = cursor3;
                                        }
                                        cursor2 = z2 ? null : cursor3;
                                    }
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                }
                            } catch (RemoteException e5) {
                                e2 = e5;
                                cursor2 = cursor3;
                                try {
                                    e2.getMessage();
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                cursor2 = cursor3;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        }
                        if (cursor3 == null) {
                            return 0;
                        }
                        cursor3.close();
                        return 0;
                    }
                    if (i3 == 2) {
                        BinderC9626zp1 binderC9626zp1 = new BinderC9626zp1(context);
                        Parcel parcelC = c7173qf3H.c();
                        M13.c(parcelC, binderC9626zp1);
                        parcelC.writeString(str);
                        parcelC.writeInt(z ? 1 : 0);
                        Parcel parcelB2 = c7173qf3H.b(parcelC, 5);
                        i2 = parcelB2.readInt();
                        parcelB2.recycle();
                    } else {
                        BinderC9626zp1 binderC9626zp2 = new BinderC9626zp1(context);
                        Parcel parcelC2 = c7173qf3H.c();
                        M13.c(parcelC2, binderC9626zp2);
                        parcelC2.writeString(str);
                        parcelC2.writeInt(z ? 1 : 0);
                        Parcel parcelB3 = c7173qf3H.b(parcelC2, 3);
                        i2 = parcelB3.readInt();
                        parcelB3.recycle();
                    }
                    return i2;
                } catch (RemoteException e6) {
                    e2 = e6;
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        } catch (Throwable th6) {
            try {
                Je3.h(context);
            } catch (Exception unused3) {
            }
            throw th6;
        }
    }

    public static int e(Context context, String str, boolean z, boolean z2) throws Throwable {
        boolean z3;
        Cursor cursor = null;
        try {
            try {
                boolean z4 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) j.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z5 = false;
                            int i2 = cursorQuery.getInt(0);
                            if (i2 > 0) {
                                synchronized (C4869i40.class) {
                                    try {
                                        e = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            g = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z3 = cursorQuery.getInt(columnIndex2) != 0;
                                            f = z3;
                                        } else {
                                            z3 = false;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                Dd3 dd3 = (Dd3) i.get();
                                if (dd3 == null || dd3.a != null) {
                                    z4 = false;
                                } else {
                                    dd3.a = cursorQuery;
                                }
                                cursor = z4 ? null : cursorQuery;
                                z5 = z3;
                            } else {
                                cursor = cursorQuery;
                            }
                            if (z2 && z5) {
                                throw new C4065f40("forcing fallback to container DynamiteLoader impl");
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            return i2;
                            if (e instanceof C4065f40) {
                                throw e;
                            }
                            throw new C4065f40("V2 version check failed: " + e.getMessage(), e);
                        }
                    } catch (Exception e2) {
                        e = e2;
                    } catch (Throwable th2) {
                        cursor = cursorQuery;
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                throw new C4065f40("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void f(ClassLoader classLoader) throws C4065f40 {
        try {
            Of3 of3 = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                of3 = iInterfaceQueryLocalInterface instanceof Of3 ? (Of3) iInterfaceQueryLocalInterface : new Of3(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 1);
            }
            m = of3;
        } catch (ClassNotFoundException e2) {
            e = e2;
            throw new C4065f40("Failed to instantiate dynamite loader", e);
        } catch (IllegalAccessException e3) {
            e = e3;
            throw new C4065f40("Failed to instantiate dynamite loader", e);
        } catch (InstantiationException e4) {
            e = e4;
            throw new C4065f40("Failed to instantiate dynamite loader", e);
        } catch (NoSuchMethodException e5) {
            e = e5;
            throw new C4065f40("Failed to instantiate dynamite loader", e);
        } catch (InvocationTargetException e6) {
            e = e6;
            throw new C4065f40("Failed to instantiate dynamite loader", e);
        }
    }

    public static boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(h)) {
            return true;
        }
        boolean z = false;
        if (h == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (C0155Bm0.b.c(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            h = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                f = true;
            }
        }
        return z;
    }

    public static C7173qf3 h(Context context) {
        C7173qf3 c7173qf3;
        synchronized (C4869i40.class) {
            C7173qf3 c7173qf4 = l;
            if (c7173qf4 != null) {
                return c7173qf4;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    c7173qf3 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    c7173qf3 = iInterfaceQueryLocalInterface instanceof C7173qf3 ? (C7173qf3) iInterfaceQueryLocalInterface : new C7173qf3(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 1);
                }
                if (c7173qf3 != null) {
                    l = c7173qf3;
                    return c7173qf3;
                }
            } catch (Exception e2) {
                e2.getMessage();
            }
            return null;
        }
    }

    public final IBinder b(String str) {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new C4065f40("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}
