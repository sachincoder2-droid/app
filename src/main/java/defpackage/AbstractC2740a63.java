package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: a63, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2740a63 {
    public static final C7057qE0 a = new C7057qE0(8);
    public static C6986pz0 b;
    public static C6986pz0 c;

    public static String a(String str, String str2) {
        int i = 0;
        if (!(str.equals("phone_call") ? true : str.equals("sms"))) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            StringBuilder sb = new StringBuilder();
            int length = lowerCase.length();
            while (i < length) {
                char cCharAt = lowerCase.charAt(i);
                if (Character.isLetterOrDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
                i++;
            }
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        int length2 = str2.length();
        while (i < length2) {
            char cCharAt2 = str2.charAt(i);
            if ('0' <= cCharAt2 && cCharAt2 < ':') {
                sb2.append(cCharAt2);
            }
            i++;
        }
        String string = sb2.toString();
        return string.length() > 10 ? AbstractC5868ln2.q0(10, string) : string;
    }

    public static void b(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0174 A[Catch: all -> 0x0171, TRY_ENTER, TryCatch #10 {all -> 0x0171, blocks: (B:96:0x014f, B:98:0x015b, B:109:0x0174, B:110:0x0179), top: B:241:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0186 A[Catch: IllegalStateException -> 0x016a, IOException -> 0x016c, FileNotFoundException -> 0x016f, TRY_LEAVE, TryCatch #29 {FileNotFoundException -> 0x016f, IOException -> 0x016c, IllegalStateException -> 0x016a, blocks: (B:94:0x0147, B:99:0x0165, B:118:0x0186, B:116:0x0183, B:115:0x0180), top: B:272:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x019c  */
    /* JADX WARN: Code duplicated, block: B:126:0x019d A[FALL_THROUGH, PHI: r11
  0x019d: PHI (r11v2 zZ) = (r11v1 zZ), (r11v1 zZ), (r11v1 zZ), (r11v1 zZ), (r11v3 zZ) binds: [B:88:0x013a, B:90:0x0140, B:92:0x0143, B:124:0x019a, B:125:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:131:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:136:0x01bf A[Catch: all -> 0x01ce, TRY_LEAVE, TryCatch #25 {all -> 0x01ce, blocks: (B:134:0x01b3, B:136:0x01bf, B:145:0x01d1), top: B:259:0x01b3 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x01d1 A[Catch: all -> 0x01ce, TRY_ENTER, TRY_LEAVE, TryCatch #25 {all -> 0x01ce, blocks: (B:134:0x01b3, B:136:0x01bf, B:145:0x01d1), top: B:259:0x01b3 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:162:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:170:0x0217 A[Catch: all -> 0x023a, TRY_LEAVE, TryCatch #15 {all -> 0x023a, blocks: (B:167:0x020f, B:168:0x0211, B:170:0x0217), top: B:242:0x020f }] */
    /* JADX WARN: Code duplicated, block: B:213:0x0269  */
    /* JADX WARN: Code duplicated, block: B:216:0x0272  */
    /* JADX WARN: Code duplicated, block: B:221:0x027f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x0283  */
    /* JADX WARN: Code duplicated, block: B:241:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0201 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x01ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x021c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x013c  */
    /* JADX WARN: Code duplicated, block: B:98:0x015b A[Catch: all -> 0x0171, TRY_LEAVE, TryCatch #10 {all -> 0x0171, blocks: (B:96:0x014f, B:98:0x015b, B:109:0x0174, B:110:0x0179), top: B:241:0x014f }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static void c(Context context, Executor executor, LL1 ll1, boolean z) throws Throwable {
        byte[] bArr;
        FileInputStream fileInputStreamA;
        IOException iOException;
        int i;
        FZ[] fzArrI;
        FZ[] fzArr;
        LL1 ll2;
        FZ[] fzArr2;
        ?? r4;
        byte[] bArr2;
        ?? r5;
        boolean z2;
        ByteArrayInputStream byteArrayInputStream;
        FileOutputStream fileOutputStream;
        Throwable th;
        byte[] bArr3;
        int i2;
        byte[] bArr4;
        ?? r6;
        ByteArrayOutputStream byteArrayOutputStream;
        int i3;
        C9551zZ c9551zZ;
        FileInputStream fileInputStreamA2;
        ?? r11;
        boolean z3;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            ?? r15 = 1;
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z3 = j == packageInfo.lastUpdateTime;
                            if (z3) {
                                ll1.b(2, null);
                            }
                        } catch (Throwable th2) {
                            try {
                                dataInputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (IOException unused) {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                if (z3) {
                    context.getPackageName();
                    SL1.c(context, false);
                    return;
                }
            }
            context.getPackageName();
            int i4 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            C9551zZ c9551zZ2 = new C9551zZ(assets, executor, ll1, name, file2);
            byte[] bArr5 = c9551zZ2.c;
            if (bArr5 == null) {
                c9551zZ2.b(3, Integer.valueOf(i4));
            } else {
                try {
                    try {
                        if (file2.exists()) {
                            if (!file2.canWrite()) {
                                c9551zZ2.b(4, null);
                            }
                            if (z2 || !z) {
                                r11 = 0;
                            } else {
                                r11 = r15;
                            }
                            SL1.c(context, r11);
                        }
                        try {
                            file2.createNewFile();
                        } catch (IOException unused2) {
                            c9551zZ2.b(4, null);
                            z2 = false;
                        }
                        if (fileInputStreamA != null) {
                            try {
                                if (!Arrays.equals(bArr, A63.g(fileInputStreamA, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                fzArrI = AbstractC3543d63.i(fileInputStreamA, A63.g(fileInputStreamA, 4), c9551zZ2.e);
                                try {
                                    fileInputStreamA.close();
                                } catch (IOException e) {
                                    ll1.b(7, e);
                                }
                                c9551zZ2.g = fzArrI;
                            } catch (IOException e2) {
                                i = 7;
                                ll1.b(7, e2);
                                try {
                                    fileInputStreamA.close();
                                } catch (IOException e3) {
                                    iOException = e3;
                                    ll1.b(i, iOException);
                                    fzArrI = null;
                                    c9551zZ2.g = fzArrI;
                                    fzArr = c9551zZ2.g;
                                    if (fzArr != null) {
                                        switch (i3) {
                                            case 31:
                                            case 32:
                                            case 33:
                                            case 34:
                                                try {
                                                    fileInputStreamA2 = c9551zZ2.a(assets, "dexopt/baseline.profm");
                                                    if (fileInputStreamA2 != null) {
                                                        try {
                                                            if (!Arrays.equals(AbstractC3543d63.b, A63.g(fileInputStreamA2, 4))) {
                                                                throw new IllegalStateException("Invalid magic");
                                                            }
                                                            c9551zZ2.g = AbstractC3543d63.f(fileInputStreamA2, A63.g(fileInputStreamA2, 4), bArr5, fzArr);
                                                            fileInputStreamA2.close();
                                                            c9551zZ = c9551zZ2;
                                                        } catch (Throwable th4) {
                                                            try {
                                                                fileInputStreamA2.close();
                                                                throw th4;
                                                            } catch (Throwable th5) {
                                                                th4.addSuppressed(th5);
                                                                throw th4;
                                                            }
                                                        }
                                                    } else {
                                                        if (fileInputStreamA2 != null) {
                                                            fileInputStreamA2.close();
                                                        }
                                                        c9551zZ = null;
                                                    }
                                                } catch (FileNotFoundException e4) {
                                                    ll1.b(9, e4);
                                                } catch (IOException e5) {
                                                    ll1.b(7, e5);
                                                } catch (IllegalStateException e6) {
                                                    c9551zZ2.g = null;
                                                    ll1.b(8, e6);
                                                }
                                                if (c9551zZ != null) {
                                                    c9551zZ2 = c9551zZ;
                                                    break;
                                                }
                                            default:
                                                ll2 = c9551zZ2.b;
                                                fzArr2 = c9551zZ2.g;
                                                r4 = bArr;
                                                if (fzArr2 != null) {
                                                    bArr4 = c9551zZ2.c;
                                                    r4 = bArr;
                                                    if (bArr4 != null) {
                                                        if (c9551zZ2.f) {
                                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                        }
                                                        try {
                                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                                            try {
                                                                byteArrayOutputStream.write(bArr);
                                                                byteArrayOutputStream.write(bArr4);
                                                                if (AbstractC3543d63.k(byteArrayOutputStream, bArr4, fzArr2)) {
                                                                    c9551zZ2.h = byteArrayOutputStream.toByteArray();
                                                                    byteArrayOutputStream.close();
                                                                    r6 = bArr;
                                                                    c9551zZ2.g = null;
                                                                    r4 = r6;
                                                                } else {
                                                                    ll2.b(5, null);
                                                                    c9551zZ2.g = null;
                                                                    byteArrayOutputStream.close();
                                                                    r4 = bArr;
                                                                }
                                                            } catch (Throwable th6) {
                                                                try {
                                                                    byteArrayOutputStream.close();
                                                                    throw th6;
                                                                } catch (Throwable th7) {
                                                                    th6.addSuppressed(th7);
                                                                    throw th6;
                                                                }
                                                            }
                                                        } catch (IOException e7) {
                                                            r6 = 7;
                                                            ll2.b(7, e7);
                                                        } catch (IllegalStateException e8) {
                                                            ll2.b(8, e8);
                                                            r6 = bArr;
                                                        }
                                                    }
                                                }
                                                bArr2 = c9551zZ2.h;
                                                if (bArr2 != null) {
                                                    z2 = false;
                                                    r15 = 1;
                                                } else {
                                                    try {
                                                        if (c9551zZ2.f) {
                                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                        }
                                                        try {
                                                            try {
                                                                byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                                                try {
                                                                    fileOutputStream = new FileOutputStream(c9551zZ2.d);
                                                                    try {
                                                                        try {
                                                                            bArr3 = new byte[512];
                                                                            while (true) {
                                                                                i2 = byteArrayInputStream.read(bArr3);
                                                                                if (i2 > 0) {
                                                                                    fileOutputStream.write(bArr3, 0, i2);
                                                                                } else {
                                                                                    r15 = 1;
                                                                                    try {
                                                                                        c9551zZ2.b(1, null);
                                                                                        fileOutputStream.close();
                                                                                        byteArrayInputStream.close();
                                                                                        c9551zZ2.h = null;
                                                                                        c9551zZ2.g = null;
                                                                                        z2 = true;
                                                                                    } catch (Throwable th8) {
                                                                                        th = th8;
                                                                                    }
                                                                                }
                                                                                th = th;
                                                                                try {
                                                                                    fileOutputStream.close();
                                                                                    throw th;
                                                                                } catch (Throwable th9) {
                                                                                    th.addSuppressed(th9);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th10) {
                                                                            th = th10;
                                                                        }
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        Throwable th12 = th;
                                                                        try {
                                                                            byteArrayInputStream.close();
                                                                            throw th12;
                                                                        } catch (Throwable th13) {
                                                                            th12.addSuppressed(th13);
                                                                            throw th12;
                                                                        }
                                                                    }
                                                                } catch (Throwable th14) {
                                                                    th = th14;
                                                                }
                                                            } catch (FileNotFoundException e9) {
                                                                e = e9;
                                                                c9551zZ2.b(6, e);
                                                                r5 = r4;
                                                                c9551zZ2.h = null;
                                                                c9551zZ2.g = null;
                                                                z2 = false;
                                                                r15 = r5;
                                                            } catch (IOException e10) {
                                                                e = e10;
                                                                c9551zZ2.b(7, e);
                                                                r5 = r4;
                                                                c9551zZ2.h = null;
                                                                c9551zZ2.g = null;
                                                                z2 = false;
                                                                r15 = r5;
                                                            }
                                                        } catch (FileNotFoundException e11) {
                                                            e = e11;
                                                            r4 = 1;
                                                            c9551zZ2.b(6, e);
                                                            r5 = r4;
                                                            c9551zZ2.h = null;
                                                            c9551zZ2.g = null;
                                                            z2 = false;
                                                            r15 = r5;
                                                        } catch (IOException e12) {
                                                            e = e12;
                                                            r4 = 1;
                                                            c9551zZ2.b(7, e);
                                                            r5 = r4;
                                                            c9551zZ2.h = null;
                                                            c9551zZ2.g = null;
                                                            z2 = false;
                                                            r15 = r5;
                                                        }
                                                    } catch (Throwable th15) {
                                                        c9551zZ2.h = null;
                                                        c9551zZ2.g = null;
                                                        throw th15;
                                                    }
                                                }
                                                if (z2) {
                                                    b(packageInfo, filesDir);
                                                }
                                                if (z2) {
                                                    r11 = 0;
                                                } else {
                                                    r11 = 0;
                                                }
                                                SL1.c(context, r11);
                                        }
                                    }
                                    ll2 = c9551zZ2.b;
                                    fzArr2 = c9551zZ2.g;
                                    r4 = bArr;
                                    if (fzArr2 != null) {
                                        bArr4 = c9551zZ2.c;
                                        r4 = bArr;
                                        if (bArr4 != null) {
                                            if (c9551zZ2.f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            byteArrayOutputStream.write(bArr);
                                            byteArrayOutputStream.write(bArr4);
                                            if (AbstractC3543d63.k(byteArrayOutputStream, bArr4, fzArr2)) {
                                                ll2.b(5, null);
                                                c9551zZ2.g = null;
                                                byteArrayOutputStream.close();
                                                r4 = bArr;
                                            } else {
                                                c9551zZ2.h = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                r6 = bArr;
                                                c9551zZ2.g = null;
                                                r4 = r6;
                                            }
                                        }
                                    }
                                    bArr2 = c9551zZ2.h;
                                    if (bArr2 != null) {
                                        if (c9551zZ2.f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                        fileOutputStream = new FileOutputStream(c9551zZ2.d);
                                        bArr3 = new byte[512];
                                        while (true) {
                                            i2 = byteArrayInputStream.read(bArr3);
                                            if (i2 > 0) {
                                                fileOutputStream.write(bArr3, 0, i2);
                                            } else {
                                                r15 = 1;
                                                c9551zZ2.b(1, null);
                                                fileOutputStream.close();
                                                byteArrayInputStream.close();
                                                c9551zZ2.h = null;
                                                c9551zZ2.g = null;
                                                z2 = true;
                                            }
                                            th = th;
                                            fileOutputStream.close();
                                            throw th;
                                        }
                                    }
                                    z2 = false;
                                    r15 = 1;
                                    if (z2) {
                                        b(packageInfo, filesDir);
                                    }
                                    if (z2) {
                                        r11 = 0;
                                    } else {
                                        r11 = 0;
                                    }
                                    SL1.c(context, r11);
                                }
                                fzArrI = null;
                            } catch (IllegalStateException e13) {
                                try {
                                    ll1.b(8, e13);
                                    try {
                                        fileInputStreamA.close();
                                    } catch (IOException e14) {
                                        iOException = e14;
                                        i = 7;
                                        ll1.b(i, iOException);
                                        fzArrI = null;
                                        c9551zZ2.g = fzArrI;
                                        fzArr = c9551zZ2.g;
                                        if (fzArr != null) {
                                            switch (i3) {
                                                case 31:
                                                case 32:
                                                case 33:
                                                case 34:
                                                    fileInputStreamA2 = c9551zZ2.a(assets, "dexopt/baseline.profm");
                                                    if (fileInputStreamA2 != null) {
                                                        if (fileInputStreamA2 != null) {
                                                            fileInputStreamA2.close();
                                                        }
                                                        c9551zZ = null;
                                                    } else {
                                                        if (!Arrays.equals(AbstractC3543d63.b, A63.g(fileInputStreamA2, 4))) {
                                                            throw new IllegalStateException("Invalid magic");
                                                        }
                                                        c9551zZ2.g = AbstractC3543d63.f(fileInputStreamA2, A63.g(fileInputStreamA2, 4), bArr5, fzArr);
                                                        fileInputStreamA2.close();
                                                        c9551zZ = c9551zZ2;
                                                    }
                                                    if (c9551zZ != null) {
                                                        c9551zZ2 = c9551zZ;
                                                        break;
                                                    }
                                                default:
                                                    ll2 = c9551zZ2.b;
                                                    fzArr2 = c9551zZ2.g;
                                                    r4 = bArr;
                                                    if (fzArr2 != null) {
                                                        bArr4 = c9551zZ2.c;
                                                        r4 = bArr;
                                                        if (bArr4 != null) {
                                                            if (c9551zZ2.f) {
                                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                            }
                                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                                            byteArrayOutputStream.write(bArr);
                                                            byteArrayOutputStream.write(bArr4);
                                                            if (AbstractC3543d63.k(byteArrayOutputStream, bArr4, fzArr2)) {
                                                                ll2.b(5, null);
                                                                c9551zZ2.g = null;
                                                                byteArrayOutputStream.close();
                                                                r4 = bArr;
                                                            } else {
                                                                c9551zZ2.h = byteArrayOutputStream.toByteArray();
                                                                byteArrayOutputStream.close();
                                                                r6 = bArr;
                                                                c9551zZ2.g = null;
                                                                r4 = r6;
                                                            }
                                                        }
                                                    }
                                                    bArr2 = c9551zZ2.h;
                                                    if (bArr2 != null) {
                                                        if (c9551zZ2.f) {
                                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                        }
                                                        byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                                        fileOutputStream = new FileOutputStream(c9551zZ2.d);
                                                        bArr3 = new byte[512];
                                                        while (true) {
                                                            i2 = byteArrayInputStream.read(bArr3);
                                                            if (i2 > 0) {
                                                                fileOutputStream.write(bArr3, 0, i2);
                                                            } else {
                                                                r15 = 1;
                                                                c9551zZ2.b(1, null);
                                                                fileOutputStream.close();
                                                                byteArrayInputStream.close();
                                                                c9551zZ2.h = null;
                                                                c9551zZ2.g = null;
                                                                z2 = true;
                                                            }
                                                            th = th;
                                                            fileOutputStream.close();
                                                            throw th;
                                                        }
                                                    }
                                                    z2 = false;
                                                    r15 = 1;
                                                    if (z2) {
                                                        b(packageInfo, filesDir);
                                                    }
                                                    if (z2) {
                                                        r11 = 0;
                                                    } else {
                                                        r11 = 0;
                                                    }
                                                    SL1.c(context, r11);
                                            }
                                        }
                                        ll2 = c9551zZ2.b;
                                        fzArr2 = c9551zZ2.g;
                                        r4 = bArr;
                                        if (fzArr2 != null) {
                                            bArr4 = c9551zZ2.c;
                                            r4 = bArr;
                                            if (bArr4 != null) {
                                                if (c9551zZ2.f) {
                                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                }
                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                                byteArrayOutputStream.write(bArr);
                                                byteArrayOutputStream.write(bArr4);
                                                if (AbstractC3543d63.k(byteArrayOutputStream, bArr4, fzArr2)) {
                                                    ll2.b(5, null);
                                                    c9551zZ2.g = null;
                                                    byteArrayOutputStream.close();
                                                    r4 = bArr;
                                                } else {
                                                    c9551zZ2.h = byteArrayOutputStream.toByteArray();
                                                    byteArrayOutputStream.close();
                                                    r6 = bArr;
                                                    c9551zZ2.g = null;
                                                    r4 = r6;
                                                }
                                            }
                                        }
                                        bArr2 = c9551zZ2.h;
                                        if (bArr2 != null) {
                                            if (c9551zZ2.f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                            fileOutputStream = new FileOutputStream(c9551zZ2.d);
                                            bArr3 = new byte[512];
                                            while (true) {
                                                i2 = byteArrayInputStream.read(bArr3);
                                                if (i2 > 0) {
                                                    fileOutputStream.write(bArr3, 0, i2);
                                                } else {
                                                    r15 = 1;
                                                    c9551zZ2.b(1, null);
                                                    fileOutputStream.close();
                                                    byteArrayInputStream.close();
                                                    c9551zZ2.h = null;
                                                    c9551zZ2.g = null;
                                                    z2 = true;
                                                }
                                                th = th;
                                                fileOutputStream.close();
                                                throw th;
                                            }
                                        }
                                        z2 = false;
                                        r15 = 1;
                                        if (z2) {
                                            b(packageInfo, filesDir);
                                        }
                                        if (z2) {
                                            r11 = 0;
                                        } else {
                                            r11 = 0;
                                        }
                                        SL1.c(context, r11);
                                    }
                                    fzArrI = null;
                                } catch (Throwable th16) {
                                    th = th16;
                                    Throwable th17 = th;
                                    try {
                                        fileInputStreamA.close();
                                        throw th17;
                                    } catch (IOException e15) {
                                        ll1.b(7, e15);
                                        throw th17;
                                    }
                                }
                            }
                        }
                        fzArr = c9551zZ2.g;
                        if (fzArr != null && (i3 = Build.VERSION.SDK_INT) <= 34) {
                            switch (i3) {
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                    fileInputStreamA2 = c9551zZ2.a(assets, "dexopt/baseline.profm");
                                    if (fileInputStreamA2 != null) {
                                        if (fileInputStreamA2 != null) {
                                            fileInputStreamA2.close();
                                        }
                                        c9551zZ = null;
                                    } else {
                                        if (!Arrays.equals(AbstractC3543d63.b, A63.g(fileInputStreamA2, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        c9551zZ2.g = AbstractC3543d63.f(fileInputStreamA2, A63.g(fileInputStreamA2, 4), bArr5, fzArr);
                                        fileInputStreamA2.close();
                                        c9551zZ = c9551zZ2;
                                    }
                                    if (c9551zZ != null) {
                                        c9551zZ2 = c9551zZ;
                                        break;
                                    }
                                default:
                                    ll2 = c9551zZ2.b;
                                    fzArr2 = c9551zZ2.g;
                                    r4 = bArr;
                                    if (fzArr2 != null) {
                                        bArr4 = c9551zZ2.c;
                                        r4 = bArr;
                                        if (bArr4 != null) {
                                            if (c9551zZ2.f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            byteArrayOutputStream.write(bArr);
                                            byteArrayOutputStream.write(bArr4);
                                            if (AbstractC3543d63.k(byteArrayOutputStream, bArr4, fzArr2)) {
                                                ll2.b(5, null);
                                                c9551zZ2.g = null;
                                                byteArrayOutputStream.close();
                                                r4 = bArr;
                                            } else {
                                                c9551zZ2.h = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                r6 = bArr;
                                                c9551zZ2.g = null;
                                                r4 = r6;
                                            }
                                        }
                                    }
                                    bArr2 = c9551zZ2.h;
                                    if (bArr2 != null) {
                                        if (c9551zZ2.f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                        fileOutputStream = new FileOutputStream(c9551zZ2.d);
                                        bArr3 = new byte[512];
                                        while (true) {
                                            i2 = byteArrayInputStream.read(bArr3);
                                            if (i2 > 0) {
                                                fileOutputStream.write(bArr3, 0, i2);
                                            } else {
                                                r15 = 1;
                                                c9551zZ2.b(1, null);
                                                fileOutputStream.close();
                                                byteArrayInputStream.close();
                                                c9551zZ2.h = null;
                                                c9551zZ2.g = null;
                                                z2 = true;
                                            }
                                            th = th;
                                            fileOutputStream.close();
                                            throw th;
                                        }
                                    }
                                    z2 = false;
                                    r15 = 1;
                                    if (z2) {
                                        b(packageInfo, filesDir);
                                    }
                                    if (z2) {
                                        r11 = 0;
                                    } else {
                                        r11 = 0;
                                    }
                                    SL1.c(context, r11);
                            }
                        }
                        ll2 = c9551zZ2.b;
                        fzArr2 = c9551zZ2.g;
                        r4 = bArr;
                        if (fzArr2 != null) {
                            bArr4 = c9551zZ2.c;
                            r4 = bArr;
                            if (bArr4 != null) {
                                if (c9551zZ2.f) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr4);
                                if (AbstractC3543d63.k(byteArrayOutputStream, bArr4, fzArr2)) {
                                    ll2.b(5, null);
                                    c9551zZ2.g = null;
                                    byteArrayOutputStream.close();
                                    r4 = bArr;
                                } else {
                                    c9551zZ2.h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    r6 = bArr;
                                    c9551zZ2.g = null;
                                    r4 = r6;
                                }
                            }
                        }
                        bArr2 = c9551zZ2.h;
                        if (bArr2 != null) {
                            if (c9551zZ2.f) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayInputStream = new ByteArrayInputStream(bArr2);
                            fileOutputStream = new FileOutputStream(c9551zZ2.d);
                            bArr3 = new byte[512];
                            while (true) {
                                i2 = byteArrayInputStream.read(bArr3);
                                if (i2 > 0) {
                                    fileOutputStream.write(bArr3, 0, i2);
                                } else {
                                    r15 = 1;
                                    c9551zZ2.b(1, null);
                                    fileOutputStream.close();
                                    byteArrayInputStream.close();
                                    c9551zZ2.h = null;
                                    c9551zZ2.g = null;
                                    z2 = true;
                                }
                                th = th;
                                fileOutputStream.close();
                                throw th;
                            }
                        }
                        z2 = false;
                        r15 = 1;
                        if (z2) {
                            b(packageInfo, filesDir);
                        }
                        if (z2) {
                            r11 = 0;
                        } else {
                            r11 = 0;
                        }
                        SL1.c(context, r11);
                    } catch (Throwable th18) {
                        th = th18;
                    }
                    fileInputStreamA = c9551zZ2.a(assets, "dexopt/baseline.prof");
                } catch (FileNotFoundException e16) {
                    ll1.b(6, e16);
                    fileInputStreamA = null;
                } catch (IOException e17) {
                    ll1.b(7, e17);
                    fileInputStreamA = null;
                }
                c9551zZ2.f = true;
                bArr = AbstractC3543d63.a;
            }
            z2 = false;
            if (z2) {
                r11 = 0;
            } else {
                r11 = 0;
            }
            SL1.c(context, r11);
        } catch (PackageManager.NameNotFoundException e18) {
            ll1.b(7, e18);
            SL1.c(context, false);
        }
    }
}
